package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u08 implements v08 {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final c12 a;
    public final pd7 b;
    public final a50 c;
    public final int d;
    public final byte[] e;
    public final y05 f;
    public final int g;
    public final ue2 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public u08(c12 c12Var, pd7 pd7Var, a50 a50Var) throws b15 {
        this.a = c12Var;
        this.b = pd7Var;
        this.c = a50Var;
        int i = a50Var.y;
        int iMax = Math.max(1, i / 10);
        this.g = iMax;
        y05 y05Var = new y05((byte[]) a50Var.B);
        y05Var.t();
        int iT = y05Var.t();
        this.d = iT;
        int i2 = a50Var.x;
        int i3 = a50Var.z;
        int i4 = (((i3 - (i2 * 4)) * 8) / (a50Var.A * i2)) + 1;
        if (iT != i4) {
            throw b15.a(null, "Expected frames per block: " + i4 + "; got: " + iT);
        }
        int iG = sq7.g(iMax, iT);
        this.e = new byte[iG * i3];
        this.f = new y05(iT * 2 * i2 * iG);
        int i5 = ((i3 * i) * 8) / iT;
        te2 te2Var = new te2();
        te2Var.m = je4.p("audio/raw");
        te2Var.h = i5;
        te2Var.i = i5;
        te2Var.n = iMax * 2 * i2;
        te2Var.E = i2;
        te2Var.F = i;
        te2Var.G = 2;
        this.h = new ue2(te2Var);
    }

    @Override // defpackage.v08
    public final void a(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a */
    /* JADX WARN: Code duplicated, block: B:19:0x004f */
    /* JADX WARN: Code duplicated, block: B:22:0x0054 */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc */
    /* JADX WARN: Code duplicated, block: B:37:0x0135 */
    /* JADX WARN: Code duplicated, block: B:43:0x0045 */
    /* JADX WARN: Code duplicated, block: B:47:0x010b */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd */
    /* JADX WARN: Code duplicated, block: B:8:0x0027 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
    @Override // defpackage.v08
    public final boolean b(b12 b12Var, long j) {
        byte[] bArr;
        int i;
        int i2;
        int i3;
        y05 y05Var;
        int i4;
        int i5;
        int i6;
        byte[] bArr2;
        int i7;
        int i8;
        int iJ;
        int iMin;
        int[] iArr;
        int i9;
        int i10;
        int i11;
        byte b;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = this.k;
        a50 a50Var = this.c;
        int i19 = i18 / (a50Var.x * 2);
        int i20 = this.g;
        int i21 = this.d;
        int iG = sq7.g(i20 - i19, i21);
        int i22 = a50Var.z;
        int i23 = iG * i22;
        boolean z = j == 0;
        while (true) {
            bArr = this.e;
            if (z && (i16 = this.i) < i23) {
                i17 = b12Var.read(bArr, this.i, (int) Math.min(i23 - i16, j));
                if (i17 == -1) {
                    break;
                }
                this.i += i17;
                bArr = this.e;
                if (z) {
                }
            }
            i = this.i / i22;
            if (i > 0) {
                i3 = 0;
                while (true) {
                    y05Var = this.f;
                    if (i3 < i) {
                        break;
                    }
                    i5 = 0;
                    while (true) {
                        i6 = a50Var.x;
                        if (i5 < i6) {
                            bArr2 = y05Var.a;
                            int i24 = (i5 * 4) + (i3 * i22);
                            i7 = (i6 * 4) + i24;
                            i8 = (i22 / i6) - 4;
                            iJ = (short) ((bArr[i24] & 255) | ((bArr[i24 + 1] & 255) << 8));
                            int i25 = i;
                            iMin = Math.min(bArr[i24 + 2] & 255, 88);
                            iArr = n;
                            i9 = iArr[iMin];
                            i10 = ((i3 * i21 * i6) + i5) * 2;
                            bArr2[i10] = (byte) (iJ & 255);
                            bArr2[i10 + 1] = (byte) (iJ >> 8);
                            int i26 = i3;
                            i11 = 0;
                            while (i11 < i8 * 2) {
                                b = bArr[((i11 / 8) * i6 * 4) + i7 + ((i11 / 2) % 4)];
                                i12 = i11;
                                i13 = b & 255;
                                if (i12 % 2 == 0) {
                                    i14 = b & 15;
                                } else {
                                    i14 = i13 >> 4;
                                }
                                i15 = ((((i14 & 7) * 2) + 1) * i9) >> 3;
                                if ((i14 & 8) != 0) {
                                    i15 = -i15;
                                }
                                iJ = sq7.j(iJ + i15, -32768, 32767);
                                i10 = (i6 * 2) + i10;
                                bArr2[i10] = (byte) (iJ & 255);
                                bArr2[i10 + 1] = (byte) (iJ >> 8);
                                iMin = sq7.j(iMin + m[i14], 0, 88);
                                i9 = iArr[iMin];
                                i11 = i12 + 1;
                            }
                            i5++;
                            i = i25;
                            i3 = i26;
                        }
                    }
                    i3++;
                }
                int i27 = i;
                int i28 = i21 * i27 * 2 * a50Var.x;
                y05Var.N(0);
                y05Var.M(i28);
                this.i -= i27 * i22;
                int i29 = y05Var.c;
                this.b.e(i29, y05Var);
                i4 = this.k + i29;
                this.k = i4;
                if (i4 / (a50Var.x * 2) >= i20) {
                    d(i20);
                }
            }
            if (z && (i2 = this.k / (a50Var.x * 2)) > 0) {
                d(i2);
            }
            return z;
        }
        while (true) {
            bArr = this.e;
            if (z) {
            }
            i = this.i / i22;
            if (i > 0) {
                i3 = 0;
                while (true) {
                    y05Var = this.f;
                    if (i3 < i) {
                        break;
                        break;
                    }
                    i5 = 0;
                    while (true) {
                        i6 = a50Var.x;
                        if (i5 < i6) {
                            bArr2 = y05Var.a;
                            int i210 = (i5 * 4) + (i3 * i22);
                            i7 = (i6 * 4) + i210;
                            i8 = (i22 / i6) - 4;
                            iJ = (short) ((bArr[i210] & 255) | ((bArr[i210 + 1] & 255) << 8));
                            int i211 = i;
                            iMin = Math.min(bArr[i210 + 2] & 255, 88);
                            iArr = n;
                            i9 = iArr[iMin];
                            i10 = ((i3 * i21 * i6) + i5) * 2;
                            bArr2[i10] = (byte) (iJ & 255);
                            bArr2[i10 + 1] = (byte) (iJ >> 8);
                            int i212 = i3;
                            i11 = 0;
                            while (i11 < i8 * 2) {
                                b = bArr[((i11 / 8) * i6 * 4) + i7 + ((i11 / 2) % 4)];
                                i12 = i11;
                                i13 = b & 255;
                                if (i12 % 2 == 0) {
                                    i14 = b & 15;
                                } else {
                                    i14 = i13 >> 4;
                                }
                                i15 = ((((i14 & 7) * 2) + 1) * i9) >> 3;
                                if ((i14 & 8) != 0) {
                                    i15 = -i15;
                                }
                                iJ = sq7.j(iJ + i15, -32768, 32767);
                                i10 = (i6 * 2) + i10;
                                bArr2[i10] = (byte) (iJ & 255);
                                bArr2[i10 + 1] = (byte) (iJ >> 8);
                                iMin = sq7.j(iMin + m[i14], 0, 88);
                                i9 = iArr[iMin];
                                i11 = i12 + 1;
                            }
                            i5++;
                            i = i211;
                            i3 = i212;
                        }
                    }
                    i3++;
                }
                int i213 = i;
                int i214 = i21 * i213 * 2 * a50Var.x;
                y05Var.N(0);
                y05Var.M(i214);
                this.i -= i213 * i22;
                int i215 = y05Var.c;
                this.b.e(i215, y05Var);
                i4 = this.k + i215;
                this.k = i4;
                if (i4 / (a50Var.x * 2) >= i20) {
                    d(i20);
                }
            }
            if (z) {
                d(i2);
            }
            return z;
            this.i += i17;
        }
    }

    @Override // defpackage.v08
    public final void c(int i, long j) {
        y08 y08Var = new y08(this.c, this.d, i, j);
        this.a.v(y08Var);
        ue2 ue2Var = this.h;
        pd7 pd7Var = this.b;
        pd7Var.g(ue2Var);
        pd7Var.d(y08Var.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        a50 a50Var = this.c;
        long j3 = a50Var.y;
        String str = sq7.a;
        long jW = j + sq7.W(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = i * 2 * a50Var.x;
        this.b.a(jW, 1, i2, this.k - i2, null);
        this.l += (long) i;
        this.k -= i2;
    }
}
