package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sv4 {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final y05 g = new y05(255);

    public final boolean a(b12 b12Var, boolean z) throws b15, EOFException {
        boolean zH;
        boolean zH2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        y05 y05Var = this.g;
        y05Var.K(27);
        try {
            zH = b12Var.h(y05Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zH = false;
        }
        if (zH && y05Var.C() == 1332176723) {
            if (y05Var.A() == 0) {
                this.a = y05Var.A();
                this.b = y05Var.p();
                y05Var.r();
                y05Var.r();
                y05Var.r();
                int iA = y05Var.A();
                this.c = iA;
                this.d = iA + 27;
                y05Var.K(iA);
                try {
                    zH2 = b12Var.h(y05Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zH2 = false;
                }
                if (zH2) {
                    for (int i = 0; i < this.c; i++) {
                        int iA2 = y05Var.A();
                        this.f[i] = iA2;
                        this.e += iA2;
                    }
                    return true;
                }
            } else if (!z) {
                throw b15.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(b12 b12Var, long j) {
        boolean zH;
        t78.g(b12Var.getPosition() == b12Var.i());
        y05 y05Var = this.g;
        y05Var.K(4);
        while (true) {
            if (j != -1 && b12Var.getPosition() + 4 >= j) {
                break;
            }
            try {
                zH = b12Var.h(y05Var.a, 0, 4, true);
            } catch (EOFException unused) {
                zH = false;
            }
            if (!zH) {
                break;
            }
            y05Var.N(0);
            if (y05Var.C() == 1332176723) {
                b12Var.r();
                return true;
            }
            b12Var.t(1);
        }
        do {
            if (j != -1 && b12Var.getPosition() >= j) {
                break;
            }
        } while (b12Var.n(1) != -1);
        return false;
    }
}
