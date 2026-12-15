package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class km6 extends ux {
    public final ps0 D;
    public final qo0 E;
    public final mn1 F;

    public km6(oz3 oz3Var, mo3 mo3Var, qo0 qo0Var, zy3 zy3Var) {
        super(oz3Var, mo3Var);
        this.E = qo0Var;
        ps0 ps0Var = new ps0(oz3Var, this, new hm6("__container", mo3Var.a, false), zy3Var);
        this.D = ps0Var;
        List list = Collections.EMPTY_LIST;
        ps0Var.b(list, list);
        k71 k71Var = this.p.x;
        if (k71Var != null) {
            this.F = new mn1(this, this, k71Var);
        }
    }

    @Override // defpackage.ux, defpackage.pm1
    public final void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        this.D.d(rectF, this.n, z);
    }

    @Override // defpackage.ux
    public final void f(s58 s58Var, Object obj) {
        super.f(s58Var, obj);
        PointF pointF = uz3.a;
        mn1 mn1Var = this.F;
        if (obj == 5 && mn1Var != null) {
            mn1Var.c.j(s58Var);
            return;
        }
        if (obj == uz3.E && mn1Var != null) {
            mn1Var.c(s58Var);
            return;
        }
        if (obj == uz3.F && mn1Var != null) {
            mn1Var.e.j(s58Var);
            return;
        }
        if (obj == uz3.G && mn1Var != null) {
            mn1Var.f.j(s58Var);
        } else {
            if (obj != uz3.H || mn1Var == null) {
                return;
            }
            mn1Var.g.j(s58Var);
        }
    }

    @Override // defpackage.ux
    public final void k(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        mn1 mn1Var = this.F;
        if (mn1Var != null) {
            jn1Var = mn1Var.b(matrix, i);
        }
        this.D.h(canvas, matrix, i, jn1Var);
    }

    @Override // defpackage.ux
    public final z98 l() {
        z98 z98Var = this.p.w;
        return z98Var != null ? z98Var : this.E.p.w;
    }

    @Override // defpackage.ux
    public final void p(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        this.D.c(xk3Var, i, arrayList, xk3Var2);
    }
}
