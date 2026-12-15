package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ij7 implements Comparable {
    public final byte x;

    public /* synthetic */ ij7(byte b) {
        this.x = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return t73.g(this.x & 255, ((ij7) obj).x & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ij7) {
            return this.x == ((ij7) obj).x;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.x);
    }

    public final String toString() {
        return String.valueOf(this.x & 255);
    }
}
