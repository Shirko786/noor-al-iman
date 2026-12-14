package af.nooraliman.app

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = WebView(this)
        page.settings.javaScriptEnabled = true
        page.settings.domStorageEnabled = true
        page.webViewClient = WebViewClient()
        page.setBackgroundColor(Color.rgb(5, 48, 37))
        page.loadUrl("file:///android_asset/website/index.html")
        setContentView(page)
    }
}
