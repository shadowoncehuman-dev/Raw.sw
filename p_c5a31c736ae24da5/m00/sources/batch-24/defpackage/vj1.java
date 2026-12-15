package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class vj1 extends q77 {
    public int z;

    public vj1(int i) {
        super(0L, false);
        this.z = i;
    }

    public abstract rt0 c();

    public Throwable d(Object obj) {
        fn0 fn0Var = obj instanceof fn0 ? (fn0) obj : null;
        if (fn0Var != null) {
            return fn0Var.a;
        }
        return null;
    }

    public final void g(Throwable th) {
        e74.u(c().getContext(), new rv0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            rt0 rt0VarC = c();
            rt0VarC.getClass();
            tj1 tj1Var = (tj1) rt0VarC;
            rt0 rt0Var = tj1Var.B;
            Object obj = tj1Var.D;
            fv0 context = rt0Var.getContext();
            Object objE = qj8.E(context, obj);
            wb3 wb3Var = null;
            ll7 ll7VarM = objE != qj8.d ? t73.M(rt0Var, context, objE) : null;
            try {
                fv0 context2 = rt0Var.getContext();
                Object objI = i();
                Throwable thD = d(objI);
                if (thD == null) {
                    int i = this.z;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        wb3Var = (wb3) context2.get(so4.G);
                    }
                }
                if (wb3Var != null && !wb3Var.e()) {
                    CancellationException cancellationExceptionB = wb3Var.B();
                    b(cancellationExceptionB);
                    rt0Var.resumeWith(tn2.f(cancellationExceptionB));
                } else if (thD != null) {
                    rt0Var.resumeWith(new z46(thD));
                } else {
                    rt0Var.resumeWith(e(objI));
                }
            } finally {
                if (ll7VarM == null || ll7VarM.j0()) {
                    qj8.x(context, objE);
                }
            }
        } catch (kj1 e) {
            e74.u(c().getContext(), e.x);
        } catch (Throwable th) {
            g(th);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object e(Object obj) {
        return obj;
    }
}
