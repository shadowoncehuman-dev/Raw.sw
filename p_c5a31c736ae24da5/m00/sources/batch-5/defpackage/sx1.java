package defpackage;

import android.media.MediaFormat;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sx1 implements xt7, nc0, j75 {
    public nc0 A;
    public xt7 x;
    public nc0 y;
    public xt7 z;

    public final void a(long j, float[] fArr) {
        nc0 nc0Var = this.A;
        if (nc0Var != null) {
            nc0Var.a(j, fArr);
        }
        nc0 nc0Var2 = this.y;
        if (nc0Var2 != null) {
            nc0Var2.a(j, fArr);
        }
    }

    public final void b() {
        nc0 nc0Var = this.A;
        if (nc0Var != null) {
            nc0Var.b();
        }
        nc0 nc0Var2 = this.y;
        if (nc0Var2 != null) {
            nc0Var2.b();
        }
    }

    public final void c(int i, Object obj) {
        if (i == 7) {
            this.x = (xt7) obj;
            return;
        }
        if (i == 8) {
            this.y = (nc0) obj;
            return;
        }
        if (i != 10000) {
            return;
        }
        ou6 ou6Var = (ou6) obj;
        if (ou6Var == null) {
            this.z = null;
            this.A = null;
        } else {
            this.z = ou6Var.getVideoFrameMetadataListener();
            this.A = ou6Var.getCameraMotionListener();
        }
    }

    public final void d(long j, long j2, ue2 ue2Var, MediaFormat mediaFormat) {
        xt7 xt7Var = this.z;
        if (xt7Var != null) {
            xt7Var.d(j, j2, ue2Var, mediaFormat);
        }
        xt7 xt7Var2 = this.x;
        if (xt7Var2 != null) {
            xt7Var2.d(j, j2, ue2Var, mediaFormat);
        }
    }
}
