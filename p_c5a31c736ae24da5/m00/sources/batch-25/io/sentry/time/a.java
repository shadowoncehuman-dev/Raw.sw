package io.sentry.time;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public final c a;
    public final long b;

    public a(c cVar, long j) {
        this.a = cVar;
        this.b = j;
    }

    public static a a(c cVar, long j, TimeUnit timeUnit) {
        if (j < 0) {
            return new a(cVar, cVar.a());
        }
        return new a(cVar, timeUnit.toNanos(j) + cVar.a());
    }

    public final boolean b() {
        return this.a.a() - this.b >= 0;
    }
}
