package defpackage;

import android.os.SystemClock;
import com.facebook.react.modules.core.JavaTimerManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cb3 implements Runnable {
    public final long x;
    public volatile boolean y;
    public final /* synthetic */ JavaTimerManager z;

    public cb3(JavaTimerManager javaTimerManager, long j) {
        this.z = javaTimerManager;
        this.x = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if (this.y) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - (this.x / 1000000);
        long jCurrentTimeMillis = System.currentTimeMillis() - jUptimeMillis;
        if (16.666666f - jUptimeMillis < 1.0f) {
            return;
        }
        JavaTimerManager javaTimerManager = this.z;
        synchronized (javaTimerManager.C) {
            z = javaTimerManager.L;
        }
        if (z) {
            this.z.y.callIdleCallbacks(jCurrentTimeMillis);
        }
        this.z.I = null;
    }
}
