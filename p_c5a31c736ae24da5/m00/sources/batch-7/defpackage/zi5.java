package defpackage;

import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zi5 extends FrameLayout {
    public final oi5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi5(z97 z97Var, oi5 oi5Var) {
        super(z97Var);
        z97Var.getClass();
        oi5Var.setBackgroundColor(0);
        addView(oi5Var);
        View childAt = getChildAt(0);
        childAt.getClass();
        this.x = (oi5) childAt;
    }

    public static final int a(WebView webView) {
        webView.getClass();
        Object parent = webView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            return view.getId();
        }
        return -1;
    }

    public final oi5 getWebView() {
        return this.x;
    }
}
