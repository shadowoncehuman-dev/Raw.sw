package defpackage;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class q1 implements bm1 {
    public static final Map q = j33.a("component_tag", "drawee");
    public static final Map r = j33.b("origin", "memory_bitmap", "origin_sub", "shortcut");
    public static final Class s = q1.class;
    public final dm1 a;
    public final nc1 b;
    public final Executor c;
    public wt0 d;
    public final we2 e;
    public dm2 f;
    public u41 g;
    public String h;
    public Object i;
    public boolean j;
    public boolean k;
    public boolean l;
    public v21 m;
    public Object n;
    public boolean o;
    public Drawable p;

    public q1(nc1 nc1Var, Executor executor) {
        this.a = dm1.c ? new dm1() : dm1.b;
        this.e = new we2();
        this.o = true;
        this.b = nc1Var;
        this.c = executor;
        f(null, null);
    }

    public final void a(wt0 wt0Var) {
        q58.v(wt0Var, "Controller listener cannot be null");
        wt0 wt0Var2 = this.d;
        if (wt0Var2 instanceof p1) {
            ((p1) wt0Var2).b(wt0Var);
            return;
        }
        if (wt0Var2 == null) {
            this.d = wt0Var;
            return;
        }
        ej2.z();
        p1 p1Var = new p1();
        p1Var.b(wt0Var2);
        p1Var.b(wt0Var);
        ej2.z();
        this.d = p1Var;
    }

    public abstract Drawable b(Object obj);

    public final wt0 c() {
        wt0 wt0Var = this.d;
        return wt0Var == null ? cx.x : wt0Var;
    }

    public abstract xz2 d(Object obj);

    public final dm2 e() {
        dm2 dm2Var = this.f;
        if (dm2Var != null) {
            return dm2Var;
        }
        a66.e(this.i, "mSettableDraweeHierarchy is null; Caller context: ");
        return null;
    }

    public final synchronized void f(Object obj, String str) {
        nc1 nc1Var;
        try {
            ej2.z();
            this.a.a(cm1.C);
            if (!this.o && (nc1Var = this.b) != null) {
                nc1Var.g(this);
            }
            this.j = false;
            n();
            wt0 wt0Var = this.d;
            if (wt0Var instanceof p1) {
                p1 p1Var = (p1) wt0Var;
                synchronized (p1Var) {
                    ((xe2) p1Var).x.clear();
                }
            } else {
                this.d = null;
            }
            dm2 dm2Var = this.f;
            if (dm2Var != null) {
                dm2Var.f.u(dm2Var.a);
                dm2Var.g();
                j66 j66Var = this.f.d;
                j66Var.A = null;
                j66Var.invalidateSelf();
                this.f = null;
            }
            this.g = null;
            g12.a.getClass();
            if (vo4.l(2)) {
                g12.m(s, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.h, str);
            }
            this.h = str;
            this.i = obj;
            ej2.z();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean g(String str, v21 v21Var) {
        if (v21Var == null && this.m == null) {
            return true;
        }
        return str.equals(this.h) && v21Var == this.m && this.k;
    }

    public final void h(String str, Throwable th) {
        boolean zL = vo4.l(2);
        g12.a.getClass();
        if (zL) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.h;
            if (zL) {
                Class cls = s;
                cls.getClass();
                vo4.o(cls.getSimpleName(), 2, g12.k("controller %x %s: %s: failure: %s", new Object[]{numValueOf, str2, str, th}));
            }
        }
    }

    public final void i(Object obj, String str) {
        boolean zL = vo4.l(2);
        g12.a.getClass();
        if (zL) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.h;
            String simpleName = obj != null ? obj.getClass().getSimpleName() : "<null>";
            s71 s71Var = (s71) obj;
            Object[] objArr = {numValueOf, str2, str, simpleName, Integer.valueOf((s71Var == null || !s71Var.K()) ? 0 : System.identityHashCode(s71Var.y.a()))};
            if (zL) {
                Class cls = s;
                cls.getClass();
                vo4.o(cls.getSimpleName(), 2, g12.k("controller %x %s: %s: image: %s %x", Arrays.copyOf(objArr, 5)));
            }
        }
    }

    public final j18 j() {
        dm2 dm2Var = this.f;
        if (dm2Var != null) {
            if (dm2Var.e(2) instanceof jd6) {
                dm2Var.f(2);
            }
            if (dm2Var.e(2) instanceof jd6) {
                dm2Var.f(2);
            }
        }
        dm2 dm2Var2 = this.f;
        Rect bounds = dm2Var2 == null ? null : dm2Var2.d.getBounds();
        Object obj = this.i;
        q.getClass();
        r.getClass();
        j18 j18Var = new j18(9, false);
        if (bounds != null) {
            bounds.width();
            bounds.height();
        }
        j18Var.y = obj;
        return j18Var;
    }

    public final void k(String str, v21 v21Var, Throwable th, boolean z) {
        ej2.z();
        if (!g(str, v21Var)) {
            h("ignore_old_datasource @ onFailure", th);
            v21Var.close();
            ej2.z();
            return;
        }
        this.a.a(z ? cm1.J : cm1.K);
        we2 we2Var = this.e;
        if (z) {
            h("final_failed @ onFailure", th);
            this.m = null;
            this.l = true;
            dm2 dm2Var = this.f;
            if (dm2Var != null) {
                t12 t12Var = dm2Var.e;
                t12Var.O++;
                dm2Var.c();
                if (t12Var.c(5) != null) {
                    dm2Var.b(5);
                } else {
                    dm2Var.b(1);
                }
                t12Var.a();
            }
            j18 j18VarJ = j();
            c().g(this.h, th);
            we2Var.a(this.h, th, j18VarJ);
        } else {
            h("intermediate_failed @ onFailure", th);
            c().n(this.h, th);
            we2Var.c(this.h);
        }
        ej2.z();
    }

    public final void l(String str, v21 v21Var, Object obj, float f, boolean z, boolean z2, boolean z3) {
        try {
            ej2.z();
            if (!g(str, v21Var)) {
                i(obj, "ignore_old_datasource @ onNewResult");
                s71.w((s71) obj);
                v21Var.close();
                ej2.z();
                return;
            }
            this.a.a(z ? cm1.H : cm1.I);
            try {
                xz2 xz2VarD = d(obj);
                Drawable drawableB = b(obj);
                Object obj2 = this.n;
                Drawable drawable = this.p;
                this.n = obj;
                this.p = drawableB;
                we2 we2Var = this.e;
                try {
                    if (z) {
                        i(obj, "set_final_result @ onNewResult");
                        this.m = null;
                        e().h(drawableB, 1.0f, z2);
                        wt0 wt0VarC = c();
                        Object obj3 = this.p;
                        wt0VarC.d(str, xz2VarD, obj3 instanceof Animatable ? (Animatable) obj3 : null);
                        we2Var.b(str, xz2VarD, j());
                    } else if (z3) {
                        i(obj, "set_temporary_result @ onNewResult");
                        e().h(drawableB, 1.0f, z2);
                        wt0 wt0VarC2 = c();
                        Object obj4 = this.p;
                        wt0VarC2.d(str, xz2VarD, obj4 instanceof Animatable ? (Animatable) obj4 : null);
                        we2Var.b(str, xz2VarD, j());
                    } else {
                        i(obj, "set_intermediate_result @ onNewResult");
                        e().h(drawableB, f, z2);
                        xz2 xz2VarD2 = d(obj);
                        c().a(xz2VarD2, str);
                        we2Var.d(xz2VarD2, str);
                    }
                    if (drawable != null && drawable != drawableB && (drawable instanceof gb)) {
                        ((gb) drawable).a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        i(obj2, "release_previous_result @ onNewResult");
                        s71.w((s71) obj2);
                    }
                    ej2.z();
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableB && (drawable instanceof gb)) {
                        ((gb) drawable).a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        i(obj2, "release_previous_result @ onNewResult");
                        s71.w((s71) obj2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                i(obj, "drawable_failed @ onNewResult");
                s71.w((s71) obj);
                k(str, v21Var, e, z);
                ej2.z();
            }
        } catch (Throwable th2) {
            ej2.z();
            throw th2;
        }
    }

    public final void m() {
        this.a.a(cm1.F);
        dm2 dm2Var = this.f;
        if (dm2Var != null) {
            dm2Var.f.u(dm2Var.a);
            dm2Var.g();
        }
        n();
    }

    public final void n() {
        boolean z = this.k;
        this.k = false;
        this.l = false;
        v21 v21Var = this.m;
        if (v21Var != null) {
            v21Var.close();
            this.m = null;
        }
        Drawable drawable = this.p;
        if (drawable != null && (drawable instanceof gb)) {
            ((gb) drawable).a();
        }
        this.p = null;
        Object obj = this.n;
        if (obj != null) {
            d(obj);
            i(this.n, "release");
            s71.w((s71) this.n);
            this.n = null;
        }
        if (z) {
            c().j(this.h);
            this.e.e(this.h, j());
        }
    }

    public final void o(v21 v21Var, xz2 xz2Var) {
        c().h(this.i, this.h);
        this.e.f(this.h, this.i, j());
    }

    public String toString() {
        t58 t58VarE0 = hl0.e0(this);
        t58VarE0.m("isAttached", this.j);
        t58VarE0.m("isRequestSubmitted", this.k);
        t58VarE0.m("hasFetchFailed", this.l);
        s71 s71Var = (s71) this.n;
        t58VarE0.k((s71Var == null || !s71Var.K()) ? 0 : System.identityHashCode(s71Var.y.a()), "fetchedImage");
        t58VarE0.p(this.a.a.toString(), "events");
        return t58VarE0.toString();
    }
}
