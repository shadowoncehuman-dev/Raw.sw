package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uz4 implements fh0 {
    public final Class x;

    public uz4(Class cls) {
        cls.getClass();
        this.x = cls;
    }

    public final Class a() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uz4) {
            return t73.d(this.x, ((uz4) obj).x);
        }
        return false;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        return this.x.toString() + " (Kotlin reflection is not available)";
    }
}
