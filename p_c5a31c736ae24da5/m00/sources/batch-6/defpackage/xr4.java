package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class xr4 {
    public static final wr4 Companion = new wr4();
    public final String a;
    public final tr4 b;

    public /* synthetic */ xr4(int i, String str, tr4 tr4Var) {
        if (3 != (i & 3)) {
            f66.C(i, 3, vr4.a.d());
            throw null;
        }
        this.a = str;
        this.b = tr4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr4)) {
            return false;
        }
        xr4 xr4Var = (xr4) obj;
        return t73.d(this.a, xr4Var.a) && t73.d(this.b, xr4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OTAttribute(key=" + this.a + ", value=" + this.b + ")";
    }

    public xr4(String str, tr4 tr4Var) {
        str.getClass();
        this.a = str;
        this.b = tr4Var;
    }
}
