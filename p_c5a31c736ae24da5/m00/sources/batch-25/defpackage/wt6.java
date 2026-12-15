package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wt6 {
    public final String a;
    public final vi4 b;
    public final String c;
    public final String d;
    public final String e;

    public wt6(String str, vi4 vi4Var, String str2, String str3) {
        this.a = str;
        this.b = vi4Var;
        this.c = str2;
        this.d = str3;
        this.e = str + '.' + (vi4Var + '(' + str2 + ')' + str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt6)) {
            return false;
        }
        wt6 wt6Var = (wt6) obj;
        return this.a.equals(wt6Var.a) && this.b.equals(wt6Var.b) && this.c.equals(wt6Var.c) && this.d.equals(wt6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + dr0.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NameAndSignature(classInternalName=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", parameters=");
        sb.append(this.c);
        sb.append(", returnType=");
        return d37.k(sb, this.d, ')');
    }
}
