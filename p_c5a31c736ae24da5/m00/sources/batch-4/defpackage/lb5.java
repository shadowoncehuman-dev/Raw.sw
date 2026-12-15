package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lb5 extends ty2 {
    public final String b;
    public final byte[] c;

    public lb5(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lb5.class != obj.getClass()) {
            return false;
        }
        lb5 lb5Var = (lb5) obj;
        return this.b.equals(lb5Var.b) && Arrays.equals(this.c, lb5Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + dr0.c(527, 31, this.b);
    }

    public final String toString() {
        return ((ty2) this).a + ": owner=" + this.b;
    }
}
