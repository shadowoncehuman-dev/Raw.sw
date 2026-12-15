package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ps0 implements pm1, q15, qx, yk3 {
    public final sw a;
    public final RectF b;
    public final ov4 c;
    public final Matrix d;
    public final Path e;
    public final RectF f;
    public final String g;
    public final boolean h;
    public final ArrayList i;
    public final oz3 j;
    public ArrayList k;
    public final ne7 l;

    public ps0(oz3 oz3Var, ux uxVar, String str, boolean z, ArrayList arrayList, db dbVar) {
        this.a = new sw(15, (byte) 0);
        this.b = new RectF();
        this.c = new ov4();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.j = oz3Var;
        this.h = z;
        this.i = arrayList;
        if (dbVar != null) {
            ne7 ne7Var = new ne7(dbVar);
            this.l = ne7Var;
            ne7Var.a(uxVar);
            ne7Var.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hs0 hs0Var = (hs0) arrayList.get(size);
            if (hs0Var instanceof pp2) {
                arrayList2.add((pp2) hs0Var);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((pp2) arrayList2.get(size2)).e(arrayList.listIterator(arrayList.size()));
        }
    }

    public final void a() {
        this.j.invalidateSelf();
    }

    public final void b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            hs0 hs0Var = (hs0) arrayList.get(size2);
            hs0Var.b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(hs0Var);
        }
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        String str = this.g;
        if (!xk3Var.c(i, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            xk3 xk3Var3 = new xk3(xk3Var2);
            xk3Var3.a.add(str);
            if (xk3Var.a(i, str)) {
                xk3 xk3Var4 = new xk3(xk3Var3);
                xk3Var4.b = this;
                arrayList.add(xk3Var4);
            }
            xk3Var2 = xk3Var3;
        }
        if (!xk3Var.d(i, str)) {
            return;
        }
        int iB = xk3Var.b(i, str) + i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                return;
            }
            hs0 hs0Var = (hs0) arrayList2.get(i2);
            if (hs0Var instanceof yk3) {
                ((yk3) hs0Var).c(xk3Var, iB, arrayList, xk3Var2);
            }
            i2++;
        }
    }

    public final void d(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        ne7 ne7Var = this.l;
        if (ne7Var != null) {
            matrix2.preConcat(ne7Var.e());
        }
        RectF rectF2 = this.f;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hs0 hs0Var = (hs0) arrayList.get(size);
            if (hs0Var instanceof pm1) {
                ((pm1) hs0Var).d(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    public final List e() {
        if (this.k == null) {
            this.k = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.i;
                if (i >= arrayList.size()) {
                    break;
                }
                hs0 hs0Var = (hs0) arrayList.get(i);
                if (hs0Var instanceof q15) {
                    this.k.add((q15) hs0Var);
                }
                i++;
            }
        }
        return this.k;
    }

    public final void f(s58 s58Var, Object obj) {
        ne7 ne7Var = this.l;
        if (ne7Var != null) {
            ne7Var.c(s58Var, obj);
        }
    }

    public final Path g() {
        Matrix matrix = this.d;
        matrix.reset();
        ne7 ne7Var = this.l;
        if (ne7Var != null) {
            matrix.set(ne7Var.e());
        }
        Path path = this.e;
        path.reset();
        if (!this.h) {
            ArrayList arrayList = this.i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                hs0 hs0Var = (hs0) arrayList.get(size);
                if (hs0Var instanceof q15) {
                    path.addPath(((q15) hs0Var).g(), matrix);
                }
            }
        }
        return path;
    }

    public final String getName() {
        throw null;
    }

    public final void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        if (this.h) {
            return;
        }
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        ne7 ne7Var = this.l;
        if (ne7Var != null) {
            matrix2.preConcat(ne7Var.e());
            tx txVar = ne7Var.p;
            i = (int) (((((txVar == null ? 100 : ((Integer) txVar.e()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        oz3 oz3Var = this.j;
        boolean z = (oz3Var.R && i() && i != 255) || (jn1Var != null && oz3Var.S && i());
        int i2 = z ? 255 : i;
        ov4 ov4Var = this.c;
        if (z) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            d(rectF, matrix, true);
            sw swVar = this.a;
            swVar.y = i;
            if (jn1Var != null) {
                if (Color.alpha(jn1Var.d) > 0) {
                    swVar.z = jn1Var;
                } else {
                    swVar.z = null;
                }
                jn1Var = null;
            } else {
                swVar.z = null;
            }
            canvas = ov4Var.e(canvas, rectF, swVar);
        } else if (jn1Var != null) {
            jn1 jn1Var2 = new jn1(jn1Var);
            jn1Var2.b(i2);
            jn1Var = jn1Var2;
        }
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof pm1) {
                ((pm1) obj).h(canvas, matrix2, i2, jn1Var);
            }
        }
        if (z) {
            ov4Var.c();
        }
    }

    public final boolean i() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i) instanceof pm1) && (i2 = i2 + 1) >= 2) {
                return true;
            }
            i++;
        }
    }

    public ps0(oz3 oz3Var, ux uxVar, hm6 hm6Var, zy3 zy3Var) {
        db dbVar;
        String str = hm6Var.a;
        boolean z = hm6Var.c;
        List list = hm6Var.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            hs0 hs0VarA = ((ws0) list.get(i2)).a(oz3Var, zy3Var, uxVar);
            if (hs0VarA != null) {
                arrayList.add(hs0VarA);
            }
        }
        while (true) {
            if (i >= list.size()) {
                dbVar = null;
                break;
            }
            ws0 ws0Var = (ws0) list.get(i);
            if (ws0Var instanceof db) {
                dbVar = (db) ws0Var;
                break;
            }
            i++;
        }
        this(oz3Var, uxVar, str, z, arrayList, dbVar);
    }
}
