package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class kt4 {
    public static final jt4 Companion = new jt4();
    public final String a;
    public final String b;

    public /* synthetic */ kt4(String str, int i, String str2) {
        if (3 != (i & 3)) {
            f66.C(i, 3, it4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt4)) {
            return false;
        }
        kt4 kt4Var = (kt4) obj;
        return t73.d(this.a, kt4Var.a) && t73.d(this.b, kt4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return dr0.k("OTScope(name=", this.a, ", version=", this.b, ")");
    }

    public kt4() {
        this.a = "expo-observe";
        this.b = "58.0.15";
    }
}
