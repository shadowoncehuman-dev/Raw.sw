package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g0 {
    public final int a;
    public final byte[] b;

    public g0(byte[] bArr) {
        this.a = bj2.j(bArr);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g0)) {
            return false;
        }
        return Arrays.equals(this.b, ((g0) obj).b);
    }

    public final int hashCode() {
        return this.a;
    }
}
