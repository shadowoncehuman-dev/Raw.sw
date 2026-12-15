package defpackage;

import android.webkit.JavascriptInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ni5 {
    public oi5 a;

    @JavascriptInterface
    public void postMessage(String str) {
        oi5 oi5Var = this.a;
        if (oi5Var.getMessagingEnabled()) {
            oi5Var.post(new j03(this, 26, str));
        } else {
            g12.s("RNCWebViewBridge", "ReactNativeWebView.postMessage method was called but messaging is disabled. Pass an onMessage handler to the WebView.");
        }
    }
}
