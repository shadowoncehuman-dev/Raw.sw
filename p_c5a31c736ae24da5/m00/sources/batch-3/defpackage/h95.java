package defpackage;

import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h95 extends ad1 {
    public final xb5 c;
    public final g95 d;
    public final ky e;
    public boolean f;
    public s71 g;
    public int h;
    public boolean i;
    public boolean j;
    public final /* synthetic */ pi1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h95(pi1 pi1Var, ax axVar, xb5 xb5Var, g95 g95Var, ky kyVar) {
        super(axVar);
        axVar.getClass();
        xb5Var.getClass();
        g95Var.getClass();
        kyVar.getClass();
        this.k = pi1Var;
        this.c = xb5Var;
        this.d = g95Var;
        this.e = kyVar;
        kyVar.a(new x51(6, this));
    }

    public final void b() {
        if (j()) {
            ((ad1) this).b.a();
        }
    }

    public final void d(Throwable th) {
        if (j()) {
            ((ad1) this).b.c(th);
        }
    }

    public final void f(int i, Object obj) {
        s71 s71Var = (s71) obj;
        if (!s71.Z(s71Var)) {
            if ((i & 1) == 1) {
                l(i, null);
                return;
            }
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            s71 s71Var2 = this.g;
            this.g = s71.q(s71Var);
            this.h = i;
            this.i = true;
            boolean zN = n();
            s71.w(s71Var2);
            if (zN) {
                ((Executor) this.k.d).execute(new c7(21, this));
            }
        }
    }

    public final boolean j() {
        synchronized (this) {
            if (this.f) {
                return false;
            }
            s71 s71Var = this.g;
            this.g = null;
            this.f = true;
            s71.w(s71Var);
            return true;
        }
    }

    public final void k(int i, s71 s71Var) throws Throwable {
        Map mapA;
        Throwable th;
        g95 g95Var = this.d;
        q58.s(Boolean.valueOf(s71.Z(s71Var)));
        s71Var.getClass();
        if (!(((bk0) s71Var.J()) instanceof t71)) {
            l(i, s71Var);
            return;
        }
        xb5 xb5Var = this.c;
        ky kyVar = this.e;
        xb5Var.c(kyVar, "PostprocessorProducer");
        s71 s71Var2 = null;
        Map mapA2 = null;
        try {
            try {
                s71 s71VarM = m((bk0) s71Var.J());
                try {
                    if (xb5Var.f(kyVar, "PostprocessorProducer")) {
                        g95Var.getClass();
                        mapA2 = j33.a("Postprocessor", g95Var.getName());
                    }
                    xb5Var.g(kyVar, "PostprocessorProducer", mapA2);
                    l(i, s71VarM);
                    s71.w(s71VarM);
                } catch (Throwable th2) {
                    th = th2;
                    s71Var2 = s71VarM;
                    s71.w(s71Var2);
                    throw th;
                }
            } catch (Exception e) {
                if (xb5Var.f(kyVar, "PostprocessorProducer")) {
                    g95Var.getClass();
                    mapA = j33.a("Postprocessor", g95Var.getName());
                } else {
                    mapA = null;
                }
                xb5Var.e(kyVar, "PostprocessorProducer", e, mapA);
                if (j()) {
                    ((ad1) this).b.c(e);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void l(int i, s71 s71Var) {
        boolean z = (i & 1) == 1;
        if ((z || this.f) && !(z && j())) {
            return;
        }
        ((ad1) this).b.e(i, s71Var);
    }

    public final s71 m(bk0 bk0Var) {
        t71 t71Var = (t71) bk0Var;
        Bitmap bitmap = t71Var.B;
        if (bitmap == null) {
            a66.m("Underlying bitmap is null (image may be closed)");
            return null;
        }
        s71 s71VarA = this.d.a(bitmap, (k45) this.k.b);
        s71VarA.getClass();
        int i = t71Var.D;
        int i2 = t71Var.E;
        try {
            q33 q33VarA0 = bk0Var.a0();
            int i3 = t71.F;
            t71 t71Var2 = new t71(s71VarA, q33VarA0, i, i2);
            t71Var2.e(((zw) t71Var).x);
            return s71.m0(t71Var2);
        } finally {
            s71VarA.close();
        }
    }

    public final synchronized boolean n() {
        if (this.f || !this.i || this.j || !s71.Z(this.g)) {
            return false;
        }
        this.j = true;
        return true;
    }
}
