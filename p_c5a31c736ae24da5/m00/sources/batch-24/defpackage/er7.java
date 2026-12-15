package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class er7 implements Comparable, Serializable {
    public static final er7 z = new er7(0L, 0L);
    public final long x;
    public final long y;

    public er7(long j, long j2) {
        this.x = j;
        this.y = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        er7 er7Var = (er7) obj;
        er7Var.getClass();
        long j = er7Var.x;
        long j2 = this.x;
        if (j2 != j) {
            return Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
        }
        return Long.compare(this.y ^ Long.MIN_VALUE, er7Var.y ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof er7)) {
            return false;
        }
        er7 er7Var = (er7) obj;
        return this.x == er7Var.x && this.y == er7Var.y;
    }

    public final int hashCode() {
        return Long.hashCode(this.x ^ this.y);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        vv.p(this.x, bArr, 0, 0, 4);
        bArr[8] = 45;
        vv.p(this.x, bArr, 9, 4, 6);
        bArr[13] = 45;
        vv.p(this.x, bArr, 14, 6, 8);
        bArr[18] = 45;
        vv.p(this.y, bArr, 19, 0, 2);
        bArr[23] = 45;
        vv.p(this.y, bArr, 24, 2, 8);
        return new String(bArr, qf0.a);
    }
}
