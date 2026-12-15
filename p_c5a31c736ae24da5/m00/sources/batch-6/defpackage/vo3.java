package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vo3 {
    public final String a;

    public vo3(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vo3) {
            return this.a.equals(((vo3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bv0.j(new StringBuilder("StringHeaderFactory{value='"), this.a, "'}");
    }
}
