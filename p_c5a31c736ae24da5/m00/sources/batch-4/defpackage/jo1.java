package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jo1 implements rp1 {
    public final /* synthetic */ int a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public jo1(List list) {
        this.a = 0;
        this.f = list;
        this.g = new pd7[list.size()];
        this.c = -9223372036854775807L;
    }

    public final void a(y05 y05Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (y05Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (y05Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (y05Var.a() == 0) {
                            z = false;
                        } else {
                            if (y05Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = y05Var.b;
                    int iA = y05Var.a();
                    for (pd7 pd7Var : (pd7[]) this.g) {
                        y05Var.N(i);
                        pd7Var.e(iA, y05Var);
                    }
                    this.e += iA;
                }
                break;
            default:
                y05 y05Var2 = (y05) this.f;
                ((pd7) this.g).getClass();
                if (this.b) {
                    int iA2 = y05Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int iMin = Math.min(iA2, 10 - i2);
                        System.arraycopy(y05Var.a, y05Var.b, y05Var2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            y05Var2.N(0);
                            if (73 == y05Var2.A() && 68 == y05Var2.A() && 51 == y05Var2.A()) {
                                y05Var2.O(3);
                                this.d = y05Var2.z() + 10;
                            } else {
                                q40.I("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.e);
                    ((pd7) this.g).e(iMin2, y05Var);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    public final void b() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    public final void c(c12 c12Var, yt5 yt5Var) {
        switch (this.a) {
            case 0:
                pd7[] pd7VarArr = (pd7[]) this.g;
                for (int i = 0; i < pd7VarArr.length; i++) {
                    ig7 ig7Var = (ig7) ((List) this.f).get(i);
                    yt5Var.a();
                    yt5Var.b();
                    pd7 pd7VarU = c12Var.u(yt5Var.e, 3);
                    te2 te2Var = new te2();
                    yt5Var.b();
                    te2Var.a = (String) yt5Var.b;
                    te2Var.l = je4.p("video/mp2t");
                    te2Var.m = je4.p("application/dvbsubs");
                    te2Var.p = Collections.singletonList(ig7Var.b);
                    te2Var.d = ig7Var.a;
                    d37.m(te2Var, pd7VarU);
                    pd7VarArr[i] = pd7VarU;
                }
                break;
            default:
                yt5Var.a();
                yt5Var.b();
                pd7 pd7VarU2 = c12Var.u(yt5Var.e, 5);
                this.g = pd7VarU2;
                te2 te2Var2 = new te2();
                yt5Var.b();
                te2Var2.a = (String) yt5Var.b;
                te2Var2.l = je4.p("video/mp2t");
                te2Var2.m = je4.p("application/id3");
                d37.m(te2Var2, pd7VarU2);
                break;
        }
    }

    public final void d(boolean z) {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    t78.s(this.c != -9223372036854775807L);
                    for (pd7 pd7Var : (pd7[]) this.g) {
                        pd7Var.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                }
                break;
            default:
                ((pd7) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    t78.s(this.c != -9223372036854775807L);
                    ((pd7) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    public final void e(int i, long j) {
        switch (this.a) {
            case 0:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    public jo1() {
        this.a = 1;
        this.f = new y05(10);
        this.c = -9223372036854775807L;
    }
}
