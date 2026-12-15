package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ty implements qx, zk3, pm1 {
    public final oz3 e;
    public final ux f;
    public final float[] h;
    public final eo3 i;
    public final ob2 j;
    public final tl0 k;
    public final ArrayList l;
    public final ob2 m;
    public nr7 n;
    public tx o;
    public float p;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    public ty(oz3 oz3Var, ux uxVar, Paint.Cap cap, Paint.Join join, float f, xa xaVar, ya yaVar, ArrayList arrayList, ya yaVar2) {
        eo3 eo3Var = new eo3(1, 0);
        this.i = eo3Var;
        this.p = 0.0f;
        this.e = oz3Var;
        this.f = uxVar;
        eo3Var.setStyle(Paint.Style.STROKE);
        eo3Var.setStrokeCap(cap);
        eo3Var.setStrokeJoin(join);
        eo3Var.setStrokeMiter(f);
        this.k = (tl0) xaVar.k0();
        this.j = yaVar.h1();
        if (yaVar2 == null) {
            this.m = null;
        } else {
            this.m = yaVar2.h1();
        }
        this.l = new ArrayList(arrayList.size());
        this.h = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            this.l.add(((ya) arrayList.get(i)).h1());
        }
        uxVar.e(this.k);
        uxVar.e(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            uxVar.e((tx) this.l.get(i2));
        }
        ob2 ob2Var = this.m;
        if (ob2Var != null) {
            uxVar.e(ob2Var);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((tx) this.l.get(i3)).a(this);
        }
        ob2 ob2Var2 = this.m;
        if (ob2Var2 != null) {
            ob2Var2.a(this);
        }
        if (uxVar.l() != null) {
            ob2 ob2VarH1 = ((ya) uxVar.l().y).h1();
            this.o = ob2VarH1;
            ob2VarH1.a(this);
            uxVar.e(this.o);
        }
    }

    public final void a() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050 */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 */
    /* JADX WARN: Code duplicated, block: B:39:0x0062 */
    public final void b(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        sy syVar = null;
        yf7 yf7Var = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            hs0 hs0Var = (hs0) arrayList2.get(size);
            if (hs0Var instanceof yf7) {
                yf7 yf7Var2 = (yf7) hs0Var;
                if (yf7Var2.c == 2) {
                    yf7Var = yf7Var2;
                }
            }
        }
        if (yf7Var != null) {
            yf7Var.c(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.g;
            if (size2 < 0) {
                break;
            }
            hs0 hs0Var2 = (hs0) list2.get(size2);
            if (hs0Var2 instanceof yf7) {
                yf7 yf7Var3 = (yf7) hs0Var2;
                if (yf7Var3.c == 2) {
                    if (syVar != null) {
                        arrayList.add(syVar);
                    }
                    sy syVar2 = new sy(yf7Var3);
                    yf7Var3.c(this);
                    syVar = syVar2;
                } else if (!(hs0Var2 instanceof q15)) {
                    if (syVar == null) {
                        syVar = new sy(yf7Var);
                    }
                    syVar.a.add((q15) hs0Var2);
                }
            } else if (!(hs0Var2 instanceof q15)) {
                if (syVar == null) {
                    syVar = new sy(yf7Var);
                }
                syVar.a.add((q15) hs0Var2);
            }
        }
        if (syVar != null) {
            arrayList.add(syVar);
        }
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
    }

    @Override // defpackage.pm1
    public final void d(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fL = this.j.l() / 2.0f;
                rectF2.set(rectF2.left - fL, rectF2.top - fL, rectF2.right + fL, rectF2.bottom + fL);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
            sy syVar = (sy) arrayList.get(i);
            for (int i2 = 0; i2 < syVar.a.size(); i2++) {
                path.addPath(((q15) syVar.a.get(i2)).g(), matrix);
            }
            i++;
        }
    }

    public void f(s58 s58Var, Object obj) {
        PointF pointF = uz3.a;
        if (obj == 4) {
            this.k.j(s58Var);
            return;
        }
        if (obj == uz3.q) {
            this.j.j(s58Var);
            return;
        }
        ColorFilter colorFilter = uz3.I;
        ux uxVar = this.f;
        if (obj == colorFilter) {
            nr7 nr7Var = this.n;
            if (nr7Var != null) {
                uxVar.o(nr7Var);
            }
            nr7 nr7Var2 = new nr7(s58Var, null);
            this.n = nr7Var2;
            nr7Var2.a(this);
            uxVar.e(this.n);
            return;
        }
        if (obj == uz3.e) {
            tx txVar = this.o;
            if (txVar != null) {
                txVar.j(s58Var);
                return;
            }
            nr7 nr7Var3 = new nr7(s58Var, null);
            this.o = nr7Var3;
            nr7Var3.a(this);
            uxVar.e(this.o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01f0 */
    public void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        int i2;
        float f;
        MaskFilter maskFilter;
        float[] fArr;
        ty tyVar = this;
        float[] fArr2 = (float[]) cr7.e.get();
        boolean z = false;
        fArr2[0] = 0.0f;
        int i3 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        float f2 = 100.0f;
        float fIntValue = ((Integer) tyVar.k.e()).intValue() / 100.0f;
        int iC = le4.c((int) (i * fIntValue));
        eo3 eo3Var = tyVar.i;
        eo3Var.setAlpha(iC);
        eo3Var.setStrokeWidth(tyVar.j.l());
        if (eo3Var.getStrokeWidth() <= 0.0f) {
            return;
        }
        ArrayList arrayList = tyVar.l;
        if (!arrayList.isEmpty()) {
            int i4 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = tyVar.h;
                if (i4 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((tx) arrayList.get(i4)).e()).floatValue();
                fArr[i4] = fFloatValue;
                if (i4 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i4] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i4] = 0.1f;
                }
                i4++;
            }
            ob2 ob2Var = tyVar.m;
            eo3Var.setPathEffect(new DashPathEffect(fArr, ob2Var == null ? 0.0f : ((Float) ob2Var.e()).floatValue()));
        }
        nr7 nr7Var = tyVar.n;
        if (nr7Var != null) {
            eo3Var.setColorFilter((ColorFilter) nr7Var.e());
        }
        tx txVar = tyVar.o;
        if (txVar != null) {
            float fFloatValue2 = ((Float) txVar.e()).floatValue();
            if (fFloatValue2 == 0.0f) {
                eo3Var.setMaskFilter(null);
            } else if (fFloatValue2 != tyVar.p) {
                ux uxVar = tyVar.f;
                if (uxVar.A == fFloatValue2) {
                    maskFilter = uxVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    uxVar.B = blurMaskFilter;
                    uxVar.A = fFloatValue2;
                    maskFilter = blurMaskFilter;
                }
                eo3Var.setMaskFilter(maskFilter);
            }
            tyVar.p = fFloatValue2;
        }
        if (jn1Var != null) {
            jn1Var.a((int) (fIntValue * 255.0f), eo3Var);
        }
        canvas.save();
        canvas.concat(matrix);
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = tyVar.g;
            if (i5 >= arrayList2.size()) {
                canvas.restore();
                return;
            }
            sy syVar = (sy) arrayList2.get(i5);
            yf7 yf7Var = syVar.b;
            ArrayList arrayList3 = syVar.a;
            Path path = tyVar.b;
            if (yf7Var != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i3; size2 >= 0; size2--) {
                    path.addPath(((q15) arrayList3.get(size2)).g());
                }
                float fFloatValue3 = ((Float) yf7Var.d.e()).floatValue() / f2;
                float fFloatValue4 = ((Float) yf7Var.e.e()).floatValue() / f2;
                float fFloatValue5 = ((Float) yf7Var.f.e()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = tyVar.a;
                    pathMeasure.setPath(path, z);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    float f3 = fFloatValue5 * length;
                    float f4 = (fFloatValue3 * length) + f3;
                    float fMin = Math.min((fFloatValue4 * length) + f3, (f4 + length) - 1.0f);
                    int size3 = arrayList3.size() - i3;
                    float f5 = 0.0f;
                    while (size3 >= 0) {
                        int i6 = i3;
                        Path pathG = ((q15) arrayList3.get(size3)).g();
                        Path path2 = tyVar.c;
                        path2.set(pathG);
                        pathMeasure.setPath(path2, z);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f6 = fMin - length;
                            if (f6 >= f5 + length2 || f5 >= f6) {
                                f = f5 + length2;
                                if (f < f4 && f5 <= fMin) {
                                    if (f > fMin || f4 >= f5) {
                                        cr7.a(path2, f4 < f5 ? 0.0f : (f4 - f5) / length2, fMin > f ? 1.0f : (fMin - f5) / length2, 0.0f);
                                        canvas.drawPath(path2, eo3Var);
                                    } else {
                                        canvas.drawPath(path2, eo3Var);
                                    }
                                }
                            } else {
                                cr7.a(path2, f4 > length ? (f4 - length) / length2 : 0.0f, Math.min(f6 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, eo3Var);
                            }
                        } else {
                            f = f5 + length2;
                            if (f < f4) {
                            }
                        }
                        f5 += length2;
                        size3--;
                        tyVar = this;
                        i3 = i6;
                        z = false;
                    }
                } else {
                    canvas.drawPath(path, eo3Var);
                }
                i2 = i3;
            } else {
                i2 = i3;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((q15) arrayList3.get(size4)).g());
                }
                canvas.drawPath(path, eo3Var);
            }
            i5++;
            tyVar = this;
            i3 = i2;
            z = false;
            f2 = 100.0f;
        }
    }
}
