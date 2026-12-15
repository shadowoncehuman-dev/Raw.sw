package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ll7 extends yd6 {
    public final ThreadLocal D;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public ll7(rt0 rt0Var, fv0 fv0Var) {
        g66 g66Var = g66.z;
        super(rt0Var, fv0Var.get(g66Var) == null ? fv0Var.plus(g66Var) : fv0Var);
        this.D = new ThreadLocal();
        if (rt0Var.getContext().get(uo4.A) instanceof hv0) {
            return;
        }
        Object objE = qj8.E(fv0Var, null);
        qj8.x(fv0Var, objE);
        l0(fv0Var, objE);
    }

    @Override // defpackage.yd6
    public final void g(Object obj) {
        k0();
        Object objW = ve2.w(obj);
        rt0 rt0Var = this.C;
        fv0 context = rt0Var.getContext();
        Object objE = qj8.E(context, null);
        ll7 ll7VarM = objE != qj8.d ? t73.M(rt0Var, context, objE) : null;
        try {
            rt0Var.resumeWith(objW);
        } finally {
            if (ll7VarM == null || ll7VarM.j0()) {
                qj8.x(context, objE);
            }
        }
    }

    @Override // defpackage.yd6
    public final void i0() {
        k0();
    }

    public final boolean j0() {
        boolean z = this.threadLocalIsSet && this.D.get() == null;
        this.D.remove();
        return !z;
    }

    public final void k0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.D.get();
            if (pair != null) {
                qj8.x((fv0) pair.x, pair.y);
            }
            this.D.remove();
        }
    }

    public final void l0(fv0 fv0Var, Object obj) {
        this.threadLocalIsSet = true;
        this.D.set(new Pair(fv0Var, obj));
    }
}
