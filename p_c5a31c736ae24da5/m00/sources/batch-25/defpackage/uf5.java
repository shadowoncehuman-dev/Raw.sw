package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uf5 extends ul2 {
    public static final uf5 M;
    public static final pg3 N = new pg3(24);
    public int A;
    public int B;
    public List C;
    public sf5 D;
    public int E;
    public sf5 F;
    public int G;
    public List H;
    public List I;
    public List J;
    public byte K;
    public int L;
    public final w80 y;
    public int z;

    static {
        uf5 uf5Var = new uf5();
        M = uf5Var;
        uf5Var.A = 6;
        uf5Var.B = 0;
        List list = Collections.EMPTY_LIST;
        uf5Var.C = list;
        sf5 sf5Var = sf5.Q;
        uf5Var.D = sf5Var;
        uf5Var.E = 0;
        uf5Var.F = sf5Var;
        uf5Var.G = 0;
        uf5Var.H = list;
        uf5Var.I = list;
        uf5Var.J = list;
    }

    public uf5(rk0 rk0Var, q02 q02Var) {
        this.K = (byte) -1;
        this.L = -1;
        this.A = 6;
        boolean z = false;
        this.B = 0;
        List list = Collections.EMPTY_LIST;
        this.C = list;
        sf5 sf5Var = sf5.Q;
        this.D = sf5Var;
        this.E = 0;
        this.F = sf5Var;
        this.G = 0;
        this.H = list;
        this.I = list;
        this.J = list;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    rf5 rf5VarR = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.z |= 1;
                            this.A = rk0Var.k();
                            continue;
                        case 16:
                            this.z |= 2;
                            this.B = rk0Var.k();
                            continue;
                        case 26:
                            if ((i & 4) != 4) {
                                this.C = new ArrayList();
                                i |= 4;
                            }
                            this.C.add(rk0Var.g(xf5.K, q02Var));
                            continue;
                        case 34:
                            if ((this.z & 4) == 4) {
                                sf5 sf5Var2 = this.D;
                                sf5Var2.getClass();
                                rf5VarR = sf5.r(sf5Var2);
                            }
                            sf5 sf5Var3 = (sf5) rk0Var.g(sf5.R, q02Var);
                            this.D = sf5Var3;
                            if (rf5VarR != null) {
                                rf5VarR.j(sf5Var3);
                                this.D = rf5VarR.g();
                            }
                            this.z |= 4;
                            continue;
                        case 40:
                            this.z |= 8;
                            this.E = rk0Var.k();
                            continue;
                        case 50:
                            if ((this.z & 16) == 16) {
                                sf5 sf5Var4 = this.F;
                                sf5Var4.getClass();
                                rf5VarR = sf5.r(sf5Var4);
                            }
                            sf5 sf5Var5 = (sf5) rk0Var.g(sf5.R, q02Var);
                            this.F = sf5Var5;
                            if (rf5VarR != null) {
                                rf5VarR.j(sf5Var5);
                                this.F = rf5VarR.g();
                            }
                            this.z |= 16;
                            continue;
                        case 56:
                            this.z |= 32;
                            this.G = rk0Var.k();
                            continue;
                        case 66:
                            if ((i & 128) != 128) {
                                this.H = new ArrayList();
                                i |= 128;
                            }
                            this.H.add(rk0Var.g(he5.E, q02Var));
                            continue;
                        case 248:
                            if ((i & 256) != 256) {
                                this.I = new ArrayList();
                                i |= 256;
                            }
                            this.I.add(Integer.valueOf(rk0Var.k()));
                            continue;
                        case 250:
                            int iD = rk0Var.d(rk0Var.k());
                            if ((i & 256) != 256 && rk0Var.b() > 0) {
                                this.I = new ArrayList();
                                i |= 256;
                            }
                            while (rk0Var.b() > 0) {
                                this.I.add(Integer.valueOf(rk0Var.k()));
                            }
                            rk0Var.c(iD);
                            continue;
                        case 258:
                            if ((i & 512) != 512) {
                                this.J = new ArrayList();
                                i |= 512;
                            }
                            this.J.add(rk0Var.g(le5.E, q02Var));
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
                if ((i & 4) == 4) {
                    this.C = Collections.unmodifiableList(this.C);
                }
                if ((i & 128) == 128) {
                    this.H = Collections.unmodifiableList(this.H);
                }
                if ((i & 256) == 256) {
                    this.I = Collections.unmodifiableList(this.I);
                }
                if ((i & 512) == 512) {
                    this.J = Collections.unmodifiableList(this.J);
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
        if ((i & 4) == 4) {
            this.C = Collections.unmodifiableList(this.C);
        }
        if ((i & 128) == 128) {
            this.H = Collections.unmodifiableList(this.H);
        }
        if ((i & 256) == 256) {
            this.I = Collections.unmodifiableList(this.I);
        }
        if ((i & 512) == 512) {
            this.J = Collections.unmodifiableList(this.J);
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
        int i = this.L;
        if (i != -1) {
            return i;
        }
        int iM = (this.z & 1) == 1 ? z40.m(1, this.A) : 0;
        if ((this.z & 2) == 2) {
            iM += z40.m(2, this.B);
        }
        for (int i2 = 0; i2 < this.C.size(); i2++) {
            iM += z40.o(3, (s3) this.C.get(i2));
        }
        if ((this.z & 4) == 4) {
            iM += z40.o(4, this.D);
        }
        if ((this.z & 8) == 8) {
            iM += z40.m(5, this.E);
        }
        if ((this.z & 16) == 16) {
            iM += z40.o(6, this.F);
        }
        if ((this.z & 32) == 32) {
            iM += z40.m(7, this.G);
        }
        for (int i3 = 0; i3 < this.H.size(); i3++) {
            iM += z40.o(8, (s3) this.H.get(i3));
        }
        int i4 = 0;
        int iN = 0;
        while (true) {
            int size = this.I.size();
            list = this.I;
            if (i4 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + iM + iN;
        for (int i5 = 0; i5 < this.J.size(); i5++) {
            size2 += z40.o(32, (s3) this.J.get(i5));
        }
        int size3 = this.y.size() + j() + size2;
        this.L = size3;
        return size3;
    }

    public final boolean b() {
        byte b = this.K;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.z & 2) != 2) {
            this.K = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.C.size(); i++) {
            if (!((xf5) this.C.get(i)).b()) {
                this.K = (byte) 0;
                return false;
            }
        }
        if ((this.z & 4) == 4 && !this.D.b()) {
            this.K = (byte) 0;
            return false;
        }
        if ((this.z & 16) == 16 && !this.F.b()) {
            this.K = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.H.size(); i2++) {
            if (!((he5) this.H.get(i2)).b()) {
                this.K = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.J.size(); i3++) {
            if (!((le5) this.J.get(i3)).b()) {
                this.K = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.K = (byte) 1;
            return true;
        }
        this.K = (byte) 0;
        return false;
    }

    public final s3 c() {
        return M;
    }

    public final ql2 d() {
        return tf5.h();
    }

    public final ql2 e() {
        tf5 tf5VarH = tf5.h();
        tf5VarH.j(this);
        return tf5VarH;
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
        for (int i = 0; i < this.C.size(); i++) {
            z40Var.V(3, (s3) this.C.get(i));
        }
        if ((this.z & 4) == 4) {
            z40Var.V(4, this.D);
        }
        if ((this.z & 8) == 8) {
            z40Var.T(5, this.E);
        }
        if ((this.z & 16) == 16) {
            z40Var.V(6, this.F);
        }
        if ((this.z & 32) == 32) {
            z40Var.T(7, this.G);
        }
        for (int i2 = 0; i2 < this.H.size(); i2++) {
            z40Var.V(8, (s3) this.H.get(i2));
        }
        for (int i3 = 0; i3 < this.I.size(); i3++) {
            z40Var.T(31, ((Integer) this.I.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.J.size(); i4++) {
            z40Var.V(32, (s3) this.J.get(i4));
        }
        d68Var.J(200, z40Var);
        z40Var.Y(this.y);
    }

    public uf5() {
        this.K = (byte) -1;
        this.L = -1;
        this.y = w80.x;
    }

    public uf5(tf5 tf5Var) {
        super(tf5Var);
        this.K = (byte) -1;
        this.L = -1;
        this.y = ((ql2) tf5Var).x;
    }
}
