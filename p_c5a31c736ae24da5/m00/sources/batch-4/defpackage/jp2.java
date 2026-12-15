package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jp2 implements pm1, qx, zk3 {
    public final String a;
    public final boolean b;
    public final ux c;
    public final ky3 d = new ky3();
    public final ky3 e = new ky3();
    public final Path f;
    public final eo3 g;
    public final RectF h;
    public final ArrayList i;
    public final int j;
    public final hp2 k;
    public final tl0 l;
    public final hp2 m;
    public final hp2 n;
    public nr7 o;
    public nr7 p;
    public final oz3 q;
    public final int r;
    public tx s;
    public float t;

    public jp2(oz3 oz3Var, zy3 zy3Var, ux uxVar, ip2 ip2Var) {
        Path path = new Path();
        this.f = path;
        this.g = new eo3(1, 0);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = uxVar;
        this.a = ip2Var.g;
        this.b = ip2Var.h;
        this.q = oz3Var;
        this.j = ip2Var.a;
        path.setFillType(ip2Var.b);
        this.r = (int) (zy3Var.b() / 32.0f);
        tx txVarK0 = ip2Var.c.k0();
        this.k = (hp2) txVarK0;
        txVarK0.a(this);
        uxVar.e(txVarK0);
        tx txVarK1 = ip2Var.d.k0();
        this.l = (tl0) txVarK1;
        txVarK1.a(this);
        uxVar.e(txVarK1);
        tx txVarK2 = ip2Var.e.k0();
        this.m = (hp2) txVarK2;
        txVarK2.a(this);
        uxVar.e(txVarK2);
        tx txVarK3 = ip2Var.f.k0();
        this.n = (hp2) txVarK3;
        txVarK3.a(this);
        uxVar.e(txVarK3);
        if (uxVar.l() != null) {
            ob2 ob2VarH1 = ((ya) uxVar.l().y).h1();
            this.s = ob2VarH1;
            ob2VarH1.a(this);
            uxVar.e(this.s);
        }
    }

    public final void a() {
        this.q.invalidateSelf();
    }

    public final void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            hs0 hs0Var = (hs0) list2.get(i);
            if (hs0Var instanceof q15) {
                this.i.add((q15) hs0Var);
            }
        }
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
    }

    @Override // defpackage.pm1
    public final void d(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((q15) arrayList.get(i)).g(), matrix);
                i++;
            }
        }
    }

    public final int[] e(int[] iArr) {
        nr7 nr7Var = this.p;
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

    public final void f(s58 s58Var, Object obj) {
        PointF pointF = uz3.a;
        if (obj == 4) {
            this.l.j(s58Var);
            return;
        }
        ColorFilter colorFilter = uz3.I;
        ux uxVar = this.c;
        if (obj == colorFilter) {
            nr7 nr7Var = this.o;
            if (nr7Var != null) {
                uxVar.o(nr7Var);
            }
            nr7 nr7Var2 = new nr7(s58Var, null);
            this.o = nr7Var2;
            nr7Var2.a(this);
            uxVar.e(this.o);
            return;
        }
        if (obj == uz3.J) {
            nr7 nr7Var3 = this.p;
            if (nr7Var3 != null) {
                uxVar.o(nr7Var3);
            }
            this.d.a();
            this.e.a();
            nr7 nr7Var4 = new nr7(s58Var, null);
            this.p = nr7Var4;
            nr7Var4.a(this);
            uxVar.e(this.p);
            return;
        }
        if (obj == uz3.e) {
            tx txVar = this.s;
            if (txVar != null) {
                txVar.j(s58Var);
                return;
            }
            nr7 nr7Var5 = new nr7(s58Var, null);
            this.s = nr7Var5;
            nr7Var5.a(this);
            uxVar.e(this.s);
        }
    }

    public final String getName() {
        return this.a;
    }

    @Override // defpackage.pm1
    public final void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        float[] fArr;
        int[] iArr;
        Shader linearGradient;
        int[] iArr2;
        if (this.b) {
            return;
        }
        Path path = this.f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                break;
            }
            path.addPath(((q15) arrayList.get(i2)).g(), matrix);
            i2++;
        }
        path.computeBounds(this.h, false);
        int i3 = this.j;
        hp2 hp2Var = this.k;
        hp2 hp2Var2 = this.n;
        hp2 hp2Var3 = this.m;
        if (i3 == 1) {
            long jI = i();
            ky3 ky3Var = this.d;
            linearGradient = (LinearGradient) ky3Var.b(jI);
            if (linearGradient == null) {
                PointF pointF = (PointF) hp2Var3.e();
                PointF pointF2 = (PointF) hp2Var2.e();
                gp2 gp2Var = (gp2) hp2Var.e();
                int[] iArrE = e(gp2Var.b);
                float[] fArr2 = gp2Var.a;
                if (iArrE.length < 2) {
                    fArr2 = new float[]{0.0f, 1.0f};
                    iArr2 = new int[]{iArrE[0], iArrE[0]};
                } else {
                    iArr2 = iArrE;
                }
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                ky3Var.e(jI, linearGradient);
            }
        } else {
            long jI2 = i();
            ky3 ky3Var2 = this.e;
            RadialGradient radialGradient = (RadialGradient) ky3Var2.b(jI2);
            if (radialGradient != null) {
                linearGradient = radialGradient;
            } else {
                PointF pointF3 = (PointF) hp2Var3.e();
                PointF pointF4 = (PointF) hp2Var2.e();
                gp2 gp2Var2 = (gp2) hp2Var.e();
                int[] iArrE2 = e(gp2Var2.b);
                float[] fArr3 = gp2Var2.a;
                if (iArrE2.length < 2) {
                    iArr = new int[]{iArrE2[0], iArrE2[0]};
                    fArr = new float[]{0.0f, 1.0f};
                } else {
                    fArr = fArr3;
                    iArr = iArrE2;
                }
                float f = pointF3.x;
                float f2 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
                ky3Var2.e(jI2, radialGradient2);
                linearGradient = radialGradient2;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        eo3 eo3Var = this.g;
        eo3Var.setShader(linearGradient);
        nr7 nr7Var = this.o;
        if (nr7Var != null) {
            eo3Var.setColorFilter((ColorFilter) nr7Var.e());
        }
        tx txVar = this.s;
        if (txVar != null) {
            float fFloatValue = ((Float) txVar.e()).floatValue();
            if (fFloatValue == 0.0f) {
                eo3Var.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                eo3Var.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        float fIntValue = ((Integer) this.l.e()).intValue() / 100.0f;
        eo3Var.setAlpha(le4.c((int) (i * fIntValue)));
        if (jn1Var != null) {
            jn1Var.a((int) (fIntValue * 255.0f), eo3Var);
        }
        canvas.drawPath(path, eo3Var);
    }

    public final int i() {
        float f = ((tx) this.m).d;
        float f2 = this.r;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(((tx) this.n).d * f2);
        int iRound3 = Math.round(((tx) this.k).d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
