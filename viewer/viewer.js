(() => {
  "use strict";
  const CATALOG_URL = "../CATALOG.md";
  const state = { items: [], selectedId: null, category: "All", query: "" };
  const $ = (id) => document.getElementById(id);
  const esc = (value) => String(value ?? "").replace(/[&<>"']/g, ch => ({ "&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;" }[ch]));
  const fieldMap = {
    "Status":"status","Description":"description","Tags":"tags","Repository path":"path",
    "Internal location":"location","Format":"format","Technical details":"technical",
    "Source / creation":"source","Licence / attribution":"licence","Usage notes":"usage",
    "Related assets":"related","Project associations":"projects"
  };

  function parseCatalog(markdown) {
    const lines = markdown.split(/\r?\n/);
    const items = [];
    let category = "Resources";
    let current = null;
    const finish = () => { if (current) items.push(current); current = null; };
    for (const line of lines) {
      const section = line.match(/^##\s+(.+?)\s*$/);
      if (section) category = section[1].replace(/\s+assets$/i, "").replace(/\b\w/g, c => c.toUpperCase());
      const heading = line.match(/^###\s+([A-Z]{2}-\d{4})\s+[—–-]\s+(.+?)\s*$/);
      if (heading) {
        finish();
        current = { id: heading[1], name: heading[2], category, fields: {} };
        continue;
      }
      if (!current) continue;
      const field = line.match(/^\s*-\s+\*\*(.+?):\*\*\s*(.*)$/);
      if (field) {
        const key = fieldMap[field[1].trim()];
        if (key) current.fields[key] = field[2].trim();
      }
    }
    finish();
    return items;
  }

  function pathFor(item) {
    const raw = item.fields.path || "";
    const match = raw.match(/`([^`]+)`/);
    return match ? match[1] : raw.trim();
  }
  function clean(value) {
    return String(value || "").replace(/^`|`$/g, "").trim();
  }
  function tagsFor(item) {
    return (item.fields.tags || "").split(",").map(x => clean(x)).filter(Boolean);
  }
  function assetUrl(item) {
    const path = pathFor(item);
    return path ? "../" + path.split("/").map(encodeURIComponent).join("/") : "";
  }
  function matches(item) {
    const text = [item.id,item.name,item.category,...Object.values(item.fields)].join(" ").toLowerCase();
    return (state.category === "All" || item.category === state.category) && text.includes(state.query.toLowerCase());
  }
  function renderFilters() {
    const categories = ["All", ...new Set(state.items.map(x => x.category))];
    $("category-filters").innerHTML = categories.map(c =>
      '<button class="filter '+(state.category===c?'active':'')+'" data-category="'+esc(c)+'">'+esc(c)+'</button>'
    ).join("");
  }
  function renderList() {
    const visible = state.items.filter(matches);
    $("visible-count").textContent = visible.length;
    $("asset-count").textContent = state.items.length + " resources";
    $("resource-list").innerHTML = visible.length ? visible.map(item => {
      const path = assetUrl(item);
      const format = clean(item.fields.format || "RESOURCE");
      const status = clean(item.fields.status || "Unspecified");
      return '<button class="resource-item '+(state.selectedId===item.id?'active':'')+'" data-id="'+esc(item.id)+'">'+
        '<span class="thumb">'+(path && /\.(svg|png|jpe?g|webp|gif)$/i.test(path) ? '<img src="'+esc(path)+'" alt="" onerror="this.remove();this.parentNode.innerHTML=\'<span class=&quot;fallback&quot;>◇</span>\'">' : '<span class="fallback">◇</span>')+'</span>'+
        '<span class="item-copy"><span class="item-title">'+esc(item.name)+'</span><span class="item-meta">'+esc(item.id)+' · '+esc(format)+'</span></span>'+
        '<span class="item-status">'+esc(status)+'</span></button>';
    }).join("") : '<div class="empty">No resources match this search.</div>';
    $("resource-list").querySelectorAll("[data-id]").forEach(button => button.addEventListener("click", () => select(button.dataset.id)));
  }
  function infoCard(label, value, wide=false, html=false) {
    if (!value) return "";
    return '<div class="info-card '+(wide?'wide':'')+'"><div class="info-label">'+esc(label)+'</div><div class="info-value">'+(html?value:esc(clean(value)))+'</div></div>';
  }
  function renderDetails(item) {
    const f = item.fields, path = pathFor(item), url = assetUrl(item);
    const ext = (path.split(".").pop() || "").toLowerCase();
    let preview = '<div class="preview-fallback">No visual preview is available for this file type.<br>Use the source link below to open the resource.</div>';
    if (url && ["svg","png","jpg","jpeg","webp","gif","avif"].includes(ext)) {
      preview = '<img src="'+esc(url)+'" alt="'+esc(item.name)+' preview" onerror="this.outerHTML=\'<div class=&quot;preview-fallback&quot;>Preview could not be loaded.<br>Check the resource path and hosting location.</div>\'">';
    } else if (url && ["mp3","wav","ogg"].includes(ext)) {
      preview = '<audio controls src="'+esc(url)+'"></audio>';
    } else if (url && ["mp4","webm"].includes(ext)) {
      preview = '<video controls style="max-width:100%;max-height:420px" src="'+esc(url)+'"></video>';
    }
    const tags = tagsFor(item);
    const status = clean(f.status || "Unspecified");
    $("detail-view").innerHTML =
      '<div class="detail-head"><div><div class="eyebrow">'+esc(item.category.toUpperCase())+' · '+esc(item.id)+'</div><h2>'+esc(item.name)+'</h2><div class="detail-sub">'+esc(clean(f.format || "Resource"))+'</div></div><span class="status">'+esc(status)+'</span></div>'+
      '<div class="preview-panel">'+preview+'<span class="preview-label">RESOURCE PREVIEW</span></div>'+
      '<div class="details-grid">'+
      infoCard("Description",f.description,true)+
      (tags.length ? infoCard("Tags",'<div class="tags">'+tags.map(t=>'<span class="tag">'+esc(t)+'</span>').join("")+'</div>',true,true) : "")+
      infoCard("Repository location",'<span class="path">'+esc(path || "Not specified")+'</span>',true,true)+
      infoCard("Internal location",f.location,true)+
      infoCard("Technical details",f.technical,true)+
      infoCard("Source / creation",f.source,true)+
      infoCard("Licence / attribution",f.licence,true)+
      infoCard("Usage notes",f.usage,true)+
      infoCard("Related assets",f.related)+
      infoCard("Project associations",f.projects)+
      '</div>'+
      '<div class="actions">'+(url?'<a class="action-link primary" href="'+esc(url)+'" target="_blank" rel="noopener">Open resource file ↗</a>':'')+
      '<a class="action-link" href="../CATALOG.md" target="_blank" rel="noopener">Read catalogue ↗</a></div>'+
      (url && ["svg","xml","html","css","js","txt"].includes(ext) ? '<details class="source-box"><summary>View source code (optional)</summary><pre id="source-content">Loading source…</pre></details>' : "");
    if (url && ["svg","xml","html","css","js","txt"].includes(ext)) {
      fetch(url).then(r => { if(!r.ok) throw new Error("Could not read source"); return r.text(); })
        .then(text => { const pre=$("source-content"); if(pre) pre.textContent=text; })
        .catch(() => { const pre=$("source-content"); if(pre) pre.textContent="Source could not be loaded in this browser context."; });
    }
  }
  function select(id) {
    state.selectedId = id;
    const item = state.items.find(x => x.id === id);
    if (!item) return;
    renderList();
    renderDetails(item);
  }
  $("search").addEventListener("input", e => { state.query=e.target.value; renderList(); });
  $("category-filters").addEventListener("click", e => {
    const button=e.target.closest("[data-category]");
    if(!button) return;
    state.category=button.dataset.category;
    renderFilters(); renderList();
  });
  fetch(CATALOG_URL).then(r => {
    if (!r.ok) throw new Error("Catalogue request returned "+r.status);
    return r.text();
  }).then(markdown => {
    state.items=parseCatalog(markdown);
    if (!state.items.length) throw new Error("No catalogue entries were found. Check the asset heading format in CATALOG.md.");
    renderFilters(); renderList(); select(state.items[0].id);
  }).catch(error => {
    $("asset-count").textContent="Catalogue unavailable";
    $("resource-list").innerHTML='<div class="empty">The catalogue could not be loaded.</div>';
    $("detail-view").innerHTML='<div class="load-error"><strong>Could not load the library catalogue.</strong><br>'+esc(error.message)+'<br><br>This viewer needs to be opened from a web server (for example GitHub Pages). Browsers block catalogue file access when an HTML file is opened directly from a local <code>file://</code> path.</div>';
  });
})();
