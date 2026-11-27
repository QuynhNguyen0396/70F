package com.dropcatch70.game;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.JavascriptInterface;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.util.Locale;
public class MainActivity extends Activity {
 private WebView web; private TextToSpeech tts; private boolean ready;
 @Override public void onCreate(Bundle b){ super.onCreate(b); tts=new TextToSpeech(this,status->{if(status==TextToSpeech.SUCCESS && tts!=null){int result=tts.setLanguage(Locale.US);ready=result>=0;tts.setSpeechRate(.85f);}}); web=new WebView(this);web.setBackgroundColor(0xffd9f2ff);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccessFromFileURLs(false);web.getSettings().setAllowUniversalAccessFromFileURLs(false);web.addJavascriptInterface(new Voice(),"AndroidVoice");setContentView(web);immersive();web.loadUrl("file:///android_asset/index.html"); }
 private void immersive(){if(android.os.Build.VERSION.SDK_INT>=30){WindowInsetsController c=getWindow().getInsetsController();if(c!=null){c.hide(WindowInsets.Type.systemBars());c.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);}}else getWindow().getDecorView().setSystemUiVisibility(5894);}
 @Override public void onWindowFocusChanged(boolean f){super.onWindowFocusChanged(f);if(f)immersive();}
 class Voice { @JavascriptInterface public void say(String s){runOnUiThread(()->{if(ready&&s.length()<40)tts.speak(s,TextToSpeech.QUEUE_ADD,null,"number");});} @JavascriptInterface public void stop(){runOnUiThread(()->{if(tts!=null)tts.stop();});} }
 @Override protected void onPause(){super.onPause();if(web!=null){web.evaluateJavascript("window.pauseGame && pauseGame()",null);web.onPause();}if(tts!=null)tts.stop();}
 @Override protected void onResume(){super.onResume();if(web!=null)web.onResume();}
 @Override public void onBackPressed(){web.evaluateJavascript("window.backGame && backGame()",null);}
 @Override protected void onDestroy(){if(tts!=null)tts.shutdown();if(web!=null){web.removeJavascriptInterface("AndroidVoice");web.destroy();}super.onDestroy();}
}
