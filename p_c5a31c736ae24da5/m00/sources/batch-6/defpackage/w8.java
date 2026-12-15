package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w8 implements a12 {
    public final y05 c;
    public final be0 d;
    public c12 e;
    public long f;
    public boolean h;
    public boolean i;
    public final x8 a = new x8(0, null, "audio/mp4a-latm", true);
    public final y05 b = new y05(2048);
    public long g = -1L;

    public w8(int i) {
        y05 y05Var = new y05(10);
        this.c = y05Var;
        byte[] bArr = y05Var.a;
        this.d = new be0(bArr, bArr.length);
    }

    public final int b(b12 b12Var, ka2 ka2Var) {
        this.e.getClass();
        b12Var.getLength();
        y05 y05Var = this.b;
        int i = b12Var.read(y05Var.a, 0, 2048);
        boolean z = i == -1;
        if (!this.i) {
            this.e.v(new tu(-9223372036854775807L));
            this.i = true;
        }
        if (z) {
            return -1;
        }
        y05Var.N(0);
        y05Var.M(i);
        boolean z2 = this.h;
        x8 x8Var = this.a;
        if (!z2) {
            x8Var.u = this.f;
            this.h = true;
        }
        x8Var.a(y05Var);
        return 0;
    }

    public final boolean c(b12 b12Var) {
        y05 y05Var;
        int i = 0;
        while (true) {
            y05Var = this.c;
            b12Var.x(y05Var.a, 0, 10);
            y05Var.N(0);
            if (y05Var.D() != 4801587) {
                break;
            }
            y05Var.O(3);
            int iZ = y05Var.z();
            i += iZ + 10;
            b12Var.k(iZ);
        }
        b12Var.r();
        b12Var.k(i);
        if (this.g == -1) {
            this.g = i;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = i;
        do {
            q81 q81Var = (q81) b12Var;
            q81Var.h(y05Var.a, 0, 2, false);
            y05Var.N(0);
            if ((y05Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                q81Var.h(y05Var.a, 0, 4, false);
                be0 be0Var = this.d;
                be0Var.q(14);
                int i5 = be0Var.i(13);
                if (i5 <= 6) {
                    i4++;
                    q81Var.C = 0;
                    q81Var.a(i4, false);
                } else {
                    q81Var.a(i5 - 6, false);
                    i3 += i5;
                }
            } else {
                i4++;
                q81Var.C = 0;
                q81Var.a(i4, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i4 - i < 8192);
        return false;
    }

    public final void d(long j, long j2) {
        this.h = false;
        this.a.b();
        this.f = j2;
    }

    public final void f(c12 c12Var) {
        this.e = c12Var;
        this.a.c(c12Var, new yt5(0, 1));
        c12Var.o();
    }

    public final void a() {
    }
}
