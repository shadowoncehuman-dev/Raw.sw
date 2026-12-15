package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z51 implements ub5 {
    public final cm2 a;
    public final Executor b;
    public final iz2 c;
    public final d66 d;
    public final il1 e;
    public final boolean f;
    public final ub5 g;
    public final int h;
    public final jm4 i;

    public z51(cm2 cm2Var, Executor executor, iz2 iz2Var, d66 d66Var, il1 il1Var, boolean z, ub5 ub5Var, int i, jm4 jm4Var) {
        executor.getClass();
        iz2Var.getClass();
        d66Var.getClass();
        il1Var.getClass();
        ub5Var.getClass();
        jm4Var.getClass();
        this.a = cm2Var;
        this.b = executor;
        this.c = iz2Var;
        this.d = d66Var;
        this.e = il1Var;
        this.f = z;
        this.g = ub5Var;
        this.h = i;
        this.i = jm4Var;
    }

    public final void b(ax axVar, ky kyVar) {
        z51 z51Var;
        ky kyVar2;
        ax v51Var;
        axVar.getClass();
        kyVar.getClass();
        ej2.z();
        d23 d23Var = kyVar.a;
        if (dq7.c(d23Var.b) || f23.c(d23Var.b)) {
            z51Var = this;
            kyVar2 = kyVar;
            v51Var = new v51(z51Var, axVar, kyVar2, new kc5(this.a), this.d, this.h);
        } else {
            v51Var = new u51(this, axVar, kyVar, this.h);
            z51Var = this;
            kyVar2 = kyVar;
        }
        z51Var.g.b(v51Var, kyVar2);
    }
}
