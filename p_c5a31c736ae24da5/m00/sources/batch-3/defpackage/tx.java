package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class tx {
    public final rx c;
    public s58 e;
    public final ArrayList a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public tx(List list) {
        rx sxVar;
        if (list.isEmpty()) {
            sxVar = new s9(15);
        } else if (list.size() == 1) {
            ea0 ea0Var = new ea0();
            ea0Var.x = -1.0f;
            ea0Var.y = (gl3) list.get(0);
            sxVar = ea0Var;
        } else {
            sxVar = new sx(list);
        }
        this.c = sxVar;
    }

    public final void a(qx qxVar) {
        this.a.add(qxVar);
    }

    public float b() {
        if (this.h == -1.0f) {
            this.h = this.c.v();
        }
        return this.h;
    }

    public final float c() {
        Interpolator interpolator;
        gl3 gl3VarJ = this.c.j();
        if (gl3VarJ == null || gl3VarJ.c() || (interpolator = gl3VarJ.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(d());
    }

    public final float d() {
        if (this.b) {
            return 0.0f;
        }
        gl3 gl3VarJ = this.c.j();
        if (gl3VarJ.c()) {
            return 0.0f;
        }
        return (this.d - gl3VarJ.b()) / (gl3VarJ.a() - gl3VarJ.b());
    }

    public Object e() {
        float fD = d();
        s58 s58Var = this.e;
        rx rxVar = this.c;
        if (s58Var == null && rxVar.h(fD) && !k()) {
            return this.f;
        }
        gl3 gl3VarJ = rxVar.j();
        Interpolator interpolator = gl3VarJ.e;
        Interpolator interpolator2 = gl3VarJ.f;
        Object objF = (interpolator == null || interpolator2 == null) ? f(gl3VarJ, c()) : g(gl3VarJ, fD, interpolator.getInterpolation(fD), interpolator2.getInterpolation(fD));
        this.f = objF;
        return objF;
    }

    public abstract Object f(gl3 gl3Var, float f);

    public Object g(gl3 gl3Var, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void h() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((qx) arrayList.get(i)).a();
            i++;
        }
    }

    public void i(float f) {
        rx rxVar = this.c;
        if (rxVar.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = rxVar.z();
        }
        float f2 = this.g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.g = rxVar.z();
            }
            f = this.g;
        } else if (f > b()) {
            f = b();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (rxVar.m(f)) {
            h();
        }
    }

    public final void j(s58 s58Var) {
        s58 s58Var2 = this.e;
        if (s58Var2 != null) {
            s58Var2.getClass();
        }
        this.e = s58Var;
    }

    public boolean k() {
        return false;
    }
}
