package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ct1 extends qh0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public ct1(vi4 vi4Var) {
        au1 au1Var = au1.a;
        it1 it1Var = au1.b;
        aw3 aw3Var = iw3.e;
        ze4 ze4Var = ze4.A;
        wh0 wh0Var = wh0.x;
        List list = dr1.x;
        super(it1Var, vi4Var, ze4Var, wh0Var, list, aw3Var);
        jh0 jh0Var = new jh0(this, null, pr2.y, true, 1, dt6.l);
        jh0Var.x1(list, cf1.d);
        ut1 ut1VarB = au1.b(vt1.C, jh0Var.getName().x, "");
        zt1 zt1Var = zt1.S;
        jh0Var.E = new xt1(au1.d(zt1Var, new String[0]), ut1VarB, zt1Var, list, false, new String[0]);
        w0(ut1VarB, ml6.O(jh0Var), jh0Var);
    }

    @Override // defpackage.g1, defpackage.j27
    public final h51 d(ji7 ji7Var) {
        ji7Var.getClass();
        return this;
    }

    @Override // defpackage.qh0
    public final String toString() {
        String strB = getName().b();
        strB.getClass();
        return strB;
    }

    @Override // defpackage.g1
    /* JADX INFO: renamed from: v0 */
    public final if4 d(ji7 ji7Var) {
        ji7Var.getClass();
        return this;
    }

    @Override // defpackage.g1, defpackage.if4
    public final ja4 z(hi7 hi7Var, bo3 bo3Var) {
        return au1.b(vt1.C, getName().x, hi7Var.toString());
    }
}
