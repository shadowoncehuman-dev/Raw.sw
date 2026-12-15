package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yf5 extends xl2 {
    public static final yf5 D;
    public static final pg3 E = new pg3(26);
    public int A;
    public byte B;
    public int C;
    public final w80 x;
    public int y;
    public List z;

    static {
        yf5 yf5Var = new yf5();
        D = yf5Var;
        yf5Var.z = Collections.EMPTY_LIST;
        yf5Var.A = -1;
    }

    public yf5(rk0 rk0Var, q02 q02Var) {
        this.B = (byte) -1;
        this.C = -1;
        this.z = Collections.EMPTY_LIST;
        this.A = -1;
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
                        if (!z2) {
                            this.z = new ArrayList();
                            z2 = true;
                        }
                        this.z.add(rk0Var.g(sf5.R, q02Var));
                    } else if (iN == 16) {
                        this.y |= 1;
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
                if (z2) {
                    this.z = Collections.unmodifiableList(this.z);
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
            this.z = Collections.unmodifiableList(this.z);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.x = v80Var.p();
        }
    }

    public static ge5 i(yf5 yf5Var) {
        ge5 ge5VarH = ge5.h();
        ge5VarH.k(yf5Var);
        return ge5VarH;
    }

    public final int a() {
        int i = this.C;
        if (i != -1) {
            return i;
        }
        int iM = 0;
        for (int i2 = 0; i2 < this.z.size(); i2++) {
            iM += z40.o(1, (s3) this.z.get(i2));
        }
        if ((this.y & 1) == 1) {
            iM += z40.m(2, this.A);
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
        for (int i = 0; i < this.z.size(); i++) {
            if (!((sf5) this.z.get(i)).b()) {
                this.B = (byte) 0;
                return false;
            }
        }
        this.B = (byte) 1;
        return true;
    }

    public final ql2 d() {
        return ge5.h();
    }

    public final ql2 e() {
        return i(this);
    }

    public final void f(z40 z40Var) {
        a();
        for (int i = 0; i < this.z.size(); i++) {
            z40Var.V(1, (s3) this.z.get(i));
        }
        if ((this.y & 1) == 1) {
            z40Var.T(2, this.A);
        }
        z40Var.Y(this.x);
    }

    public yf5() {
        this.B = (byte) -1;
        this.C = -1;
        this.x = w80.x;
    }

    public yf5(ge5 ge5Var) {
        this.B = (byte) -1;
        this.C = -1;
        this.x = ((ql2) ge5Var).x;
    }
}
