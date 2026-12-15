package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m82 implements pm1, qx, zk3 {
    public final Path a;
    public final eo3 b;
    public final ux c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final tl0 g;
    public final tl0 h;
    public nr7 i;
    public final oz3 j;
    public tx k;
    public float l;

    public m82(oz3 oz3Var, ux uxVar, fm6 fm6Var) {
        Path path = new Path();
        this.a = path;
        this.b = new eo3(1, 0);
        this.f = new ArrayList();
        this.c = uxVar;
        String str = fm6Var.c;
        xa xaVar = fm6Var.e;
        xa xaVar2 = fm6Var.d;
        this.d = str;
        this.e = fm6Var.f;
        this.j = oz3Var;
        if (uxVar.l() != null) {
            ob2 ob2VarH1 = ((ya) uxVar.l().y).h1();
            this.k = ob2VarH1;
            ob2VarH1.a(this);
            uxVar.e(this.k);
        }
        if (xaVar2 == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(fm6Var.b);
        tx txVarK0 = xaVar2.k0();
        this.g = (tl0) txVarK0;
        txVarK0.a(this);
        uxVar.e(txVarK0);
        tx txVarK1 = xaVar.k0();
        this.h = (tl0) txVarK1;
        txVarK1.a(this);
        uxVar.e(txVarK1);
    }

    public final void a() {
        this.j.invalidateSelf();
    }

    public final void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            hs0 hs0Var = (hs0) list2.get(i);
            if (hs0Var instanceof q15) {
                this.f.add((q15) hs0Var);
            }
        }
    }

    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
    }

    @Override // defpackage.pm1
    public final void d(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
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

    public final void f(s58 s58Var, Object obj) {
        PointF pointF = uz3.a;
        if (obj == 1) {
            this.g.j(s58Var);
            return;
        }
        if (obj == 4) {
            this.h.j(s58Var);
            return;
        }
        ColorFilter colorFilter = uz3.I;
        ux uxVar = this.c;
        if (obj == colorFilter) {
            nr7 nr7Var = this.i;
            if (nr7Var != null) {
                uxVar.o(nr7Var);
            }
            nr7 nr7Var2 = new nr7(s58Var, null);
            this.i = nr7Var2;
            nr7Var2.a(this);
            uxVar.e(this.i);
            return;
        }
        if (obj == uz3.e) {
            tx txVar = this.k;
            if (txVar != null) {
                txVar.j(s58Var);
                return;
            }
            nr7 nr7Var3 = new nr7(s58Var, null);
            this.k = nr7Var3;
            nr7Var3.a(this);
            uxVar.e(this.k);
        }
    }

    public final String getName() {
        return this.d;
    }

    @Override // defpackage.pm1
    public final void h(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        MaskFilter maskFilter;
        if (this.e) {
            return;
        }
        tl0 tl0Var = this.g;
        int iL = tl0Var.l(((tx) tl0Var).c.j(), tl0Var.c());
        float fIntValue = ((Integer) this.h.e()).intValue() / 100.0f;
        int iC = (le4.c((int) (i * fIntValue)) << 24) | (iL & 16777215);
        eo3 eo3Var = this.b;
        eo3Var.setColor(iC);
        nr7 nr7Var = this.i;
        if (nr7Var != null) {
            eo3Var.setColorFilter((ColorFilter) nr7Var.e());
        }
        tx txVar = this.k;
        if (txVar != null) {
            float fFloatValue = ((Float) txVar.e()).floatValue();
            if (fFloatValue == 0.0f) {
                eo3Var.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                ux uxVar = this.c;
                if (uxVar.A == fFloatValue) {
                    maskFilter = uxVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    uxVar.B = blurMaskFilter;
                    uxVar.A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                eo3Var.setMaskFilter(maskFilter);
            }
            this.l = fFloatValue;
        }
        if (jn1Var != null) {
            jn1Var.a((int) (fIntValue * 255.0f), eo3Var);
        } else {
            eo3Var.clearShadowLayer();
        }
        Path path = this.a;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                canvas.drawPath(path, eo3Var);
                return;
            } else {
                path.addPath(((q15) arrayList.get(i2)).g(), matrix);
                i2++;
            }
        }
    }
}
