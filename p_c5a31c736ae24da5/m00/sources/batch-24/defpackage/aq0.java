package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class aq0 {
    public static final aq0 e;
    public static final aq0 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        ug0 ug0Var = ug0.r;
        ug0 ug0Var2 = ug0.s;
        ug0 ug0Var3 = ug0.t;
        ug0 ug0Var4 = ug0.l;
        ug0 ug0Var5 = ug0.n;
        ug0 ug0Var6 = ug0.m;
        ug0 ug0Var7 = ug0.o;
        ug0 ug0Var8 = ug0.q;
        ug0 ug0Var9 = ug0.p;
        ug0[] ug0VarArr = {ug0Var, ug0Var2, ug0Var3, ug0Var4, ug0Var5, ug0Var6, ug0Var7, ug0Var8, ug0Var9};
        ug0[] ug0VarArr2 = {ug0Var, ug0Var2, ug0Var3, ug0Var4, ug0Var5, ug0Var6, ug0Var7, ug0Var8, ug0Var9, ug0.j, ug0.k, ug0.h, ug0.i, ug0.f, ug0.g, ug0.e};
        zp0 zp0Var = new zp0();
        zp0Var.b((ug0[]) Arrays.copyOf(ug0VarArr, 9));
        wb7 wb7Var = wb7.y;
        wb7 wb7Var2 = wb7.z;
        zp0Var.e(new wb7[]{wb7Var, wb7Var2});
        zp0Var.y = true;
        zp0Var.a();
        zp0 zp0Var2 = new zp0();
        zp0Var2.b((ug0[]) Arrays.copyOf(ug0VarArr2, 16));
        zp0Var2.e(new wb7[]{wb7Var, wb7Var2});
        zp0Var2.y = true;
        e = zp0Var2.a();
        zp0 zp0Var3 = new zp0();
        zp0Var3.b((ug0[]) Arrays.copyOf(ug0VarArr2, 16));
        zp0Var3.e(new wb7[]{wb7Var, wb7Var2, wb7.A, wb7.B});
        zp0Var3.y = true;
        zp0Var3.a();
        f = new aq0(false, false, null, null);
    }

    public aq0(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ug0.b.m(str));
        }
        return gl0.b1(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !rq7.i(strArr, sSLSocket.getEnabledProtocols(), gl4.y)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || rq7.i(strArr2, sSLSocket.getEnabledCipherSuites(), ug0.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(pb6.n(str));
        }
        return gl0.b1(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aq0)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        aq0 aq0Var = (aq0) obj;
        boolean z = aq0Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, aq0Var.c) && Arrays.equals(this.d, aq0Var.d) && this.b == aq0Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
