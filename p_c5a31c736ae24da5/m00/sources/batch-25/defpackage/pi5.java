package defpackage;

import android.webkit.JavascriptInterface;
import expo.modules.webview.DomWebView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pi5 {
    public final DomWebView a;
    public String b = "{}";

    public pi5(DomWebView domWebView) {
        this.a = domWebView;
    }

    @JavascriptInterface
    public final String injectedObjectJson() {
        return this.b;
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        str.getClass();
        this.a.dispatchMessageEvent(str);
    }
}
