package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lf5 extends xl2 {
    public static final lf5 E;
    public static final pg3 F = new pg3(20);
    public int A;
    public kf5 B;
    public byte C;
    public int D;
    public final w80 x;
    public int y;
    public int z;

    static {
        lf5 lf5Var = new lf5();
        E = lf5Var;
        lf5Var.z = -1;
        lf5Var.A = 0;
        lf5Var.B = kf5.PACKAGE;
    }

    public lf5(rk0 rk0Var) {
        this.C = (byte) -1;
        this.D = -1;
        this.z = -1;
        boolean z = false;
        this.A = 0;
        kf5 kf5Var = kf5.PACKAGE;
        this.B = kf5Var;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN == 0) {
                        z = true;
                    } else if (iN == 8) {
                        this.y |= 1;
                        this.z = rk0Var.k();
                    } else if (iN == 16) {
                        this.y |= 2;
                        this.A = rk0Var.k();
                    } else if (iN == 24) {
                        int iK = rk0Var.k();
                        kf5 kf5Var2 = iK != 0 ? iK != 1 ? iK != 2 ? null : kf5.LOCAL : kf5Var : kf5.CLASS;
                        if (kf5Var2 == null) {
                            z40VarB.c0(iN);
                            z40VarB.c0(iK);
                        } else {
                            this.y |= 4;
                            this.B = kf5Var2;
                        }
                    } else if (!rk0Var.q(iN, z40VarB)) {
                        z = true;
                    }
                } catch (l83 e) {
                    e.x = this;
                    throw e;
                } catch (IOException e2) {
                    l83 l83Var = new l83(e2.getMessage());
                    l83Var.x = this;
                    throw l83Var;
                }
            } catch (Throwable th) {
                try {
                    z40VarB.O();
                } catch (IOException unused) {
                } finally {
                    this.x = v80Var.p();
                }
                throw th;
            }
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.x = v80Var.p();
        }
    }

    public final int a() {
        int i = this.D;
        if (i != -1) {
            return i;
        }
        int iM = (this.y & 1) == 1 ? z40.m(1, this.z) : 0;
        if ((this.y & 2) == 2) {
            iM += z40.m(2, this.A);
        }
        if ((this.y & 4) == 4) {
            iM += z40.l(3, this.B.x);
        }
        int size = this.x.size() + iM;
        this.D = size;
        return size;
    }

    public final boolean b() {
        byte b = this.C;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.y & 2) == 2) {
            this.C = (byte) 1;
            return true;
        }
        this.C = (byte) 0;
        return false;
    }

    public final ql2 d() {
        return jf5.g();
    }

    public final ql2 e() {
        jf5 jf5VarG = jf5.g();
        jf5VarG.h(this);
        return jf5VarG;
    }

    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.T(1, this.z);
        }
        if ((this.y & 2) == 2) {
            z40Var.T(2, this.A);
        }
        if ((this.y & 4) == 4) {
            z40Var.S(3, this.B.x);
        }
        z40Var.Y(this.x);
    }

    public lf5() {
        this.C = (byte) -1;
        this.D = -1;
        this.x = w80.x;
    }

    public lf5(jf5 jf5Var) {
        this.C = (byte) -1;
        this.D = -1;
        this.x = ((ql2) jf5Var).x;
    }
}
