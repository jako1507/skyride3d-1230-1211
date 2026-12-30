package com.skyride.game;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;

/** Full-screen, hardware-accelerated shell around the game in assets/index.html. */
public final class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setTextZoom(100);
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onWindowFocusChanged(boolean focus) {
        super.onWindowFocusChanged(focus);
        if (focus) getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        String js = "(function(){var q=function(i){return !document.getElementById(i).classList.contains('hide')};"
                + "if(q('menu'))return 'exit';if(q('paused')||q('over'))document.querySelector('.screen:not(.hide) [data-a=menu]').click();"
                + "else document.getElementById('pause').click();return 'ok'})()";
        web.evaluateJavascript(js, result -> {
            if (result == null || result.contains("exit") || result.equals("null")) finish();
        });
    }

    @Override
    protected void onPause() {
        web.evaluateJavascript("document.getElementById('pause').click()", null);
        web.onPause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        web.onResume();
    }
}
