package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class am6 implements yl6 {
    public un2 a = new a76();
    public un2 b = new a76();
    public un2 c = new a76();
    public un2 d = new a76();
    public av0 e = new b1(0.0f);
    public av0 f = new b1(0.0f);
    public av0 g = new b1(0.0f);
    public av0 h = new b1(0.0f);
    public lp1 i = new lp1(0);
    public lp1 j = new lp1(0);
    public lp1 k = new lp1(0);
    public lp1 l = new lp1(0);

    public static zl6 e(Context context, int i, int i2) {
        return f(context, i, i2, new b1(0.0f));
    }

    public static zl6 f(Context context, int i, int i2, b1 b1Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i2, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(vh5.H);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            av0 av0VarH = h(typedArrayObtainStyledAttributes, 5, b1Var);
            av0 av0VarH2 = h(typedArrayObtainStyledAttributes, 8, av0VarH);
            av0 av0VarH3 = h(typedArrayObtainStyledAttributes, 9, av0VarH);
            av0 av0VarH4 = h(typedArrayObtainStyledAttributes, 7, av0VarH);
            av0 av0VarH5 = h(typedArrayObtainStyledAttributes, 6, av0VarH);
            zl6 zl6Var = new zl6();
            zl6Var.a = ek8.l(i4);
            zl6Var.e = av0VarH2;
            zl6Var.b = ek8.l(i5);
            zl6Var.f = av0VarH3;
            zl6Var.c = ek8.l(i6);
            zl6Var.g = av0VarH4;
            zl6Var.d = ek8.l(i7);
            zl6Var.h = av0VarH5;
            return zl6Var;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static zl6 g(Context context, AttributeSet attributeSet, int i, int i2) {
        b1 b1Var = new b1(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.y, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return f(context, resourceId, resourceId2, b1Var);
    }

    public static av0 h(TypedArray typedArray, int i, av0 av0Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new b1(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new o06(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return av0Var;
    }

    @Override // defpackage.yl6
    public final am6 a(float f) {
        zl6 zl6VarJ = j();
        zl6VarJ.e = new b1(f);
        zl6VarJ.f = new b1(f);
        zl6VarJ.g = new b1(f);
        zl6VarJ.h = new b1(f);
        return zl6VarJ.a();
    }

    @Override // defpackage.yl6
    public final am6 d(o06 o06Var) {
        zl6 zl6VarJ = j();
        zl6VarJ.e = o06Var;
        zl6VarJ.f = o06Var;
        zl6VarJ.g = o06Var;
        zl6VarJ.h = o06Var;
        return zl6VarJ.a();
    }

    public final boolean i(RectF rectF) {
        boolean z = this.l.getClass().equals(lp1.class) && this.j.getClass().equals(lp1.class) && this.i.getClass().equals(lp1.class) && this.k.getClass().equals(lp1.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && (this.b instanceof a76) && (this.a instanceof a76) && (this.c instanceof a76) && (this.d instanceof a76);
    }

    public final zl6 j() {
        zl6 zl6Var = new zl6();
        zl6Var.a = this.a;
        zl6Var.b = this.b;
        zl6Var.c = this.c;
        zl6Var.d = this.d;
        zl6Var.e = this.e;
        zl6Var.f = this.f;
        zl6Var.g = this.g;
        zl6Var.h = this.h;
        zl6Var.i = this.i;
        zl6Var.j = this.j;
        zl6Var.k = this.k;
        zl6Var.l = this.l;
        return zl6Var;
    }

    @Override // defpackage.yl6
    public final boolean m() {
        return false;
    }

    public final String toString() {
        return "[" + this.e + ", " + this.f + ", " + this.g + ", " + this.h + "]";
    }

    @Override // defpackage.yl6
    public final am6 c() {
        return this;
    }

    @Override // defpackage.yl6
    public final am6 b(int[] iArr) {
        return this;
    }
}
