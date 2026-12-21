package at.peda.slovencina;

import android.app.Activity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Locale;

public class MainActivity extends Activity implements TextToSpeech.OnInitListener {
  private WebView web;
  private TextToSpeech tts;
  private boolean ttsOk;

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    Window w = getWindow();
    w.setStatusBarColor(0xFFF2EDE4);
    w.setNavigationBarColor(0xFFF2EDE4);
    w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
    web = new WebView(this);
    WebSettings s = web.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true); // Fortschritt liegt im localStorage
    s.setMediaPlaybackRequiresUserGesture(false);
    web.addJavascriptInterface(new Bridge(), "Android");
    web.setWebViewClient(new WebViewClient());
    setContentView(web);
    web.loadUrl("file:///android_asset/index.html");
    tts = new TextToSpeech(this, this);
  }

  @Override public void onInit(int status) {
    if (status == TextToSpeech.SUCCESS) ttsOk = tts.setLanguage(getPackageName().endsWith("cestina") ? new Locale("cs", "CZ") : new Locale("sk", "SK")) >= 0;
  }

  public class Bridge {
    @JavascriptInterface public void speak(String t) { if (tts != null) tts.speak(t, TextToSpeech.QUEUE_FLUSH, null, "sk"); }
    @JavascriptInterface public boolean ttsReady() { return ttsOk; }
  }

  // Zurück: erst Lektion/Tab in der App schließen, erst dann App verlassen
  @Override public void onBackPressed() {
    web.evaluateJavascript("(function(){var x=document.getElementById('x');if(x){x.click();return true}var n=document.querySelector('nav button.on');if(n&&n.dataset.t!=='learn'){tab('learn');return true}return false})()",
      new ValueCallback<String>() { public void onReceiveValue(String v) { if (!"true".equals(v)) MainActivity.super.onBackPressed(); } });
  }

  @Override protected void onDestroy() { if (tts != null) tts.shutdown(); super.onDestroy(); }
}
