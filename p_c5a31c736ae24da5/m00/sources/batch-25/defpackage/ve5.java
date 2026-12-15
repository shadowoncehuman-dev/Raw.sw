package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ve5 extends ul2 {
    public static final ve5 E;
    public static final pg3 F = new pg3(13);
    public int A;
    public List B;
    public byte C;
    public int D;
    public final w80 y;
    public int z;

    static {
        ve5 ve5Var = new ve5();
        E = ve5Var;
        ve5Var.A = 0;
        ve5Var.B = Collections.EMPTY_LIST;
    }

    public ve5(rk0 rk0Var, q02 q02Var) {
        this.C = (byte) -1;
        this.D = -1;
        boolean z = false;
        this.A = 0;
        this.B = Collections.EMPTY_LIST;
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
                        this.z |= 1;
                        this.A = rk0Var.k();
                    } else if (iN == 18) {
                        if ((c & 2) != 2) {
                            this.B = new ArrayList();
                            c = 2;
                        }
                        this.B.add(rk0Var.g(he5.E, q02Var));
                    } else if (!n(rk0Var, z40VarB, q02Var, iN)) {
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
                    this.B = Collections.unmodifiableList(this.B);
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
        if ((c & 2) == 2) {
            this.B = Collections.unmodifiableList(this.B);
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
        int i = this.D;
        if (i != -1) {
            return i;
        }
        int iM = (this.z & 1) == 1 ? z40.m(1, this.A) : 0;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            iM += z40.o(2, (s3) this.B.get(i2));
        }
        int size = this.y.size() + j() + iM;
        this.D = size;
        return size;
    }

    public final boolean b() {
        byte b = this.C;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.B.size(); i++) {
            if (!((he5) this.B.get(i)).b()) {
                this.C = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.C = (byte) 1;
            return true;
        }
        this.C = (byte) 0;
        return false;
    }

    public final s3 c() {
        return E;
    }

    public final ql2 d() {
        ue5 ue5Var = new ue5();
        ue5Var.C = Collections.EMPTY_LIST;
        return ue5Var;
    }

    public final ql2 e() {
        ue5 ue5Var = new ue5();
        ue5Var.C = Collections.EMPTY_LIST;
        ue5Var.h(this);
        return ue5Var;
    }

    public final void f(z40 z40Var) {
        a();
        d68 d68Var = new d68(this);
        if ((this.z & 1) == 1) {
            z40Var.T(1, this.A);
        }
        for (int i = 0; i < this.B.size(); i++) {
            z40Var.V(2, (s3) this.B.get(i));
        }
        d68Var.J(200, z40Var);
        z40Var.Y(this.y);
    }

    public ve5() {
        this.C = (byte) -1;
        this.D = -1;
        this.y = w80.x;
    }

    public ve5(ue5 ue5Var) {
        super(ue5Var);
        this.C = (byte) -1;
        this.D = -1;
        this.y = ((ql2) ue5Var).x;
    }
}
