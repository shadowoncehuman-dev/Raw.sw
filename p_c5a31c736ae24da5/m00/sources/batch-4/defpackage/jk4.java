package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jk4 {
    public final ArrayList a;
    public final int b;
    public final String c;
    public final String d;
    public final boolean e;

    public jk4(ArrayList arrayList, int i, String str, String str2, boolean z) {
        str.getClass();
        this.a = arrayList;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk4)) {
            return false;
        }
        jk4 jk4Var = (jk4) obj;
        return this.a.equals(jk4Var.a) && this.b == jk4Var.b && t73.d(this.c, jk4Var.c) && this.d.equals(jk4Var.d) && this.e == jk4Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + dr0.c(dr0.c(d37.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NativeResponseInit(headers=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", statusText=");
        dr0.s(sb, this.c, ", url=", this.d, ", redirected=");
        return bv0.k(sb, this.e, ")");
    }
}
