package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sf5 extends ul2 {
    public static final sf5 Q;
    public static final pg3 R = new pg3(22);
    public List A;
    public boolean B;
    public int C;
    public sf5 D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public sf5 J;
    public int K;
    public sf5 L;
    public int M;
    public int N;
    public byte O;
    public int P;
    public final w80 y;
    public int z;

    static {
        sf5 sf5Var = new sf5();
        Q = sf5Var;
        sf5Var.q();
    }

    public sf5(rk0 rk0Var, q02 q02Var) {
        this.O = (byte) -1;
        this.P = -1;
        q();
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    pg3 pg3Var = R;
                    rf5 rf5VarR = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.z |= 4096;
                            this.N = rk0Var.k();
                            continue;
                        case 18:
                            if (!z2) {
                                this.A = new ArrayList();
                                z2 = true;
                            }
                            this.A.add(rk0Var.g(qf5.F, q02Var));
                            continue;
                        case 24:
                            this.z |= 1;
                            this.B = rk0Var.l() != 0;
                            continue;
                        case 32:
                            this.z |= 2;
                            this.C = rk0Var.k();
                            continue;
                        case 42:
                            if ((this.z & 4) == 4) {
                                sf5 sf5Var = this.D;
                                sf5Var.getClass();
                                rf5VarR = r(sf5Var);
                            }
                            sf5 sf5Var2 = (sf5) rk0Var.g(pg3Var, q02Var);
                            this.D = sf5Var2;
                            if (rf5VarR != null) {
                                rf5VarR.j(sf5Var2);
                                this.D = rf5VarR.g();
                            }
                            this.z |= 4;
                            continue;
                        case 48:
                            this.z |= 16;
                            this.F = rk0Var.k();
                            continue;
                        case 56:
                            this.z |= 32;
                            this.G = rk0Var.k();
                            continue;
                        case 64:
                            this.z |= 8;
                            this.E = rk0Var.k();
                            continue;
                        case 72:
                            this.z |= 64;
                            this.H = rk0Var.k();
                            continue;
                        case 82:
                            if ((this.z & 256) == 256) {
                                sf5 sf5Var3 = this.J;
                                sf5Var3.getClass();
                                rf5VarR = r(sf5Var3);
                            }
                            sf5 sf5Var4 = (sf5) rk0Var.g(pg3Var, q02Var);
                            this.J = sf5Var4;
                            if (rf5VarR != null) {
                                rf5VarR.j(sf5Var4);
                                this.J = rf5VarR.g();
                            }
                            this.z |= 256;
                            continue;
                        case 88:
                            this.z |= 512;
                            this.K = rk0Var.k();
                            continue;
                        case 96:
                            this.z |= 128;
                            this.I = rk0Var.k();
                            continue;
                        case 106:
                            if ((this.z & 1024) == 1024) {
                                sf5 sf5Var5 = this.L;
                                sf5Var5.getClass();
                                rf5VarR = r(sf5Var5);
                            }
                            sf5 sf5Var6 = (sf5) rk0Var.g(pg3Var, q02Var);
                            this.L = sf5Var6;
                            if (rf5VarR != null) {
                                rf5VarR.j(sf5Var6);
                                this.L = rf5VarR.g();
                            }
                            this.z |= 1024;
                            continue;
                        case 112:
                            this.z |= 2048;
                            this.M = rk0Var.k();
                            continue;
                        default:
                            if (!n(rk0Var, z40VarB, q02Var, iN)) {
                                break;
                            }
                            break;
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
                if (z2) {
                    this.A = Collections.unmodifiableList(this.A);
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
        if (z2) {
            this.A = Collections.unmodifiableList(this.A);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.y = v80Var.p();
        }
        m();
    }

    public static rf5 r(sf5 sf5Var) {
        rf5 rf5VarH = rf5.h();
        rf5VarH.j(sf5Var);
        return rf5VarH;
    }

    public final int a() {
        int i = this.P;
        if (i != -1) {
            return i;
        }
        int iM = (this.z & 4096) == 4096 ? z40.m(1, this.N) : 0;
        for (int i2 = 0; i2 < this.A.size(); i2++) {
            iM += z40.o(2, (s3) this.A.get(i2));
        }
        if ((this.z & 1) == 1) {
            iM += z40.s(3) + 1;
        }
        if ((this.z & 2) == 2) {
            iM += z40.m(4, this.C);
        }
        if ((this.z & 4) == 4) {
            iM += z40.o(5, this.D);
        }
        if ((this.z & 16) == 16) {
            iM += z40.m(6, this.F);
        }
        if ((this.z & 32) == 32) {
            iM += z40.m(7, this.G);
        }
        if ((this.z & 8) == 8) {
            iM += z40.m(8, this.E);
        }
        if ((this.z & 64) == 64) {
            iM += z40.m(9, this.H);
        }
        if ((this.z & 256) == 256) {
            iM += z40.o(10, this.J);
        }
        if ((this.z & 512) == 512) {
            iM += z40.m(11, this.K);
        }
        if ((this.z & 128) == 128) {
            iM += z40.m(12, this.I);
        }
        if ((this.z & 1024) == 1024) {
            iM += z40.o(13, this.L);
        }
        if ((this.z & 2048) == 2048) {
            iM += z40.m(14, this.M);
        }
        int size = this.y.size() + j() + iM;
        this.P = size;
        return size;
    }

    public final boolean b() {
        byte b = this.O;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.A.size(); i++) {
            if (!((qf5) this.A.get(i)).b()) {
                this.O = (byte) 0;
                return false;
            }
        }
        if ((this.z & 4) == 4 && !this.D.b()) {
            this.O = (byte) 0;
            return false;
        }
        if ((this.z & 256) == 256 && !this.J.b()) {
            this.O = (byte) 0;
            return false;
        }
        if ((this.z & 1024) == 1024 && !this.L.b()) {
            this.O = (byte) 0;
            return false;
        }
        if (i()) {
            this.O = (byte) 1;
            return true;
        }
        this.O = (byte) 0;
        return false;
    }

    public final s3 c() {
        return Q;
    }

    public final ql2 d() {
        return rf5.h();
    }

    public final void f(z40 z40Var) {
        a();
        d68 d68Var = new d68(this);
        if ((this.z & 4096) == 4096) {
            z40Var.T(1, this.N);
        }
        for (int i = 0; i < this.A.size(); i++) {
            z40Var.V(2, (s3) this.A.get(i));
        }
        if ((this.z & 1) == 1) {
            boolean z = this.B;
            z40Var.e0(3, 0);
            z40Var.X(z ? 1 : 0);
        }
        if ((this.z & 2) == 2) {
            z40Var.T(4, this.C);
        }
        if ((this.z & 4) == 4) {
            z40Var.V(5, this.D);
        }
        if ((this.z & 16) == 16) {
            z40Var.T(6, this.F);
        }
        if ((this.z & 32) == 32) {
            z40Var.T(7, this.G);
        }
        if ((this.z & 8) == 8) {
            z40Var.T(8, this.E);
        }
        if ((this.z & 64) == 64) {
            z40Var.T(9, this.H);
        }
        if ((this.z & 256) == 256) {
            z40Var.V(10, this.J);
        }
        if ((this.z & 512) == 512) {
            z40Var.T(11, this.K);
        }
        if ((this.z & 128) == 128) {
            z40Var.T(12, this.I);
        }
        if ((this.z & 1024) == 1024) {
            z40Var.V(13, this.L);
        }
        if ((this.z & 2048) == 2048) {
            z40Var.T(14, this.M);
        }
        d68Var.J(200, z40Var);
        z40Var.Y(this.y);
    }

    public final boolean p() {
        return (this.z & 16) == 16;
    }

    public final void q() {
        this.A = Collections.EMPTY_LIST;
        this.B = false;
        this.C = 0;
        sf5 sf5Var = Q;
        this.D = sf5Var;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = sf5Var;
        this.K = 0;
        this.L = sf5Var;
        this.M = 0;
        this.N = 0;
    }

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public final rf5 e() {
        return r(this);
    }

    public sf5() {
        this.O = (byte) -1;
        this.P = -1;
        this.y = w80.x;
    }

    public sf5(rf5 rf5Var) {
        super(rf5Var);
        this.O = (byte) -1;
        this.P = -1;
        this.y = ((ql2) rf5Var).x;
    }
}
