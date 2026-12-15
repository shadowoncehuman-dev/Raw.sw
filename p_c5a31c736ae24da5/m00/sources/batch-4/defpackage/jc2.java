package defpackage;

import io.sentry.a2;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jc2 implements a12 {
    public final y05 a = new y05(4);
    public final y05 b = new y05(9);
    public final y05 c = new y05(11);
    public final y05 d = new y05();
    public final cg6 e;
    public c12 f;
    public int g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public xr o;
    public pv7 p;

    public jc2() {
        cg6 cg6Var = new cg6(14, new ii1());
        cg6Var.z = -9223372036854775807L;
        cg6Var.A = new long[0];
        cg6Var.B = new long[0];
        this.e = cg6Var;
        this.g = 1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ba */
    /* JADX WARN: Code duplicated, block: B:144:0x03b0 */
    /* JADX WARN: Code duplicated, block: B:145:0x03b4 */
    /* JADX WARN: Code duplicated, block: B:184:0x03c0 */
    /* JADX WARN: Code duplicated, block: B:194:0x0009 */
    /* JADX WARN: Code duplicated, block: B:56:0x0170 */
    /* JADX WARN: Code duplicated, block: B:58:0x0178 */
    /* JADX WARN: Code duplicated, block: B:94:0x029d */
    /* JADX WARN: Code duplicated, block: B:99:0x02b2 */
    public final int b(b12 b12Var, ka2 ka2Var) throws e77 {
        long j;
        long j2;
        int i;
        boolean z;
        boolean z2;
        long j3;
        int i2;
        this.f.getClass();
        while (true) {
            int i3 = this.g;
            boolean z3 = true;
            if (i3 == 1) {
                y05 y05Var = this.b;
                if (!b12Var.d(y05Var.a, 0, 9, true)) {
                    return -1;
                }
                y05Var.N(0);
                y05Var.O(4);
                int iA = y05Var.A();
                boolean z4 = (iA & 4) != 0;
                boolean z5 = (iA & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new xr(14, this.f.u(8, 1));
                }
                if (z5 && this.p == null) {
                    i2 = 2;
                    this.p = new pv7(this.f.u(9, 2));
                } else {
                    i2 = 2;
                }
                this.f.o();
                this.j = y05Var.m() - 5;
                this.g = i2;
            } else if (i3 == 2) {
                b12Var.t(this.j);
                this.j = 0;
                this.g = 3;
            } else if (i3 == 3) {
                y05 y05Var2 = this.c;
                if (!b12Var.d(y05Var2.a, 0, 11, true)) {
                    return -1;
                }
                y05Var2.N(0);
                this.k = y05Var2.A();
                this.l = y05Var2.D();
                this.m = y05Var2.D();
                this.m = (((long) (y05Var2.A() << 24)) | this.m) * 1000;
                y05Var2.O(3);
                this.g = 4;
            } else {
                if (i3 != 4) {
                    a2.f();
                    return 0;
                }
                boolean z6 = this.h;
                cg6 cg6Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else {
                    if (cg6Var.z == -9223372036854775807L) {
                        j2 = 0;
                    } else {
                        j = this.m;
                    }
                    i = this.k;
                    if (i == 8 || this.o == null) {
                        int i4 = 4;
                        if (i != 9 && this.p != null) {
                            if (!this.n) {
                                this.f.v(new tu(-9223372036854775807L));
                                this.n = true;
                            }
                            pv7 pv7Var = this.p;
                            y05 y05VarG = g(b12Var);
                            pv7Var.getClass();
                            int iA2 = y05VarG.A();
                            int i5 = (iA2 >> 4) & 15;
                            int i6 = iA2 & 15;
                            if (i6 != 7) {
                                throw new e77(pa3.g(i6, "Video format not supported: "));
                            }
                            pv7Var.E = i5;
                            if (i5 != 5) {
                                y05 y05Var3 = pv7Var.z;
                                pd7 pd7Var = (pd7) ((ko8) pv7Var).y;
                                y05 y05Var4 = pv7Var.A;
                                int iA3 = y05VarG.A();
                                y05VarG.f(3);
                                byte[] bArr = y05VarG.a;
                                int i7 = y05VarG.b;
                                int i8 = i7 + 1;
                                y05VarG.b = i8;
                                int i9 = ((bArr[i7] & 255) << 24) >> 8;
                                int i10 = i7 + 2;
                                y05VarG.b = i10;
                                int i11 = ((bArr[i8] & 255) << 8) | i9;
                                y05VarG.b = i7 + 3;
                                long j4 = (((long) (i11 | (bArr[i10] & 255))) * 1000) + j2;
                                if (iA3 != 0 || pv7Var.C) {
                                    if (iA3 == 1 && pv7Var.C) {
                                        int i12 = pv7Var.E == 1 ? 1 : 0;
                                        if (pv7Var.D || i12 != 0) {
                                            byte[] bArr2 = y05Var4.a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i13 = 4 - pv7Var.B;
                                            int i14 = 0;
                                            while (y05VarG.a() > 0) {
                                                y05VarG.k(y05Var4.a, i13, pv7Var.B);
                                                y05Var4.N(0);
                                                int iE = y05Var4.E();
                                                y05Var3.N(0);
                                                pd7Var.e(i4, y05Var3);
                                                pd7Var.e(iE, y05VarG);
                                                i14 = i14 + 4 + iE;
                                                i4 = 4;
                                            }
                                            ((pd7) ((ko8) pv7Var).y).a(j4, i12, i14, 0, null);
                                            pv7Var.D = true;
                                            z2 = true;
                                        }
                                    }
                                    z = z2;
                                    z3 = true;
                                } else {
                                    byte[] bArr3 = new byte[y05VarG.a()];
                                    y05 y05Var5 = new y05(bArr3);
                                    y05VarG.k(bArr3, 0, y05VarG.a());
                                    ru ruVarA = ru.a(y05Var5);
                                    pv7Var.B = ruVarA.b;
                                    te2 te2Var = new te2();
                                    te2Var.l = je4.p("video/x-flv");
                                    te2Var.m = je4.p("video/avc");
                                    te2Var.j = ruVarA.l;
                                    te2Var.t = ruVarA.c;
                                    te2Var.u = ruVarA.d;
                                    te2Var.z = ruVarA.k;
                                    te2Var.p = ruVarA.a;
                                    d37.m(te2Var, pd7Var);
                                    pv7Var.C = true;
                                }
                                z2 = false;
                                if (z2) {
                                }
                                z3 = true;
                            }
                        } else if (i == 18 || this.n) {
                            b12Var.t(this.l);
                            z = false;
                            z3 = false;
                        } else {
                            y05 y05VarG2 = g(b12Var);
                            cg6Var.getClass();
                            if (y05VarG2.A() == 2 && "onMetaData".equals(cg6.j1(y05VarG2)) && y05VarG2.a() != 0 && y05VarG2.A() == 8) {
                                HashMap mapI1 = cg6.i1(y05VarG2);
                                Object obj = mapI1.get("duration");
                                if (obj instanceof Double) {
                                    double dDoubleValue = ((Double) obj).doubleValue();
                                    if (dDoubleValue > 0.0d) {
                                        cg6Var.z = (long) (dDoubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = mapI1.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        cg6Var.A = new long[size];
                                        cg6Var.B = new long[size];
                                        for (int i15 = 0; i15 < size; i15++) {
                                            Object obj5 = list.get(i15);
                                            Object obj6 = list2.get(i15);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                cg6Var.A = new long[0];
                                                cg6Var.B = new long[0];
                                                break;
                                            }
                                            cg6Var.A[i15] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                            cg6Var.B[i15] = ((Double) obj5).longValue();
                                        }
                                    }
                                }
                            }
                            long j5 = cg6Var.z;
                            if (j5 != -9223372036854775807L) {
                                this.f.v(new k43(j5, cg6Var.B, cg6Var.A));
                                this.n = true;
                            }
                        }
                        z3 = true;
                    } else {
                        if (!this.n) {
                            this.f.v(new tu(-9223372036854775807L));
                            this.n = true;
                        }
                        xr xrVar = this.o;
                        y05 y05VarG3 = g(b12Var);
                        pd7 pd7Var2 = (pd7) ((ko8) xrVar).y;
                        if (xrVar.z) {
                            y05VarG3.O(1);
                        } else {
                            int iA4 = y05VarG3.A();
                            int i16 = (iA4 >> 4) & 15;
                            xrVar.B = i16;
                            if (i16 == 2) {
                                int i17 = xr.C[(iA4 >> 2) & 3];
                                te2 te2Var2 = new te2();
                                te2Var2.l = je4.p("video/x-flv");
                                te2Var2.m = je4.p("audio/mpeg");
                                te2Var2.E = 1;
                                te2Var2.F = i17;
                                d37.m(te2Var2, pd7Var2);
                                xrVar.A = true;
                            } else if (i16 == 7 || i16 == 8) {
                                String str = i16 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                te2 te2Var3 = new te2();
                                te2Var3.l = je4.p("video/x-flv");
                                te2Var3.m = je4.p(str);
                                te2Var3.E = 1;
                                te2Var3.F = 8000;
                                d37.m(te2Var3, pd7Var2);
                                xrVar.A = true;
                            } else if (i16 != 10) {
                                throw new e77("Audio format not supported: " + xrVar.B);
                            }
                            xrVar.z = true;
                        }
                        pd7 pd7Var3 = (pd7) ((ko8) xrVar).y;
                        if (xrVar.B == 2) {
                            int iA5 = y05VarG3.a();
                            pd7Var3.e(iA5, y05VarG3);
                            ((pd7) ((ko8) xrVar).y).a(j2, 1, iA5, 0, null);
                        } else {
                            int iA6 = y05VarG3.A();
                            if (iA6 == 0 && !xrVar.A) {
                                int iA7 = y05VarG3.a();
                                byte[] bArr4 = new byte[iA7];
                                y05VarG3.k(bArr4, 0, iA7);
                                u0 u0VarZ = q40.z(new be0(bArr4, iA7), false);
                                te2 te2Var4 = new te2();
                                te2Var4.l = je4.p("video/x-flv");
                                te2Var4.m = je4.p("audio/mp4a-latm");
                                te2Var4.j = u0VarZ.a;
                                te2Var4.E = u0VarZ.c;
                                te2Var4.F = u0VarZ.b;
                                te2Var4.p = Collections.singletonList(bArr4);
                                d37.m(te2Var4, pd7Var3);
                                xrVar.A = true;
                            } else if (xrVar.B != 10 || iA6 == 1) {
                                int iA8 = y05VarG3.a();
                                pd7Var3.e(iA8, y05VarG3);
                                ((pd7) ((ko8) xrVar).y).a(j2, 1, iA8, 0, null);
                            }
                            z = false;
                        }
                        z = true;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        if (cg6Var.z == -9223372036854775807L) {
                            j3 = -this.m;
                        } else {
                            j3 = 0;
                        }
                        this.i = j3;
                    }
                    this.j = 4;
                    this.g = 2;
                    if (z3) {
                        return 0;
                    }
                }
                j2 = j;
                i = this.k;
                if (i == 8) {
                    int i18 = 4;
                    if (i != 9) {
                        if (i == 18) {
                        }
                        b12Var.t(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (i == 18) {
                        }
                        b12Var.t(this.l);
                        z = false;
                        z3 = false;
                    }
                } else {
                    int i19 = 4;
                    if (i != 9) {
                        if (i == 18) {
                        }
                        b12Var.t(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (i == 18) {
                        }
                        b12Var.t(this.l);
                        z = false;
                        z3 = false;
                    }
                }
                if (!this.h) {
                    this.h = true;
                    if (cg6Var.z == -9223372036854775807L) {
                        j3 = -this.m;
                    } else {
                        j3 = 0;
                    }
                    this.i = j3;
                }
                this.j = 4;
                this.g = 2;
                if (z3) {
                    return 0;
                }
            }
        }
    }

    public final boolean c(b12 b12Var) {
        y05 y05Var = this.a;
        q81 q81Var = (q81) b12Var;
        q81Var.h(y05Var.a, 0, 3, false);
        y05Var.N(0);
        if (y05Var.D() == 4607062) {
            q81Var.h(y05Var.a, 0, 2, false);
            y05Var.N(0);
            if ((y05Var.H() & 250) == 0) {
                q81Var.h(y05Var.a, 0, 4, false);
                y05Var.N(0);
                int iM = y05Var.m();
                q81Var.C = 0;
                q81Var.a(iM, false);
                q81Var.h(y05Var.a, 0, 4, false);
                y05Var.N(0);
                if (y05Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    public final void f(c12 c12Var) {
        this.f = c12Var;
    }

    public final y05 g(b12 b12Var) {
        int i = this.l;
        y05 y05Var = this.d;
        byte[] bArr = y05Var.a;
        if (i > bArr.length) {
            y05Var.L(new byte[Math.max(bArr.length * 2, i)], 0);
        } else {
            y05Var.N(0);
        }
        y05Var.M(this.l);
        b12Var.readFully(y05Var.a, 0, this.l);
        return y05Var;
    }

    public final void a() {
    }
}
