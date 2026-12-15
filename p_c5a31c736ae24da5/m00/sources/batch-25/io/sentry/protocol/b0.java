package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum b0 implements l2 {
    AUTO,
    ALL,
    ALL_BUT_FIRST,
    NONE;

    public void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.d(toString().toLowerCase(Locale.ROOT));
    }
}
