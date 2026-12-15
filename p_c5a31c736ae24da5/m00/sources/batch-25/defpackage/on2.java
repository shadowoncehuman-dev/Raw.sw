package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class on2 extends qj8 {
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ pn2 j;

    public on2(ArrayList arrayList, pn2 pn2Var) {
        this.i = arrayList;
        this.j = pn2Var;
    }

    public final void a(fb0 fb0Var) {
        fb0Var.getClass();
        xy4.r(fb0Var, null);
        this.i.add(fb0Var);
    }

    public final void g(fb0 fb0Var, fb0 fb0Var2) {
        fb0Var2.getClass();
        throw new IllegalStateException(("Conflict in scope of " + this.j.b + ": " + fb0Var + " vs " + fb0Var2).toString());
    }
}
