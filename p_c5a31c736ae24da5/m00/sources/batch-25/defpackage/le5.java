package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class le5 extends xl2 {
    public static final le5 D;
    public static final pg3 E = new pg3(9);
    public tt3 A;
    public byte B;
    public int C;
    public final w80 x;
    public int y;
    public int z;

    static {
        le5 le5Var = new le5();
        D = le5Var;
        le5Var.z = 0;
        le5Var.A = w80.x;
    }

    public le5(rk0 rk0Var) {
        this.B = (byte) -1;
        this.C = -1;
        boolean z = false;
        this.z = 0;
        this.A = w80.x;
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
                    } else if (iN == 18) {
                        this.y |= 2;
                        this.A = rk0Var.e();
                    } else if (!rk0Var.q(iN, z40VarB)) {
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
        int i = this.C;
        if (i != -1) {
            return i;
        }
        int iM = (this.y & 1) == 1 ? z40.m(1, this.z) : 0;
        if ((this.y & 2) == 2) {
            tt3 tt3Var = this.A;
            iM += tt3Var.size() + z40.q(tt3Var.size()) + z40.s(2);
        }
        int size = this.x.size() + iM;
        this.C = size;
        return size;
    }

    public final boolean b() {
        byte b = this.B;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.y;
        if ((i & 1) != 1) {
            this.B = (byte) 0;
            return false;
        }
        if ((i & 2) == 2) {
            this.B = (byte) 1;
            return true;
        }
        this.B = (byte) 0;
        return false;
    }

    public final ql2 d() {
        be5 be5Var = new be5(1);
        be5Var.B = w80.x;
        return be5Var;
    }

    public final ql2 e() {
        be5 be5Var = new be5(1);
        be5Var.B = w80.x;
        be5Var.j(this);
        return be5Var;
    }

    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.T(1, this.z);
        }
        if ((this.y & 2) == 2) {
            tt3 tt3Var = this.A;
            z40Var.e0(2, 2);
            z40Var.c0(tt3Var.size());
            z40Var.Y(tt3Var);
        }
        z40Var.Y(this.x);
    }

    public le5() {
        this.B = (byte) -1;
        this.C = -1;
        this.x = w80.x;
    }

    public le5(be5 be5Var) {
        this.B = (byte) -1;
        this.C = -1;
        this.x = ((ql2) be5Var).x;
    }
}
