package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x24 {
    public final MaterialButton a;
    public yl6 b;
    public ov6 c;
    public js d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public PorterDuff.Mode k;
    public ColorStateList l;
    public ColorStateList m;
    public ColorStateList n;
    public m34 o;
    public boolean s;
    public RippleDrawable u;
    public int v;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean t = true;

    public x24(MaterialButton materialButton, yl6 yl6Var) {
        this.a = materialButton;
        this.b = yl6Var;
    }

    public final m34 a(boolean z) {
        RippleDrawable rippleDrawable = this.u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (m34) ((LayerDrawable) ((InsetDrawable) this.u.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void b(int i, int i2) {
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.g;
        int i4 = this.h;
        this.h = i2;
        this.g = i;
        if (!this.q) {
            c();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void c() {
        m34 m34Var = new m34(this.b);
        ov6 ov6Var = this.c;
        if (ov6Var != null) {
            m34Var.o(ov6Var);
        }
        js jsVar = this.d;
        if (jsVar != null) {
            m34Var.b0 = jsVar;
        }
        MaterialButton materialButton = this.a;
        m34Var.m(materialButton.getContext());
        m34Var.setTintList(this.l);
        PorterDuff.Mode mode = this.k;
        if (mode != null) {
            m34Var.setTintMode(mode);
        }
        float f = this.j;
        ColorStateList colorStateList = this.m;
        m34Var.y.j = f;
        m34Var.invalidateSelf();
        k34 k34Var = m34Var.y;
        if (k34Var.d != colorStateList) {
            k34Var.d = colorStateList;
            m34Var.onStateChange(m34Var.getState());
        }
        m34 m34Var2 = new m34(this.b);
        ov6 ov6Var2 = this.c;
        if (ov6Var2 != null) {
            m34Var2.o(ov6Var2);
        }
        m34Var2.setTint(0);
        float f2 = this.j;
        int iW = this.p ? qj8.w(materialButton.getContext(), oc8.C(materialButton, R.attr.colorSurface)) : 0;
        m34Var2.y.j = f2;
        m34Var2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iW);
        k34 k34Var2 = m34Var2.y;
        if (k34Var2.d != colorStateListValueOf) {
            k34Var2.d = colorStateListValueOf;
            m34Var2.onStateChange(m34Var2.getState());
        }
        m34 m34Var3 = new m34(this.b);
        this.o = m34Var3;
        ov6 ov6Var3 = this.c;
        if (ov6Var3 != null) {
            m34Var3.o(ov6Var3);
        }
        this.o.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(x56.b(this.n), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{m34Var2, m34Var}), this.e, this.g, this.f, this.h), this.o);
        this.u = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        m34 m34VarA = a(false);
        if (m34VarA != null) {
            m34VarA.p(this.v);
            m34VarA.setState(materialButton.getDrawableState());
        }
    }

    public final void d() {
        ym6 ym6Var;
        m34 m34VarA = a(false);
        if (m34VarA != null) {
            m34VarA.r(this.b);
            ov6 ov6Var = this.c;
            if (ov6Var != null) {
                m34VarA.o(ov6Var);
            }
        }
        m34 m34VarA2 = a(true);
        if (m34VarA2 != null) {
            m34VarA2.r(this.b);
            ov6 ov6Var2 = this.c;
            if (ov6Var2 != null) {
                m34VarA2.o(ov6Var2);
            }
        }
        RippleDrawable rippleDrawable = this.u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            ym6Var = null;
        } else {
            int numberOfLayers = this.u.getNumberOfLayers();
            RippleDrawable rippleDrawable2 = this.u;
            ym6Var = numberOfLayers > 2 ? (ym6) rippleDrawable2.getDrawable(2) : (ym6) rippleDrawable2.getDrawable(1);
        }
        if (ym6Var != null) {
            boolean z = ym6Var instanceof m34;
            yl6 yl6Var = this.b;
            if (!z) {
                ym6Var.setShapeAppearanceModel(yl6Var.c());
                return;
            }
            m34 m34Var = (m34) ym6Var;
            m34Var.r(yl6Var);
            ov6 ov6Var3 = this.c;
            if (ov6Var3 != null) {
                m34Var.o(ov6Var3);
            }
        }
    }

    public final void e() {
        int iW = 0;
        m34 m34VarA = a(false);
        m34 m34VarA2 = a(true);
        if (m34VarA != null) {
            float f = this.j;
            ColorStateList colorStateList = this.m;
            m34VarA.y.j = f;
            m34VarA.invalidateSelf();
            k34 k34Var = m34VarA.y;
            if (k34Var.d != colorStateList) {
                k34Var.d = colorStateList;
                m34VarA.onStateChange(m34VarA.getState());
            }
            if (m34VarA2 != null) {
                float f2 = this.j;
                if (this.p) {
                    MaterialButton materialButton = this.a;
                    iW = qj8.w(materialButton.getContext(), oc8.C(materialButton, R.attr.colorSurface));
                }
                m34VarA2.y.j = f2;
                m34VarA2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iW);
                k34 k34Var2 = m34VarA2.y;
                if (k34Var2.d != colorStateListValueOf) {
                    k34Var2.d = colorStateListValueOf;
                    m34VarA2.onStateChange(m34VarA2.getState());
                }
            }
        }
    }
}
