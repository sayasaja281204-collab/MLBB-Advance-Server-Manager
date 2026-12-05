package com.ferdy.mlbbmanager

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)
        setContentView(webView)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.settings.allowContentAccess = false

        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()

        webView.addJavascriptInterface(
            AndroidBridge(),
            "Android"
        )

        webView.loadUrl(
            "file:///android_asset/index.html"
        )
    }

    inner class AndroidBridge {

        @JavascriptInterface
        fun openMobileLegends() {

            runOnUiThread {

                val packageName = "com.mobile.legends"

                val launchIntent =
                    packageManager.getLaunchIntentForPackage(
                        packageName
                    )

                if (launchIntent != null) {

                    startActivity(launchIntent)

                } else {

                    Toast.makeText(
                        this@MainActivity,
                        "Mobile Legends tidak ditemukan.",
                        Toast.LENGTH_LONG
                    ).show()

                    try {
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(
                                    "market://details?id=$packageName"
                                )
                            )
                        )
                    } catch (_: Exception) {
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(
                                    "https://play.google.com/store/apps/details?id=$packageName"
                                )
                            )
                        )
                    }
                }
            }
        }
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {

        if (
            ::webView.isInitialized &&
            webView.canGoBack()
        ) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
