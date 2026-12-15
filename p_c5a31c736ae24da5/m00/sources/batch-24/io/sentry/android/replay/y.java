package io.sentry.android.replay;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y implements Closeable {
    public final AtomicBoolean x = new AtomicBoolean(false);
    public final io.sentry.util.a y = new io.sentry.util.a();
    public final io.sentry.android.core.f0 z = new io.sentry.android.core.f0(1, this);
    public final x A = new x(this);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.set(true);
        this.z.clear();
    }
}
