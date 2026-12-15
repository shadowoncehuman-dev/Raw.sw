package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class k1 extends hc3 implements rt0, nv0 {
    public final fv0 B;

    public k1(fv0 fv0Var, boolean z) {
        super(z);
        J((wb3) fv0Var.get(so4.G));
        this.B = fv0Var.plus(this);
    }

    @Override // defpackage.hc3
    public final void I(gn0 gn0Var) {
        e74.u(this.B, gn0Var);
    }

    @Override // defpackage.hc3
    public final void S(Object obj) {
        if (!(obj instanceof fn0)) {
            g0(obj);
        } else {
            fn0 fn0Var = (fn0) obj;
            f0(fn0Var.a, fn0.b.get(fn0Var) == 1);
        }
    }

    @Override // defpackage.nv0
    public final fv0 a() {
        return this.B;
    }

    @Override // defpackage.rt0
    public final fv0 getContext() {
        return this.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(qv0 qv0Var, k1 k1Var, Function2 function2) throws Throwable {
        int iOrdinal = qv0Var.ordinal();
        if (iOrdinal == 0) {
            try {
                qs5.J(ej2.u(((bx) function2).create(k1Var, this)), Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Throwable th2 = th;
                if (th2 instanceof kj1) {
                    th2 = ((kj1) th2).x;
                }
                resumeWith(tn2.f(th2));
                throw th2;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                ej2.u(((bx) function2).create(k1Var, this)).resumeWith(Unit.INSTANCE);
                return;
            }
            if (iOrdinal != 3) {
                c82.b();
                return;
            }
            try {
                fv0 fv0Var = this.B;
                Object objE = qj8.E(fv0Var, null);
                try {
                    yh7.h(2, function2);
                    Object objInvoke = function2.invoke(k1Var, this);
                    qj8.x(fv0Var, objE);
                    if (objInvoke != ov0.x) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th3) {
                    qj8.x(fv0Var, objE);
                    throw th3;
                }
            } catch (Throwable th4) {
                Throwable th5 = th4;
                if (th5 instanceof kj1) {
                    th5 = ((kj1) th5).x;
                }
                resumeWith(tn2.f(th5));
            }
        }
    }

    @Override // defpackage.rt0
    public final void resumeWith(Object obj) {
        Throwable thA = a56.a(obj);
        if (thA != null) {
            obj = new fn0(thA, false);
        }
        Object objO = O(obj);
        if (objO == to.d) {
            return;
        }
        g(objO);
    }

    @Override // defpackage.hc3
    public final String s() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void g0(Object obj) {
    }

    public void f0(Throwable th, boolean z) {
    }
}
