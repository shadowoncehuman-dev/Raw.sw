package defpackage;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ih1 extends ek8 {
    public final /* synthetic */ rf2 H;
    public final /* synthetic */ jh1 I;

    public ih1(jh1 jh1Var, rf2 rf2Var) {
        this.I = jh1Var;
        this.H = rf2Var;
    }

    public final View t(int i) {
        rf2 rf2Var = this.H;
        if (rf2Var.u()) {
            return rf2Var.t(i);
        }
        Dialog dialog = this.I.E0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    public final boolean u() {
        return this.H.u() || this.I.I0;
    }
}
