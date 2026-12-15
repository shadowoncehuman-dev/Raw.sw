package io.sentry.exception;

import io.sentry.protocol.o;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends RuntimeException {
    public final boolean A;
    public final o x;
    public final Throwable y;
    public final Thread z;

    public a(o oVar, Throwable th, Thread thread, boolean z) {
        this.x = oVar;
        io.sentry.util.c.s(th, "Throwable is required.");
        this.y = th;
        this.z = thread;
        this.A = z;
    }
}
