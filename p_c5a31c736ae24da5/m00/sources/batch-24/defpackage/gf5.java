package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gf5 extends ul2 {
    public static final gf5 G;
    public static final pg3 H = new pg3(17);
    public nf5 A;
    public mf5 B;
    public ef5 C;
    public List D;
    public byte E;
    public int F;
    public final w80 y;
    public int z;

    static {
        gf5 gf5Var = new gf5();
        G = gf5Var;
        gf5Var.A = nf5.B;
        gf5Var.B = mf5.B;
        gf5Var.C = ef5.H;
        gf5Var.D = Collections.EMPTY_LIST;
    }

    public gf5(rk0 rk0Var, q02 q02Var) {
        this.E = (byte) -1;
        this.F = -1;
        this.A = nf5.B;
        this.B = mf5.B;
        this.C = ef5.H;
        this.D = Collections.EMPTY_LIST;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN != 0) {
                        df5 df5VarH = null;
                        oe5 oe5Var = null;
                        oe5 oe5Var2 = null;
                        if (iN == 10) {
                            if ((this.z & 1) == 1) {
                                nf5 nf5Var = this.A;
                                nf5Var.getClass();
                                oe5Var = new oe5(3);
                                oe5Var.A = cq3.y;
                                oe5Var.m(nf5Var);
                            }
                            nf5 nf5Var2 = (nf5) rk0Var.g(nf5.C, q02Var);
                            this.A = nf5Var2;
                            if (oe5Var != null) {
                                oe5Var.m(nf5Var2);
                                this.A = oe5Var.h();
                            }
                            this.z |= 1;
                        } else if (iN == 18) {
                            if ((this.z & 2) == 2) {
                                mf5 mf5Var = this.B;
                                mf5Var.getClass();
                                oe5Var2 = new oe5(1);
                                oe5Var2.A = Collections.EMPTY_LIST;
                                oe5Var2.l(mf5Var);
                            }
                            mf5 mf5Var2 = (mf5) rk0Var.g(mf5.C, q02Var);
                            this.B = mf5Var2;
                            if (oe5Var2 != null) {
                                oe5Var2.l(mf5Var2);
                                this.B = oe5Var2.g();
                            }
                            this.z |= 2;
                        } else if (iN == 26) {
                            if ((this.z & 4) == 4) {
                                ef5 ef5Var = this.C;
                                ef5Var.getClass();
                                df5VarH = df5.h();
                                df5VarH.j(ef5Var);
                            }
                            ef5 ef5Var2 = (ef5) rk0Var.g(ef5.I, q02Var);
                            this.C = ef5Var2;
                            if (df5VarH != null) {
                                df5VarH.j(ef5Var2);
                                this.C = df5VarH.g();
                            }
                            this.z |= 4;
                        } else if (iN == 34) {
                            int i = (c == (true ? 1 : 0) ? 1 : 0) & '\b';
                            c = c;
                            if (i != 8) {
                                this.D = new ArrayList();
                                c = '\b';
                            }
                            this.D.add(rk0Var.g(ke5.j0, q02Var));
                        } else if (!n(rk0Var, z40VarB, q02Var, iN)) {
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
                if (((c == (true ? 1 : 0) ? 1 : 0) & '\b') == 8) {
                    this.D = Collections.unmodifiableList(this.D);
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
        if (((c == (true ? 1 : 0) ? 1 : 0) & '\b') == 8) {
            this.D = Collections.unmodifiableList(this.D);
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
        int i = this.F;
        if (i != -1) {
            return i;
        }
        int iO = (this.z & 1) == 1 ? z40.o(1, this.A) : 0;
        if ((this.z & 2) == 2) {
            iO += z40.o(2, this.B);
        }
        if ((this.z & 4) == 4) {
            iO += z40.o(3, this.C);
        }
        for (int i2 = 0; i2 < this.D.size(); i2++) {
            iO += z40.o(4, (s3) this.D.get(i2));
        }
        int size = this.y.size() + j() + iO;
        this.F = size;
        return size;
    }

    @Override // defpackage.rc4
    public final boolean b() {
        byte b = this.E;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.z & 2) == 2 && !this.B.b()) {
            this.E = (byte) 0;
            return false;
        }
        if ((this.z & 4) == 4 && !this.C.b()) {
            this.E = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.D.size(); i++) {
            if (!((ke5) this.D.get(i)).b()) {
                this.E = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.E = (byte) 1;
            return true;
        }
        this.E = (byte) 0;
        return false;
    }

    @Override // defpackage.rc4
    public final s3 c() {
        return G;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        return ff5.h();
    }

    @Override // defpackage.s3
    public final ql2 e() {
        ff5 ff5VarH = ff5.h();
        ff5VarH.j(this);
        return ff5VarH;
    }

    @Override // defpackage.s3
    public final void f(z40 z40Var) {
        a();
        d68 d68Var = new d68(this);
        if ((this.z & 1) == 1) {
            z40Var.V(1, this.A);
        }
        if ((this.z & 2) == 2) {
            z40Var.V(2, this.B);
        }
        if ((this.z & 4) == 4) {
            z40Var.V(3, this.C);
        }
        for (int i = 0; i < this.D.size(); i++) {
            z40Var.V(4, (s3) this.D.get(i));
        }
        d68Var.J(200, z40Var);
        z40Var.Y(this.y);
    }

    public gf5() {
        this.E = (byte) -1;
        this.F = -1;
        this.y = w80.x;
    }

    public gf5(ff5 ff5Var) {
        super(ff5Var);
        this.E = (byte) -1;
        this.F = -1;
        this.y = ff5Var.x;
    }
}
