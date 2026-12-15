package io.sentry.transport;

import io.sentry.l0;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface g extends Closeable {
    void a(boolean z);

    void b(long j);

    p c();

    default boolean d() {
        return true;
    }

    void g0(io.sentry.internal.debugmeta.c cVar, l0 l0Var);
}
