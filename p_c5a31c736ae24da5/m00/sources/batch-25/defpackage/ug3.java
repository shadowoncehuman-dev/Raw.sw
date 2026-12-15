package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ug3 extends xl2 {
    public static final ug3 G;
    public static final pg3 H = new pg3(2);
    public sg3 A;
    public sg3 B;
    public sg3 C;
    public sg3 D;
    public byte E;
    public int F;
    public final w80 x;
    public int y;
    public rg3 z;

    static {
        ug3 ug3Var = new ug3();
        G = ug3Var;
        ug3Var.z = rg3.D;
        sg3 sg3Var = sg3.D;
        ug3Var.A = sg3Var;
        ug3Var.B = sg3Var;
        ug3Var.C = sg3Var;
        ug3Var.D = sg3Var;
    }

    public ug3(rk0 rk0Var, q02 q02Var) {
        this.E = (byte) -1;
        this.F = -1;
        this.z = rg3.D;
        sg3 sg3Var = sg3.D;
        this.A = sg3Var;
        this.B = sg3Var;
        this.C = sg3Var;
        this.D = sg3Var;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN != 0) {
                        qg3 qg3VarI = null;
                        if (iN == 10) {
                            if ((this.y & 1) == 1) {
                                rg3 rg3Var = this.z;
                                rg3Var.getClass();
                                qg3VarI = new qg3(0);
                                qg3VarI.h(rg3Var);
                            }
                            rg3 rg3Var2 = (rg3) rk0Var.g(rg3.E, q02Var);
                            this.z = rg3Var2;
                            if (qg3VarI != null) {
                                qg3VarI.h(rg3Var2);
                                this.z = qg3VarI.f();
                            }
                            this.y |= 1;
                        } else if (iN == 18) {
                            if ((this.y & 2) == 2) {
                                sg3 sg3Var2 = this.A;
                                sg3Var2.getClass();
                                qg3VarI = sg3.i(sg3Var2);
                            }
                            sg3 sg3Var3 = (sg3) rk0Var.g(sg3.E, q02Var);
                            this.A = sg3Var3;
                            if (qg3VarI != null) {
                                qg3VarI.j(sg3Var3);
                                this.A = qg3VarI.g();
                            }
                            this.y |= 2;
                        } else if (iN == 26) {
                            if ((this.y & 4) == 4) {
                                sg3 sg3Var4 = this.B;
                                sg3Var4.getClass();
                                qg3VarI = sg3.i(sg3Var4);
                            }
                            sg3 sg3Var5 = (sg3) rk0Var.g(sg3.E, q02Var);
                            this.B = sg3Var5;
                            if (qg3VarI != null) {
                                qg3VarI.j(sg3Var5);
                                this.B = qg3VarI.g();
                            }
                            this.y |= 4;
                        } else if (iN == 34) {
                            if ((this.y & 8) == 8) {
                                sg3 sg3Var6 = this.C;
                                sg3Var6.getClass();
                                qg3VarI = sg3.i(sg3Var6);
                            }
                            sg3 sg3Var7 = (sg3) rk0Var.g(sg3.E, q02Var);
                            this.C = sg3Var7;
                            if (qg3VarI != null) {
                                qg3VarI.j(sg3Var7);
                                this.C = qg3VarI.g();
                            }
                            this.y |= 8;
                        } else if (iN == 42) {
                            if ((this.y & 16) == 16) {
                                sg3 sg3Var8 = this.D;
                                sg3Var8.getClass();
                                qg3VarI = sg3.i(sg3Var8);
                            }
                            sg3 sg3Var9 = (sg3) rk0Var.g(sg3.E, q02Var);
                            this.D = sg3Var9;
                            if (qg3VarI != null) {
                                qg3VarI.j(sg3Var9);
                                this.D = qg3VarI.g();
                            }
                            this.y |= 16;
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
        int i = this.F;
        if (i != -1) {
            return i;
        }
        int iO = (this.y & 1) == 1 ? z40.o(1, this.z) : 0;
        if ((this.y & 2) == 2) {
            iO += z40.o(2, this.A);
        }
        if ((this.y & 4) == 4) {
            iO += z40.o(3, this.B);
        }
        if ((this.y & 8) == 8) {
            iO += z40.o(4, this.C);
        }
        if ((this.y & 16) == 16) {
            iO += z40.o(5, this.D);
        }
        int size = this.x.size() + iO;
        this.F = size;
        return size;
    }

    public final boolean b() {
        if (this.E == 1) {
            return true;
        }
        this.E = (byte) 1;
        return true;
    }

    public final ql2 d() {
        return tg3.g();
    }

    public final ql2 e() {
        tg3 tg3VarG = tg3.g();
        tg3VarG.h(this);
        return tg3VarG;
    }

    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.V(1, this.z);
        }
        if ((this.y & 2) == 2) {
            z40Var.V(2, this.A);
        }
        if ((this.y & 4) == 4) {
            z40Var.V(3, this.B);
        }
        if ((this.y & 8) == 8) {
            z40Var.V(4, this.C);
        }
        if ((this.y & 16) == 16) {
            z40Var.V(5, this.D);
        }
        z40Var.Y(this.x);
    }

    public final boolean i() {
        return (this.y & 4) == 4;
    }

    public ug3() {
        this.E = (byte) -1;
        this.F = -1;
        this.x = w80.x;
    }

    public ug3(tg3 tg3Var) {
        this.E = (byte) -1;
        this.F = -1;
        this.x = ((ql2) tg3Var).x;
    }
}
