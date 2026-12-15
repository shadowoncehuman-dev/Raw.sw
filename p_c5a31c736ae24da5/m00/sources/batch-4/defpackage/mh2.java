package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mh2 {
    public final pd7 a;
    public qd7 d;
    public qa1 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final ue2 j;
    public boolean m;
    public final ld7 b = new ld7();
    public final y05 c = new y05();
    public final y05 k = new y05(1);
    public final y05 l = new y05();

    public mh2(pd7 pd7Var, qd7 qd7Var, qa1 qa1Var, ue2 ue2Var) {
        this.a = pd7Var;
        this.d = qd7Var;
        this.e = qa1Var;
        this.j = ue2Var;
        this.d = qd7Var;
        this.e = qa1Var;
        pd7Var.g(ue2Var);
        e();
    }

    public final int a() {
        int i;
        if (this.m) {
            i = this.b.j[this.f] ? 1 : 0;
        } else {
            i = this.d.g[this.f];
        }
        return b() != null ? 1073741824 | i : i;
    }

    public final kd7 b() {
        if (this.m) {
            ld7 ld7Var = this.b;
            qa1 qa1Var = ld7Var.a;
            String str = sq7.a;
            int i = qa1Var.a;
            kd7 kd7Var = ld7Var.m;
            if (kd7Var == null) {
                kd7[] kd7VarArr = this.d.a.l;
                kd7Var = kd7VarArr == null ? null : kd7VarArr[i];
            }
            if (kd7Var != null && kd7Var.a) {
                return kd7Var;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.m) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        y05 y05Var;
        kd7 kd7VarB = b();
        if (kd7VarB == null) {
            return 0;
        }
        int length = kd7VarB.d;
        ld7 ld7Var = this.b;
        if (length != 0) {
            y05Var = ld7Var.n;
        } else {
            byte[] bArr = kd7VarB.e;
            String str = sq7.a;
            int length2 = bArr.length;
            y05 y05Var2 = this.l;
            y05Var2.L(bArr, length2);
            length = bArr.length;
            y05Var = y05Var2;
        }
        boolean z = ld7Var.k && ld7Var.l[this.f];
        boolean z2 = z || i2 != 0;
        y05 y05Var3 = this.k;
        y05Var3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        y05Var3.N(0);
        pd7 pd7Var = this.a;
        pd7Var.b(y05Var3, 1, 1);
        pd7Var.b(y05Var, length, 1);
        if (!z2) {
            return length + 1;
        }
        y05 y05Var4 = this.c;
        if (!z) {
            y05Var4.K(8);
            byte[] bArr2 = y05Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            pd7Var.b(y05Var4, 8, 1);
            return length + 9;
        }
        y05 y05Var5 = ld7Var.n;
        int iH = y05Var5.H();
        y05Var5.O(-2);
        int i3 = (iH * 6) + 2;
        if (i2 != 0) {
            y05Var4.K(i3);
            byte[] bArr3 = y05Var4.a;
            y05Var5.k(bArr3, 0, i3);
            int i4 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i4 >> 8) & 255);
            bArr3[3] = (byte) (i4 & 255);
        } else {
            y05Var4 = y05Var5;
        }
        pd7Var.b(y05Var4, i3, 1);
        return length + 1 + i3;
    }

    public final void e() {
        ld7 ld7Var = this.b;
        ld7Var.d = 0;
        ld7Var.p = 0L;
        ld7Var.q = false;
        ld7Var.k = false;
        ld7Var.o = false;
        ld7Var.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.m = false;
    }
}
