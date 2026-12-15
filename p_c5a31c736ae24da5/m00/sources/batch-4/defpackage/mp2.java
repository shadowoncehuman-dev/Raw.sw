package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mp2 extends ty {
    public nr7 A;
    public final String q;
    public final boolean r;
    public final ky3 s;
    public final ky3 t;
    public final RectF u;
    public final int v;
    public final int w;
    public final hp2 x;
    public final hp2 y;
    public final hp2 z;

    /* JADX WARN: Illegal instructions before constructor call */
    public mp2(oz3 oz3Var, ux uxVar, lp2 lp2Var) {
        int iY = bv0.y(lp2Var.h);
        Paint.Cap cap = iY != 0 ? iY != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iY2 = bv0.y(lp2Var.i);
        super(oz3Var, uxVar, cap, iY2 != 0 ? iY2 != 1 ? iY2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, lp2Var.j, lp2Var.d, lp2Var.g, lp2Var.k, lp2Var.l);
        this.s = new ky3();
        this.t = new ky3();
        this.u = new RectF();
        this.q = lp2Var.a;
        this.v = lp2Var.b;
        this.r = lp2Var.m;
        this.w = (int) (oz3Var.x.b() / 32.0f);
        tx txVarK0 = lp2Var.c.k0();
        this.x = (hp2) txVarK0;
        txVarK0.a(this);
        uxVar.e(txVarK0);
        tx txVarK1 = lp2Var.e.k0();
        this.y = (hp2) txVarK1;
        txVarK1.a(this);
        uxVar.e(txVarK1);
        tx txVarK2 = lp2Var.f.k0();
        this.z = (hp2) txVarK2;
        txVarK2.a(this);
        uxVar.e(txVarK2);
    }

    public final int[] e(int[] iArr) {
        nr7 nr7Var = this.A;
        if (nr7Var != null) {
            Integer[] numArr = (Integer[]) nr7Var.e();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.ty
    public final void f(s58 s58Var, Object obj) {
        super.f(s58Var, obj);
        if (obj == uz3.J) {
            nr7 nr7Var = this.A;
            ux uxVar = this.f;
            if (nr7Var != null) {
                uxVar.o(nr7Var);
            }
            nr7 nr7Var2 = new nr7(s58Var, null);
            this.A = nr7Var2;
            nr7Var2.a(this);
            uxVar.e(this.A);
        }
    }

    public final String getName() {
        return this.q;
    }

    @Override // defpackage.ty, defpackage.pm1
    public final void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        Shader shader;
        Shader radialGradient;
        if (this.r) {
            return;
        }
        d(this.u, matrix, false);
        int i2 = this.v;
        hp2 hp2Var = this.x;
        hp2 hp2Var2 = this.z;
        hp2 hp2Var3 = this.y;
        if (i2 == 1) {
            long jI = i();
            ky3 ky3Var = this.s;
            shader = (LinearGradient) ky3Var.b(jI);
            if (shader == null) {
                PointF pointF = (PointF) hp2Var3.e();
                PointF pointF2 = (PointF) hp2Var2.e();
                gp2 gp2Var = (gp2) hp2Var.e();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, e(gp2Var.b), gp2Var.a, Shader.TileMode.CLAMP);
                ky3Var.e(jI, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            ky3 ky3Var2 = this.t;
            shader = (RadialGradient) ky3Var2.b(jI2);
            if (shader == null) {
                PointF pointF3 = (PointF) hp2Var3.e();
                PointF pointF4 = (PointF) hp2Var2.e();
                gp2 gp2Var2 = (gp2) hp2Var.e();
                int[] iArrE = e(gp2Var2.b);
                float[] fArr = gp2Var2.a;
                float f = pointF3.x;
                float f2 = pointF3.y;
                radialGradient = new RadialGradient(f, f2, (float) Math.hypot(pointF4.x - f, pointF4.y - f2), iArrE, fArr, Shader.TileMode.CLAMP);
                ky3Var2.e(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        this.i.setShader(shader);
        super.h(canvas, matrix, i, jn1Var);
    }

    public final int i() {
        float f = ((tx) this.y).d;
        float f2 = this.w;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(((tx) this.z).d * f2);
        int iRound3 = Math.round(((tx) this.x).d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
