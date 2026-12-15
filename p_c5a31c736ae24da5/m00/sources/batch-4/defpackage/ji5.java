package defpackage;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ji5 extends WebViewClient {
    public final /* synthetic */ WebView a;

    public ji5(WebView webView) {
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("targetUrl", str);
        WebView webView2 = this.a;
        ((oi5) webView2).a(webView2, new km5(zi5.a(webView2), writableMapCreateMap, 9, false));
        return true;
    }
}
