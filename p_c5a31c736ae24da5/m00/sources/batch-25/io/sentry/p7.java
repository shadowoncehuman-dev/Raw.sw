package io.sentry;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p7 extends io.sentry.hints.c implements io.sentry.hints.i, io.sentry.hints.l {
    public final AtomicReference A;

    public p7(long j, ILogger iLogger) {
        super(j, iLogger);
        this.A = new AtomicReference();
    }

    public final boolean f(io.sentry.protocol.w wVar) {
        io.sentry.protocol.w wVar2 = (io.sentry.protocol.w) this.A.get();
        return wVar2 != null && wVar2.equals(wVar);
    }

    public final void g(io.sentry.protocol.w wVar) {
        this.A.set(wVar);
    }
}
