package io.sentry.backpressure;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.k1;
import io.sentry.l4;
import io.sentry.r5;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements b, Runnable {
    public volatile Future A;
    public final io.sentry.util.a B;
    public final SentryAndroidOptions x;
    public final l4 y;
    public int z;

    public a(SentryAndroidOptions sentryAndroidOptions) {
        l4 l4Var = l4.a;
        this.z = 0;
        this.A = null;
        this.B = new io.sentry.util.a();
        this.x = sentryAndroidOptions;
        this.y = l4Var;
    }

    @Override // io.sentry.backpressure.b
    public final int a() {
        return this.z;
    }

    public final void b(int i) {
        k1 executorService = this.x.getExecutorService();
        if (executorService.isClosed()) {
            return;
        }
        io.sentry.util.a aVar = this.B;
        aVar.e();
        try {
            try {
                this.A = executorService.b(this, i);
            } catch (RejectedExecutionException e) {
                this.x.getLogger().m(r5.WARNING, "Backpressure monitor reschedule task rejected", e);
            }
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.backpressure.b
    public final void close() {
        Future future = this.A;
        if (future != null) {
            io.sentry.util.a aVar = this.B;
            aVar.e();
            try {
                future.cancel(true);
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD = this.y.d();
        int i = this.z;
        SentryAndroidOptions sentryAndroidOptions = this.x;
        if (zD) {
            if (i > 0) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.z = 0;
        } else if (i < 10) {
            this.z = i + 1;
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.z));
        }
        b(10000);
    }

    @Override // io.sentry.backpressure.b
    public final void start() {
        b(500);
    }
}
