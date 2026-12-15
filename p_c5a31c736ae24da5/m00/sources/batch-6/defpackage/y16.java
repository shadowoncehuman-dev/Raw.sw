package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y16 implements pm1, q15, pp2, qx, zk3 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final oz3 c;
    public final ux d;
    public final String e;
    public final boolean f;
    public final ob2 g;
    public final ob2 h;
    public final ne7 i;
    public ps0 j;

    public y16(oz3 oz3Var, ux uxVar, ow5 ow5Var) {
        this.c = oz3Var;
        this.d = uxVar;
        this.e = ow5Var.b;
        this.f = ow5Var.d;
        ob2 ob2VarK0 = ow5Var.c.k0();
        this.g = ob2VarK0;
        uxVar.e(ob2VarK0);
        ob2VarK0.a(this);
        ob2 ob2VarK1 = ((ya) ow5Var.e).k0();
        this.h = ob2VarK1;
        uxVar.e(ob2VarK1);
        ob2VarK1.a(this);
        db dbVar = (db) ow5Var.f;
        dbVar.getClass();
        ne7 ne7Var = new ne7(dbVar);
        this.i = ne7Var;
        ne7Var.a(uxVar);
        ne7Var.b(this);
    }

    public final void a() {
        this.c.invalidateSelf();
    }

    public final void b(List list, List list2) {
        this.j.b(list, list2);
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
        for (int i2 = 0; i2 < this.j.i.size(); i2++) {
            hs0 hs0Var = (hs0) this.j.i.get(i2);
            if (hs0Var instanceof zk3) {
                le4.g(xk3Var, i, arrayList, xk3Var2, (zk3) hs0Var);
            }
        }
    }

    public final void d(RectF rectF, Matrix matrix, boolean z) {
        this.j.d(rectF, matrix, z);
    }

    public final void e(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((hs0) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new ps0(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    public final void f(s58 s58Var, Object obj) {
        if (this.i.c(s58Var, obj)) {
            return;
        }
        if (obj == uz3.s) {
            this.g.j(s58Var);
        } else if (obj == uz3.t) {
            this.h.j(s58Var);
        }
    }

    public final Path g() {
        Path pathG = this.j.g();
        Path path = this.b;
        path.reset();
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            Matrix matrixF = this.i.f(i + fFloatValue2);
            Matrix matrix = this.a;
            matrix.set(matrixF);
            path.addPath(pathG, matrix);
        }
        return path;
    }

    public final String getName() {
        return this.e;
    }

    public final void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        ne7 ne7Var = this.i;
        float fFloatValue3 = ((Float) ne7Var.v.e()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) ne7Var.w.e()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            Matrix matrix2 = this.a;
            matrix2.set(matrix);
            float f = i2;
            matrix2.preConcat(ne7Var.f(f + fFloatValue2));
            this.j.h(canvas, matrix2, (int) (le4.f(fFloatValue3, fFloatValue4, f / fFloatValue) * i), jn1Var);
        }
    }
}
