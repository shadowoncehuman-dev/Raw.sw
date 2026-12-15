package defpackage;

import android.app.Activity;
import android.webkit.WebSettings;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ui5 {
    public boolean a;
    public boolean b;
    public String c;
    public String d;
    public boolean e;
    public ReadableMap f;
    public String g;
    public String h;

    public final void a(zi5 zi5Var) {
        oi5 webView = zi5Var.getWebView();
        if (this.g != null) {
            webView.getSettings().setUserAgentString(this.g);
        } else if (this.h != null) {
            webView.getSettings().setUserAgentString(this.h);
        } else {
            webView.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView.getContext()));
        }
    }

    public final void b(oi5 oi5Var) {
        Activity currentActivity = oi5Var.getThemedReactContext().a.getCurrentActivity();
        if (this.a && currentActivity != null) {
            ti5 ti5Var = new ti5(oi5Var, currentActivity, currentActivity.getRequestedOrientation());
            ((ki5) ti5Var).H = this.b;
            ((ki5) ti5Var).I = this.e;
            oi5Var.setWebChromeClient(ti5Var);
            return;
        }
        ki5 ki5Var = (ki5) oi5Var.getWebChromeClient();
        if (ki5Var != null) {
            ki5Var.onHideCustomView();
        }
        si5 si5Var = new si5(oi5Var);
        ((ki5) si5Var).H = this.b;
        ((ki5) si5Var).I = this.e;
        oi5Var.setWebChromeClient(si5Var);
    }
}
