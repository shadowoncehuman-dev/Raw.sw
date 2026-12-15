package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a00 extends ty2 {
    public final byte[] b;

    public a00(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a00.class != obj.getClass()) {
            return false;
        }
        a00 a00Var = (a00) obj;
        return this.a.equals(a00Var.a) && Arrays.equals(this.b, a00Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + dr0.c(527, 31, this.a);
    }
}
