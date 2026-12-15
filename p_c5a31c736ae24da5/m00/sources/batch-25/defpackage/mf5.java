package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mf5 extends xl2 {
    public static final mf5 B;
    public static final pg3 C = new pg3(19);
    public int A;
    public final w80 x;
    public List y;
    public byte z;

    static {
        mf5 mf5Var = new mf5();
        B = mf5Var;
        mf5Var.y = Collections.EMPTY_LIST;
    }

    public mf5(rk0 rk0Var, q02 q02Var) {
        this.z = (byte) -1;
        this.A = -1;
        this.y = Collections.EMPTY_LIST;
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
                            this.y = new ArrayList();
                            z2 = true;
                        }
                        this.y.add(rk0Var.g(lf5.F, q02Var));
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
                    this.y = Collections.unmodifiableList(this.y);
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
            this.y = Collections.unmodifiableList(this.y);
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
        int iO = 0;
        for (int i2 = 0; i2 < this.y.size(); i2++) {
            iO += z40.o(1, (s3) this.y.get(i2));
        }
        int size = this.x.size() + iO;
        this.A = size;
        return size;
    }

    public final boolean b() {
        byte b = this.z;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.y.size(); i++) {
            if (!((lf5) this.y.get(i)).b()) {
                this.z = (byte) 0;
                return false;
            }
        }
        this.z = (byte) 1;
        return true;
    }

    public final ql2 d() {
        oe5 oe5Var = new oe5(1);
        oe5Var.A = Collections.EMPTY_LIST;
        return oe5Var;
    }

    public final ql2 e() {
        oe5 oe5Var = new oe5(1);
        oe5Var.A = Collections.EMPTY_LIST;
        oe5Var.l(this);
        return oe5Var;
    }

    public final void f(z40 z40Var) {
        a();
        for (int i = 0; i < this.y.size(); i++) {
            z40Var.V(1, (s3) this.y.get(i));
        }
        z40Var.Y(this.x);
    }

    public mf5() {
        this.z = (byte) -1;
        this.A = -1;
        this.x = w80.x;
    }

    public mf5(oe5 oe5Var) {
        this.z = (byte) -1;
        this.A = -1;
        this.x = ((ql2) oe5Var).x;
    }
}
