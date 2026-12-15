package defpackage;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t71 extends zw implements bk0 {
    public static final /* synthetic */ int F = 0;
    public s71 A;
    public volatile Bitmap B;
    public final q33 C;
    public final int D;
    public final int E;

    public t71(s71 s71Var, q33 q33Var, int i, int i2) {
        s71 s71VarP = s71Var.p();
        s71VarP.getClass();
        this.A = s71VarP;
        this.B = (Bitmap) s71VarP.J();
        this.C = q33Var;
        this.D = i;
        this.E = i2;
    }

    public final q33 a0() {
        return this.C;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        s71 s71Var;
        synchronized (this) {
            s71Var = this.A;
            this.A = null;
            this.B = null;
        }
        if (s71Var != null) {
            s71Var.close();
        }
    }

    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        g12.u("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", new Object[]{t71.class.getSimpleName(), Integer.valueOf(System.identityHashCode(this))});
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public final int getHeight() {
        int i;
        if (this.D % 180 != 0 || (i = this.E) == 5 || i == 7) {
            Bitmap bitmap = this.B;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getWidth();
        }
        Bitmap bitmap2 = this.B;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getHeight();
    }

    public final int getWidth() {
        int i;
        if (this.D % 180 != 0 || (i = this.E) == 5 || i == 7) {
            Bitmap bitmap = this.B;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getHeight();
        }
        Bitmap bitmap2 = this.B;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getWidth();
    }

    public final synchronized boolean isClosed() {
        return this.A == null;
    }

    public final int r0() {
        return BitmapUtil.getSizeInBytes(this.B);
    }

    public t71(Bitmap bitmap, e46 e46Var, q33 q33Var) {
        this.B = bitmap;
        Bitmap bitmap2 = this.B;
        e46Var.getClass();
        this.A = s71.o0(bitmap2, e46Var, s71.C);
        this.C = q33Var;
        this.D = 0;
        this.E = 0;
    }
}
