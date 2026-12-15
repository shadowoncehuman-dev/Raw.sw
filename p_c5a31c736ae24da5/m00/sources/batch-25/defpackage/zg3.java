package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zg3 extends xl2 {
    public static final zg3 D;
    public static final pg3 E = new pg3(3);
    public int A;
    public byte B;
    public int C;
    public final w80 x;
    public List y;
    public List z;

    static {
        zg3 zg3Var = new zg3();
        D = zg3Var;
        List list = Collections.EMPTY_LIST;
        zg3Var.y = list;
        zg3Var.z = list;
    }

    public zg3(rk0 rk0Var, q02 q02Var) {
        this.A = -1;
        this.B = (byte) -1;
        this.C = -1;
        List list = Collections.EMPTY_LIST;
        this.y = list;
        this.z = list;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN != 0) {
                        if (iN == 10) {
                            if ((i & 1) != 1) {
                                this.y = new ArrayList();
                                i |= 1;
                            }
                            this.y.add(rk0Var.g(yg3.K, q02Var));
                        } else if (iN == 40) {
                            if ((i & 2) != 2) {
                                this.z = new ArrayList();
                                i |= 2;
                            }
                            this.z.add(Integer.valueOf(rk0Var.k()));
                        } else if (iN == 42) {
                            int iD = rk0Var.d(rk0Var.k());
                            if ((i & 2) != 2 && rk0Var.b() > 0) {
                                this.z = new ArrayList();
                                i |= 2;
                            }
                            while (rk0Var.b() > 0) {
                                this.z.add(Integer.valueOf(rk0Var.k()));
                            }
                            rk0Var.c(iD);
                        } else if (!rk0Var.q(iN, z40VarB)) {
                        }
                    }
                    z = true;
                } catch (l83 e) {
                    e.x = this;
                    throw e;
                } catch (IOException e2) {
                    l83 l83Var = new l83(e2.getMessage());
                    l83Var.x = this;
                    throw l83Var;
                }
            } catch (Throwable th) {
                if ((i & 1) == 1) {
                    this.y = Collections.unmodifiableList(this.y);
                }
                if ((i & 2) == 2) {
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
        if ((i & 1) == 1) {
            this.y = Collections.unmodifiableList(this.y);
        }
        if ((i & 2) == 2) {
            this.z = Collections.unmodifiableList(this.z);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.x = v80Var.p();
        }
    }

    public final int a() {
        List list;
        int i = this.C;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int iO = 0;
        for (int i3 = 0; i3 < this.y.size(); i3++) {
            iO += z40.o(1, (s3) this.y.get(i3));
        }
        int iN = 0;
        while (true) {
            int size = this.z.size();
            list = this.z;
            if (i2 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iN2 = iO + iN;
        if (!list.isEmpty()) {
            iN2 = iN2 + 1 + z40.n(iN);
        }
        this.A = iN;
        int size2 = this.x.size() + iN2;
        this.C = size2;
        return size2;
    }

    public final boolean b() {
        if (this.B == 1) {
            return true;
        }
        this.B = (byte) 1;
        return true;
    }

    public final ql2 d() {
        vg3 vg3Var = new vg3();
        List list = Collections.EMPTY_LIST;
        vg3Var.z = list;
        vg3Var.A = list;
        return vg3Var;
    }

    public final ql2 e() {
        vg3 vg3Var = new vg3();
        List list = Collections.EMPTY_LIST;
        vg3Var.z = list;
        vg3Var.A = list;
        vg3Var.g(this);
        return vg3Var;
    }

    public final void f(z40 z40Var) {
        a();
        for (int i = 0; i < this.y.size(); i++) {
            z40Var.V(1, (s3) this.y.get(i));
        }
        if (this.z.size() > 0) {
            z40Var.c0(42);
            z40Var.c0(this.A);
        }
        for (int i2 = 0; i2 < this.z.size(); i2++) {
            z40Var.U(((Integer) this.z.get(i2)).intValue());
        }
        z40Var.Y(this.x);
    }

    public zg3() {
        this.A = -1;
        this.B = (byte) -1;
        this.C = -1;
        this.x = w80.x;
    }

    public zg3(vg3 vg3Var) {
        this.A = -1;
        this.B = (byte) -1;
        this.C = -1;
        this.x = ((ql2) vg3Var).x;
    }
}
