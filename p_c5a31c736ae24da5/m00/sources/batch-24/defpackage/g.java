package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class g {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(qf0.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(v50 v50Var, x80 x80Var, long j, long j2, int i) {
        hi6 hi6Var;
        long j3 = j;
        long j4 = j2;
        x80Var.getClass();
        long j5 = i;
        vv.g(x80Var.c(), 0L, j5);
        if (i <= 0) {
            p70.s("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            p70.q(dr0.g(j3, "fromIndex < 0: "));
            return 0L;
        }
        if (j3 > j4) {
            StringBuilder sbL = bv0.l(j3, "fromIndex > toIndex: ", " > ");
            sbL.append(j4);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        long j6 = v50Var.y;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (hi6Var = v50Var.x) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                hi6Var = hi6Var.g;
                hi6Var.getClass();
                j6 -= (long) (hi6Var.c - hi6Var.b);
            }
            byte[] bArrE = x80Var.e();
            byte b2 = bArrE[0];
            long jMin = Math.min(j4, (v50Var.y - j5) + 1);
            while (j6 < jMin) {
                byte[] bArr = hi6Var.a;
                int iMin = (int) Math.min(hi6Var.c, (((long) hi6Var.b) + jMin) - j6);
                for (int i2 = (int) ((((long) hi6Var.b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b2 && b(hi6Var, i2 + 1, bArrE, 1, i)) {
                        return ((long) (i2 - hi6Var.b)) + j6;
                    }
                }
                j6 += (long) (hi6Var.c - hi6Var.b);
                hi6Var = hi6Var.f;
                hi6Var.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + ((long) (hi6Var.c - hi6Var.b));
            if (j8 > j3) {
                break;
            }
            hi6Var = hi6Var.f;
            hi6Var.getClass();
            j7 = j8;
        }
        byte[] bArrE2 = x80Var.e();
        byte b3 = bArrE2[0];
        long jMin2 = Math.min(j4, (v50Var.y - j5) + 1);
        while (j7 < jMin2) {
            byte[] bArr2 = hi6Var.a;
            int iMin2 = (int) Math.min(hi6Var.c, (((long) hi6Var.b) + jMin2) - j7);
            for (int i3 = (int) ((((long) hi6Var.b) + j3) - j7); i3 < iMin2; i3++) {
                if (bArr2[i3] == b3 && b(hi6Var, i3 + 1, bArrE2, 1, i)) {
                    return ((long) (i3 - hi6Var.b)) + j7;
                }
            }
            j7 += (long) (hi6Var.c - hi6Var.b);
            hi6Var = hi6Var.f;
            hi6Var.getClass();
            j3 = j7;
        }
        return -1L;
    }

    public static final boolean b(hi6 hi6Var, int i, byte[] bArr, int i2, int i3) {
        int i4 = hi6Var.c;
        byte[] bArr2 = hi6Var.a;
        while (i2 < i3) {
            if (i == i4) {
                hi6Var = hi6Var.f;
                hi6Var.getClass();
                byte[] bArr3 = hi6Var.a;
                bArr2 = bArr3;
                i = hi6Var.b;
                i4 = hi6Var.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(v50 v50Var, long j) {
        if (j > 0) {
            long j2 = j - 1;
            if (v50Var.w(j2) == 13) {
                String strO0 = v50Var.o0(j2, qf0.a);
                v50Var.skip(2L);
                return strO0;
            }
        }
        String strO1 = v50Var.o0(j, qf0.a);
        v50Var.skip(1L);
        return strO1;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 */
    public static final int d(v50 v50Var, gy4 gy4Var, boolean z) {
        int i;
        int i2;
        int i3;
        hi6 hi6Var;
        int i4;
        gy4Var.getClass();
        hi6 hi6Var2 = v50Var.x;
        if (hi6Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = hi6Var2.a;
        int i5 = hi6Var2.b;
        int i6 = hi6Var2.c;
        int[] iArr = gy4Var.y;
        hi6 hi6Var3 = hi6Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (hi6Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            hi6Var3 = hi6Var3.f;
                            hi6Var3.getClass();
                            int i16 = hi6Var3.b;
                            byte[] bArr2 = hi6Var3.a;
                            i2 = hi6Var3.c;
                            if (hi6Var3 == hi6Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                hi6Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        hi6Var3.getClass();
                        hi6 hi6Var4 = hi6Var3.f;
                        hi6Var4.getClass();
                        i3 = hi6Var4.b;
                        byte[] bArr3 = hi6Var4.a;
                        i4 = hi6Var4.c;
                        if (hi6Var4 != hi6Var2) {
                            hi6Var = hi6Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            hi6Var = null;
                        }
                    } else {
                        hi6Var = hi6Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        hi6Var3 = hi6Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    hi6Var3 = hi6Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
