package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gk7 implements Comparable {
    public final short x;

    public /* synthetic */ gk7(short s) {
        this.x = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return t73.g(this.x & 65535, ((gk7) obj).x & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gk7) {
            return this.x == ((gk7) obj).x;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.x);
    }

    public final String toString() {
        return String.valueOf(this.x & 65535);
    }
}
