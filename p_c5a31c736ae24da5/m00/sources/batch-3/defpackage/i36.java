package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i36 implements ub5 {
    public final Executor a;
    public final be1 b;
    public final ub5 c;
    public final boolean d;
    public final m23 e;

    public i36(Executor executor, be1 be1Var, ub5 ub5Var, boolean z, m23 m23Var) {
        executor.getClass();
        this.a = executor;
        be1Var.getClass();
        this.b = be1Var;
        this.c = ub5Var;
        m23Var.getClass();
        this.e = m23Var;
        this.d = z;
    }

    public final void b(ax axVar, ky kyVar) {
        this.c.b(new h36(this, axVar, kyVar, this.d, this.e), kyVar);
    }
}
