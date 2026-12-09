package com.dhananjay.relay10;
import android.app.Activity; import android.os.Bundle; import android.webkit.*;
public class MainActivity extends Activity{
 protected void onCreate(Bundle b){ super.onCreate(b);
  WebView w=new WebView(this); setContentView(w);
  WebSettings s=w.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
  w.setWebViewClient(new WebViewClient()); w.loadUrl("file:///android_asset/index.html"); }
}
