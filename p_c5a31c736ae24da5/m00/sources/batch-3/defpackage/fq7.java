package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fq7 extends ty2 {
    public final String b;
    public final String c;

    public fq7(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fq7.class != obj.getClass()) {
            return false;
        }
        fq7 fq7Var = (fq7) obj;
        return ((ty2) this).a.equals(((ty2) fq7Var).a) && Objects.equals(this.b, fq7Var.b) && this.c.equals(fq7Var.c);
    }

    public final int hashCode() {
        int iC = dr0.c(527, 31, ((ty2) this).a);
        String str = this.b;
        return this.c.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return ((ty2) this).a + ": url=" + this.c;
    }
}
