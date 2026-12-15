package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class j63 implements Iterable, ni3 {
    public final int x;
    public final int y;
    public final int z;

    public j63(int i, int i2, int i3) {
        if (i3 == 0) {
            p70.s("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            p70.s("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.x = i;
        this.y = vl8.t(i, i2, i3);
        this.z = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j63)) {
            return false;
        }
        if (isEmpty() && ((j63) obj).isEmpty()) {
            return true;
        }
        j63 j63Var = (j63) obj;
        return this.x == j63Var.x && this.y == j63Var.y && this.z == j63Var.z;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.x * 31) + this.y) * 31) + this.z;
    }

    public boolean isEmpty() {
        int i = this.y;
        int i2 = this.z;
        int i3 = this.x;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new k63(this.x, this.y, this.z);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.y;
        int i2 = this.z;
        int i3 = this.x;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
