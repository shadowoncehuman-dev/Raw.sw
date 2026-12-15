package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class b35 {
    public static final a35 Companion = new a35();
    public final String a;
    public final boolean b;

    public /* synthetic */ b35(String str, int i, boolean z) {
        if (3 != (i & 3)) {
            f66.C(i, 3, z25.a.d());
            throw null;
        }
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b35)) {
            return false;
        }
        b35 b35Var = (b35) obj;
        return t73.d(this.a, b35Var.a) && this.b == b35Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PersistedBundleDefaults(environment=" + this.a + ", isJsDev=" + this.b + ")";
    }

    public b35(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }
}
