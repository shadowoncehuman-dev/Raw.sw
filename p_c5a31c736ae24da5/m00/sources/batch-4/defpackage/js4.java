package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class js4 {
    public static final is4 Companion = new is4();
    public final String a;
    public final tr4 b;

    public /* synthetic */ js4(int i, String str, tr4 tr4Var) {
        if (3 != (i & 3)) {
            f66.C(i, 3, hs4.a.d());
            throw null;
        }
        this.a = str;
        this.b = tr4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js4)) {
            return false;
        }
        js4 js4Var = (js4) obj;
        return t73.d(this.a, js4Var.a) && t73.d(this.b, js4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OTKeyValue(key=" + this.a + ", value=" + this.b + ")";
    }

    public js4(String str, tr4 tr4Var) {
        str.getClass();
        this.a = str;
        this.b = tr4Var;
    }
}
