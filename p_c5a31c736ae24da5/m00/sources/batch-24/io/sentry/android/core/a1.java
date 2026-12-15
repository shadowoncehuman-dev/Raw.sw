package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.r5;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a1 implements io.sentry.hints.d, io.sentry.hints.h, io.sentry.hints.k, io.sentry.hints.f {
    public final long A;
    public final ILogger B;
    public CountDownLatch z = new CountDownLatch(1);
    public boolean x = false;
    public boolean y = false;

    public a1(long j, ILogger iLogger) {
        this.A = j;
        io.sentry.util.c.s(iLogger, "ILogger is required.");
        this.B = iLogger;
    }

    @Override // io.sentry.hints.h
    public final boolean a() {
        return this.x;
    }

    @Override // io.sentry.hints.k
    public final void b(boolean z) {
        this.y = z;
        this.z.countDown();
    }

    @Override // io.sentry.hints.h
    public final void c(boolean z) {
        this.x = z;
    }

    @Override // io.sentry.hints.f
    public final boolean d() {
        try {
            return this.z.await(this.A, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.B.m(r5.ERROR, "Exception while awaiting on lock.", e);
            return false;
        }
    }

    @Override // io.sentry.hints.k
    public final boolean e() {
        return this.y;
    }
}
