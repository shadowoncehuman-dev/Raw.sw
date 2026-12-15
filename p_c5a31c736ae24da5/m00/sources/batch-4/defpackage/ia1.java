package defpackage;

import io.sentry.a2;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ia1 implements tv4 {
    public final u07 A;
    public int B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public final sv4 x;
    public final long y;
    public final long z;

    public ia1(u07 u07Var, long j, long j2, long j3, long j4, boolean z) {
        t78.g(j >= 0 && j2 > j);
        this.A = u07Var;
        this.y = j;
        this.z = j2;
        if (j3 == j2 - j || z) {
            this.C = j4;
            this.B = 4;
        } else {
            this.B = 0;
        }
        this.x = new sv4();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2 */
    @Override // defpackage.tv4
    public final long b(b12 b12Var) {
        long j;
        long jK;
        int i = this.B;
        long j2 = this.z;
        sv4 sv4Var = this.x;
        if (i == 0) {
            long position = b12Var.getPosition();
            this.D = position;
            this.B = 1;
            long j3 = j2 - 65307;
            if (j3 > position) {
                return j3;
            }
        } else if (i != 1) {
            if (i == 2) {
                if (this.F == this.G) {
                    jK = -1;
                } else {
                    long position2 = b12Var.getPosition();
                    if (sv4Var.b(b12Var, this.G)) {
                        sv4Var.a(b12Var, false);
                        b12Var.r();
                        long j4 = this.E;
                        long j5 = sv4Var.b;
                        long j6 = j4 - j5;
                        j = 2;
                        int i2 = sv4Var.d + sv4Var.e;
                        if (0 > j6 || j6 >= 72000) {
                            if (j6 < 0) {
                                this.G = position2;
                                this.I = j5;
                            } else {
                                this.F = b12Var.getPosition() + ((long) i2);
                                this.H = sv4Var.b;
                            }
                            long j7 = this.G;
                            long j8 = this.F;
                            if (j7 - j8 < 100000) {
                                this.G = j8;
                                jK = j8;
                            } else {
                                long position3 = b12Var.getPosition() - (((long) i2) * (j6 <= 0 ? 2L : 1L));
                                long j9 = this.G;
                                long j10 = this.F;
                                jK = sq7.k((((j9 - j10) * j6) / (this.I - this.H)) + position3, j10, j9 - 1);
                            }
                        } else {
                            jK = -1;
                        }
                    } else {
                        jK = this.F;
                        if (jK == position2) {
                            c82.l("No ogg page can be found.");
                            return 0L;
                        }
                    }
                    if (jK != -1) {
                        return jK;
                    }
                    this.B = 3;
                }
                j = 2;
                if (jK != -1) {
                    return jK;
                }
                this.B = 3;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        return -1L;
                    }
                    a2.f();
                    return 0L;
                }
                j = 2;
            }
            while (true) {
                sv4Var.b(b12Var, -1L);
                sv4Var.a(b12Var, false);
                if (sv4Var.b > this.E) {
                    b12Var.r();
                    this.B = 4;
                    return -(this.H + j);
                }
                b12Var.t(sv4Var.d + sv4Var.e);
                this.F = b12Var.getPosition();
                this.H = sv4Var.b;
            }
        }
        sv4Var.a = 0;
        sv4Var.b = 0L;
        sv4Var.c = 0;
        sv4Var.d = 0;
        sv4Var.e = 0;
        if (!sv4Var.b(b12Var, -1L)) {
            p70.p();
            return 0L;
        }
        sv4Var.a(b12Var, false);
        b12Var.t(sv4Var.d + sv4Var.e);
        long j11 = sv4Var.b;
        while ((sv4Var.a & 4) != 4 && sv4Var.b(b12Var, -1L) && b12Var.getPosition() < j2 && sv4Var.a(b12Var, true)) {
            try {
                b12Var.t(sv4Var.d + sv4Var.e);
                j11 = sv4Var.b;
            } catch (EOFException unused) {
            }
        }
        this.C = j11;
        this.B = 4;
        return this.D;
    }

    @Override // defpackage.tv4
    public final zh6 e() {
        if (this.C != 0) {
            return new ha1(this);
        }
        return null;
    }

    @Override // defpackage.tv4
    public final void g(long j) {
        this.E = sq7.k(j, 0L, this.C - 1);
        this.B = 2;
        this.F = this.y;
        this.G = this.z;
        this.H = 0L;
        this.I = this.C;
    }
}
