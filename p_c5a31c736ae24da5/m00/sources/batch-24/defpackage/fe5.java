package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fe5 extends xl2 {
    public static final fe5 D;
    public static final pg3 E = new pg3(6);
    public ee5 A;
    public byte B;
    public int C;
    public final w80 x;
    public int y;
    public int z;

    static {
        fe5 fe5Var = new fe5();
        D = fe5Var;
        fe5Var.z = 0;
        fe5Var.A = ee5.M;
    }

    public fe5(rk0 rk0Var, q02 q02Var) {
        ce5 ce5VarJ;
        this.B = (byte) -1;
        this.C = -1;
        boolean z = false;
        this.z = 0;
        this.A = ee5.M;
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
                        if ((this.y & 2) == 2) {
                            ee5 ee5Var = this.A;
                            ee5Var.getClass();
                            ce5VarJ = ee5.j(ee5Var);
                        } else {
                            ce5VarJ = null;
                        }
                        ee5 ee5Var2 = (ee5) rk0Var.g(ee5.N, q02Var);
                        this.A = ee5Var2;
                        if (ce5VarJ != null) {
                            ce5VarJ.h(ee5Var2);
                            this.A = ce5VarJ.f();
                        }
                        this.y |= 2;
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

    @Override // defpackage.s3
    public final int a() {
        int i = this.C;
        if (i != -1) {
            return i;
        }
        int iM = (this.y & 1) == 1 ? z40.m(1, this.z) : 0;
        if ((this.y & 2) == 2) {
            iM += z40.o(2, this.A);
        }
        int size = this.x.size() + iM;
        this.C = size;
        return size;
    }

    @Override // defpackage.rc4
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
        if ((i & 2) != 2) {
            this.B = (byte) 0;
            return false;
        }
        if (this.A.b()) {
            this.B = (byte) 1;
            return true;
        }
        this.B = (byte) 0;
        return false;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        be5 be5Var = new be5(0);
        be5Var.B = ee5.M;
        return be5Var;
    }

    @Override // defpackage.s3
    public final ql2 e() {
        be5 be5Var = new be5(0);
        be5Var.B = ee5.M;
        be5Var.h(this);
        return be5Var;
    }

    @Override // defpackage.s3
    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.T(1, this.z);
        }
        if ((this.y & 2) == 2) {
            z40Var.V(2, this.A);
        }
        z40Var.Y(this.x);
    }

    public fe5() {
        this.B = (byte) -1;
        this.C = -1;
        this.x = w80.x;
    }

    public fe5(be5 be5Var) {
        this.B = (byte) -1;
        this.C = -1;
        this.x = be5Var.x;
    }
}
