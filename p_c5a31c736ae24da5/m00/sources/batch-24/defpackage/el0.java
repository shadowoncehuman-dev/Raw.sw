package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class el0 extends j1 {
    public final ek3 a;

    public el0(ek3 ek3Var) {
        this.a = ek3Var;
    }

    @Override // defpackage.ek3
    public void a(sr1 sr1Var, Object obj) {
        int iH = h(obj);
        pj6 pj6VarD = d();
        io0 io0VarD = sr1Var.D(pj6VarD, iH);
        Iterator itG = g(obj);
        for (int i = 0; i < iH; i++) {
            io0VarD.n(d(), i, this.a, itG.next());
        }
        io0VarD.a(pj6VarD);
    }

    @Override // defpackage.j1
    public void j(ho0 ho0Var, int i, Object obj) {
        m(obj, i, ho0Var.q(d(), i, this.a, null));
    }

    public abstract void m(Object obj, int i, Object obj2);
}
