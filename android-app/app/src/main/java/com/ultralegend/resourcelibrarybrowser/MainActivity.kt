package com.ultralegend.resourcelibrarybrowser

import android.app.Activity
import android.app.AlertDialog
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.util.Xml
import android.webkit.WebView
import java.io.StringReader
import android.widget.ImageView
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

private data class LibraryEntry(
    val id: String,
    val name: String,
    val category: String,
    val status: String,
    val description: String,
    val tags: String,
    val path: String,
    val internalLocation: String,
    val format: String
)

private object CatalogParser {
    private val heading = Regex("""^### ([A-Z]{2}-\d{4}) — (.+)$""")
    private val field = Regex("""^- \*\*(.+?):\*\*\s*(.*)$""")

    fun parse(source: String): List<LibraryEntry> {
        val entries = mutableListOf<LibraryEntry>()
        var category = "Resources"
        var item: MutableMap<String, String>? = null
        fun finish() {
            val data = item ?: return
            val id = data["id"].orEmpty()
            val name = data["name"].orEmpty()
            if (id.isNotBlank() && name.isNotBlank()) {
                entries.add(LibraryEntry(id, name, data["category"] ?: category,
                    data["Status"].orEmpty(), data["Description"].orEmpty(),
                    data["Tags"].orEmpty(), data["Repository path"].orEmpty(), data["Internal location"].orEmpty(), data["Format"].orEmpty()))
            }
            item = null
        }
        source.lineSequence().forEach { raw ->
            val line = raw.trim()
            if (line.startsWith("## ") && !line.startsWith("### ")) {
                finish()
                category = line.removePrefix("## ").trim()
            } else {
                val match = heading.matchEntire(line)
                if (match != null) {
                    finish()
                    item = mutableMapOf("id" to match.groupValues[1], "name" to match.groupValues[2], "category" to category)
                } else {
                    val target = item
                    val found = field.matchEntire(line)
                    if (target != null && found != null && found.groupValues[1] !in target) {
                        target[found.groupValues[1]] = found.groupValues[2]
                    }
                }
            }
        }
        finish()
        return entries
    }
}

