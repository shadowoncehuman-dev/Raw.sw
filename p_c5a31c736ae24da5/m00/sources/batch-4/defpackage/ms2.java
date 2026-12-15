package defpackage;

import android.os.SystemClock;
import io.sentry.a2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ms2 extends vy {
    public int g;

    public final void b(long j, long j2, long j3, List list, e44[] e44VarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.g, jElapsedRealtime)) {
            for (int i = ((vy) this).b - 1; i >= 0; i--) {
                if (!a(i, jElapsedRealtime)) {
                    this.g = i;
                    return;
                }
            }
            a2.f();
        }
    }

    public final int d() {
        return this.g;
    }

    public final int m() {
        return 0;
    }

    public final Object p() {
        return null;
    }
}
