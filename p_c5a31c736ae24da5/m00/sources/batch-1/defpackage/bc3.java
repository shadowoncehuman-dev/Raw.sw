package defpackage;

import android.os.SystemClock;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bc3 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ dc3 y;

    public /* synthetic */ bc3(dc3 dc3Var, int i) {
        this.x = i;
        this.y = dc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        or1 or1Var;
        int i;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                dc3 dc3Var = this.y;
                long jUptimeMillis = SystemClock.uptimeMillis();
                synchronized (dc3Var) {
                    or1Var = dc3Var.e;
                    i = dc3Var.f;
                    dc3Var.e = null;
                    dc3Var.f = 0;
                    dc3Var.g = 3;
                    dc3Var.i = jUptimeMillis;
                    break;
                }
                try {
                    if (dc3.d(or1Var, i)) {
                        dc3Var.b.b(or1Var, i);
                        break;
                    }
                    return;
                } finally {
                    or1.i(or1Var);
                    dc3Var.b();
                }
            default:
                dc3 dc3Var2 = this.y;
                dc3Var2.a.execute(dc3Var2.c);
                return;
        }
    }
}
