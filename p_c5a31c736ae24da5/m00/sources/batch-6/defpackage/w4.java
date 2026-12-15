package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w4 implements a12 {
    public final x4 a = new x4("audio/ac3");
    public final y05 b = new y05(2786);
    public boolean c;

    public final int b(b12 b12Var, ka2 ka2Var) {
        y05 y05Var = this.b;
        int i = b12Var.read(y05Var.a, 0, 2786);
        if (i == -1) {
            return -1;
        }
        y05Var.N(0);
        y05Var.M(i);
        boolean z = this.c;
        x4 x4Var = this.a;
        if (!z) {
            x4Var.o = 0L;
            this.c = true;
        }
        x4Var.a(y05Var);
        return 0;
    }

    public final boolean c(b12 b12Var) {
        q81 q81Var;
        int iH;
        y05 y05Var = new y05(10);
        int i = 0;
        while (true) {
            q81Var = (q81) b12Var;
            q81Var.h(y05Var.a, 0, 10, false);
            y05Var.N(0);
            if (y05Var.D() != 4801587) {
                break;
            }
            y05Var.O(3);
            int iZ = y05Var.z();
            i += iZ + 10;
            q81Var.a(iZ, false);
        }
        q81Var.C = 0;
        q81Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            q81Var.h(y05Var.a, 0, 6, false);
            y05Var.N(0);
            if (y05Var.H() != 2935) {
                q81Var.C = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                q81Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = y05Var.a;
                if (bArr.length < 6) {
                    iH = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iH = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iH = a51.h((b & 192) >> 6, b & 63);
                }
                if (iH == -1) {
                    break;
                }
                q81Var.a(iH - 6, false);
            }
        }
        return false;
    }

    public final void d(long j, long j2) {
        this.c = false;
        this.a.b();
    }

    public final void f(c12 c12Var) {
        this.a.c(c12Var, new yt5(0, 1));
        c12Var.o();
        c12Var.v(new tu(-9223372036854775807L));
    }

    public final void a() {
    }
}
