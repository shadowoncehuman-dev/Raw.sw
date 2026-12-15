package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v17 extends ty {
    public final ux q;
    public final String r;
    public final boolean s;
    public final tl0 t;
    public nr7 u;

    /* JADX WARN: Illegal instructions before constructor call */
    public v17(oz3 oz3Var, ux uxVar, um6 um6Var) {
        int iY = bv0.y(um6Var.g);
        Paint.Cap cap = iY != 0 ? iY != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iY2 = bv0.y(um6Var.h);
        super(oz3Var, uxVar, cap, iY2 != 0 ? iY2 != 1 ? iY2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, um6Var.i, um6Var.e, um6Var.f, um6Var.c, um6Var.b);
        this.q = uxVar;
        this.r = um6Var.a;
        this.s = um6Var.j;
        tx txVarK0 = um6Var.d.k0();
        this.t = (tl0) txVarK0;
        txVarK0.a(this);
        uxVar.e(txVarK0);
    }

    public final void f(s58 s58Var, Object obj) {
        super.f(s58Var, obj);
        PointF pointF = uz3.a;
        tl0 tl0Var = this.t;
        if (obj == 2) {
            tl0Var.j(s58Var);
            return;
        }
        if (obj == uz3.I) {
            nr7 nr7Var = this.u;
            ux uxVar = this.q;
            if (nr7Var != null) {
                uxVar.o(nr7Var);
            }
            nr7 nr7Var2 = new nr7(s58Var, null);
            this.u = nr7Var2;
            nr7Var2.a(this);
            uxVar.e(tl0Var);
        }
    }

    public final String getName() {
        return this.r;
    }

    public final void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        if (this.s) {
            return;
        }
        tl0 tl0Var = this.t;
        int iL = tl0Var.l(((tx) tl0Var).c.j(), tl0Var.c());
        eo3 eo3Var = ((ty) this).i;
        eo3Var.setColor(iL);
        nr7 nr7Var = this.u;
        if (nr7Var != null) {
            eo3Var.setColorFilter((ColorFilter) nr7Var.e());
        }
        super.h(canvas, matrix, i, jn1Var);
    }
}
