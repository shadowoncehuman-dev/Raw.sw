package io.sentry.android.core.performance;

import android.os.SystemClock;
import io.sentry.w5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g implements Comparable {
    public long A;
    public String x;
    public long y;
    public long z;

    public final long a() {
        if (e()) {
            return this.A - this.z;
        }
        return 0L;
    }

    public final w5 b() {
        if (d()) {
            return new w5(this.y * 1000000);
        }
        return null;
    }

    public final boolean c() {
        return this.A == 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.y, ((g) obj).y);
    }

    public final boolean d() {
        return this.z != 0;
    }

    public final boolean e() {
        return this.A != 0;
    }

    public final void f(long j) {
        this.z = j;
        this.y = System.currentTimeMillis() - (SystemClock.uptimeMillis() - this.z);
    }
}
