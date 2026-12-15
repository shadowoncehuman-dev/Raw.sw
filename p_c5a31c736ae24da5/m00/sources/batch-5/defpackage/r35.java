package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r35 implements fd4 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public r35(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static r35 d(y05 y05Var) {
        int iM = y05Var.m();
        String strP = je4.p(y05Var.y(y05Var.m(), StandardCharsets.US_ASCII));
        String strY = y05Var.y(y05Var.m(), StandardCharsets.UTF_8);
        int iM2 = y05Var.m();
        int iM3 = y05Var.m();
        int iM4 = y05Var.m();
        int iM5 = y05Var.m();
        int iM6 = y05Var.m();
        byte[] bArr = new byte[iM6];
        y05Var.k(bArr, 0, iM6);
        return new r35(iM, strP, strY, iM2, iM3, iM4, iM5, bArr);
    }

    public final void b(c64 c64Var) {
        c64Var.a(this.h, this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r35.class != obj.getClass()) {
            return false;
        }
        r35 r35Var = (r35) obj;
        return this.a == r35Var.a && this.b.equals(r35Var.b) && this.c.equals(r35Var.c) && this.d == r35Var.d && this.e == r35Var.e && this.f == r35Var.f && this.g == r35Var.g && Arrays.equals(this.h, r35Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((dr0.c(dr0.c((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
