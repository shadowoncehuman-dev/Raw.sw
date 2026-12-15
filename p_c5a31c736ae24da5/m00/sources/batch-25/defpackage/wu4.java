package defpackage;

import kotlin.Lazy;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wu4 implements ek3 {
    public final Object a;
    public final Lazy b;

    public wu4(Unit unit) {
        unit.getClass();
        this.a = unit;
        this.b = ej2.A(fq3.y, new uk3(26, this));
    }

    public final void a(sr1 sr1Var, Object obj) {
        obj.getClass();
        sr1Var.b(d()).a(d());
    }

    public final Object c(d61 d61Var) {
        pj6 pj6VarD = d();
        ho0 ho0VarB = d61Var.b(pj6VarD);
        int iH = ho0VarB.h(d());
        if (iH != -1) {
            throw new zj6(pa3.g(iH, "Unexpected index "));
        }
        ho0VarB.a(pj6VarD);
        return this.a;
    }

    public final pj6 d() {
        return (pj6) this.b.getValue();
    }
}
