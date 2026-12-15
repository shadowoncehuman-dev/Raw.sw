package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d42 {
    public final boolean a;
    public final int b;
    public final String c;

    public d42(String str, int i, boolean z) {
        this.a = z;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d42)) {
            return false;
        }
        d42 d42Var = (d42) obj;
        return this.a == d42Var.a && this.b == d42Var.b && t73.d(this.c, d42Var.c);
    }

    public final int hashCode() {
        int iD = d37.d(this.b, Boolean.hashCode(this.a) * 31, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PatchResponseMetadata(hasImBsdiff=");
        sb.append(this.a);
        sb.append(", statusCode=");
        sb.append(this.b);
        sb.append(", expoBaseUpdateId=");
        return bv0.j(sb, this.c, ")");
    }
}
