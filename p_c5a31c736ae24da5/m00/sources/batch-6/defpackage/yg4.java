package defpackage;

import io.sentry.a2;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yg4 implements a12 {
    public long A;
    public c12 B;
    public xg4[] C;
    public long[][] D;
    public int E;
    public ng4 F;
    public final t27 a;
    public final int b;
    public final boolean c;
    public final y05 d;
    public final y05 e;
    public final y05 f;
    public final y05 g;
    public final ArrayDeque h;
    public final gi6 i;
    public final ArrayList j;
    public g06 k;
    public int l;
    public int m;
    public long n;
    public int o;
    public y05 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public long x;
    public boolean y;
    public boolean z;

    public yg4(t27 t27Var, int i) {
        this.a = t27Var;
        this.b = i;
        this.c = (i & 256) != 0;
        c33 c33Var = e33.y;
        this.k = g06.B;
        this.l = (i & 4) != 0 ? 3 : 0;
        this.i = new gi6();
        this.j = new ArrayList();
        this.g = new y05(16);
        this.h = new ArrayDeque();
        this.d = new y05(ej2.c);
        this.e = new y05(6);
        this.f = new y05();
        this.q = -1;
        this.B = c12.h;
        this.C = new xg4[0];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x008d */
    /* JADX WARN: Code duplicated, block: B:277:0x0562 */
    /* JADX WARN: Code duplicated, block: B:278:0x056e */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        char c;
        char c2;
        int i;
        int i2;
        int i3;
        int iB;
        int i4;
        y05 y05Var;
        int i5;
        char c3;
        boolean z;
        boolean z2;
        ug4 ug4Var;
        if (!this.c || !this.z) {
            while (true) {
                int i6 = this.l;
                ArrayDeque arrayDeque = this.h;
                int i7 = this.b;
                y05 y05Var2 = this.f;
                int i8 = 4;
                int i9 = 0;
                char c4 = 2;
                if (i6 == 0) {
                    int i10 = this.o;
                    y05 y05Var3 = this.g;
                    if (i10 == 0) {
                        if (b12Var.d(y05Var3.a, 0, 8, true)) {
                            this.o = 8;
                            y05Var3.N(0);
                            this.n = y05Var3.C();
                            this.m = y05Var3.m();
                        } else if (this.E == 2 && (i7 & 2) != 0) {
                            pd7 pd7VarU = this.B.u(0, 4);
                            ng4 ng4Var = this.F;
                            jd4 jd4Var = ng4Var == null ? null : new jd4(new fd4[]{ng4Var});
                            te2 te2Var = new te2();
                            te2Var.k = jd4Var;
                            d37.m(te2Var, pd7VarU);
                            this.B.o();
                            this.B.v(new tu(-9223372036854775807L));
                            return -1;
                        }
                    }
                    long j = this.n;
                    if (j == 1) {
                        b12Var.readFully(y05Var3.a, 8, 8);
                        this.o += 8;
                        this.n = y05Var3.G();
                    } else if (j == 0) {
                        long length = b12Var.getLength();
                        if (length == -1 && (ug4Var = (ug4) arrayDeque.peek()) != null) {
                            length = ug4Var.z;
                        }
                        if (length != -1) {
                            this.n = (length - b12Var.getPosition()) + ((long) this.o);
                        }
                    }
                    long j2 = this.n;
                    int i11 = this.o;
                    long j3 = i11;
                    if (j2 < j3) {
                        if (this.m != 1718773093 || i11 != 8) {
                            throw b15.c("Atom size less than header length (unsupported).");
                        }
                        this.n = j3;
                    }
                    int i12 = this.m;
                    if (i12 == 1836019574 || i12 == 1953653099 || i12 == 1835297121 || i12 == 1835626086 || i12 == 1937007212 || i12 == 1701082227 || i12 == 1835365473 || i12 == 1635284069) {
                        long position = b12Var.getPosition();
                        long j4 = this.n;
                        long j5 = this.o;
                        long j6 = (position + j4) - j5;
                        if (j4 != j5 && this.m == 1835365473) {
                            y05Var2.K(8);
                            b12Var.x(y05Var2.a, 0, 8);
                            b50.a(y05Var2);
                            b12Var.t(y05Var2.b);
                            b12Var.r();
                        }
                        arrayDeque.push(new ug4(this.m, j6));
                        if (this.n == this.o) {
                            g(j6);
                        } else {
                            this.l = 0;
                            this.o = 0;
                        }
                    } else if (i12 == 1835296868 || i12 == 1836476516 || i12 == 1751411826 || i12 == 1937011556 || i12 == 1937011827 || i12 == 1937011571 || i12 == 1668576371 || i12 == 1701606260 || i12 == 1937011555 || i12 == 1937011578 || i12 == 1937013298 || i12 == 1937007471 || i12 == 1668232756 || i12 == 1953196132 || i12 == 1718909296 || i12 == 1969517665 || i12 == 1801812339 || i12 == 1768715124) {
                        t78.s(i11 == 8);
                        t78.s(this.n <= 2147483647L);
                        y05 y05Var4 = new y05((int) this.n);
                        System.arraycopy(y05Var3.a, 0, y05Var4.a, 0, 8);
                        this.p = y05Var4;
                        this.l = 1;
                    } else {
                        long position2 = b12Var.getPosition();
                        long j7 = this.o;
                        long j8 = position2 - j7;
                        if (this.m == 1836086884) {
                            this.F = new ng4(0L, j8, -9223372036854775807L, j8 + j7, this.n - j7);
                        }
                        this.p = null;
                        this.l = 1;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                a2.f();
                                return 0;
                            }
                            gi6 gi6Var = this.i;
                            ArrayList arrayList = gi6Var.a;
                            int i13 = gi6Var.b;
                            if (i13 != 0) {
                                if (i13 != 1) {
                                    short s = 2817;
                                    short s2 = 2816;
                                    short s3 = 2192;
                                    if (i13 == 2) {
                                        long length2 = b12Var.getLength();
                                        int i14 = gi6Var.c - 20;
                                        y05 y05Var5 = new y05(i14);
                                        b12Var.readFully(y05Var5.a, 0, i14);
                                        int i15 = 0;
                                        while (i15 < i14 / 12) {
                                            y05Var5.O(2);
                                            short sQ = y05Var5.q();
                                            if (sQ == s3 || sQ == s2 || sQ == s || sQ == 2819) {
                                                y05Var = y05Var5;
                                                arrayList.add(new fi6((length2 - ((long) gi6Var.c)) - ((long) y05Var5.o()), y05Var.o()));
                                            } else if (sQ != 2820) {
                                                y05Var5.O(8);
                                                y05Var = y05Var5;
                                            } else {
                                                y05Var = y05Var5;
                                                arrayList.add(new fi6((length2 - ((long) gi6Var.c)) - ((long) y05Var5.o()), y05Var.o()));
                                            }
                                            i15++;
                                            y05Var5 = y05Var;
                                            s = 2817;
                                            s3 = 2192;
                                            s2 = 2816;
                                        }
                                        if (arrayList.isEmpty()) {
                                            ka2Var.b = 0L;
                                        } else {
                                            gi6Var.b = 3;
                                            ka2Var.b = ((fi6) arrayList.get(0)).a;
                                        }
                                    } else {
                                        if (i13 != 3) {
                                            a2.f();
                                            return 0;
                                        }
                                        long position3 = b12Var.getPosition();
                                        int length3 = (int) ((b12Var.getLength() - b12Var.getPosition()) - ((long) gi6Var.c));
                                        y05 y05Var6 = new y05(length3);
                                        b12Var.readFully(y05Var6.a, 0, length3);
                                        int i16 = 0;
                                        while (i16 < arrayList.size()) {
                                            fi6 fi6Var = (fi6) arrayList.get(i16);
                                            int i17 = i9;
                                            y05Var6.N((int) (fi6Var.a - position3));
                                            y05Var6.O(i8);
                                            int iO = y05Var6.o();
                                            Charset charset = StandardCharsets.UTF_8;
                                            int i18 = i17;
                                            String strY = y05Var6.y(iO, charset);
                                            switch (strY.hashCode()) {
                                                case -1711564334:
                                                    if (!strY.equals("SlowMotion_Data")) {
                                                        i5 = -1;
                                                    } else {
                                                        i5 = i18;
                                                    }
                                                    break;
                                                case -1332107749:
                                                    if (!strY.equals("Super_SlowMotion_Edit_Data")) {
                                                        i5 = -1;
                                                    } else {
                                                        i5 = 1;
                                                    }
                                                    break;
                                                case -1251387154:
                                                    if (!strY.equals("Super_SlowMotion_Data")) {
                                                        i5 = -1;
                                                    } else {
                                                        i5 = 2;
                                                    }
                                                    break;
                                                case -830665521:
                                                    if (!strY.equals("Super_SlowMotion_Deflickering_On")) {
                                                        i5 = -1;
                                                    } else {
                                                        i5 = 3;
                                                    }
                                                    break;
                                                case 1760745220:
                                                    if (!strY.equals("Super_SlowMotion_BGM")) {
                                                        i5 = -1;
                                                    } else {
                                                        i5 = 4;
                                                    }
                                                    break;
                                                default:
                                                    i5 = -1;
                                                    break;
                                            }
                                            switch (i5) {
                                                case 0:
                                                    c3 = 2192;
                                                    break;
                                                case 1:
                                                    c3 = 2819;
                                                    break;
                                                case 2:
                                                    c3 = 2816;
                                                    break;
                                                case 3:
                                                    c3 = 2820;
                                                    break;
                                                case 4:
                                                    c3 = 2817;
                                                    break;
                                                default:
                                                    throw b15.a(null, "Invalid SEF name");
                                            }
                                            int i19 = fi6Var.b - (iO + 8);
                                            if (c3 == 2192) {
                                                ArrayList arrayList2 = new ArrayList();
                                                List listY = gi6.e.Y(y05Var6.y(i19, charset));
                                                int i20 = i18;
                                                while (i20 < listY.size()) {
                                                    List listY2 = gi6.d.Y((CharSequence) listY.get(i20));
                                                    if (listY2.size() != 3) {
                                                        throw b15.a(null, null);
                                                    }
                                                    try {
                                                        arrayList2.add(new or6(Long.parseLong((String) listY2.get(i18)), Long.parseLong((String) listY2.get(1)), 1 << (Integer.parseInt((String) listY2.get(2)) - 1)));
                                                        i20++;
                                                        i18 = 0;
                                                    } catch (NumberFormatException e) {
                                                        throw b15.a(e, null);
                                                    }
                                                }
                                                this.j.add(new pr6(arrayList2));
                                            } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                                a2.f();
                                                return i18;
                                            }
                                            i16++;
                                            i9 = 0;
                                            i8 = 4;
                                        }
                                        ka2Var.b = 0L;
                                    }
                                } else {
                                    y05 y05Var7 = new y05(8);
                                    b12Var.readFully(y05Var7.a, 0, 8);
                                    gi6Var.c = y05Var7.o() + 8;
                                    if (y05Var7.m() != 1397048916) {
                                        ka2Var.b = 0L;
                                    } else {
                                        ka2Var.b = b12Var.getPosition() - ((long) (gi6Var.c - 12));
                                        gi6Var.b = 2;
                                    }
                                }
                                i4 = 1;
                            } else {
                                long length4 = b12Var.getLength();
                                ka2Var.b = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                                i4 = 1;
                                gi6Var.b = 1;
                            }
                            if (ka2Var.b != 0) {
                                return i4;
                            }
                            this.l = 0;
                            this.o = 0;
                            return i4;
                        }
                        long position4 = b12Var.getPosition();
                        if (this.q == -1) {
                            boolean z3 = true;
                            int i21 = 0;
                            int i22 = -1;
                            int i23 = -1;
                            boolean z4 = true;
                            long j9 = Long.MAX_VALUE;
                            long j10 = Long.MAX_VALUE;
                            long j11 = Long.MAX_VALUE;
                            while (true) {
                                xg4[] xg4VarArr = this.C;
                                if (i21 >= xg4VarArr.length) {
                                    break;
                                }
                                xg4 xg4Var = xg4VarArr[i21];
                                int i24 = xg4Var.e;
                                qd7 qd7Var = xg4Var.b;
                                char c5 = c4;
                                if (i24 != qd7Var.b) {
                                    long j12 = qd7Var.c[i24];
                                    long[][] jArr = this.D;
                                    jArr.getClass();
                                    long j13 = jArr[i21][i24];
                                    long j14 = j12 - position4;
                                    boolean z5 = j14 < 0 || j14 >= 262144;
                                    if ((!z5 && z3) || (z5 == z3 && j14 < j11)) {
                                        z3 = z5;
                                        i23 = i21;
                                        j11 = j14;
                                        j10 = j13;
                                    }
                                    if (j13 < j9) {
                                        z4 = z5;
                                        i22 = i21;
                                        j9 = j13;
                                    }
                                }
                                i21++;
                                c4 = c5;
                            }
                            c = c4;
                            if (j9 == Long.MAX_VALUE || !z4 || j10 < j9 + 10485760) {
                                i22 = i23;
                            }
                            this.q = i22;
                            if (i22 == -1) {
                                return -1;
                            }
                        } else {
                            c = 2;
                        }
                        xg4 xg4Var2 = this.C[this.q];
                        pd7 pd7Var = xg4Var2.c;
                        qd7 qd7Var2 = xg4Var2.b;
                        jd7 jd7Var = xg4Var2.a;
                        int i25 = xg4Var2.e;
                        long[] jArr2 = qd7Var2.c;
                        int[] iArr = qd7Var2.d;
                        long j15 = jArr2[i25] + this.A;
                        int i26 = iArr[i25];
                        cg7 cg7Var = xg4Var2.d;
                        long j16 = (j15 - position4) + ((long) this.r);
                        if (j16 < 0 || j16 >= 262144) {
                            ka2Var.b = j15;
                            return 1;
                        }
                        int i27 = jd7Var.h;
                        int i28 = jd7Var.k;
                        ue2 ue2Var = jd7Var.g;
                        if (i27 == 1) {
                            j16 += 8;
                            i26 -= 8;
                        }
                        int i29 = i26;
                        b12Var.t((int) j16);
                        String str = ue2Var.n;
                        String str2 = ue2Var.n;
                        if (!Objects.equals(str, "video/avc") ? !Objects.equals(str2, "video/hevc") || (i7 & 128) == 0 : (i7 & 32) == 0) {
                            c2 = 1;
                            this.u = true;
                        } else {
                            c2 = 1;
                        }
                        if (i28 != 0) {
                            y05 y05Var8 = this.e;
                            byte[] bArr = y05Var8.a;
                            bArr[0] = 0;
                            bArr[c2] = 0;
                            bArr[c] = 0;
                            int i30 = 4 - i28;
                            int i31 = i29 + i30;
                            while (this.s < i31) {
                                int i32 = this.t;
                                if (i32 == 0) {
                                    if (this.u || ej2.B(ue2Var) + i28 > iArr[i25] - this.r) {
                                        i3 = i28;
                                        iB = 0;
                                    } else {
                                        iB = ej2.B(ue2Var);
                                        i3 = i28 + iB;
                                    }
                                    b12Var.readFully(bArr, i30, i3);
                                    i2 = i31;
                                    this.r += i3;
                                    y05Var8.N(0);
                                    int iM = y05Var8.m();
                                    if (iM < 0) {
                                        throw b15.a(null, "Invalid NAL length");
                                    }
                                    this.t = iM - iB;
                                    y05 y05Var9 = this.d;
                                    y05Var9.N(0);
                                    int i33 = iB;
                                    pd7Var.e(4, y05Var9);
                                    this.s += 4;
                                    if (i33 > 0) {
                                        pd7Var.e(i33, y05Var8);
                                        this.s += i33;
                                        if (ej2.w(bArr, i33, ue2Var)) {
                                            this.u = true;
                                        }
                                    }
                                } else {
                                    i2 = i31;
                                    int iF = pd7Var.f(b12Var, i32, false);
                                    this.r += iF;
                                    this.s += iF;
                                    this.t -= iF;
                                }
                                i31 = i2;
                            }
                            i = i31;
                        } else {
                            if ("audio/ac4".equals(str2)) {
                                if (this.s == 0) {
                                    ua1.j(i29, y05Var2);
                                    pd7Var.e(7, y05Var2);
                                    this.s += 7;
                                }
                                i29 += 7;
                            } else if (xg4Var2.f != null && Objects.equals(str2, "audio/mpeg")) {
                                ue2 ue2Var2 = xg4Var2.f;
                                y05Var2.K(4);
                                b12Var.x(y05Var2.a, 0, 4);
                                b12Var.r();
                                dh4 dh4Var = new dh4();
                                pd7 pd7Var2 = xg4Var2.c;
                                if (dh4Var.a(y05Var2.m()) && !Objects.equals(ue2Var2.n, (String) dh4Var.g)) {
                                    te2 te2VarA = ue2Var2.a();
                                    String str3 = (String) dh4Var.g;
                                    str3.getClass();
                                    te2VarA.m = je4.p(str3);
                                    ue2Var2 = new ue2(te2VarA);
                                }
                                pd7Var2.g(ue2Var2);
                                xg4Var2.f = null;
                            } else if (cg7Var != null) {
                                cg7Var.c(b12Var);
                            }
                            while (true) {
                                int i34 = this.s;
                                if (i34 >= i29) {
                                    break;
                                }
                                int iF2 = pd7Var.f(b12Var, i29 - i34, false);
                                this.r += iF2;
                                this.s += iF2;
                                this.t -= iF2;
                            }
                            i = i29;
                        }
                        long j17 = qd7Var2.f[i25];
                        int i35 = qd7Var2.g[i25];
                        if (!this.u) {
                            i35 |= 67108864;
                        }
                        int i36 = i35;
                        if (cg7Var != null) {
                            cg7Var.b(pd7Var, j17, i36, i, 0, null);
                            if (i25 + 1 == qd7Var2.b) {
                                cg7Var.a(pd7Var, null);
                            }
                        } else {
                            pd7Var.a(j17, i36, i, 0, null);
                        }
                        xg4Var2.e++;
                        this.q = -1;
                        this.r = 0;
                        this.s = 0;
                        this.t = 0;
                        this.u = false;
                        return 0;
                    }
                    long j18 = this.n - ((long) this.o);
                    long position5 = b12Var.getPosition() + j18;
                    y05 y05Var10 = this.p;
                    if (y05Var10 != null) {
                        b12Var.readFully(y05Var10.a, this.o, (int) j18);
                        if (this.m == 1718909296) {
                            this.v = true;
                            y05Var10.N(8);
                            int iM2 = y05Var10.m();
                            int i37 = iM2 != 1751476579 ? iM2 != 1903435808 ? 0 : 1 : 2;
                            if (i37 == 0) {
                                y05Var10.O(4);
                                do {
                                    if (y05Var10.a() <= 0) {
                                        i37 = 0;
                                        break;
                                    }
                                    int iM3 = y05Var10.m();
                                    i37 = iM3 != 1751476579 ? iM3 != 1903435808 ? 0 : 1 : 2;
                                } while (i37 == 0);
                            }
                            this.E = i37;
                        } else if (!arrayDeque.isEmpty()) {
                            ((ug4) arrayDeque.peek()).A.add(new vg4(this.m, y05Var10));
                        }
                    } else {
                        if (!this.v && this.m == 1835295092) {
                            this.E = 1;
                        }
                        if (j18 < 262144) {
                            b12Var.t((int) j18);
                        } else {
                            ka2Var.b = b12Var.getPosition() + j18;
                            z = true;
                        }
                        g(position5);
                        if (this.w) {
                            this.y = true;
                            ka2Var.b = this.x;
                            this.w = false;
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (z2 && this.l != 2) {
                            return 1;
                        }
                    }
                    z = false;
                    g(position5);
                    if (this.w) {
                        this.y = true;
                        ka2Var.b = this.x;
                        this.w = false;
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        continue;
                    }
                }
            }
        }
        return -1;
    }

    public final boolean c(b12 b12Var) {
        g06 g06VarO;
        fs6 fs6VarJ = yh7.J(b12Var, false, (this.b & 2) != 0);
        if (fs6VarJ != null) {
            g06VarO = e33.o(fs6VarJ);
        } else {
            c33 c33Var = e33.y;
            g06VarO = g06.B;
        }
        this.k = g06VarO;
        return fs6VarJ == null;
    }

    public final void d(long j, long j2) {
        this.h.clear();
        this.o = 0;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.z = false;
        if (j == 0) {
            if (this.l != 3) {
                this.l = 0;
                this.o = 0;
                return;
            } else {
                gi6 gi6Var = this.i;
                gi6Var.a.clear();
                gi6Var.b = 0;
                this.j.clear();
                return;
            }
        }
        for (xg4 xg4Var : this.C) {
            qd7 qd7Var = xg4Var.b;
            int iA = qd7Var.a(j2);
            if (iA == -1) {
                iA = qd7Var.b(j2);
            }
            xg4Var.e = iA;
            cg7 cg7Var = xg4Var.d;
            if (cg7Var != null) {
                cg7Var.b = false;
                cg7Var.c = 0;
            }
        }
    }

    public final List e() {
        return this.k;
    }

    public final void f(c12 c12Var) {
        if ((this.b & 16) == 0) {
            c12Var = new cj2(c12Var, this.a);
        }
        this.B = c12Var;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0308 */
    /* JADX WARN: Code duplicated, block: B:163:0x0318 */
    /* JADX WARN: Code duplicated, block: B:172:0x0333 */
    /* JADX WARN: Code duplicated, block: B:174:0x0339 */
    /* JADX WARN: Code duplicated, block: B:177:0x0354 */
    /* JADX WARN: Code duplicated, block: B:179:0x035d */
    /* JADX WARN: Code duplicated, block: B:20:0x006e */
    /* JADX WARN: Code duplicated, block: B:262:0x0134 */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab */
    /* JADX WARN: Code duplicated, block: B:72:0x012c */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g(long j) {
        int i;
        ArrayList arrayList;
        jd4 jd4VarF;
        boolean z;
        ArrayDeque arrayDeque;
        boolean z2;
        jd4 jd4VarK;
        long[][] jArr;
        int i2;
        String str;
        jd4 jd4Var;
        int i3;
        long j2;
        int i4;
        int i5;
        int i6;
        jd4 jd4Var2;
        ArrayList arrayList2;
        jd4 jd4Var3;
        jd4 jd4Var4;
        jd4 jd4Var5;
        int i7;
        int i8;
        int i9;
        fd4 fd4Var;
        fd4 fd4Var2;
        fd4 fd4Var3;
        int i10;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            int i11 = 0;
            if (arrayDeque2.isEmpty() || ((ug4) arrayDeque2.peek()).z != j) {
                break;
            }
            ug4 ug4Var = (ug4) arrayDeque2.pop();
            if (((w50) ug4Var).y == 1836019574) {
                ug4 ug4VarX = ug4Var.x(1835365473);
                ArrayList arrayList3 = new ArrayList();
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (ug4VarX != null) {
                    jd4VarF = b50.f(ug4VarX);
                    if (this.y) {
                        jd4VarF.getClass();
                        fd4[] fd4VarArr = jd4VarF.a;
                        int length = fd4VarArr.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                fd4Var2 = null;
                                break;
                            }
                            fd4 fd4Var4 = fd4VarArr[i13];
                            if (w34.class.isAssignableFrom(fd4Var4.getClass())) {
                                fd4Var2 = (fd4) w34.class.cast(fd4Var4);
                                if (!((w34) fd4Var2).a.equals("auxiliary.tracks.interleaved")) {
                                    fd4Var2 = null;
                                }
                            } else {
                                fd4Var2 = null;
                            }
                            if (fd4Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        w34 w34Var = (w34) fd4Var2;
                        if (w34Var != null && w34Var.b[0] == 0) {
                            this.A = this.x + 16;
                        }
                        int length2 = fd4VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                fd4Var3 = null;
                                break;
                            }
                            fd4 fd4Var5 = fd4VarArr[i14];
                            if (w34.class.isAssignableFrom(fd4Var5.getClass())) {
                                fd4Var3 = (fd4) w34.class.cast(fd4Var5);
                                if (!((w34) fd4Var3).a.equals("auxiliary.tracks.map")) {
                                    fd4Var3 = null;
                                }
                            } else {
                                fd4Var3 = null;
                            }
                            if (fd4Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        w34 w34Var2 = (w34) fd4Var3;
                        w34Var2.getClass();
                        ArrayList arrayListD = w34Var2.d();
                        ArrayList arrayList4 = new ArrayList(arrayListD.size());
                        for (int i15 = 0; i15 < arrayListD.size(); i15++) {
                            int iIntValue = ((Integer) arrayListD.get(i15)).intValue();
                            if (iIntValue == 0) {
                                i10 = 1;
                            } else if (iIntValue != 1) {
                                i10 = 3;
                                if (iIntValue != 2) {
                                    i10 = iIntValue != 3 ? 0 : 4;
                                }
                            } else {
                                i10 = 2;
                            }
                            arrayList4.add(Integer.valueOf(i10));
                        }
                        i = 0;
                        arrayList = arrayList4;
                    } else {
                        if (jd4VarF == null || (i12 & 64) == 0) {
                            i = 0;
                        } else {
                            fd4[] fd4VarArr2 = jd4VarF.a;
                            int length3 = fd4VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    i = i11;
                                    fd4Var = null;
                                    break;
                                }
                                fd4 fd4Var6 = fd4VarArr2[i16];
                                if (w34.class.isAssignableFrom(fd4Var6.getClass())) {
                                    fd4Var = (fd4) w34.class.cast(fd4Var6);
                                    i = i11;
                                    if (!((w34) fd4Var).a.equals("auxiliary.tracks.offset")) {
                                    }
                                    if (fd4Var != null) {
                                        break;
                                    }
                                    i16++;
                                    i11 = i;
                                } else {
                                    i = i11;
                                }
                                fd4Var = null;
                                if (fd4Var != null) {
                                    break;
                                    break;
                                } else {
                                    i16++;
                                    i11 = i;
                                }
                            }
                            w34 w34Var3 = (w34) fd4Var;
                            if (w34Var3 != null) {
                                long jG = new y05(w34Var3.b).G();
                                if (jG > 0) {
                                    this.x = jG;
                                    this.w = true;
                                    arrayDeque = arrayDeque2;
                                    z2 = true;
                                    z = z3;
                                }
                                arrayDeque.clear();
                                this.z = z2;
                                if (this.w && !z) {
                                    this.l = 2;
                                }
                            }
                        }
                        arrayList = arrayList3;
                    }
                } else {
                    i = 0;
                    arrayList = arrayList3;
                    jd4VarF = null;
                }
                ArrayList arrayList5 = new ArrayList();
                boolean z4 = this.E == 1 ? 1 : i;
                nl2 nl2Var = new nl2();
                vg4 vg4VarY = ug4Var.y(1969517665);
                if (vg4VarY != null) {
                    jd4VarK = b50.k(vg4VarY);
                    nl2Var.b(jd4VarK);
                } else {
                    jd4VarK = null;
                }
                vg4 vg4VarY2 = ug4Var.y(1836476516);
                vg4VarY2.getClass();
                fd4[] fd4VarArr3 = new fd4[1];
                fd4VarArr3[i] = b50.g(vg4VarY2.z);
                jd4 jd4Var6 = new jd4(fd4VarArr3);
                jd4 jd4Var7 = jd4VarK;
                ArrayList arrayListJ = b50.j(ug4Var, nl2Var, -9223372036854775807L, null, (i12 & 1) != 0 ? 1 : i, z4, new jf4(2), this.c);
                if (this.y) {
                    boolean z5 = arrayList.size() == arrayListJ.size() ? 1 : i;
                    Locale locale = Locale.US;
                    t78.r(dr0.f(arrayList.size(), "The number of auxiliary track types from metadata (", arrayListJ.size(), ") is not same as the number of auxiliary tracks (", ")"), z5);
                }
                String strY = qx4.y(arrayListJ);
                int i17 = i;
                int i18 = i17;
                long j4 = -9223372036854775807L;
                int size = -1;
                while (i17 < arrayListJ.size()) {
                    qd7 qd7Var = (qd7) arrayListJ.get(i17);
                    int i19 = qd7Var.b;
                    ArrayDeque arrayDeque3 = arrayDeque2;
                    jd7 jd7Var = qd7Var.a;
                    if (i19 == 0) {
                        arrayList = arrayList;
                        str = strY;
                        i3 = i17;
                        i2 = i18;
                        jd4Var4 = jd4Var7;
                        jd4Var5 = jd4Var6;
                        jd4Var = jd4VarF;
                    } else {
                        c12 c12Var = this.B;
                        i2 = i18 + 1;
                        str = strY;
                        int i20 = jd7Var.b;
                        ue2 ue2Var = jd7Var.g;
                        pd7 pd7VarU = c12Var.u(i18, i20);
                        xg4 xg4Var = new xg4(jd7Var, qd7Var, pd7VarU);
                        jd4Var = jd4VarF;
                        long j5 = jd7Var.e;
                        if (j5 == -9223372036854775807L) {
                            j5 = qd7Var.i;
                        }
                        pd7VarU.d(j5);
                        long jMax = Math.max(j4, j5);
                        String str2 = ue2Var.n;
                        String str3 = ue2Var.n;
                        boolean zEquals = "audio/true-hd".equals(str2);
                        int i21 = qd7Var.e;
                        int i22 = zEquals ? i21 * 16 : i21 + 30;
                        te2 te2VarA = ue2Var.a();
                        te2VarA.n = i22;
                        if (i20 == 2) {
                            int i23 = ue2Var.f;
                            if ((i12 & 8) != 0) {
                                i23 |= size == -1 ? 1 : 2;
                            }
                            int i24 = i23;
                            if (this.y) {
                                i9 = i24 | 32768;
                                te2VarA.g = ((Integer) arrayList.get(i17)).intValue();
                            } else {
                                i9 = i24;
                            }
                            te2VarA.f = i9;
                        } else {
                            arrayList = arrayList;
                        }
                        long[] jArr2 = qd7Var.f;
                        int[] iArr = qd7Var.h;
                        boolean z6 = qd7Var.j;
                        if (je4.o(str3)) {
                            int iMin = Math.min(z6 ? qd7Var.b : iArr.length, 20);
                            t78.s(j5 != -9223372036854775807L ? 1 : i);
                            i3 = i17;
                            long jMin = Math.min(j5, 10000000L);
                            int i25 = i;
                            int i26 = i25;
                            int i27 = -1;
                            while (i25 < iMin) {
                                int i28 = z6 ? i25 : iArr[i25];
                                long j6 = jArr2[i28];
                                if (j6 > jMin) {
                                    break;
                                }
                                if (j6 >= 0 && (i5 = qd7Var.d[(i4 = i28)]) > i26) {
                                    i26 = i5;
                                    i27 = i4;
                                }
                                i25++;
                            }
                            if (i27 != -1) {
                                j2 = jArr2[i27];
                            }
                            if (j2 != -9223372036854775807L) {
                                ua7 ua7Var = new ua7(j2);
                                i6 = 1;
                                fd4[] fd4VarArr4 = new fd4[1];
                                fd4VarArr4[i] = ua7Var;
                                jd4Var2 = new jd4(fd4VarArr4);
                            } else {
                                i6 = 1;
                                jd4Var2 = null;
                            }
                            if (i20 == i6 && (i7 = nl2Var.a) != -1 && (i8 = nl2Var.b) != -1) {
                                te2VarA.H = i7;
                                te2VarA.I = i8;
                            }
                            jd4 jd4Var8 = ue2Var.l;
                            arrayList2 = this.j;
                            if (arrayList2.isEmpty()) {
                                jd4Var3 = null;
                            } else {
                                jd4Var3 = new jd4(arrayList2);
                            }
                            jd4Var4 = jd4Var7;
                            jd4Var5 = jd4Var6;
                            j93.V(i20, jd4Var, te2VarA, jd4Var8, new jd4[]{jd4Var3, jd4Var4, jd4Var5, jd4Var2});
                            te2VarA.l = je4.p(str);
                            if (Objects.equals(str3, "audio/mpeg")) {
                                xg4Var.f = new ue2(te2VarA);
                            } else {
                                d37.m(te2VarA, xg4Var.c);
                            }
                            if (i20 == 2 && size == -1) {
                                size = arrayList5.size();
                            }
                            arrayList5.add(xg4Var);
                            j4 = jMax;
                        } else {
                            i3 = i17;
                        }
                        j2 = -9223372036854775807L;
                        if (j2 != -9223372036854775807L) {
                            ua7 ua7Var2 = new ua7(j2);
                            i6 = 1;
                            fd4[] fd4VarArr5 = new fd4[1];
                            fd4VarArr5[i] = ua7Var2;
                            jd4Var2 = new jd4(fd4VarArr5);
                        } else {
                            i6 = 1;
                            jd4Var2 = null;
                        }
                        if (i20 == i6) {
                            te2VarA.H = i7;
                            te2VarA.I = i8;
                        }
                        jd4 jd4Var9 = ue2Var.l;
                        arrayList2 = this.j;
                        if (arrayList2.isEmpty()) {
                            jd4Var3 = null;
                        } else {
                            jd4Var3 = new jd4(arrayList2);
                        }
                        jd4Var4 = jd4Var7;
                        jd4Var5 = jd4Var6;
                        j93.V(i20, jd4Var, te2VarA, jd4Var9, new jd4[]{jd4Var3, jd4Var4, jd4Var5, jd4Var2});
                        te2VarA.l = je4.p(str);
                        if (Objects.equals(str3, "audio/mpeg")) {
                            xg4Var.f = new ue2(te2VarA);
                        } else {
                            d37.m(te2VarA, xg4Var.c);
                        }
                        if (i20 == 2) {
                            size = arrayList5.size();
                        }
                        arrayList5.add(xg4Var);
                        j4 = jMax;
                    }
                    jd4Var7 = jd4Var4;
                    jd4Var6 = jd4Var5;
                    jd4VarF = jd4Var;
                    arrayDeque2 = arrayDeque3;
                    arrayListJ = arrayListJ;
                    i18 = i2;
                    strY = str;
                    z3 = z3;
                    i17 = i3 + 1;
                    arrayList = arrayList;
                }
                arrayDeque = arrayDeque2;
                z = z3;
                boolean z7 = true;
                int i29 = -1;
                xg4[] xg4VarArr = (xg4[]) arrayList5.toArray(new xg4[i]);
                this.C = xg4VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[xg4VarArr.length][];
                    int[] iArr2 = new int[xg4VarArr.length];
                    long[] jArr3 = new long[xg4VarArr.length];
                    boolean[] zArr = new boolean[xg4VarArr.length];
                    for (int i30 = 0; i30 < xg4VarArr.length; i30++) {
                        jArr[i30] = new long[xg4VarArr[i30].b.b];
                        jArr3[i30] = xg4VarArr[i30].b.f[0];
                    }
                    int i31 = 0;
                    while (i31 < xg4VarArr.length) {
                        long j7 = Long.MAX_VALUE;
                        int i32 = i29;
                        for (int i33 = 0; i33 < xg4VarArr.length; i33++) {
                            if (!zArr[i33]) {
                                long j8 = jArr3[i33];
                                if (j8 <= j7) {
                                    i32 = i33;
                                    j7 = j8;
                                }
                            }
                        }
                        int i34 = iArr2[i32];
                        long[] jArr4 = jArr[i32];
                        jArr4[i34] = j3;
                        qd7 qd7Var2 = xg4VarArr[i32].b;
                        boolean z8 = z7;
                        j3 += (long) qd7Var2.d[i34];
                        int i35 = i34 + 1;
                        iArr2[i32] = i35;
                        if (i35 < jArr4.length) {
                            jArr3[i32] = qd7Var2.f[i35];
                        } else {
                            zArr[i32] = z8;
                            i31++;
                        }
                        z7 = z8;
                        i29 = -1;
                    }
                }
                z2 = z7;
                this.D = jArr;
                this.B.o();
                this.B.v(new wg4(j4, this.C, size));
                arrayDeque.clear();
                this.z = z2;
                if (this.w) {
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((ug4) arrayDeque2.peek()).B.add(ug4Var);
            }
        }
        if (this.l != 2) {
            this.l = 0;
            this.o = 0;
        }
    }

    public final void a() {
    }
}
