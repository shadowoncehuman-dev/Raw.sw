package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dc3 {
    public final Executor a;
    public final cc3 b;
    public final bc3 c = new bc3(this, 0);
    public final bc3 d = new bc3(this, 1);
    public or1 e = null;
    public int f = 0;
    public int g = 1;
    public long h = 0L;
    public long i = 0L;

    public dc3(Executor executor, cc3 cc3Var) {
        this.a = executor;
        this.b = cc3Var;
    }

    public static boolean d(or1 or1Var, int i) {
        if (!((i & 1) == 1)) {
            if (!((i & 4) == 4) && !or1.K(or1Var)) {
                return false;
            }
        }
        return true;
    }

    public final void a(long j) {
        bc3 bc3Var = this.d;
        if (j <= 0) {
            bc3Var.run();
            return;
        }
        if (v05.f == null) {
            v05.f = Executors.newSingleThreadScheduledExecutor();
        }
        v05.f.schedule(bc3Var, j, TimeUnit.MILLISECONDS);
    }

    public final void b() {
        boolean z;
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                z = true;
                if (this.g == 4) {
                    jMax = Math.max(this.i + 100, jUptimeMillis);
                    this.h = jUptimeMillis;
                    this.g = 2;
                } else {
                    this.g = 1;
                    jMax = 0;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            a(jMax - jUptimeMillis);
        }
    }

    public final void c() {
        boolean z;
        long j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (d(this.e, this.f)) {
                    int iY = bv0.y(this.g);
                    if (iY != 0) {
                        if (iY == 2) {
                            this.g = 4;
                        }
                        j = 0;
                        z = false;
                    } else {
                        long jMax = Math.max(this.i + 100, jUptimeMillis);
                        this.h = jUptimeMillis;
                        this.g = 2;
                        z = true;
                        j = jMax;
                    }
                    if (z) {
                        a(j - jUptimeMillis);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(or1 or1Var, int i) {
        or1 or1Var2;
        if (!d(or1Var, i)) {
            return false;
        }
        synchronized (this) {
            or1Var2 = this.e;
            this.e = or1.e(or1Var);
            this.f = i;
        }
        or1.i(or1Var2);
        return true;
    }
}
