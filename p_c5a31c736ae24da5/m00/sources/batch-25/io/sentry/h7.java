package io.sentry;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h7 implements l2 {
    public static final h7 y = new h7("00000000-0000-0000-0000-000000000000".replace("-", "").substring(0, 16));
    public volatile String x;

    public h7(String str) {
        Objects.requireNonNull(str, "value is required");
        this.x = str;
    }

    public final String a() {
        String str;
        String str2 = this.x;
        if (str2 != null) {
            return str2;
        }
        synchronized (this) {
            try {
                str = this.x;
                if (str == null) {
                    byte[] bArr = new byte[8];
                    io.sentry.util.o.a().b(bArr);
                    byte b = (byte) (bArr[6] & 15);
                    bArr[6] = b;
                    bArr[6] = (byte) (b | 64);
                    long j = 0;
                    for (int i = 0; i < 8; i++) {
                        j = (j << 8) | ((long) (bArr[i] & 255));
                    }
                    char[] cArr = new char[16];
                    io.sentry.util.r.a(cArr, j);
                    String str3 = new String(cArr);
                    this.x = str3;
                    str = str3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h7.class != obj.getClass()) {
            return false;
        }
        return a().equals(((h7) obj).a());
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
