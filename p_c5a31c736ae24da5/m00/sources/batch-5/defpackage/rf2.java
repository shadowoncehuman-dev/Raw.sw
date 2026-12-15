package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rf2 extends ek8 {
    public final /* synthetic */ uf2 H;

    public rf2(uf2 uf2Var) {
        this.H = uf2Var;
    }

    public final View t(int i) {
        uf2 uf2Var = this.H;
        View view = uf2Var.e0;
        if (view != null) {
            return view.findViewById(i);
        }
        c82.i(uf2Var, " does not have a view", "Fragment ");
        return null;
    }

    public final boolean u() {
        return this.H.e0 != null;
    }
}
