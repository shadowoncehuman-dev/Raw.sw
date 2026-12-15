package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ss5 extends ViewGroup {
    public final z97 x;
    public zz6 y;

    public ss5(z97 z97Var) {
        super(z97Var);
        this.x = z97Var;
    }

    public final z97 getReactContext() {
        return this.x;
    }

    public final zz6 getStateWrapper$ReactAndroid() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        oy1 oy1Var = new oy1(3, this);
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(this, oy1Var);
        requestApplyInsets();
    }

    public final void setStateWrapper$ReactAndroid(zz6 zz6Var) {
        this.y = zz6Var;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
