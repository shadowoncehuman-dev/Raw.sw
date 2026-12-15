package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vb5 extends k1 implements re0, aj6 {
    public final g60 C;

    public vb5(fv0 fv0Var, g60 g60Var) {
        super(fv0Var, true);
        this.C = g60Var;
    }

    public final Object b(Object obj) {
        return this.C.b(obj);
    }

    public final Object c(rt0 rt0Var, Object obj) {
        return this.C.c(rt0Var, obj);
    }

    public final void f0(Throwable th, boolean z) {
        if (this.C.g(th, false) || z) {
            return;
        }
        e74.u(((k1) this).B, th);
    }

    public final void g0(Object obj) {
        x78.f(this.C);
    }

    public final void i(CancellationException cancellationException) {
        Object objF = F();
        if (objF instanceof fn0) {
            return;
        }
        if ((objF instanceof gc3) && ((gc3) objF).f()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new xb3(s(), null, this);
        }
        o(cancellationException);
    }

    public final Object j() {
        return this.C.j();
    }

    public final Object k(hm0 hm0Var) {
        g60 g60Var = this.C;
        g60Var.getClass();
        return g60.G(g60Var, hm0Var);
    }

    public final void o(CancellationException cancellationException) {
        this.C.g(cancellationException, true);
        n(cancellationException);
    }
}
