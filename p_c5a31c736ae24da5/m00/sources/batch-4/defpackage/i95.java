package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i95 implements p20 {
    public Bitmap A;
    public final View B;
    public int C;
    public final u20 D;
    public boolean I;
    public Drawable J;
    public final c71 y;
    public w20 z;
    public float x = 16.0f;
    public final int[] E = new int[2];
    public final int[] F = new int[2];
    public final ju0 G = new ju0(1, this);
    public boolean H = true;

    public i95(View view, u20 u20Var, int i, c71 c71Var) {
        this.D = u20Var;
        this.B = view;
        this.C = i;
        this.y = c71Var;
        a(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void a(int i, int i2) {
        b(true);
        float f = i2;
        int iCeil = (int) Math.ceil(f / 4.0f);
        View view = this.B;
        if (iCeil != 0) {
            float f2 = i;
            double d = f2 / 4.0f;
            if (((int) Math.ceil(d)) != 0) {
                view.setWillNotDraw(false);
                int iCeil2 = (int) Math.ceil(d);
                int i3 = iCeil2 % 64;
                if (i3 != 0) {
                    iCeil2 = (iCeil2 - i3) + 64;
                }
                int iCeil3 = (int) Math.ceil(f / (f2 / iCeil2));
                this.y.getClass();
                this.A = Bitmap.createBitmap(iCeil2, iCeil3, Bitmap.Config.ARGB_8888);
                this.z = new w20(this.A);
                this.I = true;
                e();
                return;
            }
        }
        view.setWillNotDraw(true);
    }

    public final p20 b(boolean z) {
        u20 u20Var = this.D;
        ViewTreeObserver viewTreeObserver = u20Var.getViewTreeObserver();
        ju0 ju0Var = this.G;
        viewTreeObserver.removeOnPreDrawListener(ju0Var);
        View view = this.B;
        view.getViewTreeObserver().removeOnPreDrawListener(ju0Var);
        if (z) {
            u20Var.getViewTreeObserver().addOnPreDrawListener(ju0Var);
            if (u20Var.getWindowId() != view.getWindowId()) {
                view.getViewTreeObserver().addOnPreDrawListener(ju0Var);
            }
        }
        return this;
    }

    public final p20 c(int i) {
        if (this.C != i) {
            this.C = i;
            this.B.invalidate();
        }
        return this;
    }

    public final p20 d(Drawable drawable) {
        this.J = drawable;
        return this;
    }

    public final void destroy() {
        b(false);
        c71 c71Var = this.y;
        ((ScriptIntrinsicBlur) c71Var.e).destroy();
        ((RenderScript) c71Var.d).destroy();
        Allocation allocation = (Allocation) c71Var.f;
        if (allocation != null) {
            allocation.destroy();
        }
        this.I = false;
    }

    public final void e() {
        if (this.H && this.I) {
            Drawable drawable = this.J;
            if (drawable == null) {
                this.A.eraseColor(0);
            } else {
                drawable.draw(this.z);
            }
            this.z.save();
            u20 u20Var = this.D;
            int[] iArr = this.E;
            u20Var.getLocationOnScreen(iArr);
            View view = this.B;
            int[] iArr2 = this.F;
            view.getLocationOnScreen(iArr2);
            int i = iArr2[0] - iArr[0];
            int i2 = iArr2[1] - iArr[1];
            float height = view.getHeight() / this.A.getHeight();
            float width = view.getWidth() / this.A.getWidth();
            this.z.translate((-i) / width, (-i2) / height);
            this.z.scale(1.0f / width, 1.0f / height);
            try {
                u20Var.draw(this.z);
            } catch (Exception e) {
                Log.e("BlurView", "Error during snapshot capturing", e);
            }
            this.z.restore();
            Bitmap bitmap = this.A;
            this.y.b(bitmap, this.x);
            this.A = bitmap;
        }
    }

    public final void h() {
        View view = this.B;
        a(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final boolean i(Canvas canvas) {
        if (this.H && this.I) {
            if (canvas instanceof w20) {
                return false;
            }
            View view = this.B;
            float height = view.getHeight() / this.A.getHeight();
            float width = view.getWidth() / this.A.getWidth();
            canvas.save();
            canvas.scale(width, height);
            canvas.drawBitmap(this.A, 0.0f, 0.0f, (Paint) this.y.c);
            canvas.restore();
            oc8.c(canvas, view.getContext(), view.getWidth(), view.getHeight());
            int i = this.C;
            if (i != 0) {
                canvas.drawColor(i);
            }
        }
        return true;
    }

    public final p20 j(boolean z) {
        this.H = z;
        b(z);
        this.B.invalidate();
        return this;
    }

    public final p20 l(float f) {
        this.x = f;
        return this;
    }
}
