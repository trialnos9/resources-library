package com.ultralegend.resourcelibrarybrowser

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import androidx.core.graphics.PathParser
import android.graphics.Color
import android.graphics.Typeface
import android.util.Xml
import android.util.Log
import org.xmlpull.v1.XmlPullParser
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
import com.caverock.androidsvg.SVG
import android.content.ClipboardManager
import android.content.ClipData
import org.json.JSONObject
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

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
            val repositoryPath = data["Repository path"].orEmpty().trim().removeSurrounding("`")
            val isTemplate = name.equals("Resource name", ignoreCase = true) ||
                repositoryPath.contains("resource-name.", ignoreCase = true) ||
                data["Description"].orEmpty().startsWith("What it contains and intended use.", ignoreCase = true)
            if (id.isNotBlank() && name.isNotBlank() && !isTemplate) {
                entries.add(LibraryEntry(id, name, data["category"] ?: category,
                    data["Status"].orEmpty(), data["Description"].orEmpty(),
                    data["Tags"].orEmpty(), repositoryPath, data["Internal location"].orEmpty(), data["Format"].orEmpty()))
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
                    if (target != null && line.startsWith("- Current revision v2:")) {
                        target["Repository path"] = line.substringAfter(":").trim()
                    } else if (target != null && found != null && found.groupValues[1] !in target) {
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
    private var themeName = "Dark"
    private var bg = Color.rgb(25, 27, 30)
    private var panel = Color.rgb(37, 40, 44)
    private var fg = Color.rgb(239, 241, 243)
    private var muted = Color.rgb(165, 171, 177)
    private var accent = Color.rgb(128, 203, 196)
    private var previewBg = Color.rgb(232, 235, 237)
    private var entries: List<LibraryEntry> = emptyList()
    private var query = ""
    private lateinit var body: LinearLayout
    private lateinit var search: EditText
    private val worker = java.util.concurrent.Executors.newSingleThreadExecutor()
    private val mainHandler = Handler(Looper.getMainLooper())
    private val previewCache = mutableMapOf<String, Bitmap?>()
    private var searchIndex: Map<String, String> = emptyMap()
    private val searchRunnable = Runnable { renderBrowse() }
    private val activeDir get() = File(filesDir, "library-active")

    private fun reloadCatalogue() {
        val installedCatalogue = File(activeDir, "CATALOG.md")
        val installedText = if (installedCatalogue.isFile) {
            runCatching { installedCatalogue.readText() }.getOrNull()
        } else null
        val bundledText = runCatching {
            assets.open("library/CATALOG.md").bufferedReader().use { it.readText() }
        }.getOrNull()
        entries = CatalogParser.parse(installedText ?: bundledText.orEmpty())
        searchIndex = entries.associate { entry ->
            entry.id to listOf(entry.id, entry.name, entry.category, entry.status, entry.description,
                entry.tags, entry.path, entry.format).joinToString(" ").lowercase()
        }
        previewCache.clear()
    }

    private fun safePath(rawPath: String): String? {
        val path = rawPath.trim().removeSurrounding("`").replace('\\', '/')
        if (path.isBlank() || path.startsWith("/") || Regex("^[A-Za-z]:").containsMatchIn(path)) return null
        val segments = path.split("/")
        if (segments.any { it.isBlank() || it == "." || it == ".." }) return null
        return path
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        themeName = getSharedPreferences("rl-browser", MODE_PRIVATE).getString("theme", "Dark") ?: "Dark"
        applyThemeColors()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        updateSystemBars()
        reloadCatalogue()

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
            val version = runCatching { packageManager.getPackageInfo(packageName, 0).versionName ?: "0.3.0" }.getOrDefault("0.3.0")
            text = "RL Browser  v$version"
            textSize = 19f
            setTextColor(fg)
            typeface = Typeface.DEFAULT_BOLD
        }, LinearLayout.LayoutParams(0, dp(44), 1f))
        header.addView(Button(this).apply {
            text = "UPDATE LIBRARY"
            textSize = 10f
            setOnClickListener { updateLibrary(this) }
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
                    mainHandler.removeCallbacks(searchRunnable)
                    mainHandler.postDelayed(searchRunnable, 90L)
                }
                override fun afterTextChanged(s: Editable?) = Unit
            })
        }
        root.addView(search, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(10) })

        val scroll = ScrollView(this).apply { isFillViewport = true }
        body = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(0, dp(10), 0, dp(10)) }
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        listOf("Browse", "Settings").forEachIndexed { index, tab ->
            nav.addView(TextView(this).apply {
                text = tab
                gravity = Gravity.CENTER
                textSize = 15f
                setTextColor(if (tab == "Browse") accent else muted)
                setPadding(dp(4), dp(10), dp(4), dp(10))
                setOnClickListener { selectTab(tab) }
            }, LinearLayout.LayoutParams(0, dp(50), 1f))

            if (index == 0) {
                // A subtle divider separates the two active destinations.
                nav.addView(View(this).apply {
                    setBackgroundColor(muted)
                    alpha = 0.55f
                }, LinearLayout.LayoutParams(dp(1), dp(22)))
            }
        }
        root.addView(nav, LinearLayout.LayoutParams(-1, dp(50)))
        setContentView(root)
        val baseTop = dp(12)
        val baseBottom = dp(6)
        window.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, windowInsets ->
            val bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = windowInsets.getInsets(WindowInsetsCompat.Type.ime())
            view.setPadding(dp(16), baseTop + bars.top, dp(16), baseBottom + maxOf(bars.bottom, ime.bottom))
            windowInsets
        }
        ViewCompat.requestApplyInsets(root)
        renderBrowse()
    }

    private fun selectTab(tab: String) {
        search.visibility = if (tab == "Browse") View.VISIBLE else View.GONE
        when (tab) {
            "Browse" -> renderBrowse()
            else -> renderSettings()
        }
    }

    private fun renderBrowse() {
        body.removeAllViews()
        val term = query.trim().lowercase()
        val filtered = if (term.isEmpty()) entries else entries.filter { e ->
            searchIndex[e.id]?.contains(term) == true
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
            val thumbnail = if (previewCache.containsKey(e.id)) previewCache[e.id]
                else loadPreview(e, 112)?.let { fullSize ->
                    Bitmap.createScaledBitmap(fullSize, 128, 128, true).also { thumbnail ->
                        if (thumbnail !== fullSize) fullSize.recycle()
                        previewCache[e.id] = thumbnail
                    }
                }.also { if (it == null) previewCache[e.id] = null }
            card.addView(ImageView(this).apply {
                if (thumbnail != null) setImageBitmap(thumbnail)
                scaleType = ImageView.ScaleType.FIT_CENTER
                contentDescription = e.name
                setPadding(dp(5), dp(5), dp(5), dp(5))
                setBackgroundColor(previewBg)
            }, LinearLayout.LayoutParams(dp(54), dp(54)))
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

    private fun readSource(entry: LibraryEntry): String? {
        val path = safePath(entry.path) ?: return null
        if (!path.startsWith("resources/")) return null
        val local = File(activeDir, path)
        if (local.isFile) return runCatching { local.readText() }.getOrNull()
        return runCatching { assets.open("library/" + path).bufferedReader().use { it.readText() } }.getOrNull()
    }

    private fun extractSvg(entry: LibraryEntry, source: String): String? {
        val resourceHeader = Regex("""(?m)^RESOURCE:\s*${Regex.escape(entry.id)}\s*$""").find(source)
        if (resourceHeader != null) {
            val rest = source.substring(resourceHeader.range.last + 1)
            val nextHeader = Regex("""(?m)^RESOURCE:\s*[A-Z]{2}-\d{4}\s*$""").find(rest)
            val itemBlock = if (nextHeader != null) rest.substring(0, nextHeader.range.first) else rest
            val itemContent = Regex("""(?s)BEGIN-CONTENT\s*(.*?)\s*END-CONTENT""").find(itemBlock)?.groupValues?.get(1)
            if (itemContent != null) return normalizeSvg(itemContent)
        }

        val content = Regex("""(?s)BEGIN-CONTENT\s*(.*?)\s*END-CONTENT""").find(source)?.groupValues?.get(1)
        if (content != null) return normalizeSvg(content)

        val symbol = Regex("""(?s)<symbol\b([^>]*)>(.*?)</symbol>""").findAll(source).firstOrNull { match ->
            Regex("""id=["']([^"']+)["']""").find(match.groupValues[1])?.groupValues?.get(1)
                ?.startsWith(entry.id.lowercase()) == true
        }
        if (symbol != null) {
            val attrs = symbol.groupValues[1]
            val viewBox = Regex("""viewBox=["']([^"']+)["']""").find(attrs)?.groupValues?.get(1) ?: "0 0 24 24"
            val style = listOf("fill", "stroke", "stroke-width", "stroke-linecap", "stroke-linejoin")
                .mapNotNull { key -> Regex("""$key=["']([^"']+)["']""").find(attrs)?.groupValues?.get(1)?.let { "$key=\"$it\"" } }
                .joinToString(" ")
            return """<svg xmlns="http://www.w3.org/2000/svg" viewBox="$viewBox" $style>${symbol.groupValues[2]}</svg>"""
                .replace("currentColor", colorHex(accent))
        }

        val assetMarker = Regex("""ASSET:\s*${Regex.escape(entry.id)}\s*START""").find(source)
        if (assetMarker != null) {
            val tail = source.substring(assetMarker.range.last + 1)
            val endMarker = Regex("""ASSET:\s*${Regex.escape(entry.id)}\s*END""").find(tail)
            val block = if (endMarker != null) tail.substring(0, endMarker.range.first) else tail
            val group = Regex("""(?s)<g\b[^>]*id=["']${Regex.escape(entry.id)}["'][^>]*>.*?</g>""").find(block)?.value
            if (group != null) {
                val inherited = Regex("""<g\b([^>]*)>""").find(source)?.groupValues?.get(1).orEmpty()
                val offset = Regex("""translate\(\s*([-0-9.]+)""").find(group)?.groupValues?.get(1) ?: "0"
                return """<svg xmlns="http://www.w3.org/2000/svg" viewBox="$offset 0 24 24" $inherited>$group</svg>"""
                    .replace("currentColor", colorHex(accent))
            }
        }

        if (source.contains("<svg", true) && !source.contains("<symbol", true) &&
            !source.contains("ASSET:", true) && !source.contains("RESOURCE:", true)) return normalizeSvg(source)
        return null
    }

    private fun normalizeSvg(svg: String): String {
        var value = svg.trim().replace("currentColor", colorHex(accent))
        if (!value.contains("xmlns=")) value = value.replaceFirst("<svg", """<svg xmlns="http://www.w3.org/2000/svg"""")
        if (!value.contains("viewBox=", true)) {
            val width = Regex("""width=["']([0-9.]+)""").find(value)?.groupValues?.get(1) ?: "24"
            val height = Regex("""height=["']([0-9.]+)""").find(value)?.groupValues?.get(1) ?: "24"
            value = value.replaceFirst("<svg", """<svg viewBox="0 0 $width $height"""")
        }
        return value
    }

    /**
     * Extracts one vector without requiring one file per drawable.
     * Supports standalone XML and RESOURCE/BEGIN-CONTENT collections.
     */
    private fun extractVectorDrawable(entry: LibraryEntry, source: String): String? {
        val clean = source.removePrefix("\uFEFF").replace("\r\n", "\n")
        val header = Regex("""(?m)^\s*RESOURCE:\s*${Regex.escape(entry.id)}\s*$""").find(clean)
        val candidate = if (header != null) {
            val remainder = clean.substring(header.range.last + 1)
            val next = Regex("""(?m)^\s*RESOURCE:\s*[A-Z]{2}-\d{4}\s*$""").find(remainder)
            val block = if (next != null) remainder.substring(0, next.range.first) else remainder
            Regex("""(?s)BEGIN-CONTENT\s*(.*?)\s*END-CONTENT""")
                .find(block)?.groupValues?.get(1)
        } else {
            Regex("""(?s)BEGIN-CONTENT\s*(.*?)\s*END-CONTENT""")
                .find(clean)?.groupValues?.get(1) ?: clean
        } ?: return null

        val xml = candidate.removePrefix("\uFEFF").trim()
        val vectorStart = Regex("""<vector\b""").find(xml) ?: return null
        val vectorEnd = xml.lastIndexOf("</vector>")
        if (vectorEnd < vectorStart.range.first) return null
        return xml.substring(vectorStart.range.first, vectorEnd + "</vector>".length).trim()
    }

    private data class VectorPreviewResult(val bitmap: Bitmap?, val error: String?)

    private val androidXmlNamespace = "http://schemas.android.com/apk/res/android"

    private fun vectorAttribute(parser: XmlPullParser, name: String): String? =
        parser.getAttributeValue(androidXmlNamespace, name)

    private fun vectorFloat(parser: XmlPullParser, name: String, default: Float = 0f): Float =
        vectorAttribute(parser, name)?.removeSuffix("dp")?.removeSuffix("px")?.toFloatOrNull() ?: default

    private fun vectorColor(value: String?, default: Int): Int {
        if (value.isNullOrBlank()) return default
        val normalized = value.trim()
        if (normalized == "@android:color/transparent") return Color.TRANSPARENT
        if (normalized == "@android:color/black") return Color.BLACK
        if (normalized == "@android:color/white") return Color.WHITE
        require(!normalized.startsWith("@") && !normalized.startsWith("?")) {
            "Unsupported color reference: $normalized"
        }
        return Color.parseColor(normalized)
    }

    private fun vectorPaint(parser: XmlPullParser, fill: Boolean): Paint {
        val colorName = if (fill) "fillColor" else "strokeColor"
        val alphaName = if (fill) "fillAlpha" else "strokeAlpha"
        val color = vectorColor(vectorAttribute(parser, colorName), if (fill) Color.BLACK else Color.TRANSPARENT)
        val alpha = vectorFloat(parser, alphaName, 1f).coerceIn(0f, 1f)
        return Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = if (fill) Paint.Style.FILL else Paint.Style.STROKE
            this.color = color
            this.alpha = (Color.alpha(color) * alpha).toInt()
            if (!fill) {
                strokeWidth = vectorFloat(parser, "strokeWidth", 0f)
                strokeMiter = vectorFloat(parser, "strokeMiterLimit", 4f)
                strokeCap = when (vectorAttribute(parser, "strokeLineCap")) {
                    "round" -> Paint.Cap.ROUND
                    "square" -> Paint.Cap.SQUARE
                    else -> Paint.Cap.BUTT
                }
                strokeJoin = when (vectorAttribute(parser, "strokeLineJoin")) {
                    "round" -> Paint.Join.ROUND
                    "bevel" -> Paint.Join.BEVEL
                    else -> Paint.Join.MITER
                }
            }
        }
    }

    private fun vectorPath(parser: XmlPullParser): Path {
        val data = vectorAttribute(parser, "pathData")
            ?: error("<path> is missing android:pathData.")
        val path = PathParser.createPathFromPathData(data)
        path.fillType = if (vectorAttribute(parser, "fillType") == "evenOdd") {
            Path.FillType.EVEN_ODD
        } else Path.FillType.WINDING
        val trimStart = vectorFloat(parser, "trimPathStart")
        val trimEnd = vectorFloat(parser, "trimPathEnd", 1f)
        val trimOffset = vectorFloat(parser, "trimPathOffset")
        require(trimStart == 0f && trimEnd == 1f && trimOffset == 0f) {
            "Trimmed vector paths are not supported by this preview renderer yet."
        }
        return path
    }

    private fun drawVectorChildren(parser: XmlPullParser, canvas: Canvas) {
        val parentDepth = parser.depth
        while (true) {
            when (parser.next()) {
                XmlPullParser.START_TAG -> when (parser.name) {
                    "group" -> {
                        val matrix = Matrix()
                        val px = vectorFloat(parser, "pivotX")
                        val py = vectorFloat(parser, "pivotY")
                        matrix.setTranslate(-px, -py)
                        matrix.postScale(vectorFloat(parser, "scaleX", 1f), vectorFloat(parser, "scaleY", 1f))
                        matrix.postRotate(vectorFloat(parser, "rotation"))
                        matrix.postTranslate(px + vectorFloat(parser, "translateX"), py + vectorFloat(parser, "translateY"))
                        canvas.save()
                        canvas.concat(matrix)
                        drawVectorChildren(parser, canvas)
                        canvas.restore()
                    }
                    "path" -> {
                        val path = vectorPath(parser)
                        val fill = vectorPaint(parser, true)
                        if (fill.alpha > 0) canvas.drawPath(path, fill)
                        val stroke = vectorPaint(parser, false)
                        if (stroke.alpha > 0 && stroke.strokeWidth > 0f) canvas.drawPath(path, stroke)
                    }
                    "clip-path" -> {
                        val path = vectorPath(parser)
                        canvas.clipPath(path)
                    }
                    else -> error("Unsupported VectorDrawable element <${parser.name}>.")
                }
                XmlPullParser.END_TAG -> if (parser.depth == parentDepth) return
                XmlPullParser.END_DOCUMENT -> return
            }
        }
    }

    /**
     * Renders VectorDrawable XML directly from text. Android's framework drawable
     * inflater expects compiled resource XML on some API paths, so this renderer
     * deliberately avoids Drawable.createFromXml/Xml.asAttributeSet.
     */
    private fun renderVectorPreview(xml: String, canvasSize: Int = 512): VectorPreviewResult {
        return try {
            val parser = Xml.newPullParser().apply {
                setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, true)
                setInput(StringReader(xml))
                var event = eventType
                while (event != XmlPullParser.START_TAG && event != XmlPullParser.END_DOCUMENT) event = next()
                require(event == XmlPullParser.START_TAG && name == "vector") {
                    "Expected a <vector> root element."
                }
            }
            val viewportWidth = vectorFloat(parser, "viewportWidth")
            val viewportHeight = vectorFloat(parser, "viewportHeight")
            require(viewportWidth > 0f && viewportHeight > 0f) {
                "Vector viewportWidth and viewportHeight must be greater than zero."
            }
            val rootAlpha = vectorFloat(parser, "alpha", 1f).coerceIn(0f, 1f)
            val output = Bitmap.createBitmap(canvasSize, canvasSize, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(output)
            val safeSize = canvasSize * 0.88f
            val scale = minOf(safeSize / viewportWidth, safeSize / viewportHeight)
            val left = (canvasSize - viewportWidth * scale) / 2f
            val top = (canvasSize - viewportHeight * scale) / 2f
            canvas.translate(left, top)
            canvas.scale(scale, scale)
            canvas.saveLayerAlpha(0f, 0f, viewportWidth, viewportHeight, (rootAlpha * 255).toInt())
            drawVectorChildren(parser, canvas)
            canvas.restore()
            VectorPreviewResult(output, null)
        } catch (error: Exception) {
            Log.e("RLBrowser", "Direct VectorDrawable XML rendering failed", error)
            VectorPreviewResult(null, "${error.javaClass.simpleName}: ${error.message ?: "No additional error message."}")
        }
    }

    private fun fitBitmapToPreviewCanvas(source: Bitmap, canvasSize: Int = 512): Bitmap {
        val output = Bitmap.createBitmap(canvasSize, canvasSize, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        val safeSize = canvasSize * 0.88f
        val scale = minOf(safeSize / source.width.coerceAtLeast(1), safeSize / source.height.coerceAtLeast(1))
        val width = source.width * scale
        val height = source.height * scale
        val left = (canvasSize - width) / 2f
        val top = (canvasSize - height) / 2f
        val destination = android.graphics.RectF(left, top, left + width, top + height)
        val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG or android.graphics.Paint.FILTER_BITMAP_FLAG)
        canvas.drawBitmap(source, null, destination, paint)
        return output
    }

    private fun renderPictureToPreviewCanvas(picture: android.graphics.Picture, canvasSize: Int = 512): Bitmap {
        val output = Bitmap.createBitmap(canvasSize, canvasSize, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        val sourceWidth = picture.width.coerceAtLeast(1).toFloat()
        val sourceHeight = picture.height.coerceAtLeast(1).toFloat()
        val safeSize = canvasSize * 0.88f
        val scale = minOf(safeSize / sourceWidth, safeSize / sourceHeight)
        val left = (canvasSize - sourceWidth * scale) / 2f
        val top = (canvasSize - sourceHeight * scale) / 2f
        canvas.save()
        canvas.translate(left, top)
        canvas.scale(scale, scale)
        canvas.drawPicture(picture)
        canvas.restore()
        return output
    }

    private fun renderDrawableToPreviewCanvas(drawable: android.graphics.drawable.Drawable, canvasSize: Int = 512): Bitmap {
        val output = Bitmap.createBitmap(canvasSize, canvasSize, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        val sourceWidth = drawable.intrinsicWidth.coerceAtLeast(1).toFloat()
        val sourceHeight = drawable.intrinsicHeight.coerceAtLeast(1).toFloat()
        val safeSize = canvasSize * 0.88f
        val scale = minOf(safeSize / sourceWidth, safeSize / sourceHeight)
        val width = (sourceWidth * scale).toInt().coerceAtLeast(1)
        val height = (sourceHeight * scale).toInt().coerceAtLeast(1)
        val left = (canvasSize - width) / 2
        val top = (canvasSize - height) / 2
        drawable.setBounds(left, top, left + width, top + height)
        drawable.draw(canvas)
        return output
    }

    private fun loadPreview(entry: LibraryEntry, size: Int): Bitmap? {
        val path = entry.path.trim().removeSurrounding("`")
        if (entry.format.contains("PNG", true) || entry.format.contains("JPEG", true) ||
            entry.format.contains("JPG", true) || entry.format.contains("WEBP", true)) {
            return runCatching {
                val safe = safePath(path) ?: return@runCatching null
                val local = File(activeDir, safe)
                val stream = if (local.isFile) local.inputStream() else assets.open("library/" + safe)
                stream.use {
                    val decoded = BitmapFactory.decodeStream(it) ?: return@runCatching null
                    fitBitmapToPreviewCanvas(decoded, 512).also { decoded.recycle() }
                }
            }.getOrNull()
        }
        val source = readSource(entry) ?: return null
        if (entry.format.contains("SVG", true)) {
            val svg = extractSvg(entry, source) ?: return null
            return runCatching {
                val picture = SVG.getFromString(svg).renderToPicture()
                renderPictureToPreviewCanvas(picture, 512)
            }.getOrNull()
        }
        if (entry.format.contains("VECTOR", true) || entry.format.contains("ANDROID VECTOR", true)) {
            val vector = extractVectorDrawable(entry, source) ?: return null
            return renderVectorPreview(vector, 512).bitmap
        }
        return null
    }

    /*
     * INACTIVE CATEGORY SCREEN — intentionally retained for future use.
     *
     * Intended purpose: group catalogue entries by their CATALOG.md category
     * metadata and let a user tap a category to filter the Browse list.
     *
     * Why inactive: the current catalogue assigns the same broad "Icon Asset"
     * category to all registered resources, so this screen currently offers
     * only one unhelpful group. Keep this implementation as a reference and
     * restore its navigation entry when the catalogue has meaningful groups.
     */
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
        val preview = loadPreview(e, 480)
        if (preview != null) {
            val previewView = ImageView(this).apply {
                setImageBitmap(preview)
                scaleType = ImageView.ScaleType.FIT_CENTER
                setBackgroundColor(previewBg)
                setPadding(dp(12), dp(12), dp(12), dp(12))
            }
            content.addView(previewView, LinearLayout.LayoutParams(dp(220), dp(220)).apply { gravity = Gravity.CENTER })
            addPreviewBackgroundControls(content, previewView)
        } else content.addView(TextView(this).apply {
            text = "Preview unavailable for this resource."
            gravity = Gravity.CENTER
            textSize = 13f
            setTextColor(muted)
        }, LinearLayout.LayoutParams(-1, dp(84)))
        val message = buildString {
            append(e.id).append('\\n').append(e.category)
            if (e.status.isNotBlank()) append("\\nStatus: ").append(e.status)
            if (e.format.isNotBlank()) append("\\nFormat: ").append(e.format)
            if (e.description.isNotBlank()) append("\\n\\n").append(e.description)
            if (e.tags.isNotBlank()) append("\\n\\nTags: ").append(e.tags)
            if (e.path.isNotBlank()) append("\\n\\nPath: ").append(e.path)
            if (e.internalLocation.isNotBlank()) append("\\n\\nLocation: ").append(e.internalLocation)
        }
        content.addView(TextView(this).apply {
            text = message
            textSize = 13f
            setTextColor(fg)
            setPadding(0, dp(10), 0, dp(10))
        })
        val code = readSource(e)?.let { extractDrawableCode(e, it) }
        val dialog = AlertDialog.Builder(this).setTitle(e.name)
            .setView(ScrollView(this).apply { addView(content) })
        if (!code.isNullOrBlank()) {
            dialog.setNeutralButton("COPY CODE") { _, _ -> copyDrawableCode(e, code) }
        }
        dialog.setPositiveButton("CLOSE", null).show()
    }

    private fun copyDrawableCode(entry: LibraryEntry, code: String) {
        val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(entry.id, code))
        toast("Drawable code copied.")
    }

    /**
     * Returns only the selected drawable's root element, not its surrounding
     * collection markers or neighbouring resources.
     */
    private fun extractDrawableCode(entry: LibraryEntry, source: String): String? {
        if (entry.format.contains("SVG", true)) return extractSvg(entry, source)
        extractVectorDrawable(entry, source)?.let { return it }

        val clean = source.removePrefix("\uFEFF").replace("\r\n", "\n")
        val header = Regex("""(?m)^\s*RESOURCE:\s*${Regex.escape(entry.id)}\s*$""").find(clean)
        val candidate = if (header != null) {
            val remainder = clean.substring(header.range.last + 1)
            val next = Regex("""(?m)^\s*RESOURCE:\s*[A-Z]{2}-\d{4}\s*$""").find(remainder)
            val block = if (next != null) remainder.substring(0, next.range.first) else remainder
            Regex("""(?s)BEGIN-CONTENT\s*(.*?)\s*END-CONTENT""").find(block)?.groupValues?.get(1) ?: block
        } else {
            Regex("""(?s)BEGIN-CONTENT\s*(.*?)\s*END-CONTENT""").find(clean)?.groupValues?.get(1) ?: clean
        }
        return extractRootElement(candidate)
    }

    private fun extractRootElement(source: String): String? {
        val start = Regex("""<([A-Za-z_][A-Za-z0-9_.:-]*)\b[^>]*>""").find(source) ?: return null
        val tag = start.groupValues[1]
        val tokenRegex = Regex("""</?${Regex.escape(tag)}\b[^>]*>""")
        var depth = 0
        for (token in tokenRegex.findAll(source, start.range.first)) {
            val value = token.value
            val closing = value.startsWith("</")
            val selfClosing = value.endsWith("/>")
            if (closing) depth--
            else if (!selfClosing) depth++
            if (depth == 0) return source.substring(start.range.first, token.range.last + 1).trim()
        }
        return null
    }

    private fun addPreviewBackgroundControls(container: LinearLayout, preview: ImageView) {
        container.addView(TextView(this).apply {
            text = "PREVIEW BACKGROUND"
            textSize = 10f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(muted)
            setPadding(0, dp(8), 0, dp(4))
        })
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        val choices = listOf(
            "LIGHT" to Color.rgb(238, 241, 243),
            "CHARCOAL" to Color.rgb(55, 59, 64),
            "BLACK" to Color.BLACK,
            "GREEN" to Color.rgb(18, 75, 53)
        )
        choices.forEach { (name, color) ->
            row.addView(Button(this).apply {
                text = name
                textSize = 9f
                minWidth = 0
                setPadding(dp(3), 0, dp(3), 0)
                setOnClickListener { preview.setBackgroundColor(color) }
            }, LinearLayout.LayoutParams(0, dp(40), 1f).apply { marginEnd = dp(3) })
        }
        container.addView(row)
    }



    /**
     * Dedicated XML inspector: source remains visible even when Android cannot
     * inflate a particular vector, so preview failures are diagnosable on-device.
     */
    /**
     * Dedicated XML inspector: source remains visible even when extraction or
     * drawable inflation fails, so the problem can be diagnosed on-device.
     */
    private fun showVectorDetails(entry: LibraryEntry) {
        val source = readSource(entry)
        val xml = source?.let { extractVectorDrawable(entry, it) }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(8), dp(12), dp(8))
            setBackgroundColor(bg)
        }
        if (source == null) {
            content.addView(TextView(this).apply {
                text = "SOURCE LOAD FAILED: the app could not read the file at the catalogue path."
                setTextColor(Color.rgb(235, 105, 105))
                textSize = 13f
            })
        } else if (xml == null) {
            content.addView(TextView(this).apply {
                text = "XML EXTRACTION FAILED: the selected resource block or <vector> root was not found."
                setTextColor(Color.rgb(235, 105, 105))
                textSize = 13f
            })
        } else {
            val result = renderVectorPreview(xml, 512)
            if (result.bitmap != null) {
                val preview = ImageView(this).apply {
                    setImageBitmap(result.bitmap)
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    setBackgroundColor(previewBg)
                    setPadding(dp(10), dp(10), dp(10), dp(10))
                }
                content.addView(preview, LinearLayout.LayoutParams(-1, dp(220)))
                addPreviewBackgroundControls(content, preview)
                content.addView(TextView(this).apply {
                    text = "XML parsed successfully"
                    textSize = 12f
                    setTextColor(accent)
                    setPadding(0, dp(6), 0, dp(6))
                })
            } else {
                content.addView(TextView(this).apply {
                    text = "PREVIEW RENDERING FAILED\\n${result.error}"
                    textSize = 12f
                    setTextColor(Color.rgb(235, 105, 105))
                    setPadding(0, dp(8), 0, dp(8))
                })
            }
        }
        val metadata = buildString {
            append(entry.id).append("  •  ").append(entry.format)
            if (entry.path.isNotBlank()) append("\\n").append(entry.path)
        }
        content.addView(TextView(this).apply {
            text = metadata
            textSize = 11f
            setTextColor(muted)
            setPadding(0, dp(10), 0, dp(4))
        })
        val code = source?.let { extractDrawableCode(entry, it) }
        val dialog = AlertDialog.Builder(this)
            .setTitle(entry.name)
            .setView(ScrollView(this).apply { addView(content) })
        if (!code.isNullOrBlank()) {
            dialog.setNeutralButton("COPY CODE") { _, _ -> copyDrawableCode(entry, code) }
        }
        dialog.setPositiveButton("CLOSE", null).show()
    }

    private fun updateLibrary(button: Button) {
        button.isEnabled = false
        worker.execute {
            try {
                val api = URL("https://api.github.com/repos/trialnos9/resources-library/commits/main").readText()
                val revision = JSONObject(api).getString("sha")
                val current = File(activeDir, "revision.txt")
                if (current.isFile && current.readText().trim() == revision) {
                    mainHandler.post { button.isEnabled = true; toast("Library is already current.") }
                    return@execute
                }
                val catalog = URL("https://raw.githubusercontent.com/trialnos9/resources-library/main/CATALOG.md").readText()
                val list = CatalogParser.parse(catalog)
                require(list.isNotEmpty())
                val stage = File(filesDir, "library-stage")
                stage.deleteRecursively()
                stage.mkdirs()
                val paths = list.mapNotNull { safePath(it.path) }.filter { it.startsWith("resources/") && !it.contains("..") }.distinct()
                var total = 0L
                paths.forEach { path ->
                    val connection = URL("https://raw.githubusercontent.com/trialnos9/resources-library/main/" + path.split("/").joinToString("/") { java.net.URLEncoder.encode(it, "UTF-8").replace("+", "%20") }).openConnection() as HttpURLConnection
                    connection.connectTimeout = 15000
                    connection.readTimeout = 30000
                    val bytes = connection.inputStream.use { it.readBytes() }
                    connection.disconnect()
                    total += bytes.size
                    require(bytes.size <= 8 * 1024 * 1024 && total <= 60L * 1024 * 1024)
                    val target = File(stage, path)
                    require(target.canonicalPath.startsWith(stage.canonicalPath + File.separator))
                    target.parentFile?.mkdirs()
                    target.writeBytes(bytes)
                }
                File(stage, "CATALOG.md").writeText(catalog)
                File(stage, "revision.txt").writeText(revision)
                File(stage, "updated.txt").writeText(System.currentTimeMillis().toString())
                require(CatalogParser.parse(File(stage, "CATALOG.md").readText()).size == list.size)
                val backup = File(filesDir, "library-backup")
                backup.deleteRecursively()
                if (activeDir.exists()) require(activeDir.renameTo(backup))
                if (!stage.renameTo(activeDir)) {
                    if (backup.exists()) backup.renameTo(activeDir)
                    error("Could not activate downloaded library.")
                }
                backup.deleteRecursively()
                mainHandler.post {
                    entries = CatalogParser.parse(File(activeDir, "CATALOG.md").readText())
                    searchIndex = entries.associate { entry ->
                        entry.id to listOf(entry.id, entry.name, entry.category, entry.status, entry.description,
                            entry.tags, entry.path, entry.format).joinToString(" ").lowercase()
                    }
                    previewCache.clear()
                    button.isEnabled = true
                    button.text = "UPDATE LIBRARY"
                    renderBrowse()
                    toast("Library updated.")
                }
            } catch (e: Throwable) {
                File(filesDir, "library-stage").deleteRecursively()
                mainHandler.post { button.isEnabled = true; button.text = "UPDATE LIBRARY"; toast("Update failed; existing library retained.") }
            }
        }
    }

    private fun toast(message: String) = Toast.makeText(this, message, Toast.LENGTH_LONG).show()

    private fun applyThemeColors() {
        when (themeName) {
            "Light" -> {
                bg = Color.rgb(247, 248, 249); panel = Color.WHITE
                fg = Color.rgb(32, 36, 40); muted = Color.rgb(105, 113, 120)
                accent = Color.rgb(0, 115, 91); previewBg = Color.rgb(238, 241, 243)
            }
            "Black" -> {
                bg = Color.BLACK; panel = Color.rgb(12, 14, 15)
                fg = Color.rgb(240, 244, 241); muted = Color.rgb(145, 155, 150)
                accent = Color.rgb(57, 255, 20); previewBg = Color.rgb(20, 24, 21)
            }
            else -> {
                bg = Color.rgb(25, 27, 30); panel = Color.rgb(37, 40, 44)
                fg = Color.rgb(239, 241, 243); muted = Color.rgb(165, 171, 177)
                accent = Color.rgb(128, 203, 196); previewBg = Color.rgb(232, 235, 237)
            }
        }
    }

    private fun updateSystemBars() {
        window.statusBarColor = bg
        window.navigationBarColor = bg
        if (android.os.Build.VERSION.SDK_INT >= 29) window.isNavigationBarContrastEnforced = false
        WindowInsetsControllerCompat(window, window.decorView).apply {
            val light = themeName == "Light"
            isAppearanceLightStatusBars = light
            isAppearanceLightNavigationBars = light
        }
    }

    private fun renderSettings() {
        body.removeAllViews()
        label("Appearance", 18f, fg)
        label("Choose a theme. Preview tiles use a neutral background so light and dark artwork remains visible.", 13f, muted)
        listOf("Light", "Dark", "Black").forEach { option ->
            body.addView(Button(this).apply {
                text = if (option == themeName) "$option  ✓" else option
                setOnClickListener {
                    themeName = option
                    getSharedPreferences("rl-browser", MODE_PRIVATE).edit().putString("theme", option).apply()
                    recreate()
                }
            }, LinearLayout.LayoutParams(-1, dp(48)).apply { bottomMargin = dp(6) })
        }
        val version = runCatching { packageManager.getPackageInfo(packageName, 0).versionName ?: "0.3.0" }.getOrDefault("0.3.0")
        label("About", 18f, fg)
        label("RL Browser  v$version\nResource Library Browser\nOffline catalogue snapshot\n${entries.size} catalogue entries", 13f, muted)
        val revision = File(activeDir, "revision.txt").takeIf { it.isFile }?.readText()?.trim()?.take(12) ?: "Bundled snapshot"
        val updated = File(activeDir, "updated.txt").takeIf { it.isFile }?.readText()?.toLongOrNull()
        val date = updated?.let { java.text.DateFormat.getDateTimeInstance().format(java.util.Date(it)) } ?: "Not updated yet"
        label("Library revision: " + revision + "\nLast successful update: " + date, 12f, muted)
        body.addView(Button(this).apply { text = "CHECK FOR LIBRARY UPDATE"; setOnClickListener { updateLibrary(this) } })
    }

    private fun colorHex(color: Int): String = String.format("#%06X", 0xFFFFFF and color)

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
