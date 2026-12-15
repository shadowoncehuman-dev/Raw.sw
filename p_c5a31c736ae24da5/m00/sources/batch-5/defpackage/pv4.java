package defpackage;

import io.sentry.a2;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pv4 implements a12 {
    public c12 a;
    public u07 b;
    public boolean c;

    /* JADX WARN: Code duplicated, block: B:70:0x0172 */
    /* JADX WARN: Code duplicated, block: B:71:0x0173 */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            if (!g(b12Var)) {
                throw b15.a(null, "Failed to determine bitstream type");
            }
            b12Var.r();
        }
        if (!this.c) {
            pd7 pd7VarU = this.a.u(0, 1);
            this.a.o();
            u07 u07Var = this.b;
            u07Var.c = this.a;
            u07Var.b = pd7VarU;
            u07Var.d(true);
            this.c = true;
        }
        u07 u07Var2 = this.b;
        rv4 rv4Var = u07Var2.a;
        u07Var2.b.getClass();
        String str = sq7.a;
        int i = u07Var2.h;
        if (i != 0) {
            if (i == 1) {
                b12Var.t((int) u07Var2.f);
                u07Var2.h = 2;
                return 0;
            }
            if (i != 2) {
                if (i == 3) {
                    return -1;
                }
                a2.f();
                return 0;
            }
            long jB = u07Var2.d.b(b12Var);
            if (jB >= 0) {
                ka2Var.b = jB;
                return 1;
            }
            if (jB < -1) {
                u07Var2.a(-(jB + 2));
            }
            if (!u07Var2.l) {
                zh6 zh6VarE = u07Var2.d.e();
                zh6VarE.getClass();
                u07Var2.c.v(zh6VarE);
                u07Var2.b.d(zh6VarE.f());
                u07Var2.l = true;
            }
            if (u07Var2.k <= 0 && !rv4Var.b(b12Var)) {
                u07Var2.h = 3;
                return -1;
            }
            u07Var2.k = 0L;
            y05 y05Var = rv4Var.b;
            long jB2 = u07Var2.b(y05Var);
            if (jB2 >= 0) {
                long j = u07Var2.g;
                if (j + jB2 >= u07Var2.e) {
                    long j2 = (j * 1000000) / ((long) u07Var2.i);
                    u07Var2.b.e(y05Var.c, y05Var);
                    u07Var2.b.a(j2, 1, y05Var.c, 0, null);
                    u07Var2.e = -1L;
                }
            }
            u07Var2.g += jB2;
            return 0;
        }
        while (true) {
            boolean zB = rv4Var.b(b12Var);
            y05 y05Var2 = rv4Var.b;
            if (!zB) {
                u07Var2.h = 3;
                return -1;
            }
            long position = b12Var.getPosition();
            long j3 = u07Var2.f;
            u07Var2.k = position - j3;
            if (!u07Var2.c(y05Var2, j3, u07Var2.j)) {
                ue2 ue2Var = (ue2) u07Var2.j.x;
                u07Var2.i = ue2Var.G;
                if (!u07Var2.m) {
                    u07Var2.b.g(ue2Var);
                    u07Var2.m = true;
                }
                x40 x40Var = (x40) u07Var2.j.y;
                if (x40Var == null) {
                    if (b12Var.getLength() == -1) {
                        u07Var2.d = new ta4(8);
                    } else {
                        sv4 sv4Var = rv4Var.a;
                        u07Var2.d = new ia1(u07Var2, u07Var2.f, b12Var.getLength(), sv4Var.d + sv4Var.e, sv4Var.b, (sv4Var.a & 4) != 0);
                    }
                    u07Var2.h = 2;
                    bArr = y05Var2.a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    y05Var2.L(Arrays.copyOf(bArr, Math.max(65025, y05Var2.c)), y05Var2.c);
                    return 0;
                }
                u07Var2.d = x40Var;
                u07Var2.h = 2;
                bArr = y05Var2.a;
                if (bArr.length == 65025) {
                    return 0;
                }
                y05Var2.L(Arrays.copyOf(bArr, Math.max(65025, y05Var2.c)), y05Var2.c);
                return 0;
            }
            u07Var2.f = b12Var.getPosition();
        }
    }

    public final boolean c(b12 b12Var) {
        try {
            return g(b12Var);
        } catch (b15 unused) {
            return false;
        }
    }

    public final void d(long j, long j2) {
        u07 u07Var = this.b;
        if (u07Var != null) {
            rv4 rv4Var = u07Var.a;
            sv4 sv4Var = rv4Var.a;
            sv4Var.a = 0;
            sv4Var.b = 0L;
            sv4Var.c = 0;
            sv4Var.d = 0;
            sv4Var.e = 0;
            rv4Var.b.K(0);
            rv4Var.c = -1;
            rv4Var.e = false;
            if (j == 0) {
                u07Var.d(!u07Var.l);
                return;
            }
            if (u07Var.h != 0) {
                long j3 = (((long) u07Var.i) * j2) / 1000000;
                u07Var.e = j3;
                tv4 tv4Var = u07Var.d;
                String str = sq7.a;
                tv4Var.g(j3);
                u07Var.h = 2;
            }
        }
    }

    public final void f(c12 c12Var) {
        this.a = c12Var;
    }

    public final boolean g(b12 b12Var) {
        boolean zH;
        sv4 sv4Var = new sv4();
        if (sv4Var.a(b12Var, true) && (sv4Var.a & 2) == 2) {
            int iMin = Math.min(sv4Var.e, 8);
            y05 y05Var = new y05(iMin);
            b12Var.x(y05Var.a, 0, iMin);
            y05Var.N(0);
            if (y05Var.a() >= 5 && y05Var.A() == 127 && y05Var.C() == 1179402563) {
                this.b = new la2();
                return true;
            }
            y05Var.N(0);
            try {
                zH = u53.H(1, y05Var, true);
            } catch (b15 unused) {
                zH = false;
            }
            if (zH) {
                this.b = new f08();
            } else {
                y05Var.N(0);
                if (iy4.e(y05Var, iy4.o)) {
                    this.b = new iy4();
                }
            }
            return true;
        }
        return false;
    }

    public final void a() {
    }
}
