package org.redflagrun.app

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.webkit.WebViewAssetLoader

/**
 * Red Flag Run MVP shell.
 * The game itself is a single offline HTML file in assets/index.html, served from a
 * secure https://appassets.androidplatform.net origin so localStorage (progress,
 * settings) persists between launches.
 */
class MainActivity : ComponentActivity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val assetLoader = WebViewAssetLoader.Builder()
            .addPathHandler("/assets/", WebViewAssetLoader.AssetsPathHandler(this))
            .build()

        webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true          // progress is kept in localStorage
            settings.mediaPlaybackRequiresUserGesture = true
            settings.setSupportMultipleWindows(false)  // target=_blank links come back to us
            webViewClient = object : WebViewClient() {
                override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest) =
                    assetLoader.shouldInterceptRequest(request.url)

                override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                    val url = request.url
                    if (url.scheme == "https" && url.host == "appassets.androidplatform.net") return false
                    openOutside(url)
                    return true
                }
            }
        }
        setContentView(webView)

        // Keep content clear of the status and navigation bars on edge-to-edge screens.
        ViewCompat.setOnApplyWindowInsetsListener(webView) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            WindowInsetsCompat.CONSUMED
        }

        // Android back button: let the game close dialogs / leave lessons first.
        onBackPressedDispatcher.addCallback(this) {
            webView.evaluateJavascript("window.rfrBack ? window.rfrBack() : false") { handled ->
                if (handled != "true") {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                    isEnabled = true
                }
            }
        }

        if (savedInstanceState != null) webView.restoreState(savedInstanceState)
        else webView.loadUrl("https://appassets.androidplatform.net/assets/index.html")
    }

    /** Source links and reporting sites open in the user's own apps. Any other kind of link is ignored. */
    private fun openOutside(url: Uri) {
        val action = when (url.scheme?.lowercase()) {
            "https", "http" -> Intent.ACTION_VIEW
            "mailto" -> Intent.ACTION_SENDTO
            "tel" -> Intent.ACTION_DIAL   // shows the number; the user decides whether to call
            else -> return
        }
        try {
            startActivity(Intent(action, url))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.no_app_for_link, Toast.LENGTH_LONG).show()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        webView.saveState(outState)
    }
}
