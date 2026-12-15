package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w implements l2 {
    public static final w y = new w("00000000-0000-0000-0000-000000000000".replace("-", ""));
    public volatile String x;

    public w(String str) {
        String str2 = str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
        if (str2.length() == 32 || str2.length() == 36) {
            this.x = str2.length() == 36 ? str2.replace("-", "") : str2;
        } else {
            p70.s("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ".concat(str));
            throw null;
        }
    }

    public final String a() {
        String strN;
        String str = this.x;
        if (str != null) {
            return str;
        }
        synchronized (this) {
            try {
                strN = this.x;
                if (strN == null) {
                    strN = io.sentry.config.a.n();
                    this.x = strN;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        return a().equals(((w) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.d(a());
    }

    public final String toString() {
        return a();
    }
}
