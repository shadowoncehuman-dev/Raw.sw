package defpackage;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uu implements a12 {
    public final y05 a;
    public final a5 b;
    public final boolean c;
    public final v60 d;
    public int e;
    public c12 f;
    public vu g;
    public long h;
    public qg0[] i;
    public long j;
    public qg0 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public uu(int i, v60 v60Var) {
        this.d = v60Var;
        this.c = (i & 1) == 0;
        this.a = new y05(12);
        this.b = new a5();
        this.f = new xe4(1);
        this.i = new qg0[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x03a6 */
    /* JADX WARN: Code duplicated, block: B:65:0x0107 */
    /* JADX WARN: Code duplicated, block: B:67:0x0110 */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        boolean z;
        int i;
        qg0 qg0Var;
        long j;
        int i2;
        qg0 qg0Var2;
        int i3 = 0;
        if (this.j != -1) {
            long position = b12Var.getPosition();
            long j2 = this.j;
            if (j2 < position || j2 > 262144 + position) {
                ka2Var.b = j2;
                z = true;
            } else {
                b12Var.t((int) (j2 - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        int i4 = this.e;
        int i5 = 4;
        qg0 qg0Var3 = null;
        a5 a5Var = this.b;
        int i6 = 2;
        y05 y05Var = this.a;
        switch (i4) {
            case 0:
                if (!c(b12Var)) {
                    throw b15.a(null, "AVI Header List not found");
                }
                b12Var.t(12);
                this.e = 1;
                return 0;
            case 1:
                b12Var.readFully(y05Var.a, 0, 12);
                y05Var.N(0);
                a5Var.getClass();
                a5Var.a = y05Var.o();
                a5Var.b = y05Var.o();
                a5Var.c = 0;
                if (a5Var.a != 1414744396) {
                    throw b15.a(null, "LIST expected, found: " + a5Var.a);
                }
                int iO = y05Var.o();
                a5Var.c = iO;
                if (iO == 1819436136) {
                    this.l = a5Var.b;
                    this.e = 2;
                    return 0;
                }
                throw b15.a(null, "hdrl expected, found: " + a5Var.c);
            case 2:
                int i7 = this.l - 4;
                y05 y05Var2 = new y05(i7);
                b12Var.readFully(y05Var2.a, 0, i7);
                ns3 ns3VarB = ns3.b(1819436136, y05Var2);
                int i8 = ns3VarB.b;
                if (i8 != 1819436136) {
                    throw b15.a(null, "Unexpected header list type " + i8);
                }
                vu vuVar = (vu) ns3VarB.a(vu.class);
                if (vuVar == null) {
                    throw b15.a(null, "AviHeader not found");
                }
                this.g = vuVar;
                this.h = ((long) vuVar.c) * ((long) vuVar.a);
                ArrayList arrayList = new ArrayList();
                c33 c33VarM = ns3VarB.a.m(0);
                int i9 = 0;
                while (c33VarM.hasNext()) {
                    su suVar = (su) c33VarM.next();
                    if (suVar.getType() == 1819440243) {
                        ns3 ns3Var = (ns3) suVar;
                        int i10 = i9 + 1;
                        wu wuVar = (wu) ns3Var.a(wu.class);
                        q07 q07Var = (q07) ns3Var.a(q07.class);
                        if (wuVar == null) {
                            q40.I("AviExtractor", "Missing Stream Header");
                        } else {
                            if (q07Var == null) {
                                q40.I("AviExtractor", "Missing Stream Format");
                            } else {
                                long j3 = wuVar.d;
                                long j4 = ((long) wuVar.b) * 1000000;
                                i = i10;
                                long j5 = wuVar.c;
                                String str = sq7.a;
                                long jW = sq7.W(j3, j4, j5, RoundingMode.DOWN);
                                ue2 ue2Var = q07Var.a;
                                te2 te2VarA = ue2Var.a();
                                te2VarA.a = Integer.toString(i9);
                                int i11 = wuVar.e;
                                if (i11 != 0) {
                                    te2VarA.n = i11;
                                }
                                t07 t07Var = (t07) ns3Var.a(t07.class);
                                if (t07Var != null) {
                                    te2VarA.b = t07Var.a;
                                }
                                int i12 = je4.i(ue2Var.n);
                                if (i12 == 1 || i12 == i6) {
                                    pd7 pd7VarU = this.f.u(i9, i12);
                                    pd7VarU.g(new ue2(te2VarA));
                                    pd7VarU.d(jW);
                                    this.h = Math.max(this.h, jW);
                                    qg0Var = new qg0(i9, wuVar, pd7VarU);
                                } else {
                                    qg0Var = null;
                                }
                            }
                            if (qg0Var != null) {
                                arrayList.add(qg0Var);
                            }
                            i9 = i;
                        }
                        i = i10;
                        qg0Var = null;
                        if (qg0Var != null) {
                            arrayList.add(qg0Var);
                        }
                        i9 = i;
                    }
                    i3 = 0;
                    i6 = 2;
                }
                int i13 = i3;
                this.i = (qg0[]) arrayList.toArray(new qg0[i13]);
                this.f.o();
                this.e = 3;
                return i13;
            case 3:
                if (this.m != -1) {
                    long position2 = b12Var.getPosition();
                    long j6 = this.m;
                    if (position2 != j6) {
                        this.j = j6;
                        return 0;
                    }
                }
                b12Var.x(y05Var.a, 0, 12);
                b12Var.r();
                y05Var.N(0);
                a5Var.getClass();
                a5Var.a = y05Var.o();
                a5Var.b = y05Var.o();
                a5Var.c = 0;
                int iO2 = y05Var.o();
                int i14 = a5Var.a;
                if (i14 == 1179011410) {
                    b12Var.t(12);
                    return 0;
                }
                if (i14 != 1414744396 || iO2 != 1769369453) {
                    this.j = b12Var.getPosition() + ((long) a5Var.b) + 8;
                    return 0;
                }
                long position3 = b12Var.getPosition();
                this.m = position3;
                this.n = position3 + ((long) a5Var.b) + 8;
                if (!this.p) {
                    vu vuVar2 = this.g;
                    vuVar2.getClass();
                    if ((vuVar2.b & 16) == 16) {
                        this.e = 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.v(new tu(this.h));
                    this.p = true;
                }
                this.j = b12Var.getPosition() + 12;
                this.e = 6;
                return 0;
            case 4:
                b12Var.readFully(y05Var.a, 0, 8);
                y05Var.N(0);
                int iO3 = y05Var.o();
                int iO4 = y05Var.o();
                if (iO3 != 829973609) {
                    this.j = b12Var.getPosition() + ((long) iO4);
                    return 0;
                }
                this.e = 5;
                this.o = iO4;
                return 0;
            case 5:
                y05 y05Var3 = new y05(this.o);
                b12Var.readFully(y05Var3.a, 0, this.o);
                if (y05Var3.a() < 16) {
                    j = 0;
                } else {
                    int i15 = y05Var3.b;
                    y05Var3.O(8);
                    long jO = y05Var3.o();
                    long j7 = this.m;
                    j = jO > j7 ? 0L : j7 + 8;
                    y05Var3.N(i15);
                }
                while (y05Var3.a() >= 16) {
                    int iO5 = y05Var3.o();
                    int iO6 = y05Var3.o();
                    long jO2 = ((long) y05Var3.o()) + j;
                    y05Var3.O(i5);
                    qg0[] qg0VarArr = this.i;
                    int length = qg0VarArr.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 < length) {
                            qg0Var2 = qg0VarArr[i16];
                            if (qg0Var2.c != iO5 && qg0Var2.d != iO5) {
                                i16++;
                            }
                        } else {
                            qg0Var2 = null;
                        }
                    }
                    if (qg0Var2 != null) {
                        boolean z2 = (iO6 & 16) == 16;
                        if (qg0Var2.l == -1) {
                            qg0Var2.l = jO2;
                        }
                        if (z2) {
                            if (qg0Var2.k == qg0Var2.n.length) {
                                long[] jArr = qg0Var2.m;
                                qg0Var2.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = qg0Var2.n;
                                qg0Var2.n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = qg0Var2.m;
                            int i17 = qg0Var2.k;
                            jArr2[i17] = jO2;
                            qg0Var2.n[i17] = qg0Var2.j;
                            qg0Var2.k = i17 + 1;
                        }
                        qg0Var2.j++;
                    }
                    i5 = 4;
                }
                for (qg0 qg0Var4 : this.i) {
                    qg0Var4.m = Arrays.copyOf(qg0Var4.m, qg0Var4.k);
                    qg0Var4.n = Arrays.copyOf(qg0Var4.n, qg0Var4.k);
                    if ((qg0Var4.c & 1651965952) == 1651965952 && qg0Var4.a.f != 0 && (i2 = qg0Var4.k) > 0) {
                        qg0Var4.f = i2;
                    }
                }
                this.p = true;
                int length2 = this.i.length;
                c12 c12Var = this.f;
                long j8 = this.h;
                if (length2 == 0) {
                    c12Var.v(new tu(j8));
                } else {
                    c12Var.v(new tu(this, j8, 0));
                }
                this.e = 6;
                this.j = this.m;
                return 0;
            case 6:
                if (b12Var.getPosition() >= this.n) {
                    return -1;
                }
                qg0 qg0Var5 = this.k;
                if (qg0Var5 != null) {
                    int i18 = qg0Var5.h;
                    int iF = i18 - qg0Var5.b.f(b12Var, i18, false);
                    qg0Var5.h = iF;
                    boolean z3 = iF == 0;
                    if (z3) {
                        if (qg0Var5.g > 0) {
                            pd7 pd7Var = qg0Var5.b;
                            int i19 = qg0Var5.i;
                            pd7Var.a((qg0Var5.e * ((long) i19)) / ((long) qg0Var5.f), Arrays.binarySearch(qg0Var5.n, i19) >= 0 ? 1 : 0, qg0Var5.g, 0, null);
                        }
                        qg0Var5.i++;
                    }
                    if (z3) {
                        this.k = null;
                    }
                    return 0;
                }
                if ((b12Var.getPosition() & 1) == 1) {
                    b12Var.t(1);
                }
                b12Var.x(y05Var.a, 0, 12);
                y05Var.N(0);
                int iO7 = y05Var.o();
                if (iO7 == 1414744396) {
                    y05Var.N(8);
                    b12Var.t(y05Var.o() == 1769369453 ? 12 : 8);
                    b12Var.r();
                    return 0;
                }
                int iO8 = y05Var.o();
                if (iO7 == 1263424842) {
                    this.j = b12Var.getPosition() + ((long) iO8) + 8;
                    return 0;
                }
                b12Var.t(8);
                b12Var.r();
                for (qg0 qg0Var6 : this.i) {
                    if (qg0Var6.c == iO7 || qg0Var6.d == iO7) {
                        qg0Var3 = qg0Var6;
                        if (qg0Var3 == null) {
                            this.j = b12Var.getPosition() + ((long) iO8);
                            return 0;
                        }
                        qg0Var3.g = iO8;
                        qg0Var3.h = iO8;
                        this.k = qg0Var3;
                        return 0;
                    }
                }
                if (qg0Var3 == null) {
                    this.j = b12Var.getPosition() + ((long) iO8);
                    return 0;
                }
                qg0Var3.g = iO8;
                qg0Var3.h = iO8;
                this.k = qg0Var3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    public final boolean c(b12 b12Var) {
        y05 y05Var = this.a;
        b12Var.x(y05Var.a, 0, 12);
        y05Var.N(0);
        if (y05Var.o() != 1179011410) {
            return false;
        }
        y05Var.O(4);
        return y05Var.o() == 541677121;
    }

    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (qg0 qg0Var : this.i) {
            if (qg0Var.k == 0) {
                qg0Var.i = 0;
            } else {
                qg0Var.i = qg0Var.n[sq7.f(qg0Var.m, j, true)];
            }
        }
        if (j != 0) {
            this.e = 6;
        } else if (this.i.length == 0) {
            this.e = 0;
        } else {
            this.e = 3;
        }
    }

    public final void f(c12 c12Var) {
        this.e = 0;
        if (this.c) {
            c12Var = new cj2(c12Var, this.d);
        }
        this.f = c12Var;
        this.j = -1L;
    }

    public final void a() {
    }
}
