package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iw extends Drawable implements v87 {
    public final Rect A;
    public final kw B;
    public float C;
    public float D;
    public final int E;
    public float F;
    public float G;
    public float H;
    public WeakReference I;
    public WeakReference J;
    public final WeakReference x;
    public final m34 y;
    public final w87 z;

    public iw(Context context, jw jwVar) {
        o87 o87Var;
        WeakReference weakReference = new WeakReference(context);
        this.x = weakReference;
        oc8.h(context, oc8.e, "Theme.MaterialComponents");
        this.A = new Rect();
        w87 w87Var = new w87(this);
        this.z = w87Var;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = w87Var.a;
        textPaint.setTextAlign(align);
        kw kwVar = new kw(context, jwVar);
        this.B = kwVar;
        boolean zF = f();
        jw jwVar2 = kwVar.b;
        m34 m34Var = new m34(am6.e(context, zF ? jwVar2.D.intValue() : jwVar2.B.intValue(), f() ? jwVar2.E.intValue() : jwVar2.C.intValue()).a());
        this.y = m34Var;
        i();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && w87Var.g != (o87Var = new o87(context2, jwVar2.A.intValue()))) {
            w87Var.b(o87Var, context2);
            j();
            l();
            invalidateSelf();
        }
        int i = jwVar2.I;
        if (i != -2) {
            this.E = ((int) Math.pow(10.0d, ((double) i) - 1.0d)) - 1;
        } else {
            this.E = jwVar2.J;
        }
        w87Var.e = true;
        l();
        invalidateSelf();
        h();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(jwVar2.y.intValue());
        if (m34Var.y.c != colorStateListValueOf) {
            m34Var.q(colorStateListValueOf);
            invalidateSelf();
        }
        j();
        WeakReference weakReference2 = this.I;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.I.get();
            WeakReference weakReference3 = this.J;
            k(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        l();
        setVisible(jwVar2.Q.booleanValue(), false);
    }

    @Override // defpackage.v87
    public final void a() {
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view, View view2) {
        float y;
        float x;
        ViewParent parent;
        boolean z;
        FrameLayout frameLayoutD = d();
        if (frameLayoutD == null) {
            float y2 = view.getY();
            x = view.getX();
            parent = view.getParent();
            y = y2;
        } else {
            y = 0.0f;
            x = 0.0f;
            parent = frameLayoutD;
        }
        while (true) {
            z = parent instanceof View;
            if (!z || parent == view2) {
                break;
            }
            ViewParent parent2 = parent.getParent();
            if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getClipChildren()) {
                break;
            }
            View view3 = (View) parent;
            y += view3.getY();
            x += view3.getX();
            parent = parent.getParent();
        }
        if (z) {
            float f = (this.D - this.H) + y;
            float f2 = (this.C - this.G) + x;
            View view4 = (View) parent;
            float height = ((this.D + this.H) - view4.getHeight()) + y;
            float width = ((this.C + this.G) - view4.getWidth()) + x;
            if (f < 0.0f) {
                this.D = Math.abs(f) + this.D;
            }
            if (f2 < 0.0f) {
                this.C = Math.abs(f2) + this.C;
            }
            if (height > 0.0f) {
                this.D -= Math.abs(height);
            }
            if (width > 0.0f) {
                this.C -= Math.abs(width);
            }
        }
    }

    public final String c() {
        kw kwVar = this.B;
        boolean zA = kwVar.a();
        jw jwVar = kwVar.b;
        WeakReference weakReference = this.x;
        if (!zA) {
            if (!g()) {
                return null;
            }
            int i = this.E;
            if (i == -2 || e() <= i) {
                return NumberFormat.getInstance(jwVar.K).format(e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(jwVar.K, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i), "+");
        }
        jw jwVar2 = kwVar.b;
        String str = jwVar2.G;
        int i2 = jwVar2.I;
        if (i2 == -2 || str == null || str.length() <= i2) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i2 - 1), "…");
    }

    public final FrameLayout d() {
        WeakReference weakReference = this.J;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strC;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.y.draw(canvas);
        if (!f() || (strC = c()) == null) {
            return;
        }
        Rect rect = new Rect();
        w87 w87Var = this.z;
        w87Var.a.getTextBounds(strC, 0, strC.length(), rect);
        float fExactCenterY = this.D - rect.exactCenterY();
        canvas.drawText(strC, this.C, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), w87Var.a);
    }

    public final int e() {
        int i = this.B.b.H;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    public final boolean f() {
        return this.B.a() || g();
    }

    public final boolean g() {
        kw kwVar = this.B;
        return (kwVar.a() || kwVar.b.H == -1) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.B.b.F;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.A.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.A.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        this.z.e = true;
        i();
        l();
        invalidateSelf();
    }

    public final void i() {
        Context context = (Context) this.x.get();
        if (context == null) {
            return;
        }
        boolean zF = f();
        kw kwVar = this.B;
        this.y.setShapeAppearanceModel(am6.e(context, zF ? kwVar.b.D.intValue() : kwVar.b.B.intValue(), f() ? kwVar.b.E.intValue() : kwVar.b.C.intValue()).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    public final void j() {
        this.z.a.setColor(this.B.b.z.intValue());
        invalidateSelf();
    }

    public final void k(View view, FrameLayout frameLayout) {
        this.I = new WeakReference(view);
        this.J = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        l();
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0118 */
    public final void l() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        WeakReference weakReference = this.x;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.I;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.A;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference3 = this.J;
        ViewGroup viewGroup = weakReference3 != null ? (ViewGroup) weakReference3.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zF = f();
        kw kwVar = this.B;
        float f8 = zF ? kwVar.d : kwVar.c;
        this.F = f8;
        if (f8 != -1.0f) {
            this.G = f8;
            this.H = f8;
        } else {
            this.G = Math.round((f() ? kwVar.g : kwVar.e) / 2.0f);
            this.H = Math.round((f() ? kwVar.h : kwVar.f) / 2.0f);
        }
        if (f()) {
            String strC = c();
            float f9 = this.G;
            w87 w87Var = this.z;
            if (w87Var.e) {
                w87Var.a(strC);
                f7 = w87Var.c;
            } else {
                f7 = w87Var.c;
            }
            this.G = Math.max(f9, (f7 / 2.0f) + kwVar.b.R.intValue());
            float f10 = this.H;
            if (w87Var.e) {
                w87Var.a(strC);
            }
            float fMax = Math.max(f10, (w87Var.d / 2.0f) + kwVar.b.S.intValue());
            this.H = fMax;
            this.G = Math.max(this.G, fMax);
        }
        jw jwVar = kwVar.b;
        jw jwVar2 = kwVar.b;
        int i = kwVar.k;
        int iIntValue = jwVar.U.intValue();
        if (f()) {
            iIntValue = jwVar.W.intValue();
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                iIntValue = ic.c(ic.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue, iIntValue - jwVar.Z.intValue());
            }
        }
        if (i == 0) {
            iIntValue -= Math.round(this.H);
        }
        int iIntValue2 = jwVar.Y.intValue() + iIntValue;
        int iIntValue3 = jwVar2.P.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.D = rect3.bottom - iIntValue2;
        } else {
            this.D = rect3.top + iIntValue2;
        }
        int iIntValue4 = f() ? jwVar.V.intValue() : jwVar2.T.intValue();
        if (i == 1) {
            iIntValue4 += f() ? kwVar.j : kwVar.i;
        }
        int iIntValue5 = jwVar.X.intValue() + iIntValue4;
        int iIntValue6 = jwVar2.P.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            if (kwVar.l == 0) {
                if (view.getLayoutDirection() == 0) {
                    f = rect3.left + this.G;
                    f2 = (this.H * 2.0f) - iIntValue5;
                    f3 = f - f2;
                } else {
                    f3 = (rect3.right - this.G) + ((this.H * 2.0f) - iIntValue5);
                }
            } else if (view.getLayoutDirection() == 0) {
                f3 = (rect3.left - this.G) + iIntValue5;
            } else {
                f = rect3.right + this.G;
                f2 = iIntValue5;
                f3 = f - f2;
            }
            this.C = f3;
        } else {
            if (kwVar.l == 0) {
                if (view.getLayoutDirection() == 0) {
                    f4 = rect3.right + this.G;
                    f5 = iIntValue5;
                    f6 = f4 - f5;
                } else {
                    f6 = (rect3.left - this.G) + iIntValue5;
                }
            } else if (view.getLayoutDirection() == 0) {
                f6 = (rect3.right - this.G) + ((this.H * 2.0f) - iIntValue5);
            } else {
                f4 = rect3.left + this.G;
                f5 = (this.H * 2.0f) - iIntValue5;
                f6 = f4 - f5;
            }
            this.C = f6;
        }
        if (jwVar.a0.booleanValue()) {
            ViewParent viewParentD = d();
            if (viewParentD == null) {
                viewParentD = view.getParent();
            }
            if ((viewParentD instanceof View) && (viewParentD.getParent() instanceof View)) {
                b(view, (View) viewParentD.getParent());
            }
        } else {
            b(view, null);
        }
        float f11 = this.C;
        float f12 = this.D;
        float f13 = this.G;
        float f14 = this.H;
        rect2.set((int) (f11 - f13), (int) (f12 - f14), (int) (f11 + f13), (int) (f12 + f14));
        float f15 = this.F;
        m34 m34Var = this.y;
        if (f15 != -1082130432) {
            m34Var.setShapeAppearanceModel(m34Var.y.a.a(f15));
        }
        if (rect.equals(rect2)) {
            return;
        }
        m34Var.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.v87
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        kw kwVar = this.B;
        kwVar.a.F = i;
        kwVar.b.F = i;
        this.z.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
