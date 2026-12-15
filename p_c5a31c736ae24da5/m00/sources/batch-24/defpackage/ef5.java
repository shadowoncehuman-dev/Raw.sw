package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ef5 extends ul2 {
    public static final ef5 H;
    public static final pg3 I = new pg3(16);
    public List A;
    public List B;
    public List C;
    public yf5 D;
    public fg5 E;
    public byte F;
    public int G;
    public final w80 y;
    public int z;

    static {
        ef5 ef5Var = new ef5();
        H = ef5Var;
        List list = Collections.EMPTY_LIST;
        ef5Var.A = list;
        ef5Var.B = list;
        ef5Var.C = list;
        ef5Var.D = yf5.D;
        ef5Var.E = fg5.B;
    }

    public ef5(rk0 rk0Var, q02 q02Var) {
        this.F = (byte) -1;
        this.G = -1;
        List list = Collections.EMPTY_LIST;
        this.A = list;
        this.B = list;
        this.C = list;
        this.D = yf5.D;
        this.E = fg5.B;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = rk0Var.n();
                        if (iN == 0) {
                            z = true;
                        } else if (iN == 26) {
                            int i2 = (i == (true ? 1 : 0) ? 1 : 0) & 1;
                            i = i;
                            if (i2 != 1) {
                                this.A = new ArrayList();
                                i = (i == (true ? 1 : 0) ? 1 : 0) | 1;
                            }
                            this.A.add(rk0Var.g(af5.W, q02Var));
                        } else if (iN == 34) {
                            int i3 = (i == (true ? 1 : 0) ? 1 : 0) & 2;
                            i = i;
                            if (i3 != 2) {
                                this.B = new ArrayList();
                                i = (i == (true ? 1 : 0) ? 1 : 0) | 2;
                            }
                            this.B.add(rk0Var.g(if5.a0, q02Var));
                        } else if (iN != 42) {
                            oe5 oe5Var = null;
                            ge5 ge5VarI = null;
                            if (iN == 242) {
                                if ((this.z & 1) == 1) {
                                    yf5 yf5Var = this.D;
                                    yf5Var.getClass();
                                    ge5VarI = yf5.i(yf5Var);
                                }
                                yf5 yf5Var2 = (yf5) rk0Var.g(yf5.E, q02Var);
                                this.D = yf5Var2;
                                if (ge5VarI != null) {
                                    ge5VarI.k(yf5Var2);
                                    this.D = ge5VarI.g();
                                }
                                this.z |= 1;
                            } else if (iN == 258) {
                                if ((this.z & 2) == 2) {
                                    fg5 fg5Var = this.E;
                                    fg5Var.getClass();
                                    oe5Var = new oe5(2);
                                    oe5Var.A = Collections.EMPTY_LIST;
                                    oe5Var.n(fg5Var);
                                }
                                fg5 fg5Var2 = (fg5) rk0Var.g(fg5.C, q02Var);
                                this.E = fg5Var2;
                                if (oe5Var != null) {
                                    oe5Var.n(fg5Var2);
                                    this.E = oe5Var.j();
                                }
                                this.z |= 2;
                            } else if (!n(rk0Var, z40VarB, q02Var, iN)) {
                                z = true;
                            }
                        } else {
                            int i4 = (i == (true ? 1 : 0) ? 1 : 0) & 4;
                            i = i;
                            if (i4 != 4) {
                                this.C = new ArrayList();
                                i = (i == (true ? 1 : 0) ? 1 : 0) | 4;
                            }
                            this.C.add(rk0Var.g(uf5.N, q02Var));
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
                if (((i == (true ? 1 : 0) ? 1 : 0) & 1) == 1) {
                    this.A = Collections.unmodifiableList(this.A);
                }
                if (((i == (true ? 1 : 0) ? 1 : 0) & 2) == 2) {
                    this.B = Collections.unmodifiableList(this.B);
                }
                if (((i == (true ? 1 : 0) ? 1 : 0) & 4) == 4) {
                    this.C = Collections.unmodifiableList(this.C);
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
        if (((i == (true ? 1 : 0) ? 1 : 0) & 1) == 1) {
            this.A = Collections.unmodifiableList(this.A);
        }
        if (((i == (true ? 1 : 0) ? 1 : 0) & 2) == 2) {
            this.B = Collections.unmodifiableList(this.B);
        }
        if (((i == (true ? 1 : 0) ? 1 : 0) & 4) == 4) {
            this.C = Collections.unmodifiableList(this.C);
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
        int i = this.G;
        if (i != -1) {
            return i;
        }
        int iO = 0;
        for (int i2 = 0; i2 < this.A.size(); i2++) {
            iO += z40.o(3, (s3) this.A.get(i2));
        }
        for (int i3 = 0; i3 < this.B.size(); i3++) {
            iO += z40.o(4, (s3) this.B.get(i3));
        }
        for (int i4 = 0; i4 < this.C.size(); i4++) {
            iO += z40.o(5, (s3) this.C.get(i4));
        }
        if ((this.z & 1) == 1) {
            iO += z40.o(30, this.D);
        }
        if ((this.z & 2) == 2) {
            iO += z40.o(32, this.E);
        }
        int size = this.y.size() + j() + iO;
        this.G = size;
        return size;
    }

    @Override // defpackage.rc4
    public final boolean b() {
        byte b = this.F;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.A.size(); i++) {
            if (!((af5) this.A.get(i)).b()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            if (!((if5) this.B.get(i2)).b()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            if (!((uf5) this.C.get(i3)).b()) {
                this.F = (byte) 0;
                return false;
            }
        }
        if ((this.z & 1) == 1 && !this.D.b()) {
            this.F = (byte) 0;
            return false;
        }
        if (i()) {
            this.F = (byte) 1;
            return true;
        }
        this.F = (byte) 0;
        return false;
    }

    @Override // defpackage.rc4
    public final s3 c() {
        return H;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        return df5.h();
    }

    @Override // defpackage.s3
    public final ql2 e() {
        df5 df5VarH = df5.h();
        df5VarH.j(this);
        return df5VarH;
    }

    @Override // defpackage.s3
    public final void f(z40 z40Var) {
        a();
        d68 d68Var = new d68(this);
        for (int i = 0; i < this.A.size(); i++) {
            z40Var.V(3, (s3) this.A.get(i));
        }
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            z40Var.V(4, (s3) this.B.get(i2));
        }
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            z40Var.V(5, (s3) this.C.get(i3));
        }
        if ((this.z & 1) == 1) {
            z40Var.V(30, this.D);
        }
        if ((this.z & 2) == 2) {
            z40Var.V(32, this.E);
        }
        d68Var.J(200, z40Var);
        z40Var.Y(this.y);
    }

    public ef5() {
        this.F = (byte) -1;
        this.G = -1;
        this.y = w80.x;
    }

    public ef5(df5 df5Var) {
        super(df5Var);
        this.F = (byte) -1;
        this.G = -1;
        this.y = df5Var.x;
    }
}
