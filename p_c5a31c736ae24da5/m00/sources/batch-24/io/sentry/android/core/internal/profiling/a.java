package io.sentry.android.core.internal.profiling;

import io.sentry.profiling.c;
import io.sentry.protocol.w;
import io.sentry.y4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public final w a;
    public final y4 b;
    public volatile y4 c = null;
    public c d = c.UNKNOWN;

    public a(w wVar, y4 y4Var) {
        this.a = wVar;
        this.b = y4Var;
    }

    public final synchronized void a(c cVar) {
        if (this.d == c.NOT_RECORDED) {
            return;
        }
        this.d = cVar;
    }
}
