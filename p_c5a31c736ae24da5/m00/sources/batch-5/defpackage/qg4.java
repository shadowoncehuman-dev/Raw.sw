package defpackage;

import java.io.EOFException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qg4 implements a12 {
    public final long a;
    public final y05 b;
    public final dh4 c;
    public final nl2 d;
    public final r21 e;
    public final ii1 f;
    public c12 g;
    public pd7 h;
    public pd7 i;
    public int j;
    public jd4 k;
    public jd4 l;
    public long m;
    public long n;
    public long o;
    public long p;
    public int q;
    public ei6 r;
    public boolean s;
    public boolean t;
    public long u;

    public qg4(long j) {
        this.a = j;
        this.b = new y05(10);
        this.c = new dh4();
        this.d = new nl2();
        this.m = -9223372036854775807L;
        this.e = new r21(17);
        ii1 ii1Var = new ii1();
        this.f = ii1Var;
        this.i = ii1Var;
        this.p = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0239 */
    /* JADX WARN: Code duplicated, block: B:104:0x0244 */
    /* JADX WARN: Code duplicated, block: B:112:0x028a */
    /* JADX WARN: Code duplicated, block: B:115:0x0296 */
    /* JADX WARN: Code duplicated, block: B:121:0x02ab */
    /* JADX WARN: Code duplicated, block: B:124:0x02b1 */
    /* JADX WARN: Code duplicated, block: B:125:0x02b5 */
    /* JADX WARN: Code duplicated, block: B:126:0x02c1 */
    /* JADX WARN: Code duplicated, block: B:132:0x02db */
    /* JADX WARN: Code duplicated, block: B:136:0x02e2 */
    /* JADX WARN: Code duplicated, block: B:138:0x02e6 */
    /* JADX WARN: Code duplicated, block: B:140:0x02f0 */
    /* JADX WARN: Code duplicated, block: B:142:0x02f4 */
    /* JADX WARN: Code duplicated, block: B:146:0x0329 */
    /* JADX WARN: Code duplicated, block: B:154:0x0353 */
    /* JADX WARN: Code duplicated, block: B:169:0x038c */
    /* JADX WARN: Code duplicated, block: B:233:0x056a */
    /* JADX WARN: Code duplicated, block: B:234:0x056d */
    /* JADX WARN: Code duplicated, block: B:237:0x0575 */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 */
    /* JADX WARN: Code duplicated, block: B:25:0x0079 */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 */
    /* JADX WARN: Code duplicated, block: B:28:0x0084 */
    /* JADX WARN: Code duplicated, block: B:34:0x009d */
    /* JADX WARN: Code duplicated, block: B:67:0x019a */
    /* JADX WARN: Code duplicated, block: B:68:0x019f */
    /* JADX WARN: Code duplicated, block: B:71:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab */
    /* JADX WARN: Code duplicated, block: B:75:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:79:0x01c6 */
    /* JADX WARN: Code duplicated, block: B:82:0x01cc */
    /* JADX WARN: Code duplicated, block: B:85:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:91:0x0202 */
    /* JADX WARN: Code duplicated, block: B:93:0x0218 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    public final int b(b12 b12Var, ka2 ka2Var) throws Throwable {
        Throwable th;
        int i;
        long j;
        y05 y05Var;
        long j2;
        long j3;
        ?? r4;
        int iF;
        int i2;
        int i3;
        int iM;
        int i4;
        int iM2;
        int iE;
        long jC;
        long[] jArr;
        sg4 sg4Var;
        int i5;
        int i6;
        long j4;
        int i7;
        int i8;
        jd4 jd4Var;
        long position;
        long j5;
        long length;
        long jU;
        long j6;
        ei6 mq0Var;
        long jU2;
        float fIntBitsToFloat;
        rg4 rg4VarA;
        rg4 rg4VarA2;
        long[] jArr2;
        int i9;
        fd4 fd4Var;
        fd4 fd4Var2;
        char c;
        long jO;
        dh4 dh4Var;
        ve4 ve4Var;
        boolean z;
        ei6 di6Var;
        boolean z2;
        long jMax;
        int iA;
        this.h.getClass();
        String str = sq7.a;
        int i10 = this.j;
        int i11 = 0;
        dh4 dh4Var2 = this.c;
        if (i10 == 0) {
            try {
                i(b12Var, false);
            } catch (EOFException unused) {
                th = null;
                i = -1;
                i11 = -1;
                j = 1000000;
            }
        }
        ei6 ei6Var = this.r;
        y05 y05Var2 = this.b;
        if (ei6Var == null) {
            y05 y05Var3 = new y05(dh4Var2.b);
            th = null;
            b12Var.x(y05Var3.a, 0, dh4Var2.b);
            int i12 = dh4Var2.a & 1;
            int i13 = dh4Var2.d;
            int i14 = 21;
            j = 1000000;
            if (i12 == 0) {
                if (i13 == 1) {
                    i14 = 13;
                }
                i3 = i14;
            } else if (i13 != 1) {
                i3 = 36;
            } else {
                i3 = i14;
            }
            j2 = 0;
            j3 = -9223372036854775807L;
            if (y05Var3.c >= i3 + 4) {
                y05Var3.N(i3);
                iM = y05Var3.m();
                if (iM != 1483304551 && iM != 1231971951) {
                    if (y05Var3.c >= 40) {
                        y05Var3.N(36);
                        if (y05Var3.m() == 1447187017) {
                            iM = 1447187017;
                        } else {
                            iM = 0;
                        }
                    } else {
                        iM = 0;
                    }
                }
            } else if (y05Var3.c >= 40) {
                y05Var3.N(36);
                if (y05Var3.m() == 1447187017) {
                    iM = 1447187017;
                } else {
                    iM = 0;
                }
            } else {
                iM = 0;
            }
            nl2 nl2Var = this.d;
            if (iM == 1231971951) {
                y05Var = y05Var2;
                i4 = 0;
                iM2 = y05Var3.m();
                if ((iM2 & 1) != 0) {
                    iE = y05Var3.E();
                } else {
                    iE = -1;
                }
                if ((iM2 & 2) != 0) {
                    jC = y05Var3.C();
                } else {
                    jC = -1;
                }
                if ((iM2 & 4) == 4) {
                    jArr2 = new long[100];
                    for (i9 = 0; i9 < 100; i9++) {
                        jArr2[i9] = y05Var3.A();
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iM2 & 8) != 0) {
                    y05Var3.O(4);
                }
                if (y05Var3.a() >= 24) {
                    y05Var3.O(11);
                    fIntBitsToFloat = Float.intBitsToFloat(y05Var3.m());
                    int iH = y05Var3.H();
                    int iH2 = y05Var3.H();
                    rg4VarA = rg4.a(iH);
                    rg4VarA2 = rg4.a(iH2);
                    if (fIntBitsToFloat > 0.0f && rg4VarA == null && rg4VarA2 == null) {
                        sg4Var = null;
                    } else {
                        sg4Var = new sg4(fIntBitsToFloat, rg4VarA, rg4VarA2);
                    }
                    y05Var3.O(2);
                    int iD = y05Var3.D();
                    i6 = (16773120 & iD) >> 12;
                    i5 = iD & 4095;
                } else {
                    sg4Var = null;
                    i5 = -1;
                    i6 = -1;
                }
                j4 = iE;
                i7 = dh4Var2.b;
                int i15 = dh4Var2.c;
                i8 = dh4Var2.e;
                int i16 = dh4Var2.f;
                if ((nl2Var.a != -1 || nl2Var.b == -1) && i6 != -1 && i5 != -1) {
                    nl2Var.a = i6;
                    nl2Var.b = i5;
                }
                if (sg4Var != null) {
                    jd4Var = new jd4(new fd4[]{sg4Var});
                } else {
                    jd4Var = null;
                }
                this.l = jd4Var;
                position = b12Var.getPosition();
                if (b12Var.getLength() != -1 || jC == -1) {
                    j5 = j4;
                } else {
                    j5 = j4;
                    long j7 = position + jC;
                    if (b12Var.getLength() != j7) {
                        q40.u("Mp3Extractor", "Data size mismatch between stream (" + b12Var.getLength() + ") and Xing frame (" + j7 + "), using Xing value.");
                    }
                }
                b12Var.t(dh4Var2.b);
                if (iM == 1483304551) {
                    if (j5 != -1 || j5 == 0) {
                        jU2 = -9223372036854775807L;
                    } else {
                        jU2 = sq7.U(i15, (j5 * ((long) i16)) - 1);
                    }
                    if (jU2 == -9223372036854775807L) {
                        mq0Var = null;
                    } else {
                        mq0Var = new b78(position, i7, jU2, i8, jC, jArr);
                    }
                } else {
                    length = b12Var.getLength();
                    if (j5 != -1 || j5 == 0) {
                        jU = -9223372036854775807L;
                    } else {
                        jU = sq7.U(i15, (((long) i16) * j5) - 1);
                    }
                    if (jU != -9223372036854775807L) {
                        mq0Var = null;
                    } else if (jC != -1) {
                        length = position + jC;
                        j6 = jC - ((long) i7);
                        long j8 = length;
                        long j9 = j6;
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        mq0Var = new mq0(j8, position + ((long) i7), ml6.c(sq7.W(j9, 8000000L, jU, roundingMode)), ml6.c(pb6.l(j9, j5, roundingMode)), false);
                    } else if (length != -1) {
                        j6 = (length - position) - ((long) i7);
                        long j10 = length;
                        long j11 = j6;
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        mq0Var = new mq0(j10, position + ((long) i7), ml6.c(sq7.W(j11, 8000000L, jU, roundingMode2)), ml6.c(pb6.l(j11, j5, roundingMode2)), false);
                    } else {
                        mq0Var = null;
                    }
                }
            } else if (iM == 1447187017) {
                long length2 = b12Var.getLength();
                long position2 = b12Var.getPosition();
                y05Var3.O(6);
                int iM3 = y05Var3.m();
                i4 = 0;
                long j12 = position2 + ((long) dh4Var2.b);
                long j13 = j12 + ((long) iM3);
                int iM4 = y05Var3.m();
                if (iM4 > 0) {
                    long jU3 = sq7.U(dh4Var2.c, (((long) iM4) * ((long) dh4Var2.f)) - 1);
                    int iH3 = y05Var3.H();
                    int iH4 = y05Var3.H();
                    int iH5 = y05Var3.H();
                    y05Var3.O(2);
                    dh4Var2 = dh4Var2;
                    long[] jArr3 = new long[iH3];
                    long[] jArr4 = new long[iH3];
                    y05Var = y05Var2;
                    long j14 = position2 + ((long) dh4Var2.b);
                    int i17 = 0;
                    while (true) {
                        if (i17 >= iH3) {
                            long[] jArr5 = jArr3;
                            long[] jArr6 = jArr4;
                            if (length2 == -1 || length2 == j13) {
                                jMax = j13;
                            } else {
                                StringBuilder sbL = bv0.l(length2, "VBRI data size mismatch: ", ", ");
                                jMax = j13;
                                sbL.append(jMax);
                                q40.I("VbriSeeker", sbL.toString());
                            }
                            if (jMax != j14) {
                                StringBuilder sbL2 = bv0.l(jMax, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                sbL2.append(j14);
                                sbL2.append("\nSeeking will be inaccurate.");
                                q40.I("VbriSeeker", sbL2.toString());
                                jMax = Math.max(jMax, j14);
                            }
                            mq0Var = new hs7(jArr5, jArr6, jU3, j12, jMax, dh4Var2.e);
                            break;
                        }
                        long[] jArr7 = jArr3;
                        long[] jArr8 = jArr4;
                        int i18 = i17;
                        jArr7[i18] = (((long) i17) * jU3) / ((long) iH3);
                        jArr8[i18] = j14;
                        if (iH5 == 1) {
                            iA = y05Var3.A();
                        } else if (iH5 == 2) {
                            iA = y05Var3.H();
                        } else if (iH5 == 3) {
                            iA = y05Var3.D();
                        } else {
                            if (iH5 != 4) {
                                mq0Var = null;
                                break;
                            }
                            iA = y05Var3.E();
                        }
                        j14 += ((long) iA) * ((long) iH4);
                        i17 = i18 + 1;
                        jArr3 = jArr7;
                        jArr4 = jArr8;
                    }
                } else {
                    mq0Var = null;
                    y05Var = y05Var2;
                }
                b12Var.t(dh4Var2.b);
            } else if (iM != 1483304551) {
                b12Var.r();
                mq0Var = null;
                y05Var = y05Var2;
                i4 = 0;
            } else {
                y05Var = y05Var2;
                i4 = 0;
                iM2 = y05Var3.m();
                if ((iM2 & 1) != 0) {
                    iE = y05Var3.E();
                } else {
                    iE = -1;
                }
                if ((iM2 & 2) != 0) {
                    jC = y05Var3.C();
                } else {
                    jC = -1;
                }
                if ((iM2 & 4) == 4) {
                    jArr2 = new long[100];
                    while (i9 < 100) {
                        jArr2[i9] = y05Var3.A();
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iM2 & 8) != 0) {
                    y05Var3.O(4);
                }
                if (y05Var3.a() >= 24) {
                    y05Var3.O(11);
                    fIntBitsToFloat = Float.intBitsToFloat(y05Var3.m());
                    int iH6 = y05Var3.H();
                    int iH7 = y05Var3.H();
                    rg4VarA = rg4.a(iH6);
                    rg4VarA2 = rg4.a(iH7);
                    if (fIntBitsToFloat > 0.0f) {
                        sg4Var = new sg4(fIntBitsToFloat, rg4VarA, rg4VarA2);
                    } else {
                        sg4Var = new sg4(fIntBitsToFloat, rg4VarA, rg4VarA2);
                    }
                    y05Var3.O(2);
                    int iD2 = y05Var3.D();
                    i6 = (16773120 & iD2) >> 12;
                    i5 = iD2 & 4095;
                } else {
                    sg4Var = null;
                    i5 = -1;
                    i6 = -1;
                }
                j4 = iE;
                i7 = dh4Var2.b;
                int i19 = dh4Var2.c;
                i8 = dh4Var2.e;
                int i110 = dh4Var2.f;
                if (nl2Var.a != -1) {
                    nl2Var.a = i6;
                    nl2Var.b = i5;
                } else {
                    nl2Var.a = i6;
                    nl2Var.b = i5;
                }
                if (sg4Var != null) {
                    jd4Var = new jd4(new fd4[]{sg4Var});
                } else {
                    jd4Var = null;
                }
                this.l = jd4Var;
                position = b12Var.getPosition();
                if (b12Var.getLength() != -1) {
                    j5 = j4;
                } else {
                    j5 = j4;
                }
                b12Var.t(dh4Var2.b);
                if (iM == 1483304551) {
                    if (j5 != -1) {
                        jU2 = -9223372036854775807L;
                    } else {
                        jU2 = -9223372036854775807L;
                    }
                    if (jU2 == -9223372036854775807L) {
                        mq0Var = null;
                    } else {
                        mq0Var = new b78(position, i7, jU2, i8, jC, jArr);
                    }
                } else {
                    length = b12Var.getLength();
                    if (j5 != -1) {
                        jU = -9223372036854775807L;
                    } else {
                        jU = -9223372036854775807L;
                    }
                    if (jU != -9223372036854775807L) {
                        mq0Var = null;
                    } else if (jC != -1) {
                        length = position + jC;
                        j6 = jC - ((long) i7);
                        long j15 = length;
                        long j16 = j6;
                        RoundingMode roundingMode3 = RoundingMode.HALF_UP;
                        mq0Var = new mq0(j15, position + ((long) i7), ml6.c(sq7.W(j16, 8000000L, jU, roundingMode3)), ml6.c(pb6.l(j16, j5, roundingMode3)), false);
                    } else if (length != -1) {
                        j6 = (length - position) - ((long) i7);
                        long j17 = length;
                        long j18 = j6;
                        RoundingMode roundingMode4 = RoundingMode.HALF_UP;
                        mq0Var = new mq0(j17, position + ((long) i7), ml6.c(sq7.W(j18, 8000000L, jU, roundingMode4)), ml6.c(pb6.l(j18, j5, roundingMode4)), false);
                    } else {
                        mq0Var = null;
                    }
                }
            }
            jd4 jd4Var2 = this.k;
            long position3 = b12Var.getPosition();
            if (jd4Var2 == null) {
                ve4Var = null;
                dh4Var = dh4Var2;
            } else {
                fd4[] fd4VarArr = jd4Var2.a;
                int length3 = fd4VarArr.length;
                int i20 = i4;
                while (true) {
                    if (i20 >= length3) {
                        fd4Var = null;
                        break;
                    }
                    fd4 fd4Var3 = fd4VarArr[i20];
                    if (ue4.class.isAssignableFrom(fd4Var3.getClass())) {
                        fd4Var = (fd4) ue4.class.cast(fd4Var3);
                        if (!z95.x.apply(fd4Var)) {
                            fd4Var = null;
                        }
                    } else {
                        fd4Var = null;
                    }
                    if (fd4Var != null) {
                        break;
                    }
                    i20++;
                }
                ue4 ue4Var = (ue4) fd4Var;
                if (ue4Var == null) {
                    ve4Var = null;
                    dh4Var = dh4Var2;
                } else {
                    int[] iArr = ue4Var.e;
                    fd4[] fd4VarArr2 = jd4Var2.a;
                    int length4 = fd4VarArr2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 >= length4) {
                            fd4Var2 = null;
                            break;
                        }
                        fd4 fd4Var4 = fd4VarArr2[i21];
                        if (a97.class.isAssignableFrom(fd4Var4.getClass())) {
                            fd4Var2 = (fd4) a97.class.cast(fd4Var4);
                            if (!((ty2) ((a97) fd4Var2)).a.equals("TLEN")) {
                                fd4Var2 = null;
                            }
                        } else {
                            fd4Var2 = null;
                        }
                        if (fd4Var2 != null) {
                            break;
                        }
                        i21++;
                    }
                    a97 a97Var = (a97) fd4Var2;
                    if (a97Var == null) {
                        jO = -9223372036854775807L;
                        c = 0;
                    } else {
                        c = 0;
                        jO = sq7.O(Long.parseLong((String) a97Var.c.get(0)));
                    }
                    int length5 = iArr.length;
                    int i22 = length5 + 1;
                    long[] jArr9 = new long[i22];
                    long[] jArr10 = new long[i22];
                    jArr9[c] = position3;
                    jArr10[c] = 0;
                    long j19 = 0;
                    int i23 = 1;
                    while (i23 <= length5) {
                        int i24 = i23 - 1;
                        position3 += (long) (ue4Var.c + iArr[i24]);
                        j19 += (long) (ue4Var.d + ue4Var.f[i24]);
                        jArr9[i23] = position3;
                        jArr10[i23] = j19;
                        i23++;
                        dh4Var2 = dh4Var2;
                    }
                    dh4Var = dh4Var2;
                    ve4Var = new ve4(jO, jArr9, jArr10);
                }
            }
            if (this.s) {
                di6Var = new di6(-9223372036854775807L);
                nl2Var = nl2Var;
                j2 = 0;
                dh4Var2 = dh4Var;
                y05Var = y05Var;
                z2 = true;
                i11 = 0;
            } else {
                if (ve4Var != null) {
                    mq0Var = ve4Var;
                } else if (mq0Var == null) {
                    mq0Var = null;
                }
                if (mq0Var == null) {
                    y05 y05Var4 = y05Var;
                    int i25 = i4;
                    b12Var.x(y05Var4.a, i25, 4);
                    y05Var4.N(i25);
                    dh4Var2 = dh4Var;
                    dh4Var2.a(y05Var4.m());
                    z = true;
                    i11 = 0;
                    mq0Var = new mq0(b12Var.getLength(), b12Var.getPosition(), dh4Var2.e, dh4Var2.b, false);
                } else {
                    dh4Var2 = dh4Var;
                    z = true;
                    i11 = 0;
                }
                mq0Var.b();
                mq0Var.b();
                this.h.d(mq0Var.f());
                di6Var = mq0Var;
                z2 = z;
            }
            this.r = di6Var;
            this.g.v(di6Var);
            jd4 jd4VarB = this.k;
            jd4 jd4Var3 = this.l;
            if (jd4VarB != null) {
                if (jd4Var3 != null) {
                    jd4VarB = jd4VarB.b(jd4Var3);
                }
                jd4Var3 = jd4VarB;
            }
            te2 te2Var = new te2();
            te2Var.l = je4.p("audio/mpeg");
            te2Var.m = je4.p((String) dh4Var2.g);
            te2Var.n = 4096;
            te2Var.E = dh4Var2.d;
            te2Var.F = dh4Var2.c;
            te2Var.H = nl2Var.a;
            te2Var.I = nl2Var.b;
            te2Var.k = jd4Var3;
            if (this.r.e() != -2147483647) {
                te2Var.h = this.r.e();
            }
            this.i.g(new ue2(te2Var));
            this.o = b12Var.getPosition();
            r4 = z2;
        } else {
            y05Var = y05Var2;
            boolean z3 = true;
            th = null;
            j2 = 0;
            j = 1000000;
            j3 = -9223372036854775807L;
            r4 = z3;
            if (this.o != 0) {
                long position4 = b12Var.getPosition();
                long j20 = this.o;
                r4 = z3;
                if (position4 < j20) {
                    b12Var.t((int) (j20 - position4));
                    r4 = z3;
                }
            }
        }
        if (this.q == 0) {
            b12Var.r();
            if (h(b12Var)) {
                i = -1;
                i11 = -1;
            } else {
                y05Var.N(i11);
                int iM5 = y05Var.m();
                if (((-128000) & iM5) != (((long) this.j) & (-128000)) || ve2.l(iM5) == -1) {
                    b12Var.t(r4);
                    this.j = i11;
                } else {
                    dh4Var2.a(iM5);
                    if (this.m == j3) {
                        this.m = this.r.c(b12Var.getPosition());
                        long j21 = this.a;
                        if (j21 != j3) {
                            this.m = (j21 - this.r.c(j2)) + this.m;
                        }
                    }
                    this.q = dh4Var2.b;
                    this.p = b12Var.getPosition() + ((long) dh4Var2.b);
                    if (this.r instanceof l43) {
                        long j22 = ((this.n + ((long) dh4Var2.f)) * j) / ((long) dh4Var2.c);
                        throw th;
                    }
                    iF = this.i.f(b12Var, this.q, r4);
                    if (iF == -1) {
                        i = -1;
                        i11 = -1;
                    } else {
                        i2 = this.q - iF;
                        this.q = i2;
                        if (i2 <= 0) {
                            this.i.a(this.m + ((this.n * j) / ((long) dh4Var2.c)), 1, dh4Var2.b, 0, null);
                            this.n += (long) dh4Var2.f;
                            this.q = i11;
                        }
                    }
                }
                i = -1;
            }
        } else {
            iF = this.i.f(b12Var, this.q, r4);
            if (iF == -1) {
                i = -1;
                i11 = -1;
            } else {
                i2 = this.q - iF;
                this.q = i2;
                if (i2 <= 0) {
                    this.i.a(this.m + ((this.n * j) / ((long) dh4Var2.c)), 1, dh4Var2.b, 0, null);
                    this.n += (long) dh4Var2.f;
                    this.q = i11;
                }
                i = -1;
            }
        }
        if (i11 == i) {
            ei6 ei6Var2 = this.r;
            if (ei6Var2 instanceof l43) {
                if (ei6Var2.f() != ((this.n * j) / ((long) dh4Var2.c)) + this.m) {
                    ((l43) this.r).getClass();
                    throw th;
                }
            }
        }
        return i11;
    }

    public final boolean c(b12 b12Var) {
        return i(b12Var, true);
    }

    public final void d(long j, long j2) {
        this.j = 0;
        this.m = -9223372036854775807L;
        this.n = 0L;
        this.q = 0;
        this.p = -1L;
        this.u = j2;
        if (this.r instanceof l43) {
            throw null;
        }
    }

    public final void f(c12 c12Var) {
        this.g = c12Var;
        pd7 pd7VarU = c12Var.u(0, 1);
        this.h = pd7VarU;
        this.i = pd7VarU;
        this.g.o();
    }

    public final void g() {
        ei6 ei6Var = this.r;
        if ((ei6Var instanceof mq0) && ((mq0) ei6Var).b()) {
            long j = this.p;
            if (j == -1 || j == this.r.a()) {
                return;
            }
            mq0 mq0Var = (mq0) this.r;
            this.r = new mq0(this.p, mq0Var.h, mq0Var.i, mq0Var.j, mq0Var.k);
            c12 c12Var = this.g;
            c12Var.getClass();
            c12Var.v(this.r);
            pd7 pd7Var = this.h;
            pd7Var.getClass();
            pd7Var.d(this.r.f());
        }
    }

    public final boolean h(b12 b12Var) {
        ei6 ei6Var = this.r;
        if (ei6Var != null) {
            long jA = ei6Var.a();
            if (jA == -1 || b12Var.i() <= jA - 4) {
            }
            return true;
        }
        try {
            return !b12Var.h(this.b.a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean i(b12 b12Var, boolean z) throws EOFException {
        int i;
        int iL;
        b12Var.r();
        int i2 = 0;
        if (b12Var.getPosition() == 0) {
            jd4 jd4VarY = this.e.y(b12Var, null, 131072);
            this.k = jd4VarY;
            if (jd4VarY != null) {
                this.d.b(jd4VarY);
            }
            i = (int) b12Var.i();
            if (!z) {
                b12Var.t(i);
            }
        } else {
            i = 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (h(b12Var)) {
                if (i3 > 0) {
                    break;
                }
                g();
                p70.p();
                return false;
            }
            y05 y05Var = this.b;
            y05Var.N(0);
            int iM = y05Var.m();
            if ((i2 == 0 || ((-128000) & iM) == (((long) i2) & (-128000))) && (iL = ve2.l(iM)) != -1) {
                i3++;
                if (i3 != 1) {
                    if (i3 == 4) {
                        break;
                    }
                } else {
                    this.c.a(iM);
                    i2 = iM;
                }
                b12Var.k(iL - 4);
            } else {
                int i5 = i4 + 1;
                if (i4 == 131072) {
                    if (z) {
                        return false;
                    }
                    g();
                    p70.p();
                    return false;
                }
                if (z) {
                    b12Var.r();
                    b12Var.k(i + i5);
                } else {
                    b12Var.t(1);
                }
                i3 = 0;
                i4 = i5;
                i2 = 0;
            }
        }
        if (z) {
            b12Var.t(i + i4);
        } else {
            b12Var.r();
        }
        this.j = i2;
        return true;
    }

    public final void a() {
    }

    public qg4(int i) {
        this(-9223372036854775807L);
    }
}
