package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dm2 implements em1 {
    public final ColorDrawable a;
    public final Resources b;
    public h76 c;
    public final j66 d;
    public final t12 e;
    public final af2 f;

    public dm2(em2 em2Var) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.a = colorDrawable;
        ej2.z();
        this.b = em2Var.a;
        this.c = em2Var.g;
        af2 af2Var = new af2(colorDrawable);
        this.f = af2Var;
        Drawable[] drawableArr = new Drawable[7];
        drawableArr[0] = a(null);
        drawableArr[1] = a(em2Var.b);
        kd6 kd6Var = em2Var.f;
        af2Var.setColorFilter(null);
        drawableArr[2] = o68.e(af2Var, kd6Var);
        drawableArr[3] = a(em2Var.e);
        drawableArr[4] = a(em2Var.c);
        drawableArr[5] = a(em2Var.d);
        t12 t12Var = new t12(drawableArr);
        this.e = t12Var;
        t12Var.I = 300;
        if (t12Var.H == 1) {
            t12Var.H = 0;
        }
        Drawable drawableD = o68.d(t12Var, this.c);
        drawableD.getClass();
        j66 j66Var = new j66(drawableD);
        j66Var.A = null;
        this.d = j66Var;
        j66Var.mutate();
        g();
        ej2.z();
    }

    public final Drawable a(md6 md6Var) {
        return o68.e(o68.c(null, this.c, this.b), md6Var);
    }

    public final void b(int i) {
        if (i >= 0) {
            t12 t12Var = this.e;
            t12Var.H = 0;
            t12Var.N[i] = true;
            t12Var.invalidateSelf();
        }
    }

    public final void c() {
        d(1);
        d(2);
        d(3);
        d(4);
        d(5);
    }

    public final void d(int i) {
        if (i >= 0) {
            t12 t12Var = this.e;
            t12Var.H = 0;
            t12Var.N[i] = false;
            t12Var.invalidateSelf();
        }
    }

    public final rl1 e(int i) {
        t12 t12Var = this.e;
        rl1[] rl1VarArr = t12Var.A;
        q58.s(Boolean.valueOf(i >= 0));
        q58.s(Boolean.valueOf(i < rl1VarArr.length));
        if (rl1VarArr[i] == null) {
            rl1VarArr[i] = new ek(t12Var, i);
        }
        rl1 rl1Var = rl1VarArr[i];
        rl1Var.o();
        return rl1Var.o() instanceof jd6 ? (jd6) rl1Var.o() : rl1Var;
    }

    public final jd6 f(int i) {
        rl1 rl1VarE = e(i);
        if (rl1VarE instanceof jd6) {
            return (jd6) rl1VarE;
        }
        Drawable drawableE = o68.e(rl1VarE.k(o68.a), kd6.m);
        rl1VarE.k(drawableE);
        q58.v(drawableE, "Child drawable cannot be null after wrapping");
        return (jd6) drawableE;
    }

    public final void g() {
        t12 t12Var = this.e;
        if (t12Var != null) {
            t12Var.O++;
            t12Var.H = 0;
            Arrays.fill(t12Var.N, true);
            t12Var.invalidateSelf();
            c();
            b(1);
            t12Var.b();
            t12Var.a();
        }
    }

    public final void h(Drawable drawable, float f, boolean z) {
        Drawable drawableC = o68.c(drawable, this.c, this.b);
        if (drawableC != null) {
            drawableC.mutate();
        }
        this.f.u(drawableC);
        t12 t12Var = this.e;
        t12Var.O++;
        c();
        b(2);
        i(f);
        if (z) {
            t12Var.b();
        }
        t12Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(float f) {
        Drawable drawableC = this.e.c(3);
        if (drawableC == 0) {
            return;
        }
        if (f >= 0.999f) {
            if (drawableC instanceof Animatable) {
                ((Animatable) drawableC).stop();
            }
            d(3);
        } else {
            if (drawableC instanceof Animatable) {
                ((Animatable) drawableC).start();
            }
            b(3);
        }
        drawableC.setLevel(Math.round(f * 10000.0f));
    }
}
