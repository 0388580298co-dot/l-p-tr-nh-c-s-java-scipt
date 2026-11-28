package vn.teacher.support.game;
import android.app.Activity;import android.os.Bundle;import android.webkit.WebView;import android.webkit.WebViewClient;import android.graphics.Color;
public class MainActivity extends Activity{
 private WebView w;
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(Color.rgb(12,18,42));getWindow().setNavigationBarColor(Color.rgb(12,18,42));w=new WebView(this);w.setBackgroundColor(Color.rgb(12,18,42));w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.setWebViewClient(new WebViewClient());setContentView(w);w.loadUrl("file:///android_asset/index.html");}
 @Override public void onBackPressed(){if(w!=null&&w.canGoBack())w.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(w!=null)w.destroy();super.onDestroy();}
}