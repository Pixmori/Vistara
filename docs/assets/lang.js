(function () {
  var STORAGE_KEY = "vistara_docs_lang";

  function getInitialLang() {
    try {
      var params = new URLSearchParams(window.location.search);
      var queryLang = params.get("lang");
      if (queryLang === "zh" || queryLang === "en") {
        return queryLang;
      }
      var saved = window.localStorage.getItem(STORAGE_KEY);
      if (saved === "zh" || saved === "en") {
        return saved;
      }
    } catch (e) {
      // Ignore storage/URL errors in restricted WebViews
    }
    return "en";
  }

  function applyLang(lang) {
    var normalized = lang === "zh" ? "zh" : "en";
    document.documentElement.setAttribute("data-active-lang", normalized);
    document.documentElement.setAttribute("lang", normalized === "zh" ? "zh-CN" : "en");

    var buttons = document.querySelectorAll("[data-set-lang]");
    buttons.forEach(function (btn) {
      var isActive = btn.getAttribute("data-set-lang") === normalized;
      btn.classList.toggle("active", isActive);
      btn.setAttribute("aria-pressed", isActive ? "true" : "false");
    });

    try {
      window.localStorage.setItem(STORAGE_KEY, normalized);
    } catch (e) {
      // Ignore storage errors
    }
  }

  document.addEventListener("DOMContentLoaded", function () {
    applyLang(getInitialLang());
    document.querySelectorAll("[data-set-lang]").forEach(function (btn) {
      btn.addEventListener("click", function () {
        applyLang(btn.getAttribute("data-set-lang"));
      });
    });
  });

  // Set immediately to prevent flash of hidden content
  document.documentElement.setAttribute("data-active-lang", getInitialLang());
})();
