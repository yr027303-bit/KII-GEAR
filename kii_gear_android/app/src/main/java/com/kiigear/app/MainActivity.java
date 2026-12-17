package com.kiigear.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.Window;
import android.view.WindowManager;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        Window w = getWindow();
        w.setStatusBarColor(android.graphics.Color.rgb(8,11,18));
        w.setNavigationBarColor(android.graphics.Color.rgb(8,11,18));
        WebView view = new WebView(this);
        view.setBackgroundColor(android.graphics.Color.rgb(8,11,18));
        WebSettings s = view.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setMediaPlaybackRequiresUserGesture(true);
        view.setWebViewClient(new WebViewClient());
        view.setWebChromeClient(new WebChromeClient());
        setContentView(view);
        view.loadUrl("file:///android_asset/index.html");
    }
    @Override public void onBackPressed() {
        WebView v = (WebView) ((android.view.ViewGroup)findViewById(android.R.id.content)).getChildAt(0);
        if (v != null && v.canGoBack()) v.goBack(); else super.onBackPressed();
    }
}
