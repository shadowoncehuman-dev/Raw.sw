package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lp0 implements op0 {
    public final /* synthetic */ r57 a;
    public final /* synthetic */ r64 b;

    public /* synthetic */ lp0(r57 r57Var, r64 r64Var, m55 m55Var) {
        this.a = r57Var;
        this.b = r64Var;
    }

    @Override // defpackage.op0
    public final et3 run() {
        l74 l74Var = (l74) ((WeakReference) this.a.B).get();
        if (l74Var != null) {
            l74Var.p(this.b);
        }
        return u23.y;
    }
}
