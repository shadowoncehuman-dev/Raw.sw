package defpackage;

import io.sentry.a2;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jo3 implements rp1 {
    public final String a;
    public final int b;
    public final y05 c;
    public final be0 d;
    public pd7 e;
    public String f;
    public ue2 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public jo3(String str, int i) {
        this.a = str;
        this.b = i;
        y05 y05Var = new y05(1024);
        this.c = y05Var;
        byte[] bArr = y05Var.a;
        this.d = new be0(bArr, bArr.length);
        this.l = -9223372036854775807L;
    }

    public final void a(y05 y05Var) throws b15 {
        int i;
        boolean zH;
        this.e.getClass();
        while (y05Var.a() > 0) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 != 1) {
                    y05 y05Var2 = this.c;
                    be0 be0Var = this.d;
                    if (i2 == 2) {
                        int iA = ((this.k & (-225)) << 8) | y05Var.A();
                        this.j = iA;
                        if (iA > y05Var2.a.length) {
                            y05Var2.K(iA);
                            byte[] bArr = y05Var2.a;
                            be0Var.getClass();
                            be0Var.p(bArr, bArr.length);
                        }
                        this.i = 0;
                        this.h = 3;
                    } else {
                        if (i2 != 3) {
                            a2.f();
                            return;
                        }
                        int iMin = Math.min(y05Var.a(), this.j - this.i);
                        y05Var.k(be0Var.b, this.i, iMin);
                        int i3 = this.i + iMin;
                        this.i = i3;
                        if (i3 == this.j) {
                            be0Var.q(0);
                            if (be0Var.h()) {
                                if (this.m) {
                                }
                                this.h = 0;
                            } else {
                                this.m = true;
                                int i4 = be0Var.i(1);
                                int i5 = i4 == 1 ? be0Var.i(1) : 0;
                                this.n = i5;
                                if (i5 != 0) {
                                    throw b15.a(null, null);
                                }
                                if (i4 == 1) {
                                    be0Var.i((be0Var.i(2) + 1) * 8);
                                }
                                if (!be0Var.h()) {
                                    throw b15.a(null, null);
                                }
                                this.o = be0Var.i(6);
                                int i6 = be0Var.i(4);
                                int i7 = be0Var.i(3);
                                if (i6 != 0 || i7 != 0) {
                                    throw b15.a(null, null);
                                }
                                if (i4 == 0) {
                                    int iG = be0Var.g();
                                    int iB = be0Var.b();
                                    u0 u0VarZ = q40.z(be0Var, true);
                                    this.v = u0VarZ.a;
                                    this.s = u0VarZ.b;
                                    this.u = u0VarZ.c;
                                    int iB2 = iB - be0Var.b();
                                    be0Var.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    be0Var.j(bArr2, iB2);
                                    te2 te2Var = new te2();
                                    te2Var.a = this.f;
                                    te2Var.l = je4.p("video/mp2t");
                                    te2Var.m = je4.p("audio/mp4a-latm");
                                    te2Var.j = this.v;
                                    te2Var.E = this.u;
                                    te2Var.F = this.s;
                                    te2Var.p = Collections.singletonList(bArr2);
                                    te2Var.d = this.a;
                                    te2Var.f = this.b;
                                    ue2 ue2Var = new ue2(te2Var);
                                    if (!ue2Var.equals(this.g)) {
                                        this.g = ue2Var;
                                        this.t = 1024000000 / ((long) ue2Var.G);
                                        this.e.g(ue2Var);
                                    }
                                } else {
                                    int i8 = be0Var.i((be0Var.i(2) + 1) * 8);
                                    int iB3 = be0Var.b();
                                    u0 u0VarZ2 = q40.z(be0Var, true);
                                    this.v = u0VarZ2.a;
                                    this.s = u0VarZ2.b;
                                    this.u = u0VarZ2.c;
                                    be0Var.t(i8 - (iB3 - be0Var.b()));
                                }
                                int i9 = be0Var.i(3);
                                this.p = i9;
                                if (i9 == 0) {
                                    be0Var.t(8);
                                } else if (i9 == 1) {
                                    be0Var.t(9);
                                } else if (i9 == 3 || i9 == 4 || i9 == 5) {
                                    be0Var.t(6);
                                } else {
                                    if (i9 != 6 && i9 != 7) {
                                        a2.f();
                                        return;
                                    }
                                    be0Var.t(1);
                                }
                                boolean zH2 = be0Var.h();
                                this.q = zH2;
                                this.r = 0L;
                                if (zH2) {
                                    if (i4 == 1) {
                                        this.r = be0Var.i((be0Var.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = be0Var.h();
                                            this.r = (this.r << 8) + ((long) be0Var.i(8));
                                        } while (zH);
                                    }
                                }
                                if (be0Var.h()) {
                                    be0Var.t(8);
                                }
                            }
                            if (this.n != 0) {
                                throw b15.a(null, null);
                            }
                            if (this.o != 0) {
                                throw b15.a(null, null);
                            }
                            if (this.p != 0) {
                                throw b15.a(null, null);
                            }
                            int i10 = 0;
                            do {
                                i = be0Var.i(8);
                                i10 += i;
                            } while (i == 255);
                            int iG2 = be0Var.g();
                            if ((iG2 & 7) == 0) {
                                y05Var2.N(iG2 >> 3);
                            } else {
                                be0Var.j(y05Var2.a, i10 * 8);
                                y05Var2.N(0);
                            }
                            this.e.e(i10, y05Var2);
                            t78.s(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i10, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                be0Var.t((int) this.r);
                            }
                            this.h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iA2 = y05Var.A();
                    if ((iA2 & 224) == 224) {
                        this.k = iA2;
                        this.h = 2;
                    } else if (iA2 != 86) {
                        this.h = 0;
                    }
                }
            } else if (y05Var.A() == 86) {
                this.h = 1;
            }
        }
    }

    public final void b() {
        this.h = 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        yt5Var.a();
        yt5Var.b();
        this.e = c12Var.u(yt5Var.e, 1);
        yt5Var.b();
        this.f = (String) yt5Var.b;
    }

    public final void e(int i, long j) {
        this.l = j;
    }

    public final void d(boolean z) {
    }
}
