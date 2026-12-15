package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t12 extends Drawable implements Drawable.Callback, ke7, je7 {
    public final rl1[] A;
    public final Drawable[] F;
    public final int G;
    public int H;
    public int I;
    public long J;
    public final int[] K;
    public final int[] L;
    public int M;
    public final boolean[] N;
    public int O;
    public boolean P;
    public final boolean Q;
    public ke7 x;
    public final Drawable[] z;
    public final eq2 y = new eq2();
    public final Rect B = new Rect();
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;

    public t12(Drawable[] drawableArr) {
        Drawable[] drawableArr2;
        this.z = drawableArr;
        int i = 0;
        while (true) {
            drawableArr2 = this.z;
            if (i >= drawableArr2.length) {
                break;
            }
            j93.U(drawableArr2[i], this, this);
            i++;
        }
        this.A = new rl1[drawableArr2.length];
        this.Q = true;
        if (!(drawableArr.length >= 1)) {
            a66.m("At least one layer required!");
            throw null;
        }
        this.F = drawableArr;
        int[] iArr = new int[drawableArr.length];
        this.K = iArr;
        int[] iArr2 = new int[drawableArr.length];
        this.L = iArr2;
        this.M = 255;
        boolean[] zArr = new boolean[drawableArr.length];
        this.N = zArr;
        this.O = 0;
        this.G = 2;
        this.H = 2;
        Arrays.fill(iArr, 0);
        iArr[0] = 255;
        Arrays.fill(iArr2, 0);
        iArr2[0] = 255;
        Arrays.fill(zArr, false);
        zArr[0] = true;
    }

    public final void a() {
        this.O--;
        invalidateSelf();
    }

    public final void b() {
        this.H = 2;
        for (int i = 0; i < this.F.length; i++) {
            this.L[i] = this.N[i] ? 255 : 0;
        }
        invalidateSelf();
    }

    public final Drawable c(int i) {
        q58.s(Boolean.valueOf(i >= 0));
        Drawable[] drawableArr = this.z;
        q58.s(Boolean.valueOf(i < drawableArr.length));
        return drawableArr[i];
    }

    public final Drawable d(int i, Drawable drawable) {
        eq2 eq2Var;
        q58.s(Boolean.valueOf(i >= 0));
        Drawable[] drawableArr = this.z;
        q58.s(Boolean.valueOf(i < drawableArr.length));
        Drawable drawable2 = drawableArr[i];
        if (drawable != drawable2) {
            if (drawable != null && this.E) {
                drawable.mutate();
            }
            j93.U(drawableArr[i], null, null);
            j93.U(drawable, null, null);
            if (drawable != null && (eq2Var = this.y) != null) {
                eq2Var.a(drawable);
            }
            j93.k(drawable, this);
            j93.U(drawable, this, this);
            this.D = false;
            drawableArr[i] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean zF;
        int i;
        int i2 = this.H;
        Drawable[] drawableArr = this.F;
        int[] iArr = this.L;
        if (i2 == 0) {
            System.arraycopy(iArr, 0, this.K, 0, drawableArr.length);
            this.J = SystemClock.uptimeMillis();
            zF = f(this.I == 0 ? 1.0f : 0.0f);
            if (!this.P && (i = this.G) >= 0) {
                boolean[] zArr = this.N;
                if (i < zArr.length && zArr[i]) {
                    this.P = true;
                }
            }
            this.H = zF ? 2 : 1;
        } else if (i2 != 1) {
            zF = true;
        } else {
            q58.w(this.I > 0);
            zF = f((SystemClock.uptimeMillis() - this.J) / this.I);
            this.H = zF ? 2 : 1;
        }
        for (int i3 = 0; i3 < drawableArr.length; i3++) {
            Drawable drawable = drawableArr[i3];
            int iCeil = (int) Math.ceil(((double) (iArr[i3] * this.M)) / 255.0d);
            if (drawable != null && iCeil > 0) {
                this.O++;
                if (this.Q) {
                    drawable.mutate();
                }
                drawable.setAlpha(iCeil);
                this.O--;
                drawable.draw(canvas);
            }
        }
        if (!zF) {
            invalidateSelf();
        } else if (this.P) {
            this.P = false;
        }
    }

    public final void e(Matrix matrix) {
        ke7 ke7Var = this.x;
        if (ke7Var != null) {
            ke7Var.e(matrix);
        } else {
            matrix.reset();
        }
    }

    public final boolean f(float f) {
        boolean z = true;
        for (int i = 0; i < this.F.length; i++) {
            boolean z2 = this.N[i];
            int i2 = (int) (((z2 ? 1 : -1) * 255 * f) + this.K[i]);
            int[] iArr = this.L;
            iArr[i] = i2;
            if (i2 < 0) {
                iArr[i] = 0;
            }
            if (iArr[i] > 255) {
                iArr[i] = 255;
            }
            if (z2 && iArr[i] < 255) {
                z = false;
            }
            if (!z2 && iArr[i] > 0) {
                z = false;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.M;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable[] drawableArr = this.z;
        if (drawableArr.length == 0) {
            return -2;
        }
        int iResolveOpacity = -1;
        for (int i = 1; i < drawableArr.length; i++) {
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
        }
        return iResolveOpacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int i = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                Rect rect2 = this.B;
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.O == 0) {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (!this.D) {
            this.C = false;
            int i = 0;
            while (true) {
                Drawable[] drawableArr = this.z;
                boolean z = true;
                if (i >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i];
                boolean z2 = this.C;
                if (drawable == null || !drawable.isStateful()) {
                    z = false;
                }
                this.C = z2 | z;
                i++;
            }
            this.D = true;
        }
        return this.C;
    }

    public final void m(RectF rectF) {
        ke7 ke7Var = this.x;
        if (ke7Var != null) {
            ke7Var.m(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                this.E = true;
                return this;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.mutate();
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i2 >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null && drawable.setLevel(i)) {
                z = true;
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null && drawable.setState(iArr)) {
                z = true;
            }
            i++;
        }
    }

    public final void q(ke7 ke7Var) {
        this.x = ke7Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.M != i) {
            this.M = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        eq2 eq2Var = this.y;
        eq2Var.e = colorFilter;
        int i = 0;
        eq2Var.b = colorFilter != null;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.y.c = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setDither(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.y.d = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setFilterBitmap(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setHotspot(f, f2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.z;
            if (i >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
