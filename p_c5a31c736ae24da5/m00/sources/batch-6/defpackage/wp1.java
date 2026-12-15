package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wp1 implements q15, qx, zk3 {
    public final String b;
    public final oz3 c;
    public final hp2 d;
    public final tx e;
    public final xg0 f;
    public boolean h;
    public final Path a = new Path();
    public final za g = new za(1);

    public wp1(oz3 oz3Var, ux uxVar, xg0 xg0Var) {
        this.b = xg0Var.a;
        this.c = oz3Var;
        tx txVarK0 = xg0Var.c.k0();
        this.d = (hp2) txVarK0;
        tx txVarK1 = xg0Var.b.k0();
        this.e = txVarK1;
        this.f = xg0Var;
        uxVar.e(txVarK0);
        uxVar.e(txVarK1);
        txVarK0.a(this);
        txVarK1.a(this);
    }

    public final void a() {
        this.h = false;
        this.c.invalidateSelf();
    }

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
                    this.g.x.add(yf7Var);
                    yf7Var.c(this);
                }
            }
            i++;
        }
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
    }

    public final void f(s58 s58Var, Object obj) {
        if (obj == uz3.f) {
            this.d.j(s58Var);
        } else if (obj == uz3.i) {
            this.e.j(s58Var);
        }
    }

    public final Path g() {
        boolean z = this.h;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        xg0 xg0Var = this.f;
        if (xg0Var.e) {
            this.h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = f2 * 0.55228f;
        path.reset();
        if (xg0Var.d) {
            float f5 = -f2;
            path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            path.cubicTo(f10, f2, f, f9, f, 0.0f);
            path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            path.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.e.e();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.g.a(path);
        this.h = true;
        return path;
    }

    public final String getName() {
        return this.b;
    }
}
