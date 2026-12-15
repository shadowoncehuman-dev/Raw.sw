package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pu {
    public final String a;
    public final byte[] b;
    public final hb5 c;

    public pu(String str, byte[] bArr, hb5 hb5Var) {
        this.a = str;
        this.b = bArr;
        this.c = hb5Var;
    }

    public static n21 a() {
        n21 n21Var = new n21();
        n21Var.z = hb5.x;
        return n21Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pu) {
            pu puVar = (pu) obj;
            if (this.a.equals(puVar.a) && Arrays.equals(this.b, puVar.b) && this.c.equals(puVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return bv0.j(sb, strEncodeToString, ")");
    }
}
