package com.realmehub;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b) { super.onCreate(b); WebView w=new WebView(this); setContentView(w);
 w.getSettings().setJavaScriptEnabled(true); w.getSettings().setAllowFileAccess(false); w.getSettings().setAllowContentAccess(false); w.getSettings().setBlockNetworkLoads(true);
 w.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ Uri u=r.getUrl(); if("https".equals(u.getScheme())) { try { startActivity(new Intent(Intent.ACTION_VIEW,u)); } catch(Exception ignored){} } return true; }});
 w.setWebChromeClient(new WebChromeClient(){ @Override public boolean onCreateWindow(WebView v,boolean dialog,boolean gesture,android.os.Message msg){return false;} });
 w.loadUrl("file:///android_asset/index.html");
 }
}
