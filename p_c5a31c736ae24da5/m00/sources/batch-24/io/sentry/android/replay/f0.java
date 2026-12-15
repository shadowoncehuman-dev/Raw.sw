package io.sentry.android.replay;

import android.os.Handler;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.r5;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 implements Runnable {
    public b0 A;
    public final AtomicBoolean B;
    public final SentryAndroidOptions x;
    public final io.sentry.d y;
    public a0 z;

    public f0(SentryAndroidOptions sentryAndroidOptions, io.sentry.d dVar) {
        dVar.getClass();
        this.x = sentryAndroidOptions;
        this.y = dVar;
        this.B = new AtomicBoolean(true);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.B.get();
        SentryAndroidOptions sentryAndroidOptions = this.x;
        if (!z) {
            if (sentryAndroidOptions.getSessionReplay().o) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Not capturing frames, recording is not running.", new Object[0]);
                return;
            }
            return;
        }
        try {
            if (sentryAndroidOptions.getSessionReplay().o) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing a frame.", new Object[0]);
            }
            a0 a0Var = this.z;
            if (a0Var != null) {
                a0Var.b();
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to capture a frame", th);
        }
        if (sentryAndroidOptions.getSessionReplay().o) {
            ILogger logger = sentryAndroidOptions.getLogger();
            r5 r5Var = r5.DEBUG;
            StringBuilder sb = new StringBuilder("Posting the capture runnable again, frame rate is ");
            b0 b0Var = this.A;
            logger.t(r5Var, dr0.l(sb, b0Var != null ? b0Var.e : 1, " fps."), new Object[0]);
        }
        b0 b0Var2 = this.A;
        if (((Handler) this.y.x).postDelayed(this, 1000 / ((long) (b0Var2 != null ? b0Var2.e : 1)))) {
            return;
        }
        sentryAndroidOptions.getLogger().t(r5.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
    }
}
