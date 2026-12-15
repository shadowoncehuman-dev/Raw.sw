package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ye5 extends xl2 {
    public static final ye5 I;
    public static final pg3 J = new pg3(14);
    public int A;
    public xe5 B;
    public sf5 C;
    public int D;
    public List E;
    public List F;
    public byte G;
    public int H;
    public final w80 x;
    public int y;
    public int z;

    static {
        ye5 ye5Var = new ye5();
        I = ye5Var;
        ye5Var.z = 0;
        ye5Var.A = 0;
        ye5Var.B = xe5.TRUE;
        ye5Var.C = sf5.Q;
        ye5Var.D = 0;
        List list = Collections.EMPTY_LIST;
        ye5Var.E = list;
        ye5Var.F = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ye5(rk0 rk0Var, q02 q02Var) {
        xe5 xe5Var;
        this.G = (byte) -1;
        this.H = -1;
        boolean z = false;
        this.z = 0;
        this.A = 0;
        xe5 xe5Var2 = xe5.TRUE;
        this.B = xe5Var2;
        this.C = sf5.Q;
        this.D = 0;
        List list = Collections.EMPTY_LIST;
        this.E = list;
        this.F = list;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = rk0Var.n();
                        if (iN == 0) {
                            z = true;
                        } else if (iN == 8) {
                            this.y |= 1;
                            this.z = rk0Var.k();
                        } else if (iN != 16) {
                            Object objR = null;
                            if (iN == 24) {
                                int iK = rk0Var.k();
                                if (iK != 0) {
                                    if (iK == 1) {
                                        objR = xe5.FALSE;
                                    } else if (iK == 2) {
                                        objR = xe5.NULL;
                                    }
                                    xe5Var = objR;
                                } else {
                                    xe5Var = xe5Var2;
                                }
                                if (xe5Var == 0) {
                                    z40VarB.c0(iN);
                                    z40VarB.c0(iK);
                                } else {
                                    this.y |= 4;
                                    this.B = xe5Var;
                                }
                            } else if (iN == 34) {
                                if ((this.y & 8) == 8) {
                                    sf5 sf5Var = this.C;
                                    sf5Var.getClass();
                                    objR = sf5.r(sf5Var);
                                }
                                rf5 rf5Var = objR;
                                sf5 sf5Var2 = (sf5) rk0Var.g(sf5.R, q02Var);
                                this.C = sf5Var2;
                                if (rf5Var != 0) {
                                    rf5Var.j(sf5Var2);
                                    this.C = rf5Var.g();
                                }
                                this.y |= 8;
                            } else if (iN != 40) {
                                pg3 pg3Var = J;
                                if (iN == 50) {
                                    if ((i & 32) != 32) {
                                        this.E = new ArrayList();
                                        i |= 32;
                                    }
                                    this.E.add(rk0Var.g(pg3Var, q02Var));
                                } else if (iN == 58) {
                                    if ((i & 64) != 64) {
                                        this.F = new ArrayList();
                                        i |= 64;
                                    }
                                    this.F.add(rk0Var.g(pg3Var, q02Var));
                                } else if (!rk0Var.q(iN, z40VarB)) {
                                    z = true;
                                }
                            } else {
                                this.y |= 16;
                                this.D = rk0Var.k();
                            }
                        } else {
                            this.y |= 2;
                            this.A = rk0Var.k();
                        }
                    } catch (l83 e) {
                        e.x = this;
                        throw e;
                    }
                } catch (IOException e2) {
                    l83 l83Var = new l83(e2.getMessage());
                    l83Var.x = this;
                    throw l83Var;
                }
            } catch (Throwable th) {
                if ((i & 32) == 32) {
                    this.E = Collections.unmodifiableList(this.E);
                }
                if ((i & 64) == 64) {
                    this.F = Collections.unmodifiableList(this.F);
                }
                try {
                    z40VarB.O();
                } catch (IOException unused) {
                } finally {
                    this.x = v80Var.p();
                }
                throw th;
            }
        }
        if ((i & 32) == 32) {
            this.E = Collections.unmodifiableList(this.E);
        }
        if ((i & 64) == 64) {
            this.F = Collections.unmodifiableList(this.F);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.x = v80Var.p();
        }
    }

    public final int a() {
        int i = this.H;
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
            iM += z40.o(4, this.C);
        }
        if ((this.y & 16) == 16) {
            iM += z40.m(5, this.D);
        }
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            iM += z40.o(6, (s3) this.E.get(i2));
        }
        for (int i3 = 0; i3 < this.F.size(); i3++) {
            iM += z40.o(7, (s3) this.F.get(i3));
        }
        int size = this.x.size() + iM;
        this.H = size;
        return size;
    }

    public final boolean b() {
        byte b = this.G;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.y & 8) == 8 && !this.C.b()) {
            this.G = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.E.size(); i++) {
            if (!((ye5) this.E.get(i)).b()) {
                this.G = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            if (!((ye5) this.F.get(i2)).b()) {
                this.G = (byte) 0;
                return false;
            }
        }
        this.G = (byte) 1;
        return true;
    }

    public final ql2 d() {
        return we5.g();
    }

    public final ql2 e() {
        we5 we5VarG = we5.g();
        we5VarG.h(this);
        return we5VarG;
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
        if ((this.y & 8) == 8) {
            z40Var.V(4, this.C);
        }
        if ((this.y & 16) == 16) {
            z40Var.T(5, this.D);
        }
        for (int i = 0; i < this.E.size(); i++) {
            z40Var.V(6, (s3) this.E.get(i));
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            z40Var.V(7, (s3) this.F.get(i2));
        }
        z40Var.Y(this.x);
    }

    public ye5() {
        this.G = (byte) -1;
        this.H = -1;
        this.x = w80.x;
    }

    public ye5(we5 we5Var) {
        this.G = (byte) -1;
        this.H = -1;
        this.x = ((ql2) we5Var).x;
    }
}
