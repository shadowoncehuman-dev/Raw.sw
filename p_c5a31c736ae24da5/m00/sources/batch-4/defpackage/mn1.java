package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mn1 implements qx {
    public final ux a;
    public final ux b;
    public final tl0 c;
    public final ob2 d;
    public final ob2 e;
    public final ob2 f;
    public final ob2 g;
    public Matrix h;

    public mn1(ux uxVar, ux uxVar2, k71 k71Var) {
        this.b = uxVar;
        this.a = uxVar2;
        tx txVarK0 = ((xa) k71Var.y).k0();
        this.c = (tl0) txVarK0;
        txVarK0.a(this);
        uxVar2.e(txVarK0);
        ob2 ob2VarH1 = ((ya) k71Var.z).h1();
        this.d = ob2VarH1;
        ob2VarH1.a(this);
        uxVar2.e(ob2VarH1);
        ob2 ob2VarH2 = ((ya) k71Var.A).h1();
        this.e = ob2VarH2;
        ob2VarH2.a(this);
        uxVar2.e(ob2VarH2);
        ob2 ob2VarH3 = ((ya) k71Var.B).h1();
        this.f = ob2VarH3;
        ob2VarH3.a(this);
        uxVar2.e(ob2VarH3);
        ob2 ob2VarH4 = ((ya) k71Var.C).h1();
        this.g = ob2VarH4;
        ob2VarH4.a(this);
        uxVar2.e(ob2VarH4);
    }

    public final void a() {
        this.b.a();
    }

    public final jn1 b(Matrix matrix, int i) {
        float fL = this.e.l() * 0.017453292f;
        float fFloatValue = ((Float) this.f.e()).floatValue();
        double d = fL;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.g.e()).floatValue();
        int iIntValue = ((Integer) this.c.e()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.d.e()).floatValue() * i) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        jn1 jn1Var = new jn1();
        jn1Var.a = fFloatValue2 * 0.33f;
        jn1Var.b = fSin;
        jn1Var.c = fCos;
        jn1Var.d = iArgb;
        jn1Var.e = null;
        jn1Var.c(matrix);
        if (this.h == null) {
            this.h = new Matrix();
        }
        this.a.w.e().invert(this.h);
        jn1Var.c(this.h);
        return jn1Var;
    }

    public final void c(s58 s58Var) {
        this.d.j(new ln1(s58Var));
    }
}
