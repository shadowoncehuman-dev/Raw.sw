package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q94 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public Object k;
    public Object l;

    public q94() {
        this.b = new qz3[4];
        this.c = new Matrix[4];
        this.d = new Matrix[4];
        this.e = new PointF();
        this.f = new Path();
        this.g = new Path();
        this.h = new qz3();
        this.i = new float[2];
        this.j = new float[2];
        this.k = new Path();
        this.l = new Path();
        this.a = true;
        for (int i = 0; i < 4; i++) {
            ((qz3[]) this.b)[i] = new qz3();
            ((Matrix[]) this.c)[i] = new Matrix();
            ((Matrix[]) this.d)[i] = new Matrix();
        }
    }

    public kb7 a(int i, ArrayList arrayList, cp6 cp6Var) {
        ArrayList arrayList2 = (ArrayList) this.c;
        if (!arrayList.isEmpty()) {
            this.k = cp6Var;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                p94 p94Var = (p94) arrayList.get(i2 - i);
                if (i2 > 0) {
                    p94 p94Var2 = (p94) arrayList2.get(i2 - 1);
                    p94Var.d = ((kf2) p94Var2.a.L).e.o() + p94Var2.d;
                    p94Var.e = false;
                    p94Var.c.clear();
                } else {
                    p94Var.d = 0;
                    p94Var.e = false;
                    p94Var.c.clear();
                }
                int iO = ((kf2) p94Var.a.L).e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((p94) arrayList2.get(i3)).d += iO;
                }
                arrayList2.add(i2, p94Var);
                ((HashMap) this.e).put(p94Var.b, p94Var);
                if (this.a) {
                    g(p94Var);
                    if (((IdentityHashMap) this.d).isEmpty()) {
                        ((HashSet) this.h).add(p94Var);
                    } else {
                        o94 o94Var = (o94) ((HashMap) this.f).get(p94Var);
                        if (o94Var != null) {
                            ((xx) o94Var.a).l(o94Var.b);
                        }
                    }
                }
            }
        }
        return c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(am6 am6Var, float[] fArr, float f, RectF rectF, no2 no2Var, Path path) {
        int i;
        char c;
        lp1 lp1Var;
        no2 no2Var2;
        char c2;
        av0 eh0Var;
        un2 un2Var;
        no2 no2Var3 = no2Var;
        Matrix[] matrixArr = (Matrix[]) this.d;
        float[] fArr2 = (float[]) this.i;
        qz3[] qz3VarArr = (qz3[]) this.b;
        Matrix[] matrixArr2 = (Matrix[]) this.c;
        path.rewind();
        Path path2 = (Path) this.f;
        path2.rewind();
        Path path3 = (Path) this.g;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            c = 0;
            if (i2 >= 4) {
                break;
            }
            PointF pointF = (PointF) this.e;
            if (fArr != null) {
                eh0Var = new eh0(fArr[i2]);
            } else if (i2 == 1) {
                eh0Var = am6Var.g;
            } else if (i2 != 2) {
                eh0Var = i2 != 3 ? am6Var.f : am6Var.e;
            } else {
                eh0Var = am6Var.h;
            }
            if (i2 == 1) {
                un2Var = am6Var.c;
            } else if (i2 != 2) {
                un2Var = i2 != 3 ? am6Var.b : am6Var.a;
            } else {
                un2Var = am6Var.d;
            }
            qz3 qz3Var = qz3VarArr[i2];
            un2Var.getClass();
            Matrix[] matrixArr3 = matrixArr;
            un2Var.r(qz3Var, f, eh0Var.a(rectF));
            int i3 = i2 + 1;
            float f2 = (i3 % 4) * 90;
            matrixArr2[i2].reset();
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            qz3 qz3Var2 = qz3VarArr[i2];
            fArr2[0] = qz3Var2.b;
            fArr2[1] = qz3Var2.c;
            matrixArr2[i2].mapPoints(fArr2);
            matrixArr3[i2].reset();
            matrixArr3[i2].setTranslate(fArr2[0], fArr2[1]);
            matrixArr3[i2].preRotate(f2);
            i2 = i3;
            matrixArr = matrixArr3;
        }
        Matrix[] matrixArr4 = matrixArr;
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            qz3 qz3Var3 = qz3VarArr[i4];
            qz3Var3.getClass();
            fArr2[c] = 0.0f;
            fArr2[1] = qz3Var3.a;
            matrixArr2[i4].mapPoints(fArr2);
            if (i4 == 0) {
                path.moveTo(fArr2[c], fArr2[1]);
            } else {
                path.lineTo(fArr2[c], fArr2[1]);
            }
            qz3VarArr[i4].b(matrixArr2[i4], path);
            if (no2Var3 != null) {
                qz3 qz3Var4 = qz3VarArr[i4];
                Matrix matrix = matrixArr2[i4];
                m34 m34Var = (m34) no2Var3.x;
                BitSet bitSet = m34Var.B;
                qz3Var4.getClass();
                bitSet.set(i4, (boolean) c);
                rm6[] rm6VarArr = m34Var.z;
                qz3Var4.a(qz3Var4.e);
                rm6VarArr[i4] = new lm6(new ArrayList((ArrayList) qz3Var4.g), new Matrix(matrix));
            }
            Path path4 = (Path) this.k;
            qz3 qz3Var5 = (qz3) this.h;
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            qz3 qz3Var6 = qz3VarArr[i4];
            fArr2[0] = qz3Var6.b;
            fArr2[1] = qz3Var6.c;
            matrixArr2[i4].mapPoints(fArr2);
            float[] fArr3 = (float[]) this.j;
            qz3 qz3Var7 = qz3VarArr[i6];
            qz3Var7.getClass();
            fArr3[0] = 0.0f;
            fArr3[1] = qz3Var7.a;
            matrixArr2[i6].mapPoints(fArr3);
            qz3[] qz3VarArr2 = qz3VarArr;
            Matrix[] matrixArr5 = matrixArr2;
            float fMax = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, 0.0f);
            qz3 qz3Var8 = qz3VarArr2[i4];
            fArr2[0] = qz3Var8.b;
            fArr2[1] = qz3Var8.c;
            matrixArr5[i4].mapPoints(fArr2);
            if (i4 == 1 || i4 == 3) {
                Math.abs(rectF.centerX() - fArr2[0]);
            } else {
                Math.abs(rectF.centerY() - fArr2[1]);
            }
            qz3Var5.d(0.0f, 270.0f, 0.0f);
            if (i4 == 1) {
                lp1Var = am6Var.k;
            } else if (i4 != 2) {
                lp1Var = i4 != 3 ? am6Var.j : am6Var.i;
            } else {
                lp1Var = am6Var.l;
            }
            lp1Var.getClass();
            qz3Var5.c(fMax, 0.0f);
            path4.reset();
            qz3Var5.b(matrixArr4[i4], path4);
            if (this.a && (f(path4, i4) || f(path4, i6))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr2[0] = 0.0f;
                fArr2[1] = qz3Var5.a;
                matrixArr4[i4].mapPoints(fArr2);
                path2.moveTo(fArr2[0], fArr2[1]);
                qz3Var5.b(matrixArr4[i4], path2);
            } else {
                qz3Var5.b(matrixArr4[i4], path);
            }
            if (no2Var != null) {
                Matrix matrix2 = matrixArr4[i4];
                no2Var2 = no2Var;
                m34 m34Var2 = (m34) no2Var2.x;
                c2 = 0;
                m34Var2.B.set(i4 + 4, false);
                rm6[] rm6VarArr2 = m34Var2.A;
                qz3Var5.a(qz3Var5.e);
                rm6VarArr2[i4] = new lm6(new ArrayList((ArrayList) qz3Var5.g), new Matrix(matrix2));
            } else {
                no2Var2 = no2Var;
                c2 = 0;
            }
            c = c2;
            no2Var3 = no2Var2;
            i4 = i5;
            qz3VarArr = qz3VarArr2;
            matrixArr2 = matrixArr5;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public kb7 c() {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            return kb7.a;
        }
        int iO = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            p94 p94Var = (p94) arrayList.get(i);
            p94Var.d = iO;
            iO += ((kf2) p94Var.a.L).e.o();
        }
        return new r75(arrayList, (cp6) this.k);
    }

    public void d() {
        Iterator it = ((HashSet) this.h).iterator();
        while (it.hasNext()) {
            p94 p94Var = (p94) it.next();
            if (p94Var.c.isEmpty()) {
                o94 o94Var = (o94) ((HashMap) this.f).get(p94Var);
                if (o94Var != null) {
                    ((xx) o94Var.a).l(o94Var.b);
                }
                it.remove();
            }
        }
    }

    public void e(p94 p94Var) {
        if (p94Var.e && p94Var.c.isEmpty()) {
            o94 o94Var = (o94) ((HashMap) this.f).remove(p94Var);
            o94Var.getClass();
            n94 n94Var = o94Var.c;
            xx xxVar = (xx) o94Var.a;
            xxVar.t(o94Var.b);
            xxVar.x(n94Var);
            xxVar.v(n94Var);
            ((HashSet) this.h).remove(p94Var);
        }
    }

    public boolean f(Path path, int i) {
        Path path2 = (Path) this.l;
        path2.reset();
        ((qz3[]) this.b)[i].b(((Matrix[]) this.c)[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    public void g(p94 p94Var) {
        f24 f24Var = p94Var.a;
        i94 i94Var = new i94(this);
        n94 n94Var = new n94(this, p94Var);
        ((HashMap) this.f).put(p94Var, new o94(f24Var, i94Var, n94Var));
        String str = sq7.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        f24Var.getClass();
        qi2 qi2Var = ((xx) f24Var).z;
        qi2Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) qi2Var.A;
        f94 f94Var = new f94();
        f94Var.a = handler;
        f94Var.b = n94Var;
        copyOnWriteArrayList.add(f94Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        Handler handler2 = new Handler(looperMyLooper2, null);
        wm1 wm1Var = ((xx) f24Var).A;
        wm1Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = wm1Var.c;
        vm1 vm1Var = new vm1();
        vm1Var.a = handler2;
        vm1Var.b = n94Var;
        copyOnWriteArrayList2.add(vm1Var);
        f24Var.q(i94Var, (h71) this.l, (g75) this.b);
    }

    public void h(k64 k64Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.d;
        p94 p94Var = (p94) identityHashMap.remove(k64Var);
        p94Var.getClass();
        p94Var.a.i(k64Var);
        p94Var.c.remove(((c24) k64Var).x);
        if (!identityHashMap.isEmpty()) {
            d();
        }
        e(p94Var);
    }

    public void i(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            p94 p94Var = (p94) arrayList.remove(i3);
            ((HashMap) this.e).remove(p94Var.b);
            int i4 = -((kf2) p94Var.a.L).e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((p94) arrayList.get(i5)).d += i4;
            }
            p94Var.e = true;
            if (this.a) {
                e(p94Var);
            }
        }
    }

    public q94(ey1 ey1Var, y61 y61Var, p57 p57Var, g75 g75Var) {
        this.b = g75Var;
        this.g = ey1Var;
        this.k = new cp6();
        this.d = new IdentityHashMap();
        this.e = new HashMap();
        this.c = new ArrayList();
        this.i = y61Var;
        this.j = p57Var;
        this.f = new HashMap();
        this.h = new HashSet();
    }
}
