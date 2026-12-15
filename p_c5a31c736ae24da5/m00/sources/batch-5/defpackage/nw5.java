package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nw5 implements qx, zk3, q15 {
    public final String c;
    public final boolean d;
    public final oz3 e;
    public final tx f;
    public final tx g;
    public final ob2 h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final za i = new za(1);
    public tx j = null;

    public nw5(oz3 oz3Var, ux uxVar, ow5 ow5Var) {
        this.c = ow5Var.b;
        this.d = ow5Var.d;
        this.e = oz3Var;
        tx txVarK0 = ow5Var.e.k0();
        this.f = txVarK0;
        tx txVarK1 = ((fb) ow5Var.f).k0();
        this.g = txVarK1;
        ob2 ob2VarH1 = ow5Var.c.h1();
        this.h = ob2VarH1;
        uxVar.e(txVarK0);
        uxVar.e(txVarK1);
        uxVar.e(ob2VarH1);
        txVarK0.a(this);
        txVarK1.a(this);
        ob2VarH1.a(this);
    }

    public final void a() {
        this.k = false;
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027 */
    /* JADX WARN: Code duplicated, block: B:12:0x002b */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 */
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
                    this.i.x.add(yf7Var);
                    yf7Var.c(this);
                } else if (hs0Var instanceof c76) {
                    this.j = ((c76) hs0Var).b;
                }
            } else if (hs0Var instanceof c76) {
                this.j = ((c76) hs0Var).b;
            }
            i++;
        }
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
    }

    public final void f(s58 s58Var, Object obj) {
        if (obj == uz3.g) {
            this.g.j(s58Var);
        } else if (obj == uz3.i) {
            this.f.j(s58Var);
        } else if (obj == uz3.h) {
            this.h.j(s58Var);
        }
    }

    public final Path g() {
        tx txVar;
        boolean z = this.k;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.k = true;
            return path;
        }
        PointF pointF = (PointF) this.g.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        ob2 ob2Var = this.h;
        float fL = ob2Var == null ? 0.0f : ob2Var.l();
        if (fL == 0.0f && (txVar = this.j) != null) {
            fL = Math.min(((Float) txVar.e()).floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fL > fMin) {
            fL = fMin;
        }
        PointF pointF2 = (PointF) this.f.e();
        path.moveTo(pointF2.x + f, (pointF2.y - f2) + fL);
        path.lineTo(pointF2.x + f, (pointF2.y + f2) - fL);
        RectF rectF = this.b;
        if (fL > 0.0f) {
            float f3 = pointF2.x + f;
            float f4 = fL * 2.0f;
            float f5 = pointF2.y + f2;
            rectF.set(f3 - f4, f5 - f4, f3, f5);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x - f) + fL, pointF2.y + f2);
        if (fL > 0.0f) {
            float f6 = pointF2.x - f;
            float f7 = pointF2.y + f2;
            float f8 = fL * 2.0f;
            rectF.set(f6, f7 - f8, f8 + f6, f7);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f, (pointF2.y - f2) + fL);
        if (fL > 0.0f) {
            float f9 = pointF2.x - f;
            float f10 = pointF2.y - f2;
            float f11 = fL * 2.0f;
            rectF.set(f9, f10, f9 + f11, f11 + f10);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f) - fL, pointF2.y - f2);
        if (fL > 0.0f) {
            float f12 = pointF2.x + f;
            float f13 = fL * 2.0f;
            float f14 = pointF2.y - f2;
            rectF.set(f12 - f13, f14, f12, f13 + f14);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.i.a(path);
        this.k = true;
        return path;
    }

    public final String getName() {
        return this.c;
    }
}
