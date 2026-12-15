package io.sentry;

import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n5 extends y4 {
    public final Instant x = Instant.now();

    @Override // io.sentry.y4
    public final long d() {
        return (this.x.getEpochSecond() * 1000000000) + ((long) this.x.getNano());
    }
}
