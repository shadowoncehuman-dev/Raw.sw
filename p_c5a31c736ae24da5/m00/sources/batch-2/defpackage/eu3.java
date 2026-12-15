package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eu3 {
    public final ql a;
    public final int b;
    public final int c;
    public final int d;

    public eu3(ql qlVar, int i, int i2, int i3) {
        qlVar.getClass();
        this.a = qlVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu3)) {
            return false;
        }
        eu3 eu3Var = (eu3) obj;
        return t73.d(this.a, eu3Var.a) && this.b == eu3Var.b && this.c == eu3Var.c && this.d == eu3Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d37.d(this.c, d37.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "AssetLoadProgress(asset=" + this.a + ", successfulAssetCount=" + this.b + ", failedAssetCount=" + this.c + ", totalAssetCount=" + this.d + ")";
    }
}
