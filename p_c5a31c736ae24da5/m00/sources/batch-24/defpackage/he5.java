package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class he5 extends xl2 {
    public static final he5 D;
    public static final pg3 E = new pg3(5);
    public List A;
    public byte B;
    public int C;
    public final w80 x;
    public int y;
    public int z;

    static {
        he5 he5Var = new he5();
        D = he5Var;
        he5Var.z = 0;
        he5Var.A = Collections.EMPTY_LIST;
    }

    public he5(rk0 rk0Var, q02 q02Var) {
        this.B = (byte) -1;
        this.C = -1;
        boolean z = false;
        this.z = 0;
        this.A = Collections.EMPTY_LIST;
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
                        this.y |= 1;
                        this.z = rk0Var.k();
                    } else if (iN == 18) {
                        if ((c & 2) != 2) {
                            this.A = new ArrayList();
                            c = 2;
                        }
                        this.A.add(rk0Var.g(fe5.E, q02Var));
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
                if ((c & 2) == 2) {
                    this.A = Collections.unmodifiableList(this.A);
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
        if ((c & 2) == 2) {
            this.A = Collections.unmodifiableList(this.A);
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
        for (int i2 = 0; i2 < this.A.size(); i2++) {
            iM += z40.o(2, (s3) this.A.get(i2));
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
        if ((this.y & 1) != 1) {
            this.B = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.A.size(); i++) {
            if (!((fe5) this.A.get(i)).b()) {
                this.B = (byte) 0;
                return false;
            }
        }
        this.B = (byte) 1;
        return true;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        ge5 ge5Var = new ge5(0);
        ge5Var.A = Collections.EMPTY_LIST;
        return ge5Var;
    }

    @Override // defpackage.s3
    public final ql2 e() {
        ge5 ge5Var = new ge5(0);
        ge5Var.A = Collections.EMPTY_LIST;
        ge5Var.j(this);
        return ge5Var;
    }

    @Override // defpackage.s3
    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.T(1, this.z);
        }
        for (int i = 0; i < this.A.size(); i++) {
            z40Var.V(2, (s3) this.A.get(i));
        }
        z40Var.Y(this.x);
    }

    public he5() {
        this.B = (byte) -1;
        this.C = -1;
        this.x = w80.x;
    }

    public he5(ge5 ge5Var) {
        this.B = (byte) -1;
        this.C = -1;
        this.x = ge5Var.x;
    }
}
