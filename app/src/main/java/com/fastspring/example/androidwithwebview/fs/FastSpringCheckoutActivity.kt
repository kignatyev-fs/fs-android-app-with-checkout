package com.fastspring.example.androidwithwebview.fs

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import androidx.webkit.WebSettingsCompat
import com.fastspring.example.androidwithwebview.MainActivity
import com.fastspring.example.androidwithwebview.R

class FastSpringCheckoutActivity : AppCompatActivity(), FSCheckoutListener {

    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WebView.setWebContentsDebuggingEnabled(true)

        setContentView(R.layout.fs_checkout_webview)

        findViewById<TextView>(R.id.to_main).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        val intent = getIntent()
       val urlToOpen = intent.getStringExtra("url")!!

        val webView = findViewById<WebView?>(R.id.fsCheckoutWebView)!!
        webView.setWebViewClient(WebViewClient())
        val webSettings = webView.getSettings()
        webSettings.setJavaScriptEnabled(true)
        webSettings.setDomStorageEnabled(true)
        WebSettingsCompat.setPaymentRequestEnabled(webSettings, true);
        setTitle("FastSpring Checkout")
        webView.addJavascriptInterface(this, "fsCheckoutListener")
        val callWebViewButton = findViewById<Button>(R.id.call_checkout_web_view)
        callWebViewButton.setOnClickListener {
            webView.evaluateJavascript("javascript:fsSetEmail('super-buyer-test@fastspring.com')") {
                Log.d("FastSpringCheckoutActivity", "email set")
            }
        }

        Log.i("Opening URL", urlToOpen)
        webView.loadUrl("about:blank")
        webView.loadUrl(urlToOpen )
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