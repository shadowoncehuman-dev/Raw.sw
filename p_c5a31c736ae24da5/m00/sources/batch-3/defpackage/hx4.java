package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hx4 {
    public float c;
    public float d;
    public int a = Integer.MIN_VALUE;
    public int b = Integer.MIN_VALUE;
    public long e = -11L;

    public final boolean a(int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.e;
        boolean z = (jUptimeMillis - j <= 10 && this.a == i && this.b == i2) ? false : true;
        if (jUptimeMillis - j != 0) {
            this.c = (i - this.a) / (jUptimeMillis - j);
            this.d = (i2 - this.b) / (jUptimeMillis - j);
        }
        this.e = jUptimeMillis;
        this.a = i;
        this.b = i2;
        return z;
    }
}
