package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Log;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n16 implements p20 {
    public final u20 A;
    public final float C;
    public final boolean D;
    public Drawable E;
    public int F;
    public Bitmap I;
    public c71 J;
    public final m16 K;
    public final v20 z;
    public final int[] x = new int[2];
    public final int[] y = new int[2];
    public final RenderNode B = hh4.A();
    public float G = 1.0f;
    public boolean H = true;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewTreeObserver$OnPreDrawListener, m16] */
    public n16(v20 v20Var, u20 u20Var, int i) {
        ?? r1 = new ViewTreeObserver.OnPreDrawListener() { // from class: m16
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                n16 n16Var = this.x;
                n16Var.A.getLocationOnScreen(n16Var.x);
                n16Var.z.getLocationOnScreen(n16Var.y);
                n16Var.a();
                return true;
            }
        };
        this.K = r1;
        this.z = v20Var;
        this.F = i;
        this.A = u20Var;
        this.C = 4.0f;
        this.D = true;
        v20Var.setWillNotDraw(false);
        v20Var.getViewTreeObserver().addOnPreDrawListener(r1);
    }

    public final void a() {
        int[] iArr = this.y;
        int i = iArr[0];
        int[] iArr2 = this.x;
        float f = -(i - iArr2[0]);
        float f2 = -(iArr[1] - iArr2[1]);
        RenderNode renderNode = this.B;
        v20 v20Var = this.z;
        hh4.C(renderNode, (v20Var.getWidth() / 2.0f) - f);
        hh4.D(this.B, (v20Var.getHeight() / 2.0f) - f2);
        this.B.setTranslationX(f);
        this.B.setTranslationY(f2);
    }

    public final p20 b(boolean z) {
        v20 v20Var = this.z;
        ViewTreeObserver viewTreeObserver = v20Var.getViewTreeObserver();
        m16 m16Var = this.K;
        viewTreeObserver.removeOnPreDrawListener(m16Var);
        if (z) {
            v20Var.getViewTreeObserver().addOnPreDrawListener(m16Var);
        }
        return this;
    }

    public final p20 c(int i) {
        if (this.F != i) {
            this.F = i;
            this.z.invalidate();
        }
        return this;
    }

    public final p20 d(Drawable drawable) {
        this.E = drawable;
        return this;
    }

    public final void destroy() {
        hh4.B(this.B);
        c71 c71Var = this.J;
        if (c71Var != null) {
            ((ScriptIntrinsicBlur) c71Var.e).destroy();
            ((RenderScript) c71Var.d).destroy();
            Allocation allocation = (Allocation) c71Var.f;
            if (allocation != null) {
                allocation.destroy();
            }
            this.J = null;
        }
    }

    public final boolean i(Canvas canvas) {
        if (this.H) {
            u20 u20Var = this.A;
            int[] iArr = this.x;
            u20Var.getLocationOnScreen(iArr);
            v20 v20Var = this.z;
            int[] iArr2 = this.y;
            v20Var.getLocationOnScreen(iArr2);
            boolean zIsHardwareAccelerated = canvas.isHardwareAccelerated();
            float f = this.C;
            boolean z = this.D;
            if (zIsHardwareAccelerated) {
                hh4.o(this.B, u20Var.getWidth(), u20Var.getHeight());
                a();
                RecordingCanvas recordingCanvasG = e20.g(this.B);
                Drawable drawable = this.E;
                if (drawable != null) {
                    drawable.draw(recordingCanvasG);
                }
                recordingCanvasG.drawRenderNode(u20Var.x);
                float f2 = this.G * f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                h64.m(this.B, h64.d(f2, f2));
                hh4.m(this.B);
                hh4.w(canvas, this.B);
                if (z) {
                    oc8.c(canvas, v20Var.getContext(), v20Var.getWidth(), v20Var.getHeight());
                }
                int i = this.F;
                if (i != 0) {
                    canvas.drawColor(i);
                    return true;
                }
            } else {
                int width = v20Var.getWidth();
                int height = v20Var.getHeight();
                float f3 = width;
                int iCeil = (int) Math.ceil(f3 / f);
                int i2 = iCeil % 64;
                if (i2 != 0) {
                    iCeil = (iCeil - i2) + 64;
                }
                float f4 = f3 / iCeil;
                float f5 = height;
                int iCeil2 = (int) Math.ceil(f5 / f4);
                Bitmap bitmap = this.I;
                if (bitmap == null || bitmap.getWidth() != iCeil || this.I.getHeight() != iCeil2) {
                    this.I = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas2 = new Canvas(this.I);
                canvas2.save();
                float f6 = f5 / iCeil2;
                canvas2.translate((-(iArr2[0] - iArr[0])) / f4, (-(iArr2[1] - iArr[1])) / f6);
                canvas2.scale(1.0f / f4, 1.0f / f6);
                Drawable drawable2 = this.E;
                if (drawable2 != null) {
                    drawable2.draw(canvas);
                }
                try {
                    u20Var.draw(canvas2);
                } catch (Exception e) {
                    Log.e("BlurView", "Error during snapshot capturing", e);
                }
                canvas2.restore();
                if (this.J == null) {
                    this.J = new c71(v20Var.getContext());
                }
                this.J.b(this.I, this.G);
                canvas.save();
                canvas.scale(f4, f6);
                canvas.drawBitmap(this.I, 0.0f, 0.0f, (Paint) this.J.c);
                canvas.restore();
                if (z) {
                    oc8.c(canvas, v20Var.getContext(), v20Var.getWidth(), v20Var.getHeight());
                }
                int i3 = this.F;
                if (i3 != 0) {
                    canvas.drawColor(i3);
                }
            }
        }
        return true;
    }

    public final p20 j(boolean z) {
        this.H = z;
        this.z.invalidate();
        return this;
    }

    public final p20 l(float f) {
        this.G = f;
        float f2 = f * this.C;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        h64.m(this.B, h64.d(f2, f2));
        return this;
    }

    public final void h() {
    }
}
