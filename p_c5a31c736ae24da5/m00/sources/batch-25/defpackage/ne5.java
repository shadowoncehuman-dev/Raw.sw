package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ne5 extends ul2 {
    public static final ne5 H;
    public static final pg3 I = new pg3(10);
    public int A;
    public List B;
    public List C;
    public List D;
    public List E;
    public byte F;
    public int G;
    public final w80 y;
    public int z;

    static {
        ne5 ne5Var = new ne5();
        H = ne5Var;
        ne5Var.A = 6;
        List list = Collections.EMPTY_LIST;
        ne5Var.B = list;
        ne5Var.C = list;
        ne5Var.D = list;
        ne5Var.E = list;
    }

    public ne5(rk0 rk0Var, q02 q02Var) {
        this.F = (byte) -1;
        this.G = -1;
        this.A = 6;
        List list = Collections.EMPTY_LIST;
        this.B = list;
        this.C = list;
        this.D = list;
        this.E = list;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = rk0Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.z |= 1;
                            this.A = rk0Var.k();
                        } else if (iN == 18) {
                            if ((i & 2) != 2) {
                                this.B = new ArrayList();
                                i |= 2;
                            }
                            this.B.add(rk0Var.g(ag5.L, q02Var));
                        } else if (iN == 26) {
                            if ((i & 16) != 16) {
                                this.E = new ArrayList();
                                i |= 16;
                            }
                            this.E.add(rk0Var.g(he5.E, q02Var));
                        } else if (iN == 248) {
                            if ((i & 4) != 4) {
                                this.C = new ArrayList();
                                i |= 4;
                            }
                            this.C.add(Integer.valueOf(rk0Var.k()));
                        } else if (iN == 250) {
                            int iD = rk0Var.d(rk0Var.k());
                            if ((i & 4) != 4 && rk0Var.b() > 0) {
                                this.C = new ArrayList();
                                i |= 4;
                            }
                            while (rk0Var.b() > 0) {
                                this.C.add(Integer.valueOf(rk0Var.k()));
                            }
                            rk0Var.c(iD);
                        } else if (iN == 258) {
                            if ((i & 8) != 8) {
                                this.D = new ArrayList();
                                i |= 8;
                            }
                            this.D.add(rk0Var.g(le5.E, q02Var));
                        } else if (!n(rk0Var, z40VarB, q02Var, iN)) {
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
                if ((i & 2) == 2) {
                    this.B = Collections.unmodifiableList(this.B);
                }
                if ((i & 16) == 16) {
                    this.E = Collections.unmodifiableList(this.E);
                }
                if ((i & 4) == 4) {
                    this.C = Collections.unmodifiableList(this.C);
                }
                if ((i & 8) == 8) {
                    this.D = Collections.unmodifiableList(this.D);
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
        if ((i & 2) == 2) {
            this.B = Collections.unmodifiableList(this.B);
        }
        if ((i & 16) == 16) {
            this.E = Collections.unmodifiableList(this.E);
        }
        if ((i & 4) == 4) {
            this.C = Collections.unmodifiableList(this.C);
        }
        if ((i & 8) == 8) {
            this.D = Collections.unmodifiableList(this.D);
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
        List list;
        int i = this.G;
        if (i != -1) {
            return i;
        }
        int iM = (this.z & 1) == 1 ? z40.m(1, this.A) : 0;
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            iM += z40.o(2, (s3) this.B.get(i2));
        }
        for (int i3 = 0; i3 < this.E.size(); i3++) {
            iM += z40.o(3, (s3) this.E.get(i3));
        }
        int i4 = 0;
        int iN = 0;
        while (true) {
            int size = this.C.size();
            list = this.C;
            if (i4 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + iM + iN;
        for (int i5 = 0; i5 < this.D.size(); i5++) {
            size2 += z40.o(32, (s3) this.D.get(i5));
        }
        int size3 = this.y.size() + j() + size2;
        this.G = size3;
        return size3;
    }

    public final boolean b() {
        byte b = this.F;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.B.size(); i++) {
            if (!((ag5) this.B.get(i)).b()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.D.size(); i2++) {
            if (!((le5) this.D.get(i2)).b()) {
                this.F = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.E.size(); i3++) {
            if (!((he5) this.E.get(i3)).b()) {
                this.F = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.F = (byte) 1;
            return true;
        }
        this.F = (byte) 0;
        return false;
    }

    public final s3 c() {
        return H;
    }

    public final ql2 d() {
        return me5.h();
    }

    public final ql2 e() {
        me5 me5VarH = me5.h();
        me5VarH.j(this);
        return me5VarH;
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
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            z40Var.V(3, (s3) this.E.get(i2));
        }
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            z40Var.T(31, ((Integer) this.C.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.D.size(); i4++) {
            z40Var.V(32, (s3) this.D.get(i4));
        }
        d68Var.J(19000, z40Var);
        z40Var.Y(this.y);
    }

    public ne5() {
        this.F = (byte) -1;
        this.G = -1;
        this.y = w80.x;
    }

    public ne5(me5 me5Var) {
        super(me5Var);
        this.F = (byte) -1;
        this.G = -1;
        this.y = ((ql2) me5Var).x;
    }
}
