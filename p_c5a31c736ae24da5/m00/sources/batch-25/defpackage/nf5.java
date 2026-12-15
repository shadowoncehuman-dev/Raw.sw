package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nf5 extends xl2 {
    public static final nf5 B;
    public static final pg3 C = new pg3(21);
    public int A;
    public final w80 x;
    public dq3 y;
    public byte z;

    static {
        nf5 nf5Var = new nf5();
        B = nf5Var;
        nf5Var.y = cq3.y;
    }

    public nf5(rk0 rk0Var) {
        this.z = (byte) -1;
        this.A = -1;
        this.y = cq3.y;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN == 0) {
                        z = true;
                    } else if (iN == 10) {
                        tt3 tt3VarE = rk0Var.e();
                        if (!z2) {
                            this.y = new cq3();
                            z2 = true;
                        }
                        this.y.m0(tt3VarE);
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
                if (z2) {
                    this.y = this.y.Z();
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
        if (z2) {
            this.y = this.y.Z();
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.x = v80Var.p();
        }
    }

    public final int a() {
        int i = this.A;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int size = 0;
        while (true) {
            int size2 = this.y.size();
            dq3 dq3Var = this.y;
            if (i2 >= size2) {
                int size3 = this.x.size() + dq3Var.size() + size;
                this.A = size3;
                return size3;
            }
            w80 w80VarK = dq3Var.K(i2);
            size += w80VarK.size() + z40.q(w80VarK.size());
            i2++;
        }
    }

    public final boolean b() {
        if (this.z == 1) {
            return true;
        }
        this.z = (byte) 1;
        return true;
    }

    public final ql2 d() {
        oe5 oe5Var = new oe5(3);
        oe5Var.A = cq3.y;
        return oe5Var;
    }

    public final ql2 e() {
        oe5 oe5Var = new oe5(3);
        oe5Var.A = cq3.y;
        oe5Var.m(this);
        return oe5Var;
    }

    public final void f(z40 z40Var) {
        a();
        for (int i = 0; i < this.y.size(); i++) {
            w80 w80VarK = this.y.K(i);
            z40Var.e0(1, 2);
            z40Var.c0(w80VarK.size());
            z40Var.Y(w80VarK);
        }
        z40Var.Y(this.x);
    }

    public nf5() {
        this.z = (byte) -1;
        this.A = -1;
        this.x = w80.x;
    }

    public nf5(oe5 oe5Var) {
        this.z = (byte) -1;
        this.A = -1;
        this.x = ((ql2) oe5Var).x;
    }
}
