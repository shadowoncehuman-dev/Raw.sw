package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e04 implements x10 {
    public static final Bitmap.Config G = Bitmap.Config.ARGB_8888;
    public final long A;
    public long B;
    public int C;
    public int D;
    public int E;
    public int F;
    public final cr6 x;
    public final Set y;
    public final pr2 z;

    public e04(long j) {
        cr6 cr6Var = new cr6();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(b02.e());
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.A = j;
        this.x = cr6Var;
        this.y = setUnmodifiableSet;
        this.z = new pr2(29);
    }

    public final void a() {
        Log.v("LruBitmapPool", "Hits=" + this.C + ", misses=" + this.D + ", puts=" + this.E + ", evictions=" + this.F + ", currentSize=" + this.B + ", maxSize=" + this.A + "\nStrategy=" + this.x);
    }

    @Override // defpackage.x10
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapC = c(i, i2, config);
        if (bitmapC != null) {
            return bitmapC;
        }
        if (config == null) {
            config = G;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public final synchronized Bitmap c(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == b02.e()) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.x.b(i, i2, config != null ? config : G);
            if (bitmapB == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.x.getClass();
                    Log.d("LruBitmapPool", "Missing bitmap=".concat(cr6.c(hl0.I(config) * i * i2, config)));
                }
                this.D++;
            } else {
                this.C++;
                long j = this.B;
                this.x.getClass();
                this.B = j - ((long) hl0.H(bitmapB));
                this.z.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.x.getClass();
                Log.v("LruBitmapPool", "Get bitmap=".concat(cr6.c(hl0.I(config) * i * i2, config)));
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    public final synchronized void d(long j) {
        while (this.B > j) {
            try {
                cr6 cr6Var = this.x;
                Bitmap bitmap = (Bitmap) cr6Var.b.u();
                if (bitmap != null) {
                    cr6Var.a(Integer.valueOf(hl0.H(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        a();
                    }
                    this.B = 0L;
                    return;
                }
                this.z.getClass();
                long j2 = this.B;
                this.x.getClass();
                this.B = j2 - ((long) hl0.H(bitmap));
                this.F++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Evicting bitmap=");
                    this.x.getClass();
                    sb.append(cr6.c(hl0.H(bitmap), bitmap.getConfig()));
                    Log.d("LruBitmapPool", sb.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    a();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.x10
    public final synchronized void g(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.x.getClass();
                if (hl0.H(bitmap) <= this.A && this.y.contains(bitmap.getConfig())) {
                    this.x.getClass();
                    int iH = hl0.H(bitmap);
                    this.x.e(bitmap);
                    this.z.getClass();
                    this.E++;
                    this.B += (long) iH;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.x.getClass();
                        Log.v("LruBitmapPool", "Put bitmap in pool=".concat(cr6.c(hl0.H(bitmap), bitmap.getConfig())));
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        a();
                    }
                    d(this.A);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb = new StringBuilder("Reject bitmap from pool, bitmap: ");
                this.x.getClass();
                sb.append(cr6.c(hl0.H(bitmap), bitmap.getConfig()));
                sb.append(", is mutable: ");
                sb.append(bitmap.isMutable());
                sb.append(", is allowed config: ");
                sb.append(this.y.contains(bitmap.getConfig()));
                Log.v("LruBitmapPool", sb.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.x10
    public final Bitmap h(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapC = c(i, i2, config);
        if (bitmapC != null) {
            bitmapC.eraseColor(0);
            return bitmapC;
        }
        if (config == null) {
            config = G;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.x10
    public final void j(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || i >= 20) {
            k();
        } else if (i >= 20 || i == 15) {
            d(this.A / 2);
        }
    }

    @Override // defpackage.x10
    public final void k() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        d(0L);
    }
}
