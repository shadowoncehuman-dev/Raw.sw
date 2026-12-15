package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jg1 {
    public final ol7 a;
    public final boolean b;
    public final boolean c;

    public jg1(ol7 ol7Var, boolean z, boolean z2) {
        ol7Var.getClass();
        this.a = ol7Var;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jg1)) {
            return false;
        }
        jg1 jg1Var = (jg1) obj;
        return t73.d(this.a, jg1Var.a) && this.b == jg1Var.b && this.c == jg1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bv0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DestinationSpec(path=");
        sb.append(this.a);
        sb.append(", overwrite=");
        sb.append(this.b);
        sb.append(", isDirectory=");
        return bv0.k(sb, this.c, ")");
    }
}
