package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fg5 extends xl2 {
    public static final fg5 B;
    public static final pg3 C = new pg3(29);
    public int A;
    public final w80 x;
    public List y;
    public byte z;

    static {
        fg5 fg5Var = new fg5();
        B = fg5Var;
        fg5Var.y = Collections.EMPTY_LIST;
    }

    public fg5(rk0 rk0Var, q02 q02Var) {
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
                        this.y.add(rk0Var.g(eg5.I, q02Var));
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

    @Override // defpackage.s3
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

    @Override // defpackage.rc4
    public final boolean b() {
        if (this.z == 1) {
            return true;
        }
        this.z = (byte) 1;
        return true;
    }

    @Override // defpackage.s3
    public final ql2 d() {
        oe5 oe5Var = new oe5(2);
        oe5Var.A = Collections.EMPTY_LIST;
        return oe5Var;
    }

    @Override // defpackage.s3
    public final ql2 e() {
        oe5 oe5Var = new oe5(2);
        oe5Var.A = Collections.EMPTY_LIST;
        oe5Var.n(this);
        return oe5Var;
    }

    @Override // defpackage.s3
    public final void f(z40 z40Var) {
        a();
        for (int i = 0; i < this.y.size(); i++) {
            z40Var.V(1, (s3) this.y.get(i));
        }
        z40Var.Y(this.x);
    }

    public final oe5 i() {
        oe5 oe5Var = new oe5(2);
        oe5Var.A = Collections.EMPTY_LIST;
        oe5Var.n(this);
        return oe5Var;
    }

    public fg5() {
        this.z = (byte) -1;
        this.A = -1;
        this.x = w80.x;
    }

    public fg5(oe5 oe5Var) {
        this.z = (byte) -1;
        this.A = -1;
        this.x = oe5Var.x;
    }
}
