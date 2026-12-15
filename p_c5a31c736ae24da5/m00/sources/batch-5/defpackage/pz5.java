package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pz5 {
    public final hh7 a;
    public final String b;
    public final boolean c;

    public pz5(hh7 hh7Var, String str, boolean z) {
        hh7Var.getClass();
        str.getClass();
        this.a = hh7Var;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz5)) {
            return false;
        }
        pz5 pz5Var = (pz5) obj;
        return t73.d(this.a, pz5Var.a) && t73.d(this.b, pz5Var.b) && this.c == pz5Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + dr0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PropertyDescriptor(typeConverter=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", isRequired=");
        return bv0.k(sb, this.c, ")");
    }
}
