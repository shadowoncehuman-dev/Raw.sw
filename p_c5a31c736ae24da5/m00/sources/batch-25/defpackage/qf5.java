package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qf5 extends xl2 {
    public static final qf5 E;
    public static final pg3 F = new pg3(23);
    public sf5 A;
    public int B;
    public byte C;
    public int D;
    public final w80 x;
    public int y;
    public pf5 z;

    static {
        qf5 qf5Var = new qf5();
        E = qf5Var;
        qf5Var.z = pf5.INV;
        qf5Var.A = sf5.Q;
        qf5Var.B = 0;
    }

    public qf5(rk0 rk0Var, q02 q02Var) {
        this.C = (byte) -1;
        this.D = -1;
        pf5 pf5Var = pf5.INV;
        this.z = pf5Var;
        this.A = sf5.Q;
        boolean z = false;
        this.B = 0;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN != 0) {
                        rf5 rf5VarR = null;
                        pf5 pf5Var2 = null;
                        if (iN == 8) {
                            int iK = rk0Var.k();
                            if (iK == 0) {
                                pf5Var2 = pf5.IN;
                            } else if (iK == 1) {
                                pf5Var2 = pf5.OUT;
                            } else if (iK == 2) {
                                pf5Var2 = pf5Var;
                            } else if (iK == 3) {
                                pf5Var2 = pf5.STAR;
                            }
                            if (pf5Var2 == null) {
                                z40VarB.c0(iN);
                                z40VarB.c0(iK);
                            } else {
                                this.y |= 1;
                                this.z = pf5Var2;
                            }
                        } else if (iN == 18) {
                            if ((this.y & 2) == 2) {
                                sf5 sf5Var = this.A;
                                sf5Var.getClass();
                                rf5VarR = sf5.r(sf5Var);
                            }
                            sf5 sf5Var2 = (sf5) rk0Var.g(sf5.R, q02Var);
                            this.A = sf5Var2;
                            if (rf5VarR != null) {
                                rf5VarR.j(sf5Var2);
                                this.A = rf5VarR.g();
                            }
                            this.y |= 2;
                        } else if (iN == 24) {
                            this.y |= 4;
                            this.B = rk0Var.k();
                        } else if (!rk0Var.q(iN, z40VarB)) {
                            z = true;
                        }
                    } else {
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
        int iL = (this.y & 1) == 1 ? z40.l(1, this.z.x) : 0;
        if ((this.y & 2) == 2) {
            iL += z40.o(2, this.A);
        }
        if ((this.y & 4) == 4) {
            iL += z40.m(3, this.B);
        }
        int size = this.x.size() + iL;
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
        if ((this.y & 2) != 2 || this.A.b()) {
            this.C = (byte) 1;
            return true;
        }
        this.C = (byte) 0;
        return false;
    }

    public final ql2 d() {
        return of5.g();
    }

    public final ql2 e() {
        of5 of5VarG = of5.g();
        of5VarG.h(this);
        return of5VarG;
    }

    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.S(1, this.z.x);
        }
        if ((this.y & 2) == 2) {
            z40Var.V(2, this.A);
        }
        if ((this.y & 4) == 4) {
            z40Var.T(3, this.B);
        }
        z40Var.Y(this.x);
    }

    public qf5() {
        this.C = (byte) -1;
        this.D = -1;
        this.x = w80.x;
    }

    public qf5(of5 of5Var) {
        this.C = (byte) -1;
        this.D = -1;
        this.x = ((ql2) of5Var).x;
    }
}
