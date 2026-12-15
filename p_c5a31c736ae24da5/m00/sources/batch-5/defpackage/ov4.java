package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ov4 {
    public static final Matrix B = new Matrix();
    public jn1 A;
    public Canvas a;
    public sw b;
    public int c;
    public RectF d;
    public RectF e;
    public Rect f;
    public RectF g;
    public RectF h;
    public Rect i;
    public RectF j;
    public eo3 k;
    public Bitmap l;
    public Canvas m;
    public Rect n;
    public eo3 o;
    public Matrix p;
    public float[] q;
    public Bitmap r;
    public Bitmap s;
    public Canvas t;
    public Canvas u;
    public eo3 v;
    public BlurMaskFilter w;
    public float x = 0.0f;
    public RenderNode y;
    public RenderNode z;

    public static Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    public static boolean d(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    public final RectF b(RectF rectF, jn1 jn1Var) {
        if (this.e == null) {
            this.e = new RectF();
        }
        if (this.g == null) {
            this.g = new RectF();
        }
        this.e.set(rectF);
        this.e.offsetTo(rectF.left + jn1Var.b, rectF.top + jn1Var.c);
        RectF rectF2 = this.e;
        float f = jn1Var.a;
        rectF2.inset(-f, -f);
        this.g.set(rectF);
        this.e.union(this.g);
        return this.e;
    }

    public final void c() {
        float f;
        eo3 eo3Var;
        if (this.a == null || this.b == null || this.q == null || this.d == null) {
            a66.m("OffscreenBitmap: finish() call without matching start()");
            return;
        }
        int iY = bv0.y(this.c);
        if (iY == 0 || iY == 1) {
            this.a.restore();
        } else {
            if (iY != 2) {
                if (iY == 3) {
                    if (this.y == null) {
                        a66.m("RenderNode is not ready; should've been initialized at start() time");
                        return;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i < 29) {
                        a66.m("RenderNode not supported but we chose it as render strategy");
                        return;
                    }
                    this.a.save();
                    Canvas canvas = this.a;
                    float[] fArr = this.q;
                    canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                    hh4.m(this.y);
                    if (this.b.u()) {
                        Canvas canvas2 = this.a;
                        jn1 jn1Var = (jn1) this.b.z;
                        if (this.y == null || this.z == null) {
                            a66.m("Cannot render to render node outside a start()/finish() block");
                            return;
                        }
                        if (i < 31) {
                            of7.n("RenderEffect is not supported on API level <31");
                            return;
                        }
                        float[] fArr2 = this.q;
                        float f2 = fArr2 != null ? fArr2[0] : 1.0f;
                        f = fArr2 != null ? fArr2[4] : 1.0f;
                        jn1 jn1Var2 = this.A;
                        if (jn1Var2 == null || jn1Var.a != jn1Var2.a || jn1Var.b != jn1Var2.b || jn1Var.c != jn1Var2.c || jn1Var.d != jn1Var2.d) {
                            RenderEffect renderEffectF = h64.f(new PorterDuffColorFilter(jn1Var.d, PorterDuff.Mode.SRC_IN));
                            float f3 = jn1Var.a;
                            if (f3 > 0.0f) {
                                float f4 = ((f2 + f) * f3) / 2.0f;
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                renderEffectF = h64.e(f4, f4, renderEffectF);
                            }
                            h64.m(this.z, renderEffectF);
                            this.A = jn1Var;
                        }
                        RectF rectFB = b(this.d, jn1Var);
                        RectF rectF = new RectF(rectFB.left * f2, rectFB.top * f, rectFB.right * f2, rectFB.bottom * f);
                        hh4.o(this.z, (int) rectF.width(), (int) rectF.height());
                        RecordingCanvas recordingCanvasB = hh4.b(this.z, (int) rectF.width(), (int) rectF.height());
                        recordingCanvasB.translate((jn1Var.b * f2) + (-rectF.left), (jn1Var.c * f) + (-rectF.top));
                        hh4.k(recordingCanvasB, this.y);
                        hh4.m(this.z);
                        canvas2.save();
                        canvas2.translate(rectF.left, rectF.top);
                        hh4.w(canvas2, this.z);
                        canvas2.restore();
                    }
                    hh4.w(this.a, this.y);
                    this.a.restore();
                }
            } else {
                if (this.l == null) {
                    a66.m("Bitmap is not ready; should've been initialized at start() time");
                    return;
                }
                if (this.b.u()) {
                    Canvas canvas3 = this.a;
                    jn1 jn1Var3 = (jn1) this.b.z;
                    RectF rectF2 = this.d;
                    if (rectF2 == null || this.l == null) {
                        a66.m("Cannot render to bitmap outside a start()/finish() block");
                        return;
                    }
                    RectF rectFB2 = b(rectF2, jn1Var3);
                    if (this.f == null) {
                        this.f = new Rect();
                    }
                    this.f.set((int) Math.floor(rectFB2.left), (int) Math.floor(rectFB2.top), (int) Math.ceil(rectFB2.right), (int) Math.ceil(rectFB2.bottom));
                    float[] fArr3 = this.q;
                    float f5 = fArr3 != null ? fArr3[0] : 1.0f;
                    f = fArr3 != null ? fArr3[4] : 1.0f;
                    if (this.h == null) {
                        this.h = new RectF();
                    }
                    this.h.set(rectFB2.left * f5, rectFB2.top * f, rectFB2.right * f5, rectFB2.bottom * f);
                    if (this.i == null) {
                        this.i = new Rect();
                    }
                    this.i.set(0, 0, Math.round(this.h.width()), Math.round(this.h.height()));
                    if (d(this.r, this.h)) {
                        Bitmap bitmap = this.r;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        Bitmap bitmap2 = this.s;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.r = a(this.h, Bitmap.Config.ARGB_8888);
                        this.s = a(this.h, Bitmap.Config.ALPHA_8);
                        this.t = new Canvas(this.r);
                        this.u = new Canvas(this.s);
                    } else {
                        Canvas canvas4 = this.t;
                        if (canvas4 == null || this.u == null || (eo3Var = this.o) == null) {
                            a66.m("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                            return;
                        } else {
                            canvas4.drawRect(this.i, eo3Var);
                            this.u.drawRect(this.i, this.o);
                        }
                    }
                    if (this.s == null) {
                        a66.m("Expected to have allocated a shadow mask bitmap");
                        return;
                    }
                    if (this.v == null) {
                        this.v = new eo3(1, 0);
                    }
                    RectF rectF3 = this.d;
                    this.u.drawBitmap(this.l, Math.round((rectF3.left - rectFB2.left) * f5), Math.round((rectF3.top - rectFB2.top) * f), (Paint) null);
                    if (this.w == null || this.x != jn1Var3.a) {
                        float f6 = ((f5 + f) * jn1Var3.a) / 2.0f;
                        if (f6 > 0.0f) {
                            this.w = new BlurMaskFilter(f6, BlurMaskFilter.Blur.NORMAL);
                        } else {
                            this.w = null;
                        }
                        this.x = jn1Var3.a;
                    }
                    this.v.setColor(jn1Var3.d);
                    float f7 = jn1Var3.a;
                    eo3 eo3Var2 = this.v;
                    if (f7 > 0.0f) {
                        eo3Var2.setMaskFilter(this.w);
                    } else {
                        eo3Var2.setMaskFilter(null);
                    }
                    this.v.setFilterBitmap(true);
                    this.t.drawBitmap(this.s, Math.round(jn1Var3.b * f5), Math.round(jn1Var3.c * f), this.v);
                    canvas3.drawBitmap(this.r, this.i, this.f, this.k);
                }
                if (this.n == null) {
                    this.n = new Rect();
                }
                this.n.set(0, 0, (int) (this.d.width() * this.q[0]), (int) (this.d.height() * this.q[4]));
                this.a.drawBitmap(this.l, this.n, this.d, this.k);
            }
        }
        this.a = null;
    }

    public final Canvas e(Canvas canvas, RectF rectF, sw swVar) {
        if (this.a != null) {
            a66.m("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
            return null;
        }
        if (this.q == null) {
            this.q = new float[9];
        }
        if (this.p == null) {
            this.p = new Matrix();
        }
        canvas.getMatrix(this.p);
        this.p.getValues(this.q);
        float[] fArr = this.q;
        float f = fArr[0];
        int i = 4;
        float f2 = fArr[4];
        if (this.j == null) {
            this.j = new RectF();
        }
        this.j.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
        this.a = canvas;
        this.b = swVar;
        if (swVar.y >= 255 && !swVar.u()) {
            i = 1;
        } else if (swVar.u()) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 29 || !canvas.isHardwareAccelerated() || i2 <= 31) {
                i = 3;
            }
        } else {
            i = 2;
        }
        this.c = i;
        if (this.d == null) {
            this.d = new RectF();
        }
        this.d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.k == null) {
            this.k = new eo3();
        }
        this.k.reset();
        int iY = bv0.y(this.c);
        if (iY == 0) {
            canvas.save();
            return canvas;
        }
        if (iY == 1) {
            this.k.setAlpha(swVar.y);
            this.k.setColorFilter(null);
            eo3 eo3Var = this.k;
            Matrix matrix = cr7.a;
            canvas.saveLayer(rectF, eo3Var);
            return canvas;
        }
        Matrix matrix2 = B;
        if (iY == 2) {
            if (this.o == null) {
                eo3 eo3Var2 = new eo3();
                this.o = eo3Var2;
                eo3Var2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (d(this.l, this.j)) {
                Bitmap bitmap = this.l;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.l = a(this.j, Bitmap.Config.ARGB_8888);
                this.m = new Canvas(this.l);
            } else {
                Canvas canvas2 = this.m;
                if (canvas2 == null) {
                    a66.m("If needNewBitmap() returns true, we should have a canvas ready");
                    return null;
                }
                canvas2.setMatrix(matrix2);
                this.m.drawRect(-1.0f, -1.0f, this.j.width() + 1.0f, this.j.height() + 1.0f, this.o);
            }
            tn2.z(0, this.k);
            this.k.setColorFilter(null);
            this.k.setAlpha(swVar.y);
            Canvas canvas3 = this.m;
            canvas3.scale(f, f2);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iY != 3) {
            of7.n("Invalid render strategy for OffscreenLayer");
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            a66.m("RenderNode not supported but we chose it as render strategy");
            return null;
        }
        if (this.y == null) {
            this.y = hh4.c();
        }
        if (swVar.u() && this.z == null) {
            this.z = hh4.u();
            this.A = null;
        }
        hh4.n(this.y, swVar.y / 255.0f);
        if (swVar.u()) {
            RenderNode renderNode = this.z;
            if (renderNode == null) {
                a66.m("Must initialize shadowRenderNode when we have shadow");
                return null;
            }
            hh4.n(renderNode, swVar.y / 255.0f);
        }
        hh4.x(this.y);
        RenderNode renderNode2 = this.y;
        RectF rectF2 = this.j;
        hh4.p(renderNode2, (int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasB = hh4.b(this.y, (int) this.j.width(), (int) this.j.height());
        recordingCanvasB.setMatrix(matrix2);
        recordingCanvasB.scale(f, f2);
        recordingCanvasB.translate(-rectF.left, -rectF.top);
        return recordingCanvasB;
    }
}
