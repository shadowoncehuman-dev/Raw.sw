package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fe extends ty2 {
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public fe(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    public final void b(c64 c64Var) {
        c64Var.a(this.e, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fe.class != obj.getClass()) {
            return false;
        }
        fe feVar = (fe) obj;
        return this.d == feVar.d && this.b.equals(feVar.b) && Objects.equals(this.c, feVar.c) && Arrays.equals(this.e, feVar.e);
    }

    public final int hashCode() {
        int iC = dr0.c((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return ((ty2) this).a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
