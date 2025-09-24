package com.fastspring.example.androidwithwebview.fs

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import com.fastspring.example.androidwithwebview.R

class FastSpringCheckoutActivity : AppCompatActivity(), FSCheckoutListener {

    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WebView.setWebContentsDebuggingEnabled(true)

        setContentView(R.layout.fs_checkout_webview )
//        val url = "https://cdn.onfastspring.com/test-sites/prod-benchmark1grossstore-live-v2.html"
//        val url = "https://cdn.onfastspring.com/test-sites/qa-benchmark1netstore-supercell-v1.html"
        val url = "https://store-media-items-test.s3.us-east-1.amazonaws.com/android-test-sites/qa-benchmark1netstore-supercell-v1.html"
//        val url = "https://google.com"
        val webView = findViewById<WebView?>(R.id.fsCheckoutWebView)
        webView.setWebViewClient(WebViewClient())
        val webSettings = webView.getSettings()
        webSettings.setJavaScriptEnabled(true)
        webSettings.setDomStorageEnabled(true)
        setTitle("FastSpring Checkout")
        webView.addJavascriptInterface( this, "fsCheckoutListener")
        webView.loadUrl(url)
    }

    override fun onSupportNavigateUp(): Boolean {

        return true
    }

    @JavascriptInterface
    override fun checkoutResult(result: String) {
        val uri = Uri.parse("supergame://orders/o123?result=$result")

        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            // Important: because the filter has CATEGORY_BROWSABLE,
            // include it in the Intent so it matches.
            addCategory(Intent.CATEGORY_BROWSABLE)

            // Optional but recommended: keep it inside your app only (no chooser)
            setPackage(packageName)

            // If launching from non-Activity context, also add:
            // addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        startActivity(intent)

    }
}