package flix.com.vision.processors.english;
public final class A extends android.webkit.WebViewClient {

    public void onPageFinished(android.webkit.WebView p2, String p3)
    {
        p2.evaluateJavascript("(function() {\n    var iframe = document.querySelector(\'iframe\');\n    if (iframe && iframe.src) {\n        window.AndroidBridge.onIframeFound(iframe.src);\n    } else {\n        var playBtn = document.querySelector(\'.play-btn, button, #play-now\');\n        if (playBtn) playBtn.click();\n    }\n})();", 0);
        return;
    }
}
