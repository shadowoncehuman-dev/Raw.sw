package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c85 implements q15, qx, zk3 {
    public final String e;
    public final oz3 f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final ob2 j;
    public final tx k;
    public final ob2 l;
    public final ob2 m;
    public final ob2 n;
    public final ob2 o;
    public final ob2 p;
    public boolean r;
    public final Path a = new Path();
    public final Path b = new Path();
    public final PathMeasure c = new PathMeasure();
    public final float[] d = new float[2];
    public final za q = new za(1);

    public c85(oz3 oz3Var, ux uxVar, d85 d85Var) {
        this.f = oz3Var;
        this.e = d85Var.a;
        int i = d85Var.b;
        this.g = i;
        this.h = d85Var.j;
        this.i = d85Var.k;
        ob2 ob2VarH1 = d85Var.c.h1();
        this.j = ob2VarH1;
        tx txVarK0 = d85Var.d.k0();
        this.k = txVarK0;
        ob2 ob2VarH2 = d85Var.e.h1();
        this.l = ob2VarH2;
        ob2 ob2VarH3 = d85Var.g.h1();
        this.n = ob2VarH3;
        ob2 ob2VarH4 = d85Var.i.h1();
        this.p = ob2VarH4;
        if (i == 1) {
            this.m = d85Var.f.h1();
            this.o = d85Var.h.h1();
        } else {
            this.m = null;
            this.o = null;
        }
        uxVar.e(ob2VarH1);
        uxVar.e(txVarK0);
        uxVar.e(ob2VarH2);
        uxVar.e(ob2VarH3);
        uxVar.e(ob2VarH4);
        if (i == 1) {
            uxVar.e(this.m);
            uxVar.e(this.o);
        }
        ob2VarH1.a(this);
        txVarK0.a(this);
        ob2VarH2.a(this);
        ob2VarH3.a(this);
        ob2VarH4.a(this);
        if (i == 1) {
            this.m.a(this);
            this.o.a(this);
        }
    }

    @Override // defpackage.qx
    public final void a() {
        this.r = false;
        this.f.invalidateSelf();
    }

    @Override // defpackage.hs0
    public final void b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            hs0 hs0Var = (hs0) arrayList.get(i);
            if (hs0Var instanceof yf7) {
                yf7 yf7Var = (yf7) hs0Var;
                if (yf7Var.c == 1) {
                    this.q.x.add(yf7Var);
                    yf7Var.c(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.yk3
    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
    }

    @Override // defpackage.yk3
    public final void f(s58 s58Var, Object obj) {
        ob2 ob2Var;
        ob2 ob2Var2;
        if (obj == uz3.u) {
            this.j.j(s58Var);
            return;
        }
        if (obj == uz3.v) {
            this.l.j(s58Var);
            return;
        }
        if (obj == uz3.i) {
            this.k.j(s58Var);
            return;
        }
        if (obj == uz3.w && (ob2Var2 = this.m) != null) {
            ob2Var2.j(s58Var);
            return;
        }
        if (obj == uz3.x) {
            this.n.j(s58Var);
            return;
        }
        if (obj == uz3.y && (ob2Var = this.o) != null) {
            ob2Var.j(s58Var);
        } else if (obj == uz3.z) {
            this.p.j(s58Var);
        }
    }

    @Override // defpackage.q15
    public final Path g() {
        boolean z;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        double d2;
        boolean z2 = this.r;
        Path path = this.a;
        if (z2) {
            return path;
        }
        path.reset();
        if (this.h) {
            this.r = true;
            return path;
        }
        int iY = bv0.y(this.g);
        tx txVar = this.k;
        ob2 ob2Var = this.n;
        ob2 ob2Var2 = this.p;
        ob2 ob2Var3 = this.l;
        ob2 ob2Var4 = this.j;
        if (iY == 0) {
            z = true;
            float fFloatValue = ((Float) ob2Var4.e()).floatValue();
            double radians = Math.toRadians((ob2Var3 != null ? ((Float) ob2Var3.e()).floatValue() : 0.0d) - 90.0d);
            double d3 = fFloatValue;
            float f6 = (float) (6.283185307179586d / d3);
            if (this.i) {
                f6 *= -1.0f;
            }
            float f7 = f6;
            float f8 = 2.0f;
            float f9 = f7 / 2.0f;
            float f10 = fFloatValue - ((int) fFloatValue);
            if (f10 != 0.0f) {
                radians += (double) ((1.0f - f10) * f9);
            }
            float fFloatValue2 = ((Float) ob2Var.e()).floatValue();
            float fFloatValue3 = ((Float) this.m.e()).floatValue();
            ob2 ob2Var5 = this.o;
            float fFloatValue4 = ob2Var5 != null ? ((Float) ob2Var5.e()).floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = ob2Var2 != null ? ((Float) ob2Var2.e()).floatValue() / 100.0f : 0.0f;
            if (f10 != 0.0f) {
                float fA = dr0.a(fFloatValue2, fFloatValue3, f10, fFloatValue3);
                double d4 = fA;
                f3 = fA;
                float fCos = (float) (Math.cos(radians) * d4);
                float fSin = (float) (Math.sin(radians) * d4);
                path.moveTo(fCos, fSin);
                d = radians + ((double) ((f7 * f10) / 2.0f));
                f = fCos;
                f2 = fSin;
            } else {
                double d5 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d5);
                float fSin2 = (float) (Math.sin(radians) * d5);
                path.moveTo(fCos2, fSin2);
                d = radians + ((double) f9);
                f = fCos2;
                f2 = fSin2;
                f3 = 0.0f;
            }
            double dCeil = Math.ceil(d3) * 2.0d;
            double d6 = d;
            int i2 = 0;
            boolean z3 = false;
            while (true) {
                double d7 = i2;
                if (d7 >= dCeil) {
                    break;
                }
                float f11 = z3 ? fFloatValue2 : fFloatValue3;
                float f12 = (f3 == 0.0f || d7 != dCeil - 2.0d) ? f9 : (f7 * f10) / f8;
                if (f3 != 0.0f && d7 == dCeil - 1.0d) {
                    f11 = f3;
                }
                double d8 = f11;
                float fCos3 = (float) (Math.cos(d6) * d8);
                float fSin3 = (float) (Math.sin(d6) * d8);
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    path.lineTo(fCos3, fSin3);
                    f4 = f10;
                    f5 = fCos3;
                } else {
                    f4 = f10;
                    Path path2 = path;
                    double dAtan2 = (float) (Math.atan2(f2, f) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    float f13 = f;
                    float f14 = f2;
                    double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan3);
                    float fSin5 = (float) Math.sin(dAtan3);
                    float f15 = z3 ? fFloatValue4 : fFloatValue5;
                    float f16 = z3 ? fFloatValue5 : fFloatValue4;
                    float f17 = (z3 ? fFloatValue3 : fFloatValue2) * f15 * 0.47829f;
                    float f18 = fCos4 * f17;
                    float f19 = f17 * fSin4;
                    float f20 = (z3 ? fFloatValue2 : fFloatValue3) * f16 * 0.47829f;
                    float f21 = fCos5 * f20;
                    float f22 = f20 * fSin5;
                    if (f10 != 0.0f) {
                        if (i2 == 0) {
                            f18 *= f4;
                            f19 *= f4;
                        } else if (d7 == dCeil - 1.0d) {
                            f21 *= f4;
                            f22 *= f4;
                        }
                    }
                    f5 = fCos3;
                    path = path2;
                    path.cubicTo(f13 - f18, f14 - f19, f21 + fCos3, fSin3 + f22, f5, fSin3);
                }
                d6 += (double) f12;
                z3 = !z3;
                i2++;
                f = f5;
                f2 = fSin3;
                f10 = f4;
                f8 = 2.0f;
            }
            PointF pointF = (PointF) txVar.e();
            path.offset(pointF.x, pointF.y);
            path.close();
        } else if (iY != 1) {
            z = true;
        } else {
            int iFloor = (int) Math.floor(((Float) ob2Var4.e()).floatValue());
            double radians2 = Math.toRadians((ob2Var3 != null ? ((Float) ob2Var3.e()).floatValue() : 0.0d) - 90.0d);
            double d9 = iFloor;
            float fFloatValue6 = ((Float) ob2Var2.e()).floatValue() / 100.0f;
            float fFloatValue7 = ((Float) ob2Var.e()).floatValue();
            double d10 = fFloatValue7;
            z = true;
            float fCos6 = (float) (Math.cos(radians2) * d10);
            float fSin6 = (float) (Math.sin(radians2) * d10);
            path.moveTo(fCos6, fSin6);
            double d11 = (float) (6.283185307179586d / d9);
            double dCeil2 = Math.ceil(d9);
            double d12 = radians2 + d11;
            int i3 = 0;
            while (true) {
                double d13 = i3;
                if (d13 >= dCeil2) {
                    break;
                }
                double d14 = dCeil2;
                float fCos7 = (float) (Math.cos(d12) * d10);
                float fSin7 = (float) (Math.sin(d12) * d10);
                if (fFloatValue6 != 0.0f) {
                    i = i3;
                    Path path3 = path;
                    d2 = d10;
                    double dAtan4 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan4);
                    float fSin8 = (float) Math.sin(dAtan4);
                    double dAtan5 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f23 = fFloatValue7 * fFloatValue6 * 0.25f;
                    float f24 = f23 * fCos8;
                    float f25 = f23 * fSin8;
                    float fCos9 = ((float) Math.cos(dAtan5)) * f23;
                    float fSin9 = f23 * ((float) Math.sin(dAtan5));
                    if (d13 == d14 - 1.0d) {
                        Path path4 = this.b;
                        path4.reset();
                        path4.moveTo(fCos6, fSin6);
                        float f26 = fCos6 - f24;
                        float f27 = fSin6 - f25;
                        float f28 = fCos7 + fCos9;
                        float f29 = fSin7 + fSin9;
                        path4.cubicTo(f26, f27, f28, f29, fCos7, fSin7);
                        PathMeasure pathMeasure = this.c;
                        pathMeasure.setPath(path4, false);
                        float length = pathMeasure.getLength() * 0.9999f;
                        float[] fArr = this.d;
                        pathMeasure.getPosTan(length, fArr, null);
                        path = path3;
                        path.cubicTo(f26, f27, f28, f29, fArr[0], fArr[1]);
                        fCos6 = fCos7;
                        fSin6 = fSin7;
                    } else {
                        float f30 = fSin7 + fSin9;
                        path = path3;
                        fSin6 = fSin7;
                        path.cubicTo(fCos6 - f24, fSin6 - f25, fCos7 + fCos9, f30, fCos7, fSin6);
                        fCos6 = fCos7;
                    }
                } else {
                    i = i3;
                    d2 = d10;
                    fCos6 = fCos7;
                    fSin6 = fSin7;
                    if (d13 != d14 - 1.0d) {
                        path.lineTo(fCos6, fSin6);
                    }
                    i3 = i + 1;
                    dCeil2 = d14;
                    d10 = d2;
                }
                d12 += d11;
                i3 = i + 1;
                dCeil2 = d14;
                d10 = d2;
            }
            PointF pointF2 = (PointF) txVar.e();
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.q.a(path);
        this.r = z;
        return path;
    }

    @Override // defpackage.hs0
    public final String getName() {
        return this.e;
    }
}
