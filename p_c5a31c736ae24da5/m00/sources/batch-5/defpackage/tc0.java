package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tc0 extends u53 {
    public final Typeface p;
    public final sc0 q;
    public boolean r;

    public tc0(sc0 sc0Var, Typeface typeface) {
        this.p = typeface;
        this.q = sc0Var;
    }

    public final void A(int i) {
        if (this.r) {
            return;
        }
        this.q.r(this.p);
    }

    public final void B(Typeface typeface, boolean z) {
        if (this.r) {
            return;
        }
        this.q.r(typeface);
    }
}
