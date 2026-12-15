package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m87 extends ve2 {
    public final /* synthetic */ u53 p;
    public final /* synthetic */ o87 q;

    public m87(o87 o87Var, u53 u53Var) {
        this.q = o87Var;
        this.p = u53Var;
    }

    @Override // defpackage.ve2
    public final void r(int i) {
        this.q.n = true;
        this.p.A(i);
    }

    @Override // defpackage.ve2
    public final void s(Typeface typeface) {
        o87 o87Var = this.q;
        Typeface typefaceCreate = Typeface.create(typeface, o87Var.d);
        o87Var.p = typefaceCreate;
        o87Var.n = true;
        this.p.B(typefaceCreate, false);
    }
}
