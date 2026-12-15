package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xf5 extends ul2 {
    public static final xf5 J;
    public static final pg3 K = new pg3(25);
    public int A;
    public int B;
    public boolean C;
    public wf5 D;
    public List E;
    public List F;
    public int G;
    public byte H;
    public int I;
    public final w80 y;
    public int z;

    static {
        xf5 xf5Var = new xf5();
        J = xf5Var;
        xf5Var.A = 0;
        xf5Var.B = 0;
        xf5Var.C = false;
        xf5Var.D = wf5.INV;
        List list = Collections.EMPTY_LIST;
        xf5Var.E = list;
        xf5Var.F = list;
    }

    public xf5(rk0 rk0Var, q02 q02Var) {
        this.G = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.A = 0;
        this.B = 0;
        this.C = false;
        wf5 wf5Var = wf5.INV;
        this.D = wf5Var;
        List list = Collections.EMPTY_LIST;
        this.E = list;
        this.F = list;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.z |= 1;
                            this.A = rk0Var.k();
                        } else if (iN == 16) {
                            this.z |= 2;
                            this.B = rk0Var.k();
                        } else if (iN == 24) {
                            this.z |= 4;
                            this.C = rk0Var.l() != 0;
                        } else if (iN == 32) {
                            int iK = rk0Var.k();
                            wf5 wf5Var2 = iK != 0 ? iK != 1 ? iK != 2 ? null : wf5Var : wf5.OUT : wf5.IN;
                            if (wf5Var2 == null) {
                                z40VarB.c0(iN);
                                z40VarB.c0(iK);
                            } else {
                                this.z |= 8;
                                this.D = wf5Var2;
                            }
                        } else if (iN == 42) {
                            if ((i & 16) != 16) {
                                this.E = new ArrayList();
                                i |= 16;
                            }
                            this.E.add(rk0Var.g(sf5.R, q02Var));
                        } else if (iN == 48) {
                            if ((i & 32) != 32) {
                                this.F = new ArrayList();
                                i |= 32;
                            }
                            this.F.add(Integer.valueOf(rk0Var.k()));
                        } else if (iN == 50) {
                            int iD = rk0Var.d(rk0Var.k());
                            if ((i & 32) != 32 && rk0Var.b() > 0) {
                                this.F = new ArrayList();
                                i |= 32;
                            }
                            while (rk0Var.b() > 0) {
                                this.F.add(Integer.valueOf(rk0Var.k()));
                            }
                            rk0Var.c(iD);
                        } else if (!n(rk0Var, z40VarB, q02Var, iN)) {
                        }
                    }
                    z = true;
                } catch (l83 e) {
                    e.x = this;
                    throw e;
                } catch (IOException e2) {
                    l83 l83Var = new l83(e2.getMessage());
                    l83Var.x = this;
                    throw l83Var;
                }
            } catch (Throwable th) {
                if ((i & 16) == 16) {
                    this.E = Collections.unmodifiableList(this.E);
                }
                if ((i & 32) == 32) {
                    this.F = Collections.unmodifiableList(this.F);
                }
                try {
                    z40VarB.O();
                } catch (IOException unused) {
                } finally {
                    this.y = v80Var.p();
                }
                m();
                throw th;
            }
        }
        if ((i & 16) == 16) {
            this.E = Collections.unmodifiableList(this.E);
        }
        if ((i & 32) == 32) {
            this.F = Collections.unmodifiableList(this.F);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.y = v80Var.p();
        }
        m();
    }

    public final int a() {
        List list;
        int i = this.I;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int iM = (this.z & 1) == 1 ? z40.m(1, this.A) : 0;
        if ((this.z & 2) == 2) {
            iM += z40.m(2, this.B);
        }
        if ((this.z & 4) == 4) {
            iM += z40.s(3) + 1;
        }
        if ((this.z & 8) == 8) {
            iM += z40.l(4, this.D.x);
        }
        for (int i3 = 0; i3 < this.E.size(); i3++) {
            iM += z40.o(5, (s3) this.E.get(i3));
        }
        int iN = 0;
        while (true) {
            int size = this.F.size();
            list = this.F;
            if (i2 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iN2 = iM + iN;
        if (!list.isEmpty()) {
            iN2 = iN2 + 1 + z40.n(iN);
        }
        this.G = iN;
        int size2 = this.y.size() + j() + iN2;
        this.I = size2;
        return size2;
    }

    public final boolean b() {
        byte b = this.H;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.z;
        if ((i & 1) != 1) {
            this.H = (byte) 0;
            return false;
        }
        if ((i & 2) != 2) {
            this.H = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            if (!((sf5) this.E.get(i2)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.H = (byte) 1;
            return true;
        }
        this.H = (byte) 0;
        return false;
    }

    public final s3 c() {
        return J;
    }

    public final ql2 d() {
        return vf5.h();
    }

    public final ql2 e() {
        vf5 vf5VarH = vf5.h();
        vf5VarH.j(this);
        return vf5VarH;
    }

    public final void f(z40 z40Var) {
        a();
        d68 d68Var = new d68(this);
        if ((this.z & 1) == 1) {
            z40Var.T(1, this.A);
        }
        if ((this.z & 2) == 2) {
            z40Var.T(2, this.B);
        }
        if ((this.z & 4) == 4) {
            boolean z = this.C;
            z40Var.e0(3, 0);
            z40Var.X(z ? 1 : 0);
        }
        if ((this.z & 8) == 8) {
            z40Var.S(4, this.D.x);
        }
        for (int i = 0; i < this.E.size(); i++) {
            z40Var.V(5, (s3) this.E.get(i));
        }
        if (this.F.size() > 0) {
            z40Var.c0(50);
            z40Var.c0(this.G);
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            z40Var.U(((Integer) this.F.get(i2)).intValue());
        }
        d68Var.J(1000, z40Var);
        z40Var.Y(this.y);
    }

    public xf5() {
        this.G = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.y = w80.x;
    }

    public xf5(vf5 vf5Var) {
        super(vf5Var);
        this.G = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.y = ((ql2) vf5Var).x;
    }
}
