package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class gy3 implements Iterable, ni3 {
    public final long x;
    public final long y;
    public final long z;

    public gy3(long j, long j2, long j3) {
        if (j3 == 0) {
            p70.s("Step must be non-zero.");
            throw null;
        }
        if (j3 == Long.MIN_VALUE) {
            p70.s("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.x = j;
        if (j3 > 0) {
            if (j < j2) {
                long j4 = j2 % j3;
                long j5 = j % j3;
                long j6 = ((j4 < 0 ? j4 + j3 : j4) - (j5 < 0 ? j5 + j3 : j5)) % j3;
                j2 -= j6 < 0 ? j6 + j3 : j6;
            }
        } else {
            if (j3 >= 0) {
                p70.s("Step is zero.");
                throw null;
            }
            if (j > j2) {
                long j7 = -j3;
                long j8 = j % j7;
                long j9 = j2 % j7;
                long j10 = ((j8 < 0 ? j8 + j7 : j8) - (j9 < 0 ? j9 + j7 : j9)) % j7;
                j2 += j10 < 0 ? j10 + j7 : j10;
            }
        }
        this.y = j2;
        this.z = j3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof gy3)) {
            return false;
        }
        if (isEmpty() && ((gy3) obj).isEmpty()) {
            return true;
        }
        gy3 gy3Var = (gy3) obj;
        return this.x == gy3Var.x && this.y == gy3Var.y && this.z == gy3Var.z;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.x;
        long j2 = this.y;
        long j3 = (((j ^ (j >>> 32)) * 31) + (j2 ^ (j2 >>> 32))) * 31;
        long j4 = this.z;
        return (int) (j3 + (j4 ^ (j4 >>> 32)));
    }

    public boolean isEmpty() {
        long j = this.z;
        long j2 = this.y;
        long j3 = this.x;
        if (j > 0) {
            return j3 > j2;
        }
        return j3 < j2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new hy3(this.x, this.y, this.z);
    }

    public String toString() {
        StringBuilder sb;
        long j = this.z;
        long j2 = this.y;
        long j3 = this.x;
        if (j > 0) {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append("..");
            sb.append(j2);
            sb.append(" step ");
            sb.append(j);
        } else {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append(" downTo ");
            sb.append(j2);
            sb.append(" step ");
            sb.append(-j);
        }
        return sb.toString();
    }
}
