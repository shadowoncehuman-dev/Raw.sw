package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s46 {
    public final q46 a;
    public final r46 b;
    public final String c;

    public s46(q46 q46Var, r46 r46Var, String str) {
        str.getClass();
        this.a = q46Var;
        this.b = r46Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s46)) {
            return false;
        }
        s46 s46Var = (s46) obj;
        return this.a.equals(s46Var.a) && this.b.equals(s46Var.b) && t73.d(this.c, s46Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResponsePartInfo(responseHeaderData=");
        sb.append(this.a);
        sb.append(", responsePartHeaderData=");
        sb.append(this.b);
        sb.append(", body=");
        return bv0.j(sb, this.c, ")");
    }
}
