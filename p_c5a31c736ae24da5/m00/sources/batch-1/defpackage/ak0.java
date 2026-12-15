package defpackage;

import com.facebook.animated.gif.GifImage;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ak0 extends r71 {
    public fk6 A;
    public boolean B;

    @Override // defpackage.bk0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                fk6 fk6Var = this.A;
                if (fk6Var == null) {
                    return;
                }
                this.A = null;
                synchronized (fk6Var) {
                    s71.w((s71) fk6Var.z);
                    fk6Var.z = null;
                    s71.B((ArrayList) fk6Var.A);
                    fk6Var.A = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bk0, defpackage.wz2
    public final synchronized int getHeight() {
        fk6 fk6Var;
        fk6Var = this.A;
        return fk6Var == null ? 0 : ((GifImage) fk6Var.y).h();
    }

    @Override // defpackage.bk0, defpackage.wz2
    public final synchronized int getWidth() {
        fk6 fk6Var;
        fk6Var = this.A;
        return fk6Var == null ? 0 : ((GifImage) fk6Var.y).k();
    }

    @Override // defpackage.bk0
    public final synchronized boolean isClosed() {
        return this.A == null;
    }

    @Override // defpackage.zw, defpackage.bk0
    public final boolean m() {
        return this.B;
    }

    @Override // defpackage.bk0
    public final synchronized int r0() {
        fk6 fk6Var;
        fk6Var = this.A;
        return fk6Var == null ? 0 : ((GifImage) fk6Var.y).j();
    }
}
