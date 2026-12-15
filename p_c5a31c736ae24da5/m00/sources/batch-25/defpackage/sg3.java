package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sg3 extends xl2 {
    public static final sg3 D;
    public static final pg3 E = new pg3(1);
    public int A;
    public byte B;
    public int C;
    public final w80 x;
    public int y;
    public int z;

    static {
        sg3 sg3Var = new sg3();
        D = sg3Var;
        sg3Var.z = 0;
        sg3Var.A = 0;
    }

    public sg3(rk0 rk0Var) {
        this.B = (byte) -1;
        this.C = -1;
        boolean z = false;
        this.z = 0;
        this.A = 0;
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
                    } else if (iN == 16) {
                        this.y |= 2;
                        this.A = rk0Var.k();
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

    public static qg3 i(sg3 sg3Var) {
        qg3 qg3Var = new qg3(1);
        qg3Var.j(sg3Var);
        return qg3Var;
    }

    public final int a() {
        int i = this.C;
        if (i != -1) {
            return i;
        }
        int iM = (this.y & 1) == 1 ? z40.m(1, this.z) : 0;
        if ((this.y & 2) == 2) {
            iM += z40.m(2, this.A);
        }
        int size = this.x.size() + iM;
        this.C = size;
        return size;
    }

    public final boolean b() {
        if (this.B == 1) {
            return true;
        }
        this.B = (byte) 1;
        return true;
    }

    public final ql2 d() {
        return new qg3(1);
    }

    public final ql2 e() {
        return i(this);
    }

    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.T(1, this.z);
        }
        if ((this.y & 2) == 2) {
            z40Var.T(2, this.A);
        }
        z40Var.Y(this.x);
    }

    public sg3() {
        this.B = (byte) -1;
        this.C = -1;
        this.x = w80.x;
    }

    public sg3(qg3 qg3Var) {
        this.B = (byte) -1;
        this.C = -1;
        this.x = ((ql2) qg3Var).x;
    }
}
