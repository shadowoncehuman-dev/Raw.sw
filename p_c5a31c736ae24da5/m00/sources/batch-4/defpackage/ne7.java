package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ne7 {
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public tx l;
    public tx m;
    public tx n;
    public tx o;
    public tx p;
    public ob2 q;
    public ob2 r;
    public ob2 s;
    public ob2 t;
    public ob2 u;
    public tx v;
    public tx w;
    public final boolean x;
    public final Matrix a = new Matrix();
    public float f = Float.NaN;
    public float g = Float.NaN;
    public float h = Float.NaN;
    public float i = 1.0f;
    public float j = 1.0f;
    public boolean k = true;

    public ne7(db dbVar) {
        za zaVar = dbVar.a;
        this.l = zaVar == null ? null : zaVar.k0();
        fb fbVar = dbVar.b;
        this.m = fbVar == null ? null : fbVar.k0();
        xa xaVar = dbVar.c;
        this.n = xaVar == null ? null : xaVar.k0();
        ya yaVar = dbVar.d;
        this.o = yaVar == null ? null : yaVar.h1();
        ya yaVar2 = dbVar.f;
        this.q = yaVar2 == null ? null : yaVar2.h1();
        this.x = dbVar.m;
        ya yaVar3 = dbVar.h;
        this.s = yaVar3 == null ? null : yaVar3.h1();
        ya yaVar4 = dbVar.i;
        this.t = yaVar4 == null ? null : yaVar4.h1();
        ya yaVar5 = dbVar.j;
        this.u = yaVar5 == null ? null : yaVar5.h1();
        if (this.q != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        ya yaVar6 = dbVar.g;
        this.r = yaVar6 == null ? null : yaVar6.h1();
        xa xaVar2 = dbVar.e;
        if (xaVar2 != null) {
            this.p = xaVar2.k0();
        }
        ya yaVar7 = dbVar.k;
        if (yaVar7 != null) {
            this.v = yaVar7.h1();
        } else {
            this.v = null;
        }
        ya yaVar8 = dbVar.l;
        if (yaVar8 != null) {
            this.w = yaVar8.h1();
        } else {
            this.w = null;
        }
    }

    public final void a(ux uxVar) {
        uxVar.e(this.p);
        uxVar.e(this.v);
        uxVar.e(this.w);
        uxVar.e(this.l);
        uxVar.e(this.m);
        uxVar.e(this.n);
        uxVar.e(this.o);
        uxVar.e(this.q);
        uxVar.e(this.r);
        uxVar.e(this.s);
        uxVar.e(this.t);
        uxVar.e(this.u);
    }

    public final void b(qx qxVar) {
        tx txVar = this.p;
        if (txVar != null) {
            txVar.a(qxVar);
        }
        tx txVar2 = this.v;
        if (txVar2 != null) {
            txVar2.a(qxVar);
        }
        tx txVar3 = this.w;
        if (txVar3 != null) {
            txVar3.a(qxVar);
        }
        tx txVar4 = this.l;
        if (txVar4 != null) {
            txVar4.a(qxVar);
        }
        tx txVar5 = this.m;
        if (txVar5 != null) {
            txVar5.a(qxVar);
        }
        tx txVar6 = this.n;
        if (txVar6 != null) {
            txVar6.a(qxVar);
        }
        tx txVar7 = this.o;
        if (txVar7 != null) {
            txVar7.a(qxVar);
        }
        ob2 ob2Var = this.q;
        if (ob2Var != null) {
            ob2Var.a(qxVar);
        }
        ob2 ob2Var2 = this.r;
        if (ob2Var2 != null) {
            ob2Var2.a(qxVar);
        }
        ob2 ob2Var3 = this.s;
        if (ob2Var3 != null) {
            ob2Var3.a(qxVar);
            this.s.a(new me7(0, this));
        }
        ob2 ob2Var4 = this.t;
        if (ob2Var4 != null) {
            ob2Var4.a(qxVar);
            this.t.a(new me7(1, this));
        }
        ob2 ob2Var5 = this.u;
        if (ob2Var5 != null) {
            ob2Var5.a(qxVar);
            this.u.a(new me7(2, this));
        }
    }

    public final boolean c(s58 s58Var, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == uz3.a) {
            tx txVar = this.l;
            if (txVar == null) {
                this.l = new nr7(s58Var, new PointF());
                return true;
            }
            txVar.j(s58Var);
            return true;
        }
        if (obj == uz3.b) {
            tx txVar2 = this.m;
            if (txVar2 == null) {
                this.m = new nr7(s58Var, new PointF());
                return true;
            }
            txVar2.j(s58Var);
            return true;
        }
        if (obj == uz3.c) {
            tx txVar3 = this.m;
            if (txVar3 instanceof hv6) {
                ((hv6) txVar3).m = s58Var;
                return true;
            }
        }
        if (obj == uz3.d) {
            tx txVar4 = this.m;
            if (txVar4 instanceof hv6) {
                ((hv6) txVar4).n = s58Var;
                return true;
            }
        }
        if (obj == uz3.j) {
            tx txVar5 = this.n;
            if (txVar5 == null) {
                this.n = new nr7(s58Var, new ld6());
                return true;
            }
            txVar5.j(s58Var);
            return true;
        }
        if (obj == uz3.k) {
            tx txVar6 = this.o;
            if (txVar6 == null) {
                this.o = new nr7(s58Var, fValueOf2);
                return true;
            }
            txVar6.j(s58Var);
            return true;
        }
        if (obj == 3) {
            tx txVar7 = this.p;
            if (txVar7 == null) {
                this.p = new nr7(s58Var, 100);
                return true;
            }
            txVar7.j(s58Var);
            return true;
        }
        if (obj == uz3.A) {
            tx txVar8 = this.v;
            if (txVar8 == null) {
                this.v = new nr7(s58Var, fValueOf);
                return true;
            }
            txVar8.j(s58Var);
            return true;
        }
        if (obj == uz3.B) {
            tx txVar9 = this.w;
            if (txVar9 == null) {
                this.w = new nr7(s58Var, fValueOf);
                return true;
            }
            txVar9.j(s58Var);
            return true;
        }
        if (obj == uz3.o) {
            if (this.q == null) {
                this.q = new ob2(Collections.singletonList(new gl3(fValueOf2)));
            }
            this.q.j(s58Var);
            return true;
        }
        if (obj == uz3.p) {
            if (this.r == null) {
                this.r = new ob2(Collections.singletonList(new gl3(fValueOf2)));
            }
            this.r.j(s58Var);
            return true;
        }
        if (obj == uz3.l) {
            if (this.s == null) {
                this.s = new ob2(Collections.singletonList(new gl3(fValueOf2)));
            }
            this.s.j(s58Var);
            return true;
        }
        if (obj == uz3.m) {
            if (this.t == null) {
                this.t = new ob2(Collections.singletonList(new gl3(fValueOf2)));
            }
            this.t.j(s58Var);
            return true;
        }
        if (obj != uz3.n) {
            return false;
        }
        if (this.u == null) {
            this.u = new ob2(Collections.singletonList(new gl3(fValueOf2)));
        }
        this.u.j(s58Var);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public final Matrix e() {
        ob2 ob2Var;
        ob2 ob2Var2;
        PointF pointF;
        ld6 ld6Var;
        PointF pointF2;
        Matrix matrix = this.a;
        matrix.reset();
        ob2 ob2Var3 = this.s;
        if ((ob2Var3 == null || ob2Var3.l() == 0.0f) && (((ob2Var = this.t) == null || ob2Var.l() == 0.0f) && ((ob2Var2 = this.u) == null || ob2Var2.l() == 0.0f))) {
            tx txVar = this.m;
            if (txVar != null && (pointF2 = (PointF) txVar.e()) != null) {
                float f = pointF2.x;
                if (f != 0.0f || pointF2.y != 0.0f) {
                    matrix.preTranslate(f, pointF2.y);
                }
            }
            if (!this.x) {
                tx txVar2 = this.o;
                if (txVar2 != null) {
                    float fFloatValue = txVar2 instanceof nr7 ? ((Float) txVar2.e()).floatValue() : ((ob2) txVar2).l();
                    if (fFloatValue != 0.0f) {
                        matrix.preRotate(fFloatValue);
                    }
                }
            } else if (txVar != null) {
                float f2 = txVar.d;
                PointF pointF3 = (PointF) txVar.e();
                float f3 = pointF3.x;
                float f4 = pointF3.y;
                txVar.i(1.0E-4f + f2);
                PointF pointF4 = (PointF) txVar.e();
                txVar.i(f2);
                matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f4, pointF4.x - f3)));
            }
            ob2 ob2Var4 = this.q;
            if (ob2Var4 != null) {
                ob2 ob2Var5 = this.r;
                float fCos = ob2Var5 == null ? 0.0f : (float) Math.cos(Math.toRadians((-ob2Var5.l()) + 90.0f));
                ob2 ob2Var6 = this.r;
                float fSin = ob2Var6 == null ? 1.0f : (float) Math.sin(Math.toRadians((-ob2Var6.l()) + 90.0f));
                float fTan = (float) Math.tan(Math.toRadians(ob2Var4.l()));
                d();
                float[] fArr = this.e;
                fArr[0] = fCos;
                fArr[1] = fSin;
                float f5 = -fSin;
                fArr[3] = f5;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix2 = this.b;
                matrix2.setValues(fArr);
                d();
                fArr[0] = 1.0f;
                fArr[3] = fTan;
                fArr[4] = 1.0f;
                fArr[8] = 1.0f;
                Matrix matrix3 = this.c;
                matrix3.setValues(fArr);
                d();
                fArr[0] = fCos;
                fArr[1] = f5;
                fArr[3] = fSin;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix4 = this.d;
                matrix4.setValues(fArr);
                matrix3.preConcat(matrix2);
                matrix4.preConcat(matrix3);
                matrix.preConcat(matrix4);
            }
            tx txVar3 = this.n;
            if (txVar3 != null && (ld6Var = (ld6) txVar3.e()) != null) {
                float f6 = ld6Var.a;
                if (f6 != 1.0f || ld6Var.b != 1.0f) {
                    matrix.preScale(f6, ld6Var.b);
                }
            }
            tx txVar4 = this.l;
            if (txVar4 != null && (pointF = (PointF) txVar4.e()) != null) {
                float f7 = pointF.x;
                if (f7 != 0.0f || pointF.y != 0.0f) {
                    matrix.preTranslate(-f7, -pointF.y);
                }
            }
        } else {
            ob2 ob2Var7 = this.s;
            float fL = ob2Var7 != null ? ob2Var7.l() : 0.0f;
            ob2 ob2Var8 = this.t;
            float fL2 = ob2Var8 != null ? ob2Var8.l() : 0.0f;
            ob2 ob2Var9 = this.u;
            float fL3 = ob2Var9 != null ? ob2Var9.l() : 0.0f;
            if (this.k || fL != this.f || fL2 != this.g || fL3 != this.h) {
                this.f = fL;
                this.g = fL2;
                this.h = fL3;
                if (fL != 0.0f) {
                    this.i = (float) Math.cos(Math.toRadians(fL));
                } else {
                    this.i = 1.0f;
                }
                if (fL2 != 0.0f) {
                    this.j = (float) Math.cos(Math.toRadians(fL2));
                } else {
                    this.j = 1.0f;
                }
                this.k = false;
            }
            tx txVar5 = this.l;
            PointF pointF5 = txVar5 == null ? null : (PointF) txVar5.e();
            tx txVar6 = this.m;
            PointF pointF6 = txVar6 == null ? null : (PointF) txVar6.e();
            tx txVar7 = this.n;
            ld6 ld6Var2 = txVar7 != null ? (ld6) txVar7.e() : null;
            float f8 = ld6Var2 != null ? ld6Var2.a : 1.0f;
            float f9 = ld6Var2 != null ? ld6Var2.b : 1.0f;
            float f10 = this.i;
            float f11 = this.j;
            matrix.reset();
            if (pointF6 != null) {
                float f12 = pointF6.x;
                if (f12 != 0.0f || pointF6.y != 0.0f) {
                    matrix.preTranslate(f12, pointF6.y);
                }
            }
            if (fL3 != 0.0f) {
                matrix.preRotate(fL3);
            }
            if (fL2 != 0.0f) {
                matrix.preScale(f11, 1.0f);
            }
            if (fL != 0.0f) {
                matrix.preScale(1.0f, f10);
            }
            if (f8 != 1.0f || f9 != 1.0f) {
                matrix.preScale(f8, f9);
            }
            if (pointF5 != null) {
                float f13 = pointF5.x;
                if (f13 != 0.0f || pointF5.y != 0.0f) {
                    matrix.preTranslate(-f13, -pointF5.y);
                    return matrix;
                }
            }
        }
        return matrix;
    }

    public final Matrix f(float f) {
        tx txVar = this.m;
        PointF pointF = txVar == null ? null : (PointF) txVar.e();
        tx txVar2 = this.n;
        ld6 ld6Var = txVar2 == null ? null : (ld6) txVar2.e();
        tx txVar3 = this.l;
        PointF pointF2 = txVar3 != null ? (PointF) txVar3.e() : null;
        Matrix matrix = this.a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        ob2 ob2Var = this.s;
        float fL = ob2Var != null ? ob2Var.l() * f : 0.0f;
        ob2 ob2Var2 = this.t;
        float fL2 = ob2Var2 != null ? ob2Var2.l() * f : 0.0f;
        ob2 ob2Var3 = this.u;
        float fL3 = ob2Var3 != null ? ob2Var3.l() * f : 0.0f;
        if (fL == 0.0f && fL2 == 0.0f && fL3 == 0.0f) {
            tx txVar4 = this.o;
            if (txVar4 != null) {
                matrix.preRotate(((Float) txVar4.e()).floatValue() * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
        } else {
            float fCos = fL != 0.0f ? (float) Math.cos(Math.toRadians(fL)) : 1.0f;
            float fCos2 = fL2 != 0.0f ? (float) Math.cos(Math.toRadians(fL2)) : 1.0f;
            if (fL3 != 0.0f) {
                matrix.preRotate(fL3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
            if (fL2 != 0.0f) {
                matrix.preScale(fCos2, 1.0f);
            }
            if (fL != 0.0f) {
                matrix.preScale(1.0f, fCos);
            }
        }
        if (ld6Var != null) {
            double d = f;
            matrix.preScale((float) Math.pow(ld6Var.a, d), (float) Math.pow(ld6Var.b, d));
        }
        return matrix;
    }
}
