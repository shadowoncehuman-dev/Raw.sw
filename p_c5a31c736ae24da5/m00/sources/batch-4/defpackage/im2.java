package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class im2 extends ty2 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public im2(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || im2.class != obj.getClass()) {
            return false;
        }
        im2 im2Var = (im2) obj;
        return Objects.equals(this.b, im2Var.b) && this.c.equals(im2Var.c) && this.d.equals(im2Var.d) && Arrays.equals(this.e, im2Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + dr0.c(dr0.c((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return ((ty2) this).a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
