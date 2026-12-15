package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b45 extends q1 {
    public final n21 t;
    public final ma4 u;
    public r10 v;
    public i37 w;
    public boolean x;

    public b45(Resources resources, nc1 nc1Var, i71 i71Var, ra4 ra4Var, qk7 qk7Var, ma4 ma4Var) {
        super(nc1Var, qk7Var);
        this.t = new n21(resources, i71Var, ra4Var);
        this.u = ma4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jd6 p(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof jd6) {
            return (jd6) drawable;
        }
        if (drawable instanceof rl1) {
            return p(((rl1) drawable).o());
        }
        if (!(drawable instanceof t12)) {
            return null;
        }
        t12 t12Var = (t12) drawable;
        int length = t12Var.z.length;
        for (int i = 0; i < length; i++) {
            jd6 jd6VarP = p(t12Var.c(i));
            if (jd6VarP != null) {
                return jd6VarP;
            }
        }
        return null;
    }

    @Override // defpackage.q1
    public final Drawable b(Object obj) {
        s71 s71Var = (s71) obj;
        try {
            ej2.z();
            q58.w(s71.Z(s71Var));
            bk0 bk0Var = (bk0) s71Var.J();
            q(bk0Var);
            Drawable drawableB = this.t.b(bk0Var);
            if (drawableB != null) {
                ej2.z();
                return drawableB;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + bk0Var);
        } catch (Throwable th) {
            ej2.z();
            throw th;
        }
    }

    @Override // defpackage.q1
    public final xz2 d(Object obj) {
        s71 s71Var = (s71) obj;
        q58.w(s71.Z(s71Var));
        zw zwVar = (zw) ((bk0) s71Var.J());
        if (zwVar.y == null) {
            int width = zwVar.getWidth();
            int height = zwVar.getHeight();
            zwVar.r0();
            zwVar.a0();
            zwVar.y = new xz2(width, height, zwVar.x);
        }
        return zwVar.y;
    }

    public final void q(bk0 bk0Var) {
        jd6 jd6VarP;
        if (this.x) {
            if (this.g == null) {
                u41 u41Var = new u41();
                a(new s03(u41Var));
                this.g = u41Var;
                dm2 dm2Var = this.f;
                if (dm2Var != null) {
                    j66 j66Var = dm2Var.d;
                    j66Var.A = u41Var;
                    j66Var.invalidateSelf();
                }
            }
            u41 u41Var2 = this.g;
            if (u41Var2 != null) {
                String str = this.h;
                if (str == null) {
                    str = "none";
                }
                u41Var2.a = str;
                u41Var2.invalidateSelf();
                dm2 dm2Var2 = this.f;
                u41Var2.e = (dm2Var2 == null || (jd6VarP = p(dm2Var2.d)) == null) ? null : jd6VarP.A;
                Object obj = this.i;
                String string = obj != null ? obj.toString() : null;
                if (string != null) {
                    u41Var2.f.put("cc", string);
                }
                if (bk0Var == null) {
                    u41Var2.b();
                    return;
                }
                int width = bk0Var.getWidth();
                int height = bk0Var.getHeight();
                u41Var2.b = width;
                u41Var2.c = height;
                u41Var2.invalidateSelf();
                u41Var2.d = bk0Var.r0();
            }
        }
    }

    public final void r(em1 em1Var) {
        g12.a.getClass();
        if (vo4.l(2)) {
            g12.m(q1.s, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.h, em1Var);
        }
        this.a.a(em1Var != null ? cm1.x : cm1.y);
        if (this.k) {
            this.b.g(this);
            m();
        }
        dm2 dm2Var = this.f;
        if (dm2Var != null) {
            j66 j66Var = dm2Var.d;
            j66Var.A = null;
            j66Var.invalidateSelf();
            this.f = null;
        }
        if (em1Var != null) {
            q58.s(Boolean.valueOf(em1Var instanceof dm2));
            dm2 dm2Var2 = (dm2) em1Var;
            this.f = dm2Var2;
            u41 u41Var = this.g;
            j66 j66Var2 = dm2Var2.d;
            j66Var2.A = u41Var;
            j66Var2.invalidateSelf();
        }
        q(null);
    }

    @Override // defpackage.q1
    public final String toString() {
        t58 t58VarE0 = hl0.e0(this);
        t58VarE0.p(super.toString(), "super");
        t58VarE0.p(this.w, "dataSourceSupplier");
        return t58VarE0.toString();
    }
}
