package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class om0 extends ty2 {
    public final String b;
    public final String c;
    public final String d;

    public om0(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || om0.class != obj.getClass()) {
            return false;
        }
        om0 om0Var = (om0) obj;
        return this.c.equals(om0Var.c) && this.b.equals(om0Var.b) && Objects.equals(this.d, om0Var.d);
    }

    public final int hashCode() {
        int iC = dr0.c(dr0.c(527, 31, this.b), 31, this.c);
        String str = this.d;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return ((ty2) this).a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
