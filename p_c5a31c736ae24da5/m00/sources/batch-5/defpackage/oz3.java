package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oz3 extends Drawable implements Drawable.Callback, Animatable {
    public static final boolean r0;
    public static final List s0;
    public static final ThreadPoolExecutor t0;
    public boolean A;
    public boolean B;
    public final ArrayList C;
    public n21 D;
    public String E;
    public sa6 F;
    public Map G;
    public String H;
    public nc2 I;
    public t87 J;
    public final r21 K;
    public boolean L;
    public boolean M;
    public qo0 N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public k16 U;
    public boolean V;
    public final Matrix W;
    public Bitmap X;
    public Canvas Y;
    public Rect Z;
    public RectF a0;
    public eo3 b0;
    public Rect c0;
    public Rect d0;
    public RectF e0;
    public RectF f0;
    public Matrix g0;
    public final float[] h0;
    public Matrix i0;
    public boolean j0;
    public xm k0;
    public final Semaphore l0;
    public Handler m0;
    public lz3 n0;
    public final lz3 o0;
    public float p0;
    public int q0;
    public zy3 x;
    public final zz3 y;
    public final boolean z;

    static {
        r0 = Build.VERSION.SDK_INT <= 25;
        s0 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        t0 = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new yz3());
    }

    public oz3() {
        zz3 zz3Var = new zz3();
        this.y = zz3Var;
        this.z = true;
        this.A = false;
        this.B = false;
        this.q0 = 1;
        this.C = new ArrayList();
        this.K = new r21(20);
        this.L = false;
        this.M = true;
        this.O = 255;
        this.T = false;
        this.U = k16.x;
        this.V = false;
        this.W = new Matrix();
        this.h0 = new float[9];
        this.j0 = false;
        vj0 vj0Var = new vj0(4, this);
        this.l0 = new Semaphore(1);
        this.o0 = new lz3(this, 1);
        this.p0 = -3.4028235E38f;
        zz3Var.addUpdateListener(vj0Var);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean k(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public final void a(xk3 xk3Var, Object obj, s58 s58Var) {
        qo0 qo0Var = this.N;
        if (qo0Var == null) {
            this.C.add(new jz3(this, xk3Var, obj, s58Var));
            return;
        }
        boolean zIsEmpty = true;
        if (xk3Var == xk3.c) {
            qo0Var.f(s58Var, obj);
        } else {
            yk3 yk3Var = xk3Var.b;
            if (yk3Var != null) {
                yk3Var.f(s58Var, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.N.c(xk3Var, 0, arrayList, new xk3(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((xk3) arrayList.get(i)).b.f(s58Var, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == uz3.C) {
                w(this.y.a());
            }
        }
    }

    public final boolean b(Context context) {
        if (this.A) {
            return true;
        }
        if (!this.z) {
            return false;
        }
        if (context == null) {
            return true;
        }
        Matrix matrix = cr7.a;
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public final void c() {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            return;
        }
        s58 s58Var = no3.a;
        Rect rect = zy3Var.k;
        List list = Collections.EMPTY_LIST;
        qo0 qo0Var = new qo0(this, new mo3(list, zy3Var, "__container", -1L, 1, -1L, null, list, new db(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, 1, null, false, null, null, 1), zy3Var.j, zy3Var);
        this.N = qo0Var;
        if (this.Q) {
            qo0Var.q(true);
        }
        this.N.L = this.M;
    }

    public final void d() {
        zz3 zz3Var = this.y;
        if (zz3Var.J) {
            zz3Var.cancel();
            if (!isVisible()) {
                this.q0 = 1;
            }
        }
        this.x = null;
        this.N = null;
        this.D = null;
        this.p0 = -3.4028235E38f;
        zz3Var.I = null;
        zz3Var.G = -2.1474836E9f;
        zz3Var.H = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        zy3 zy3Var;
        qo0 qo0Var = this.N;
        if (qo0Var == null) {
            return;
        }
        xm xmVar = this.k0;
        if (xmVar == null) {
            xmVar = xm.x;
        }
        boolean z = xmVar == xm.y;
        lz3 lz3Var = this.o0;
        ThreadPoolExecutor threadPoolExecutor = t0;
        Semaphore semaphore = this.l0;
        zz3 zz3Var = this.y;
        try {
            if (z) {
                semaphore.acquire();
            }
            if (z && (zy3Var = this.x) != null) {
                float f = this.p0;
                float fA = zz3Var.a();
                this.p0 = fA;
                if (Math.abs(fA - f) * zy3Var.b() >= 50.0f) {
                    w(zz3Var.a());
                }
            }
            boolean z2 = this.B;
            boolean z3 = this.V;
            if (z2) {
                try {
                    if (z3) {
                        n(canvas, qo0Var);
                    } else {
                        g(canvas);
                    }
                } catch (Throwable unused) {
                    mx3.a.getClass();
                }
            } else if (z3) {
                n(canvas, qo0Var);
            } else {
                g(canvas);
            }
            this.j0 = false;
            if (z) {
                semaphore.release();
                if (qo0Var.K == zz3Var.a()) {
                    return;
                }
                threadPoolExecutor.execute(lz3Var);
            }
        } catch (InterruptedException unused2) {
            if (!z) {
                return;
            }
            semaphore.release();
            if (qo0Var.K == zz3Var.a()) {
            }
        } catch (Throwable th) {
            if (z) {
                semaphore.release();
                if (qo0Var.K != zz3Var.a()) {
                    threadPoolExecutor.execute(lz3Var);
                }
            }
            throw th;
        }
    }

    public final void e() {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            return;
        }
        k16 k16Var = this.U;
        int i = Build.VERSION.SDK_INT;
        boolean z = zy3Var.o;
        int i2 = zy3Var.p;
        int iOrdinal = k16Var.ordinal();
        boolean z2 = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || ((z && i < 28) || i2 > 4 || i <= 25))) {
            z2 = true;
        }
        this.V = z2;
    }

    public final void g(Canvas canvas) {
        qo0 qo0Var = this.N;
        zy3 zy3Var = this.x;
        if (qo0Var == null || zy3Var == null) {
            return;
        }
        Matrix matrix = this.W;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / zy3Var.k.width();
            float fHeight = bounds.height() / zy3Var.k.height();
            matrix.preTranslate(bounds.left, bounds.top);
            matrix.preScale(fWidth, fHeight);
        }
        qo0Var.h(canvas, matrix, this.O, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.O;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            return -1;
        }
        return zy3Var.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            return -1;
        }
        return zy3Var.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final Context h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final sa6 i() {
        if (getCallback() == null) {
            return null;
        }
        if (this.F == null) {
            sa6 sa6Var = new sa6(getCallback(), this.I);
            this.F = sa6Var;
            String str = this.H;
            if (str != null) {
                sa6Var.D = str;
            }
        }
        return this.F;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (this.j0) {
            return;
        }
        this.j0 = true;
        if ((!r0 || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return j();
    }

    public final boolean j() {
        zz3 zz3Var = this.y;
        if (zz3Var == null) {
            return false;
        }
        return zz3Var.J;
    }

    public final void l() {
        this.C.clear();
        zz3 zz3Var = this.y;
        zz3Var.g(true);
        Iterator it = zz3Var.z.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(zz3Var);
        }
        if (isVisible()) {
            return;
        }
        this.q0 = 1;
    }

    public final void m() {
        if (this.N == null) {
            this.C.add(new mz3(this, 1));
            return;
        }
        e();
        boolean zB = b(h());
        zz3 zz3Var = this.y;
        if (zB || zz3Var.getRepeatCount() == 0) {
            if (isVisible()) {
                zz3Var.J = true;
                boolean zD = zz3Var.d();
                for (Animator.AnimatorListener animatorListener : zz3Var.y) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        jm.r(animatorListener, zz3Var, zD);
                    } else {
                        animatorListener.onAnimationStart(zz3Var);
                    }
                }
                zz3Var.h((int) (zz3Var.d() ? zz3Var.b() : zz3Var.c()));
                zz3Var.C = 0L;
                zz3Var.F = 0;
                if (zz3Var.J) {
                    zz3Var.g(false);
                    Choreographer.getInstance().postFrameCallback(zz3Var);
                }
                this.q0 = 1;
            } else {
                this.q0 = 2;
            }
        }
        if (b(h())) {
            return;
        }
        Iterator it = s0.iterator();
        z14 z14VarD = null;
        while (it.hasNext()) {
            z14VarD = this.x.d((String) it.next());
            if (z14VarD != null) {
                break;
            }
        }
        if (z14VarD != null) {
            p((int) z14VarD.b);
        } else {
            p((int) (zz3Var.A < 0.0f ? zz3Var.c() : zz3Var.b()));
        }
        zz3Var.g(true);
        zz3Var.e(zz3Var.d());
        if (isVisible()) {
            return;
        }
        this.q0 = 1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3 */
    public final void n(Canvas canvas, qo0 qo0Var) {
        boolean z;
        if (this.x == null || qo0Var == null) {
            return;
        }
        if (this.Y == null) {
            this.Y = new Canvas();
            this.f0 = new RectF();
            this.g0 = new Matrix();
            this.i0 = new Matrix();
            this.Z = new Rect();
            this.a0 = new RectF();
            this.b0 = new eo3();
            this.c0 = new Rect();
            this.d0 = new Rect();
            this.e0 = new RectF();
        }
        canvas.getMatrix(this.g0);
        canvas.getClipBounds(this.Z);
        Rect rect = this.Z;
        this.a0.set(rect.left, rect.top, rect.right, rect.bottom);
        this.g0.mapRect(this.a0);
        f(this.Z, this.a0);
        boolean z2 = this.M;
        RectF rectF = this.f0;
        if (z2) {
            rectF.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            qo0Var.d(rectF, null, false);
        }
        this.g0.mapRect(this.f0);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF2 = this.f0;
        rectF2.set(rectF2.left * fWidth, rectF2.top * fHeight, rectF2.right * fWidth, rectF2.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z = !((ViewGroup) parent).getClipChildren();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF3 = this.f0;
            Rect rect2 = this.Z;
            rectF3.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        RectF rectF4 = this.f0;
        if (!k(rectF4.left) || !k(rectF4.top) || !k(rectF4.right) || !k(rectF4.bottom)) {
            mx3.b("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.f0.width());
        int iCeil2 = (int) Math.ceil(this.f0.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            mx3.b("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j = ((long) iCeil) * ((long) iCeil2);
        if (j > 50000000) {
            mx3.b("Skipping software rendering: bitmap request exceeds safe pixel count (" + j + ")");
            return;
        }
        Bitmap bitmap = this.X;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.X.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.X = bitmapCreateBitmap;
            this.Y.setBitmap(bitmapCreateBitmap);
            this.j0 = true;
        } else if (this.X.getWidth() > iCeil || this.X.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.X, 0, 0, iCeil, iCeil2);
            this.X = bitmapCreateBitmap2;
            this.Y.setBitmap(bitmapCreateBitmap2);
            this.j0 = true;
        }
        if (this.j0) {
            Matrix matrix = this.g0;
            float[] fArr = this.h0;
            matrix.getValues(fArr);
            float f = fArr[0];
            float f2 = fArr[4];
            Matrix matrix2 = this.g0;
            Matrix matrix3 = this.W;
            matrix3.set(matrix2);
            matrix3.preScale(fWidth, fHeight);
            RectF rectF5 = this.f0;
            matrix3.postTranslate(-rectF5.left, -rectF5.top);
            matrix3.postScale(1.0f / f, 1.0f / f2);
            this.X.eraseColor(0);
            this.Y.setMatrix(cr7.a);
            this.Y.scale(f, f2);
            qo0Var.h(this.Y, matrix3, this.O, null);
            this.g0.invert(this.i0);
            this.i0.mapRect(this.e0, this.f0);
            f(this.d0, this.e0);
        }
        this.c0.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.X, this.c0, this.d0, this.b0);
    }

    public final void o() {
        if (this.N == null) {
            this.C.add(new mz3(this, 0));
            return;
        }
        e();
        boolean zB = b(h());
        zz3 zz3Var = this.y;
        if (zB || zz3Var.getRepeatCount() == 0) {
            if (isVisible()) {
                zz3Var.J = true;
                zz3Var.g(false);
                Choreographer.getInstance().postFrameCallback(zz3Var);
                zz3Var.C = 0L;
                if (zz3Var.d() && zz3Var.E == zz3Var.c()) {
                    zz3Var.h(zz3Var.b());
                } else if (!zz3Var.d() && zz3Var.E == zz3Var.b()) {
                    zz3Var.h(zz3Var.c());
                }
                Iterator it = zz3Var.z.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(zz3Var);
                }
                this.q0 = 1;
            } else {
                this.q0 = 3;
            }
        }
        if (b(h())) {
            return;
        }
        p((int) (zz3Var.A < 0.0f ? zz3Var.c() : zz3Var.b()));
        zz3Var.g(true);
        zz3Var.e(zz3Var.d());
        if (isVisible()) {
            return;
        }
        this.q0 = 1;
    }

    public final void p(int i) {
        if (this.x != null) {
            this.y.h(i);
        } else {
            this.C.add(new iz3(this, i, 2));
        }
    }

    public final void q(int i) {
        if (this.x == null) {
            this.C.add(new iz3(this, i, 0));
        } else {
            zz3 zz3Var = this.y;
            zz3Var.j(zz3Var.G, i + 0.99f);
        }
    }

    public final void r(String str) {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            this.C.add(new gz3(this, str, 1));
            return;
        }
        z14 z14VarD = zy3Var.d(str);
        if (z14VarD != null) {
            q((int) (z14VarD.b + z14VarD.c));
        } else {
            p70.s(dr0.j("Cannot find marker with name ", str, "."));
        }
    }

    public final void s(int i, int i2) {
        if (this.x == null) {
            this.C.add(new hz3(this, i, i2));
        } else {
            this.y.j(i, i2 + 0.99f);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.O = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        mx3.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            int i = this.q0;
            if (i == 2) {
                m();
                return visible;
            }
            if (i == 3) {
                o();
                return visible;
            }
        } else {
            if (this.y.J) {
                l();
                this.q0 = 3;
                return visible;
            }
            if (zIsVisible) {
                this.q0 = 1;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.C.clear();
        zz3 zz3Var = this.y;
        zz3Var.g(true);
        zz3Var.e(zz3Var.d());
        if (isVisible()) {
            return;
        }
        this.q0 = 1;
    }

    public final void t(String str) {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            this.C.add(new gz3(this, str, 0));
            return;
        }
        z14 z14VarD = zy3Var.d(str);
        if (z14VarD == null) {
            p70.s(dr0.j("Cannot find marker with name ", str, "."));
        } else {
            int i = (int) z14VarD.b;
            s(i, ((int) z14VarD.c) + i);
        }
    }

    public final void u(int i) {
        if (this.x == null) {
            this.C.add(new iz3(this, i, 1));
        } else {
            zz3 zz3Var = this.y;
            zz3Var.j(i, (int) zz3Var.H);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v(String str) {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            this.C.add(new gz3(this, str, 2));
            return;
        }
        z14 z14VarD = zy3Var.d(str);
        if (z14VarD != null) {
            u((int) z14VarD.b);
        } else {
            p70.s(dr0.j("Cannot find marker with name ", str, "."));
        }
    }

    public final void w(float f) {
        zy3 zy3Var = this.x;
        if (zy3Var == null) {
            this.C.add(new kz3(this, f, 2));
        } else {
            this.y.h(le4.f(zy3Var.l, zy3Var.m, f));
        }
    }
}
