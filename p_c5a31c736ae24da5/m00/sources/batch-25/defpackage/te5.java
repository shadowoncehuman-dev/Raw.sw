package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class te5 extends xl2 {
    public static final te5 F;
    public static final pg3 G = new pg3(12);
    public List A;
    public ye5 B;
    public se5 C;
    public byte D;
    public int E;
    public final w80 x;
    public int y;
    public re5 z;

    static {
        te5 te5Var = new te5();
        F = te5Var;
        te5Var.z = re5.RETURNS_CONSTANT;
        te5Var.A = Collections.EMPTY_LIST;
        te5Var.B = ye5.I;
        te5Var.C = se5.AT_MOST_ONCE;
    }

    public te5(rk0 rk0Var, q02 q02Var) {
        this.D = (byte) -1;
        this.E = -1;
        re5 re5Var = re5.RETURNS_CONSTANT;
        this.z = re5Var;
        this.A = Collections.EMPTY_LIST;
        this.B = ye5.I;
        se5 se5Var = se5.AT_MOST_ONCE;
        this.C = se5Var;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN != 0) {
                        se5 se5Var2 = null;
                        re5 re5Var2 = null;
                        we5 we5VarG = null;
                        if (iN == 8) {
                            int iK = rk0Var.k();
                            if (iK == 0) {
                                re5Var2 = re5Var;
                            } else if (iK == 1) {
                                re5Var2 = re5.CALLS;
                            } else if (iK == 2) {
                                re5Var2 = re5.RETURNS_NOT_NULL;
                            }
                            if (re5Var2 == null) {
                                z40VarB.c0(iN);
                                z40VarB.c0(iK);
                            } else {
                                this.y |= 1;
                                this.z = re5Var2;
                            }
                        } else if (iN == 18) {
                            int i = (c == (true ? 1 : 0) ? 1 : 0) & 2;
                            c = c;
                            if (i != 2) {
                                this.A = new ArrayList();
                                c = 2;
                            }
                            this.A.add(rk0Var.g(ye5.J, q02Var));
                        } else if (iN == 26) {
                            if ((this.y & 2) == 2) {
                                ye5 ye5Var = this.B;
                                ye5Var.getClass();
                                we5VarG = we5.g();
                                we5VarG.h(ye5Var);
                            }
                            ye5 ye5Var2 = (ye5) rk0Var.g(ye5.J, q02Var);
                            this.B = ye5Var2;
                            if (we5VarG != null) {
                                we5VarG.h(ye5Var2);
                                this.B = we5VarG.f();
                            }
                            this.y |= 2;
                        } else if (iN == 32) {
                            int iK2 = rk0Var.k();
                            if (iK2 == 0) {
                                se5Var2 = se5Var;
                            } else if (iK2 == 1) {
                                se5Var2 = se5.EXACTLY_ONCE;
                            } else if (iK2 == 2) {
                                se5Var2 = se5.AT_LEAST_ONCE;
                            }
                            if (se5Var2 == null) {
                                z40VarB.c0(iN);
                                z40VarB.c0(iK2);
                            } else {
                                this.y |= 4;
                                this.C = se5Var2;
                            }
                        } else if (!rk0Var.q(iN, z40VarB)) {
                            z = true;
                        }
                    } else {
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
                if (((c == (true ? 1 : 0) ? 1 : 0) & 2) == 2) {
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
        if (((c == (true ? 1 : 0) ? 1 : 0) & 2) == 2) {
            this.A = Collections.unmodifiableList(this.A);
        }
        try {
            z40VarB.O();
        } catch (IOException unused2) {
        } finally {
            this.x = v80Var.p();
        }
    }

    public final int a() {
        int i = this.E;
        if (i != -1) {
            return i;
        }
        int iL = (this.y & 1) == 1 ? z40.l(1, this.z.x) : 0;
        for (int i2 = 0; i2 < this.A.size(); i2++) {
            iL += z40.o(2, (s3) this.A.get(i2));
        }
        if ((this.y & 2) == 2) {
            iL += z40.o(3, this.B);
        }
        if ((this.y & 4) == 4) {
            iL += z40.l(4, this.C.x);
        }
        int size = this.x.size() + iL;
        this.E = size;
        return size;
    }

    public final boolean b() {
        byte b = this.D;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.A.size(); i++) {
            if (!((ye5) this.A.get(i)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if ((this.y & 2) != 2 || this.B.b()) {
            this.D = (byte) 1;
            return true;
        }
        this.D = (byte) 0;
        return false;
    }

    public final ql2 d() {
        return qe5.g();
    }

    public final ql2 e() {
        qe5 qe5VarG = qe5.g();
        qe5VarG.h(this);
        return qe5VarG;
    }

    public final void f(z40 z40Var) {
        a();
        if ((this.y & 1) == 1) {
            z40Var.S(1, this.z.x);
        }
        for (int i = 0; i < this.A.size(); i++) {
            z40Var.V(2, (s3) this.A.get(i));
        }
        if ((this.y & 2) == 2) {
            z40Var.V(3, this.B);
        }
        if ((this.y & 4) == 4) {
            z40Var.S(4, this.C.x);
        }
        z40Var.Y(this.x);
    }

    public te5() {
        this.D = (byte) -1;
        this.E = -1;
        this.x = w80.x;
    }

    public te5(qe5 qe5Var) {
        this.D = (byte) -1;
        this.E = -1;
        this.x = ((ql2) qe5Var).x;
    }
}
