package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class iy3 extends gy3 {
    public static final iy3 A = new iy3(1L, 0L);

    public iy3(long j, long j2) {
        super(j, j2, 1L);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iy3)) {
            return false;
        }
        if (isEmpty() && ((iy3) obj).isEmpty()) {
            return true;
        }
        iy3 iy3Var = (iy3) obj;
        return ((gy3) this).x == ((gy3) iy3Var).x && ((gy3) this).y == ((gy3) iy3Var).y;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = ((gy3) this).x;
        long j2 = 31 * (j ^ (j >>> 32));
        long j3 = ((gy3) this).y;
        return (int) (j2 + (j3 ^ (j3 >>> 32)));
    }

    public final boolean isEmpty() {
        return ((gy3) this).x > ((gy3) this).y;
    }

    public final String toString() {
        return ((gy3) this).x + ".." + ((gy3) this).y;
    }
}
