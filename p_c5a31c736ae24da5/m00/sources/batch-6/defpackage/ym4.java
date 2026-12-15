package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ym4 {
    public final String a;
    public final String b;
    public final int c;
    public final Long d;

    public ym4(String str, String str2, int i, Long l) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym4)) {
            return false;
        }
        ym4 ym4Var = (ym4) obj;
        return this.a.equals(ym4Var.a) && this.b.equals(ym4Var.b) && this.c == ym4Var.c && t73.d(this.d, ym4Var.d);
    }

    public final int hashCode() {
        int iD = d37.d(this.c, dr0.c(this.a.hashCode() * 31, 31, this.b), 31);
        Long l = this.d;
        return iD + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("Redirect(fromUrl=", this.a, ", toUrl=", this.b, ", statusCode=");
        sbO.append(this.c);
        sbO.append(", respondedAtMs=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
