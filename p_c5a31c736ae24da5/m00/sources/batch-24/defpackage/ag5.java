package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ag5 extends ul2 {
    public static final ag5 K;
    public static final pg3 L = new pg3(27);
    public int A;
    public int B;
    public sf5 C;
    public int D;
    public sf5 E;
    public int F;
    public List G;
    public ee5 H;
    public byte I;
    public int J;
    public final w80 y;
    public int z;

    static {
        ag5 ag5Var = new ag5();
        K = ag5Var;
        ag5Var.A = 0;
        ag5Var.B = 0;
        sf5 sf5Var = sf5.Q;
        ag5Var.C = sf5Var;
        ag5Var.D = 0;
        ag5Var.E = sf5Var;
        ag5Var.F = 0;
        ag5Var.G = Collections.EMPTY_LIST;
        ag5Var.H = ee5.M;
    }

    public ag5(rk0 rk0Var, q02 q02Var) {
        this.I = (byte) -1;
        this.J = -1;
        boolean z = false;
        this.A = 0;
        this.B = 0;
        sf5 sf5Var = sf5.Q;
        this.C = sf5Var;
        this.D = 0;
        this.E = sf5Var;
        this.F = 0;
        this.G = Collections.EMPTY_LIST;
        this.H = ee5.M;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN == 0) {
                        z = true;
                    } else if (iN == 8) {
                        this.z |= 1;
                        this.A = rk0Var.k();
                    } else if (iN != 16) {
                        ce5 ce5VarJ = null;
                        rf5 rf5VarR = null;
                        rf5 rf5VarR2 = null;
                        if (iN == 26) {
                            if ((this.z & 4) == 4) {
                                sf5 sf5Var2 = this.C;
                                sf5Var2.getClass();
                                rf5VarR = sf5.r(sf5Var2);
                            }
                            sf5 sf5Var3 = (sf5) rk0Var.g(sf5.R, q02Var);
                            this.C = sf5Var3;
                            if (rf5VarR != null) {
                                rf5VarR.j(sf5Var3);
                                this.C = rf5VarR.g();
                            }
                            this.z |= 4;
                        } else if (iN == 34) {
                            if ((this.z & 16) == 16) {
                                sf5 sf5Var4 = this.E;
                                sf5Var4.getClass();
                                rf5VarR2 = sf5.r(sf5Var4);
                            }
                            sf5 sf5Var5 = (sf5) rk0Var.g(sf5.R, q02Var);
                            this.E = sf5Var5;
                            if (rf5VarR2 != null) {
                                rf5VarR2.j(sf5Var5);
                                this.E = rf5VarR2.g();
                            }
                            this.z |= 16;
                        } else if (iN == 40) {
                            this.z |= 8;
                            this.D = rk0Var.k();
                        } else if (iN == 48) {
                            this.z |= 32;
                            this.F = rk0Var.k();
                        } else if (iN == 58) {
                            int i = (c == (true ? 1 : 0) ? 1 : 0) & '@';
                            c = c;
                            if (i != 64) {
                                this.G = new ArrayList();
                                c = '@';
                            }
                            this.G.add(rk0Var.g(he5.E, q02Var));
                        } else if (iN == 66) {
                            if ((this.z & 64) == 64) {
                                ee5 ee5Var = this.H;
                                ee5Var.getClass();
                                ce5VarJ = ee5.j(ee5Var);
                            }
                            ee5 ee5Var2 = (ee5) rk0Var.g(ee5.N, q02Var);
                            this.H = ee5Var2;
                            if (ce5VarJ != null) {
                                ce5VarJ.h(ee5Var2);
                                this.H = ce5VarJ.f();
                            }
                            this.z |= 64;
                        } else if (!n(rk0Var, z40VarB, q02Var, iN)) {
                            z = true;
                        }
                    } else {
                        this.z |= 2;
                        this.B = rk0Var.k();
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
                if (((c == (true ? 1 : 0) ? 1 : 0) & '@') == 64) {
                    this.G = Collections.unmodifiableList(this.G);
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
        if (((c == (true ? 1 : 0) ? 1 : 0) & '@') == 64) {
            this.G = Collections.unmodifiableList(this.G);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.y = v80Var.p();
        }
        m();
    }

    @Override // defpackage.s3
    public final int a() {
        int i = this.J;
        if (i != -1) {
            return i;
        }
        int iM = (this.z & 1) == 1 ? z40.m(1, this.A) : 0;
        if ((this.z & 2) == 2) {
            iM += z40.m(2, this.B);
        }
        if ((this.z & 4) == 4) {
            iM += z40.o(3, this.C);
        }
        if ((this.z & 16) == 16) {
            iM += z40.o(4, this.E);
        }
        if ((this.z & 8) == 8) {
            iM += z40.m(5, this.D);
        }
        if ((this.z & 32) == 32) {
            iM += z40.m(6, this.F);
        }
        for (int i2 = 0; i2 < this.G.size(); i2++) {
            iM += z40.o(7, (s3) this.G.get(i2));
        }
        if ((this.z & 64) == 64) {
            iM += z40.o(8, this.H);
        }
        int size = this.y.size() + j() + iM;
        this.J = size;
        return size;
    }

    @Override // defpackage.rc4
    public final boolean b() {
        byte b = this.I;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.z;
        if ((i & 2) != 2) {
            this.I = (byte) 0;
            return false;
        }
        if ((i & 4) == 4 && !this.C.b()) {
            this.I = (byte) 0;
            return false;
        }
        if ((this.z & 16) == 16 && !this.E.b()) {
            this.I = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.G.size(); i2++) {
            if (!((he5) this.G.get(i2)).b()) {
                this.I = (byte) 0;
                return false;
            }
        }
        if ((this.z & 64) == 64 && !this.H.b()) {
            this.I = (byte) 0;
            return false;
        }
        if (i()) {
            this.I = (byte) 1;
            return true;
        }
        this.I = (byte) 0;
        return false;
    }

    @Override // defpackage.rc4
    public final s3 c() {
        return K;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        return zf5.h();
    }

    @Override // defpackage.s3
    public final ql2 e() {
        zf5 zf5VarH = zf5.h();
        zf5VarH.j(this);
        return zf5VarH;
    }

    @Override // defpackage.s3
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
            z40Var.V(3, this.C);
        }
        if ((this.z & 16) == 16) {
            z40Var.V(4, this.E);
        }
        if ((this.z & 8) == 8) {
            z40Var.T(5, this.D);
        }
        if ((this.z & 32) == 32) {
            z40Var.T(6, this.F);
        }
        for (int i = 0; i < this.G.size(); i++) {
            z40Var.V(7, (s3) this.G.get(i));
        }
        if ((this.z & 64) == 64) {
            z40Var.V(8, this.H);
        }
        d68Var.J(200, z40Var);
        z40Var.Y(this.y);
    }

    public final zf5 p() {
        zf5 zf5VarH = zf5.h();
        zf5VarH.j(this);
        return zf5VarH;
    }

    public ag5() {
        this.I = (byte) -1;
        this.J = -1;
        this.y = w80.x;
    }

    public ag5(zf5 zf5Var) {
        super(zf5Var);
        this.I = (byte) -1;
        this.J = -1;
        this.y = zf5Var.x;
    }
}
