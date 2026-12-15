package io.sentry.hints;

import io.sentry.ILogger;
import io.sentry.protocol.w;
import io.sentry.r5;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c implements f {
    public final CountDownLatch x = new CountDownLatch(1);
    public final long y;
    public final ILogger z;

    public c(long j, ILogger iLogger) {
        this.y = j;
        this.z = iLogger;
    }

    @Override // io.sentry.hints.f
    public final boolean d() {
        try {
            return this.x.await(this.y, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.z.m(r5.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e);
            return false;
        }
    }

    public abstract boolean f(w wVar);

    public abstract void g(w wVar);
}
