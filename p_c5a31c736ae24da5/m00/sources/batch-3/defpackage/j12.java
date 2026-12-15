package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j12 extends ViewGroup {
    public float A;
    public boolean B;
    public zz6 x;
    public float y;
    public float z;

    public final void setStateWrapper(zz6 zz6Var) {
        this.x = zz6Var;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
