package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kh0 {
    public final wi4 a;
    public final ke5 b;
    public final g00 c;
    public final dt6 d;

    public kh0(wi4 wi4Var, ke5 ke5Var, g00 g00Var, dt6 dt6Var) {
        wi4Var.getClass();
        ke5Var.getClass();
        dt6Var.getClass();
        this.a = wi4Var;
        this.b = ke5Var;
        this.c = g00Var;
        this.d = dt6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kh0)) {
            return false;
        }
        kh0 kh0Var = (kh0) obj;
        return t73.d(this.a, kh0Var.a) && t73.d(this.b, kh0Var.b) && this.c.equals(kh0Var.c) && t73.d(this.d, kh0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.a + ", classProto=" + this.b + ", metadataVersion=" + this.c + ", sourceElement=" + this.d + ')';
    }
}
