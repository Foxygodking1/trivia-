package com.example.elgrandefafio;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);

        webView.loadDataWithBaseURL(
            null,
            "<html><body style='font-family:sans-serif;text-align:center;padding:40px'>"
                + "<h1>El Gran Desafío</h1>"
                + "<p>La aplicación Android se ha creado correctamente.</p>"
                + "</body></html>",
            "text/html",
            "UTF-8",
            null
        );
        setContentView(webView);
    }
}
