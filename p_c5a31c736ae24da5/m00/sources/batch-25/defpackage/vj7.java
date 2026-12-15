package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vj7 implements Comparable {
    public final int x;

    public /* synthetic */ vj7(int i) {
        this.x = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return t73.g(this.x ^ Integer.MIN_VALUE, ((vj7) obj).x ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vj7) {
            return this.x == ((vj7) obj).x;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.x);
    }

    public final String toString() {
        return String.valueOf(((long) this.x) & 4294967295L);
    }
}
