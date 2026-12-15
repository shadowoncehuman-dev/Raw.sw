package defpackage;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yg3 extends xl2 {
    public static final yg3 J;
    public static final pg3 K = new pg3(4);
    public int A;
    public Object B;
    public xg3 C;
    public List D;
    public int E;
    public List F;
    public int G;
    public byte H;
    public int I;
    public final w80 x;
    public int y;
    public int z;

    static {
        yg3 yg3Var = new yg3();
        J = yg3Var;
        yg3Var.z = 1;
        yg3Var.A = 0;
        yg3Var.B = "";
        yg3Var.C = xg3.NONE;
        List list = Collections.EMPTY_LIST;
        yg3Var.D = list;
        yg3Var.F = list;
    }

    public yg3(rk0 rk0Var) {
        this.E = -1;
        this.G = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.z = 1;
        boolean z = false;
        this.A = 0;
        this.B = "";
        xg3 xg3Var = xg3.NONE;
        this.C = xg3Var;
        List list = Collections.EMPTY_LIST;
        this.D = list;
        this.F = list;
        v80 v80Var = new v80();
        z40 z40VarB = z40.B(v80Var, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = rk0Var.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.y |= 1;
                                this.z = rk0Var.k();
                            } else if (iN == 16) {
                                this.y |= 2;
                                this.A = rk0Var.k();
                            } else if (iN == 24) {
                                int iK = rk0Var.k();
                                xg3 xg3Var2 = iK != 0 ? iK != 1 ? iK != 2 ? null : xg3.DESC_TO_CLASS_ID : xg3.INTERNAL_TO_CLASS_ID : xg3Var;
                                if (xg3Var2 == null) {
                                    z40VarB.c0(iN);
                                    z40VarB.c0(iK);
                                } else {
                                    this.y |= 8;
                                    this.C = xg3Var2;
                                }
                            } else if (iN == 32) {
                                if ((i & 16) != 16) {
                                    this.D = new ArrayList();
                                    i |= 16;
                                }
                                this.D.add(Integer.valueOf(rk0Var.k()));
                            } else if (iN == 34) {
                                int iD = rk0Var.d(rk0Var.k());
                                if ((i & 16) != 16 && rk0Var.b() > 0) {
                                    this.D = new ArrayList();
                                    i |= 16;
                                }
                                while (rk0Var.b() > 0) {
                                    this.D.add(Integer.valueOf(rk0Var.k()));
                                }
                                rk0Var.c(iD);
                            } else if (iN == 40) {
                                if ((i & 32) != 32) {
                                    this.F = new ArrayList();
                                    i |= 32;
                                }
                                this.F.add(Integer.valueOf(rk0Var.k()));
                            } else if (iN == 42) {
                                int iD2 = rk0Var.d(rk0Var.k());
                                if ((i & 32) != 32 && rk0Var.b() > 0) {
                                    this.F = new ArrayList();
                                    i |= 32;
                                }
                                while (rk0Var.b() > 0) {
                                    this.F.add(Integer.valueOf(rk0Var.k()));
                                }
                                rk0Var.c(iD2);
                            } else if (iN == 50) {
                                tt3 tt3VarE = rk0Var.e();
                                this.y |= 4;
                                this.B = tt3VarE;
                            } else if (!rk0Var.q(iN, z40VarB)) {
                            }
                        }
                        z = true;
                    } catch (l83 e) {
                        e.x = this;
                        throw e;
                    }
                } catch (IOException e2) {
                    l83 l83Var = new l83(e2.getMessage());
                    l83Var.x = this;
                    throw l83Var;
                }
            } catch (Throwable th) {
                if ((i & 16) == 16) {
                    this.D = Collections.unmodifiableList(this.D);
                }
                if ((i & 32) == 32) {
                    this.F = Collections.unmodifiableList(this.F);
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
        if ((i & 16) == 16) {
            this.D = Collections.unmodifiableList(this.D);
        }
        if ((i & 32) == 32) {
            this.F = Collections.unmodifiableList(this.F);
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
        List list2;
        w80 tt3Var;
        int i = this.I;
        if (i != -1) {
            return i;
        }
        int iM = (this.y & 1) == 1 ? z40.m(1, this.z) : 0;
        if ((this.y & 2) == 2) {
            iM += z40.m(2, this.A);
        }
        if ((this.y & 8) == 8) {
            iM += z40.l(3, this.C.x);
        }
        int i2 = 0;
        int iN = 0;
        while (true) {
            int size = this.D.size();
            list = this.D;
            if (i2 >= size) {
                break;
            }
            iN += z40.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iN2 = iM + iN;
        if (!list.isEmpty()) {
            iN2 = iN2 + 1 + z40.n(iN);
        }
        this.E = iN;
        int i3 = 0;
        int iN3 = 0;
        while (true) {
            int size2 = this.F.size();
            list2 = this.F;
            if (i3 >= size2) {
                break;
            }
            iN3 += z40.n(((Integer) list2.get(i3)).intValue());
            i3++;
        }
        int size3 = iN2 + iN3;
        if (!list2.isEmpty()) {
            size3 = size3 + 1 + z40.n(iN3);
        }
        this.G = iN3;
        if ((this.y & 4) == 4) {
            Object obj = this.B;
            if (obj instanceof String) {
                try {
                    tt3Var = new tt3(((String) obj).getBytes("UTF-8"));
                    this.B = tt3Var;
                } catch (UnsupportedEncodingException e) {
                    a66.h("UTF-8 not supported?", e);
                    return 0;
                }
            } else {
                tt3Var = (w80) obj;
            }
            size3 += tt3Var.size() + z40.q(tt3Var.size()) + z40.s(6);
        }
        int size4 = this.x.size() + size3;
        this.I = size4;
        return size4;
    }

    public final boolean b() {
        if (this.H == 1) {
            return true;
        }
        this.H = (byte) 1;
        return true;
    }

    public final ql2 d() {
        return wg3.g();
    }

    public final ql2 e() {
        wg3 wg3VarG = wg3.g();
        wg3VarG.h(this);
        return wg3VarG;
    }

    public final void f(z40 z40Var) {
        w80 tt3Var;
        a();
        if ((this.y & 1) == 1) {
            z40Var.T(1, this.z);
        }
        if ((this.y & 2) == 2) {
            z40Var.T(2, this.A);
        }
        if ((this.y & 8) == 8) {
            z40Var.S(3, this.C.x);
        }
        if (this.D.size() > 0) {
            z40Var.c0(34);
            z40Var.c0(this.E);
        }
        for (int i = 0; i < this.D.size(); i++) {
            z40Var.U(((Integer) this.D.get(i)).intValue());
        }
        if (this.F.size() > 0) {
            z40Var.c0(42);
            z40Var.c0(this.G);
        }
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            z40Var.U(((Integer) this.F.get(i2)).intValue());
        }
        if ((this.y & 4) == 4) {
            Object obj = this.B;
            if (obj instanceof String) {
                try {
                    tt3Var = new tt3(((String) obj).getBytes("UTF-8"));
                    this.B = tt3Var;
                } catch (UnsupportedEncodingException e) {
                    a66.h("UTF-8 not supported?", e);
                    return;
                }
            } else {
                tt3Var = (w80) obj;
            }
            z40Var.e0(6, 2);
            z40Var.c0(tt3Var.size());
            z40Var.Y(tt3Var);
        }
        z40Var.Y(this.x);
    }

    public yg3() {
        this.E = -1;
        this.G = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.x = w80.x;
    }

    public yg3(wg3 wg3Var) {
        this.E = -1;
        this.G = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.x = ((ql2) wg3Var).x;
    }
}