class MainActivity : Activity() {
    private val bg = Color.rgb(17, 19, 21)
    private val panel = Color.rgb(28, 31, 34)
    private val fg = Color.rgb(238, 240, 241)
    private val muted = Color.rgb(157, 165, 170)
    private val accent = Color.rgb(128, 203, 196)
    private var entries: List<LibraryEntry> = emptyList()
    private var query = ""
    private lateinit var body: LinearLayout
    private lateinit var search: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = bg
        window.navigationBarColor = Color.rgb(13, 15, 17)
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            window.isNavigationBarContrastEnforced = false
        }
        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }
        entries = runCatching {
            assets.open("library/CATALOG.md").bufferedReader().use { CatalogParser.parse(it.readText()) }
        }.getOrDefault(emptyList())

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(6))
            setBackgroundColor(bg)
        }
        val header = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        header.addView(ImageView(this).apply {
            setImageResource(R.drawable.ic_launcher_foreground)
            scaleType = ImageView.ScaleType.FIT_CENTER
            contentDescription = "RL Browser icon"
        }, LinearLayout.LayoutParams(dp(34), dp(34)).apply { rightMargin = dp(10) })
        header.addView(TextView(this).apply {
            text = "RL Browser"
            textSize = 22f
            setTextColor(fg)
            typeface = Typeface.DEFAULT_BOLD
        }, LinearLayout.LayoutParams(0, dp(44), 1f))
        header.addView(Button(this).apply {
            text = "UPDATE LIBRARY"
            textSize = 10f
            setOnClickListener {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Library update")
                    .setMessage("GitHub download and safe snapshot replacement are scheduled for the next implementation phase. The current local catalogue remains unchanged.")
                    .setPositiveButton("OK", null).show()
            }
        })
        root.addView(header)

        search = EditText(this).apply {
            hint = "Search names, IDs, tags, formats..."
            textSize = 14f
            setSingleLine(true)
            setTextColor(fg)
            setHintTextColor(muted)
            setPadding(dp(12), 0, dp(12), 0)
            setBackgroundColor(panel)
            addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    query = s?.toString().orEmpty()
                    renderBrowse()
                }
                override fun afterTextChanged(s: Editable?) = Unit
            })
        }
        root.addView(search, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(10) })

        val scroll = ScrollView(this)
        body = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(0, dp(10), 0, dp(10)) }
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val nav = LinearLayout(this).apply { gravity = Gravity.CENTER }
        listOf("Browse", "Categories", "Editor", "Settings").forEach { tab ->
            nav.addView(TextView(this).apply {
                text = tab
                gravity = Gravity.CENTER
                textSize = 12f
                setTextColor(if (tab == "Browse") accent else muted)
                setPadding(dp(2), dp(12), dp(2), dp(12))
                setOnClickListener { selectTab(tab) }
            }, LinearLayout.LayoutParams(0, dp(46), 1f))
        }
        root.addView(nav)
        setContentView(root)
        val baseTop = dp(12)
        val baseBottom = dp(6)
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, windowInsets ->
            val bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(dp(16), baseTop + bars.top, dp(16), baseBottom + bars.bottom)
            windowInsets
        }
        ViewCompat.requestApplyInsets(root)
        renderBrowse()
    }

    private fun selectTab(tab: String) {
        search.visibility = if (tab == "Browse") View.VISIBLE else View.GONE
        when (tab) {
            "Browse" -> renderBrowse()
            "Categories" -> renderCategories()
            "Editor" -> placeholder("SVG Editor", "The simplified SVG editor is planned for a later phase. Original library files will remain untouched.")
            else -> placeholder("Settings", "Theme controls, GitHub connection, local library information, and logout are planned for later phases.")
        }
    }

    private fun renderBrowse() {
        body.removeAllViews()
        val filtered = entries.filter { e ->
            (e.id + " " + e.name + " " + e.category + " " + e.status + " " + e.description + " " + e.tags + " " + e.path + " " + e.format)
                .contains(query.trim(), ignoreCase = true)
        }
        label(filtered.size.toString() + " resources", 13f, muted)
        filtered.forEach { e ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(10), dp(9), dp(10), dp(9))
                setBackgroundColor(panel)
                setOnClickListener { showDetails(e) }
            }
            val thumbnail = loadRaster(e)
            if (thumbnail != null) {
                card.addView(ImageView(this).apply {
                    setImageBitmap(thumbnail)
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    contentDescription = e.name
                    setBackgroundColor(Color.rgb(38, 48, 49))
                }, LinearLayout.LayoutParams(dp(54), dp(54)))
            } else {
                card.addView(TextView(this).apply {
                    text = if (e.format.contains("SVG", true)) "SVG" else if (e.format.contains("VECTOR", true)) "XML" else e.name.take(1).uppercase()
                    textSize = 11f
                    gravity = Gravity.CENTER
                    setTextColor(accent)
                    typeface = Typeface.DEFAULT_BOLD
                    setBackgroundColor(Color.rgb(38, 48, 49))
                }, LinearLayout.LayoutParams(dp(54), dp(54)))
            }
            val labels = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(12), 0, 0, 0) }
            labels.addView(TextView(this).apply {
                text = e.name
                textSize = 14f
                setTextColor(fg)
                typeface = Typeface.DEFAULT_BOLD
            })
            labels.addView(TextView(this).apply {
                text = e.id + "  •  " + e.format.ifBlank { e.category }
                textSize = 11f
                setTextColor(muted)
            })
            card.addView(labels, LinearLayout.LayoutParams(0, -2, 1f))
            body.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(7) })
        }
        if (filtered.isEmpty()) label("No matching resources found.", 14f, muted)
    }

    private fun loadRaster(entry: LibraryEntry): android.graphics.Bitmap? {
        if (!entry.format.contains("PNG", true) && !entry.format.contains("JPEG", true) &&
            !entry.format.contains("JPG", true) && !entry.format.contains("WEBP", true)) return null
        val path = entry.path.trim().removeSurrounding(96.toChar().toString())
        if (path.isBlank()) return null
        return runCatching {
            assets.open("library/" + path).use { BitmapFactory.decodeStream(it) }
        }.getOrNull()
    }

    private fun renderCategories() {
        body.removeAllViews()
        entries.groupBy { it.category }.toSortedMap().forEach { (category, items) ->
            body.addView(TextView(this).apply {
                text = category + "     " + items.size
                textSize = 15f
                setTextColor(fg)
                setPadding(dp(14), dp(15), dp(14), dp(15))
                setBackgroundColor(panel)
                setOnClickListener { search.setText(category); selectTab("Browse") }
            }, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(7) })
        }
    }

    private fun showDetails(e: LibraryEntry) {
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(8), dp(14), dp(4))
            setBackgroundColor(bg)
        }
        val path = e.path.trim().removeSurrounding(96.toChar().toString())
        val source = if (path.isBlank() || path.endsWith("resource-name.svg") || path.endsWith("collection-name.txt") || path.endsWith("resource-name.png")) null else runCatching {
            assets.open("library/" + path).bufferedReader().use { it.readText() }
        }.getOrNull()
        var previewShown = false
        val raster = loadRaster(e)
        if (raster != null) {
            content.addView(ImageView(this).apply {
                setImageBitmap(raster)
                scaleType = ImageView.ScaleType.FIT_CENTER
                adjustViewBounds = true
            }, LinearLayout.LayoutParams(-1, dp(220)))
            previewShown = true
        }
        if (source != null && e.format.contains("SVG", true)) {
            val svg = Regex("""(?s)BEGIN-CONTENT\\s*(.*?)\\s*END-CONTENT""").find(source)?.groupValues?.get(1)
                ?: source.takeIf { it.contains("<svg") && !it.contains("<symbol") && !it.contains("ASSET:") }
                ?: run {
                    val symbol = Regex("""(?s)<symbol\\b[^>]*id=["']([^"']+)["'][^>]*>.*?</symbol>""")
                        .findAll(source)
                        .firstOrNull { it.groupValues[1].startsWith(e.id.lowercase()) }
                    if (symbol != null) {
                        val symbolId = Regex("""id=["']([^"']+)["']""")
                            .find(symbol.value)?.groupValues?.get(1)
                        if (symbolId != null) {
                            """<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" width="160" height="160">""" +
                                symbol.value + """<use href="#$symbolId"/></svg>"""
                        } else null
                    } else {
                        val start = source.indexOf("ASSET: " + e.id + " START")
                        val end = source.indexOf("ASSET: " + e.id + " END", start.coerceAtLeast(0))
                        if (start >= 0 && end > start) {
                            val group = Regex(
                                """(?s)<g\\b[^>]*id=["']${Regex.escape(e.id)}["'][^>]*>.*?</g>"""
                            ).find(source.substring(start, end))?.value
                            if (group != null) {
                                val offset = Regex("""translate\\(([-0-9.]+)""").find(group)?.groupValues?.get(1) ?: "0"
                                """<svg xmlns="http://www.w3.org/2000/svg" viewBox="$offset 0 24 24" width="160" height="160">""" +
                                    group + "</svg>"
                            } else null
                        } else null
                    }
                }
            if (svg != null) {
                val web = WebView(this).apply {
                    setBackgroundColor(bg)
                    settings.javaScriptEnabled = false
                    settings.allowFileAccess = false
                    loadDataWithBaseURL(
                        null,
                        """<html><body style="margin:0;background:#111315;color:#80cbc4;display:flex;align-items:center;justify-content:center;height:100vh">$svg</body></html>""",
                        "text/html",
                        "UTF-8",
                        null
                    )
                }
                content.addView(web, LinearLayout.LayoutParams(-1, dp(180)))
                previewShown = true
            }
        } else if (source != null && e.format.contains("VECTOR", true)) {
            val vector = Regex("(?s)BEGIN-CONTENT\\s*(.*?)\\s*END-CONTENT").find(source)?.groupValues?.get(1) ?: source
            runCatching {
                val parser = Xml.newPullParser()
                parser.setInput(StringReader(vector))
                val drawable: Drawable = Drawable.createFromXml(resources, parser)
                content.addView(ImageView(this).apply {
                    setImageDrawable(drawable)
                    scaleType = ImageView.ScaleType.FIT_CENTER
                }, LinearLayout.LayoutParams(-1, dp(180)))
                previewShown = true
            }
        }
        if (!previewShown) content.addView(TextView(this).apply {
            text = if (source == null) "Preview is not bundled for this resource yet." else "This collection item or format is awaiting its dedicated preview."
            gravity = Gravity.CENTER
            textSize = 13f
            setTextColor(muted)
        }, LinearLayout.LayoutParams(-1, dp(84)))
        val message = buildString {
            append(e.id).append('\n').append(e.category)
            if (e.status.isNotBlank()) append("\nStatus: ").append(e.status)
            if (e.format.isNotBlank()) append("\nFormat: ").append(e.format)
            if (e.description.isNotBlank()) append("\n\n").append(e.description)
            if (e.tags.isNotBlank()) append("\n\nTags: ").append(e.tags)
            if (e.path.isNotBlank()) append("\n\nPath: ").append(e.path)
            if (e.internalLocation.isNotBlank()) append("\n\nLocation: ").append(e.internalLocation)
        }
        content.addView(TextView(this).apply {
            text = message
            textSize = 13f
            setTextColor(fg)
            setPadding(0, dp(10), 0, dp(10))
        })
        AlertDialog.Builder(this).setTitle(e.name).setView(ScrollView(this).apply { addView(content) })
            .setPositiveButton("CLOSE", null).show()
    }

    private fun placeholder(title: String, message: String) {
        body.removeAllViews()
        label(title, 20f, fg)
        label(message, 14f, muted)
    }

    private fun label(value: String, size: Float, color: Int) {
        body.addView(TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            setPadding(dp(2), dp(8), dp(2), dp(12))
        })
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
