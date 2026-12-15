package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mb6 extends uu5 implements ViewTreeObserver.OnPreDrawListener {
    public dk2 x;
    public dp1 y;
    public mw5 z;

    public final void i() {
        dp1 dp1VarO;
        dk2 dk2Var = this.x;
        if (dk2Var == null || (dp1VarO = eo7.o(this)) == null) {
            return;
        }
        View rootView = getRootView();
        rootView.getClass();
        mw5 mw5VarJ = eo7.j((ViewGroup) rootView, this);
        if (mw5VarJ == null) {
            return;
        }
        if (t73.d(this.y, dp1VarO) && t73.d(this.z, mw5VarJ)) {
            return;
        }
        dk2Var.g(this, dp1VarO, mw5VarJ);
        this.y = dp1VarO;
        this.z = mw5VarJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        i();
        return true;
    }

    public final void setOnInsetsChangeHandler(dk2 dk2Var) {
        this.x = dk2Var;
        i();
    }
}
