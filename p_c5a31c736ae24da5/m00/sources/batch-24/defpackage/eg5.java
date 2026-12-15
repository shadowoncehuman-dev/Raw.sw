package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class eg5 extends xl2 {
    public static final eg5 H;
    public static final pg3 I = new pg3(28);
    public int A;
    public cg5 B;
    public int C;
    public int D;
    public dg5 E;
    public byte F;
    public int G;
    public final w80 x;
    public int y;
    public int z;

    static {
        eg5 eg5Var = new eg5();
        H = eg5Var;
        eg5Var.z = 0;
        eg5Var.A = 0;
        eg5Var.B = cg5.ERROR;
        eg5Var.C = 0;
        eg5Var.D = 0;
        eg5Var.E = dg5.LANGUAGE_VERSION;
    }

    public eg5(rk0 rk0Var) {
        this.F = (byte) -1;
        this.G = -1;
        boolean z = false;
        this.z = 0;
        this.A = 0;
        cg5 cg5Var = cg5.ERROR;
        this.B = cg5Var;
        this.C = 0;
        this.D = 0;
        dg5 dg5Var = dg5.LANGUAGE_VERSION;
        this.E = dg5Var;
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
                    } else if (iN != 16) {
                        dg5 dg5Var2 = null;
                        cg5 cg5Var2 = null;
                        if (iN == 24) {
                            int iK = rk0Var.k();
                            if (iK == 0) {
                                cg5Var2 = cg5.WARNING;
                            } else if (iK == 1) {
                                cg5Var2 = cg5Var;
                            } else if (iK == 2) {
                                cg5Var2 = cg5.HIDDEN;
                            }
                            if (cg5Var2 == null) {
                                z40VarB.c0(iN);
                                z40VarB.c0(iK);
                            } else {
                                this.y |= 4;
                                this.B = cg5Var2;
                            }
                        } else if (iN == 32) {
                            this.y |= 8;
                            this.C = rk0Var.k();
                        } else if (iN == 40) {
                            this.y |= 16;
                            this.D = rk0Var.k();
                        } else if (iN == 48) {
                            int iK2 = rk0Var.k();
                            if (iK2 == 0) {
                                dg5Var2 = dg5Var;
                            } else if (iK2 == 1) {
                                dg5Var2 = dg5.COMPILER_VERSION;
                            } else if (iK2 == 2) {
                                dg5Var2 = dg5.API_VERSION;
                            }
                            if (dg5Var2 == null) {
                                z40VarB.c0(iN);
                                z40VarB.c0(iK2);
                            } else {
                                this.y |= 32;
                                this.E = dg5Var2;
                            }
                        } else if (!rk0Var.q(iN, z40VarB)) {
                            z = true;
                        }
                    } else {
                        this.y |= 2;
                        this.A = rk0Var.k();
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

    @Override // defpackage.s3
    public final int a() {
        int i = this.G;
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
        if ((this.y & 8) == 8) {
            iM += z40.m(4, this.C);
        }
        if ((this.y & 16) == 16) {
            iM += z40.m(5, this.D);
        }
        if ((this.y & 32) == 32) {
            iM += z40.l(6, this.E.x);
        }
        int size = this.x.size() + iM;
        this.G = size;
        return size;
    }

    @Override // defpackage.rc4
    public final boolean b() {
        if (this.F == 1) {
            return true;
        }
        this.F = (byte) 1;
        return true;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        return bg5.g();
    }

    @Override // defpackage.s3
    public final ql2 e() {
        bg5 bg5VarG = bg5.g();
        bg5VarG.h(this);
        return bg5VarG;
    }

    @Override // defpackage.s3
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
        if ((this.y & 8) == 8) {
            z40Var.T(4, this.C);
        }
        if ((this.y & 16) == 16) {
            z40Var.T(5, this.D);
        }
        if ((this.y & 32) == 32) {
            z40Var.S(6, this.E.x);
        }
        z40Var.Y(this.x);
    }

    public eg5() {
        this.F = (byte) -1;
        this.G = -1;
        this.x = w80.x;
    }

    public eg5(bg5 bg5Var) {
        this.F = (byte) -1;
        this.G = -1;
        this.x = bg5Var.x;
    }
}
