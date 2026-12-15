package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k34 extends Drawable.ConstantState {
    public yl6 a;
    public sp1 b;
    public ColorStateList c;
    public ColorStateList d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public Rect g;
    public final float h;
    public float i;
    public float j;
    public int k;
    public float l;
    public float m;
    public int n;
    public int o;
    public final Paint.Style p;

    public k34(k34 k34Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = Paint.Style.FILL_AND_STROKE;
        this.a = k34Var.a;
        this.b = k34Var.b;
        this.j = k34Var.j;
        this.c = k34Var.c;
        this.d = k34Var.d;
        this.f = k34Var.f;
        this.e = k34Var.e;
        this.k = k34Var.k;
        this.h = k34Var.h;
        this.o = k34Var.o;
        this.i = k34Var.i;
        this.l = k34Var.l;
        this.m = k34Var.m;
        this.n = k34Var.n;
        this.p = k34Var.p;
        if (k34Var.g != null) {
            this.g = new Rect(k34Var.g);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        m34 m34Var = new m34(this);
        m34Var.C = true;
        m34Var.D = true;
        return m34Var;
    }

    public k34(yl6 yl6Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = Paint.Style.FILL_AND_STROKE;
        this.a = yl6Var;
        this.b = null;
    }
}
