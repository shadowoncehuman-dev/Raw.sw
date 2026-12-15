package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ph2 extends Drawable implements Animatable {
    public final Matrix A;
    public final HashSet B;
    public Bitmap C;
    public final j9 D;
    public final c7 E;
    public boolean F;
    public final HashSet G;
    public boolean H;
    public final Paint x;
    public final gi2 y;
    public final PaintFlagsDrawFilter z;

    public ph2(gi2 gi2Var) {
        Paint paint = new Paint();
        this.x = paint;
        this.z = new PaintFlagsDrawFilter(0, 3);
        this.A = new Matrix();
        this.B = new HashSet();
        this.D = new j9(this, Looper.getMainLooper(), 4);
        this.E = new c7(18, this);
        this.F = true;
        this.G = new HashSet();
        this.H = false;
        paint.setAntiAlias(true);
        this.y = gi2Var;
    }

    public final int a() {
        int allocationByteCount;
        gi2 gi2Var = this.y;
        synchronized (gi2Var.k) {
            try {
                allocationByteCount = 0;
                for (Bitmap bitmap : gi2Var.j) {
                    if (!bitmap.isRecycled()) {
                        allocationByteCount += bitmap.getAllocationByteCount();
                    }
                }
                ByteBuffer byteBuffer = gi2Var.m;
                if (byteBuffer != null) {
                    allocationByteCount += byteBuffer.capacity();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Bitmap bitmap2 = this.C;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            allocationByteCount += this.C.getAllocationByteCount();
        }
        return Math.max(1, allocationByteCount);
    }

    public final void b() {
        gi2 gi2Var = this.y;
        gi2Var.b.post(new ei2(gi2Var, this, 0));
        if (this.F) {
            gi2Var.t();
        } else {
            if (gi2Var.n()) {
                return;
            }
            gi2Var.t();
        }
    }

    public final void c() {
        gi2 gi2Var = this.y;
        gi2Var.b.post(new ei2(gi2Var, this, 1));
        if (this.F) {
            gi2Var.v();
        } else {
            gi2Var.b.post(new di2(gi2Var, 1));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.C;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.z);
        canvas.drawBitmap(this.C, this.A, this.x);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (this.H) {
            return -1;
        }
        try {
            return this.y.b().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (this.H) {
            return -1;
        }
        try {
            return this.y.b().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        Iterator it = new HashSet(this.G).iterator();
        while (it.hasNext()) {
            Drawable.Callback callback = (Drawable.Callback) ((WeakReference) it.next()).get();
            if (callback != null && callback != super.getCallback()) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.y.n();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.x.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        gi2 gi2Var = this.y;
        int i5 = gi2Var.i();
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        Handler handler = gi2Var.b;
        int iC = gi2Var.c(iWidth, iHeight);
        if (iC != gi2Var.i()) {
            boolean zN = gi2Var.n();
            handler.removeCallbacks(gi2Var.h);
            handler.post(new fi2(gi2Var, iC, zN));
        }
        float f = iC;
        this.A.setScale(((getBounds().width() * 1.0f) * f) / gi2Var.b().width(), ((getBounds().height() * 1.0f) * f) / gi2Var.b().height());
        if (iC != i5) {
            this.C = Bitmap.createBitmap(gi2Var.b().width() / iC, gi2Var.b().height() / iC, Bitmap.Config.ARGB_8888);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.x.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        Drawable.Callback callback = super.getCallback();
        HashSet hashSet = this.G;
        boolean z3 = false;
        for (WeakReference weakReference : new HashSet(hashSet)) {
            Drawable.Callback callback2 = (Drawable.Callback) weakReference.get();
            if (callback2 == null) {
                arrayList.add(weakReference);
            } else if (callback2 == callback) {
                z3 = true;
            } else {
                callback2.invalidateDrawable(this);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.remove((WeakReference) it.next());
        }
        if (!z3) {
            hashSet.add(new WeakReference(callback));
        }
        if (this.F) {
            gi2 gi2Var = this.y;
            if (z) {
                if (!gi2Var.n()) {
                    b();
                }
            } else if (gi2Var.n()) {
                c();
            }
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        gi2 gi2Var = this.y;
        if (gi2Var.n()) {
            gi2Var.v();
        }
        gi2Var.b.post(new di2(gi2Var, 4));
        b();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        c();
    }
}
