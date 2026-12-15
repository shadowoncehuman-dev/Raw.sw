package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b8 implements nh, se {
    public final yh x;
    public final AtomicInteger y = new AtomicInteger();
    public final be1 z = new be1(4);

    public b8(mh mhVar) {
        this.x = new yh(mhVar);
        qj8.q(qo2.x, null, null, new z7(0, null, this), 3);
    }

    @Override // defpackage.nh
    public final Object a(oh ohVar, ph phVar, i47 i47Var) {
        xc0 xc0Var = new xc0(1, ej2.u(i47Var));
        xc0Var.u();
        a8 a8Var = new a8(xc0Var, this, this, ohVar, phVar);
        this.z.f(a8Var);
        xc0Var.w(new l4(this, 3, a8Var));
        return xc0Var.s();
    }

    @Override // defpackage.se
    public final void b(iw4 iw4Var) {
        be1 be1Var = this.z;
        be1Var.getClass();
        ((CopyOnWriteArrayList) be1Var.y).remove(iw4Var);
    }
}
