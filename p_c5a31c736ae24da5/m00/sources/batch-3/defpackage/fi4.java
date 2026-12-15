package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fi4 {
    public long[] a;
    public int[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public final boolean a(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int b(int i) {
        int i2 = this.d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final Object c(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void d(int i) {
        long[] jArr;
        int iMax = 0;
        if (i > 0) {
            iMax = Math.max(7, i > 0 ? (-1) >>> Integer.numberOfLeadingZeros(i) : 0);
        }
        this.d = iMax;
        if (iMax == 0) {
            jArr = qs5.d;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            zk.a0(jArr);
        }
        this.a = jArr;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        int i3 = this.d;
        this.f = (i3 == 7 ? 6 : i3 - (i3 / 8)) - this.e;
        this.b = new int[iMax];
        this.c = new Object[iMax];
    }

    public final Object e(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.e--;
        long[] jArr2 = this.a;
        int i9 = this.d;
        int i10 = iNumberOfTrailingZeros >> 3;
        int i11 = (iNumberOfTrailingZeros & 7) << 3;
        long j4 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
        jArr2[i10] = j4;
        jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j4;
        Object[] objArr = this.c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fi4)) {
            return false;
        }
        fi4 fi4Var = (fi4) obj;
        if (fi4Var.e != this.e) {
            return false;
        }
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            int i5 = iArr[i4];
                            Object obj2 = objArr[i4];
                            if (obj2 == null) {
                                if (fi4Var.c(i5) != null || !fi4Var.a(i5)) {
                                    return false;
                                }
                            } else if (!obj2.equals(fi4Var.c(i5))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    public final void f(int i, Object obj) {
        long j;
        long j2;
        int i2;
        int i3;
        long j3;
        int iB;
        int[] iArr;
        int i4 = i;
        int i5 = -862048943;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.d;
        int i10 = i7 & i9;
        int i11 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            int i14 = 1;
            int i15 = i11;
            int i16 = 0;
            long j4 = (((-i13) >> 63) & (jArr[i12 + 1] << (64 - i13))) | (jArr[i12] >>> i13);
            long j5 = i8;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
            while (j7 != 0) {
                iB = ((Long.numberOfTrailingZeros(j7) >> 3) + i10) & i9;
                int i17 = i5;
                if (this.b[iB] == i4) {
                    break loop0;
                }
                j7 &= j7 - 1;
                i5 = i17;
            }
            int i18 = i5;
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                int iB2 = b(i7);
                long j8 = 255;
                if (this.f != 0 || ((this.a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                    j = j5;
                    j2 = 255;
                    i2 = 1;
                    i3 = 0;
                    j3 = 128;
                    iB = iB2;
                } else {
                    int i19 = this.d;
                    if (i19 > 8) {
                        j3 = 128;
                        j = j5;
                        int i20 = 8;
                        if (Long.compare((((long) this.e) * 32) ^ Long.MIN_VALUE, (((long) i19) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr2 = this.a;
                            int i21 = this.d;
                            int[] iArr2 = this.b;
                            Object[] objArr = this.c;
                            int i22 = (i21 + 7) >> 3;
                            int i23 = 0;
                            while (i23 < i22) {
                                int i24 = i20;
                                long j9 = jArr2[i23] & (-9187201950435737472L);
                                jArr2[i23] = (-72340172838076674L) & ((~j9) + (j9 >>> 7));
                                i23++;
                                i20 = i24;
                                i14 = i14;
                                i16 = i16;
                                j8 = j8;
                            }
                            j2 = j8;
                            i2 = i14;
                            i3 = i16;
                            int i25 = i20;
                            jArr2.getClass();
                            int length = jArr2.length;
                            int i26 = length - 1;
                            int i27 = length - 2;
                            long j10 = 72057594037927935L;
                            jArr2[i27] = (jArr2[i27] & 72057594037927935L) | (-72057594037927936L);
                            jArr2[i26] = jArr2[i3];
                            int i28 = i3;
                            while (i28 != i21) {
                                int i29 = i28 >> 3;
                                int i30 = (i28 & 7) << 3;
                                long j11 = (jArr2[i29] >> i30) & j2;
                                if (j11 != 128 && j11 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr2[i28]) * i18;
                                    int i31 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i32 = i31 >>> 7;
                                    int iB3 = b(i32);
                                    int i33 = i32 & i21;
                                    if (((iB3 - i33) & i21) / 8 == ((i28 - i33) & i21) / i25) {
                                        long j12 = j10;
                                        jArr2[i29] = (((long) (i31 & 127)) << i30) | (jArr2[i29] & (~(j2 << i30)));
                                        jArr2[jArr2.length - 1] = (jArr2[i3] & j12) | Long.MIN_VALUE;
                                        i28++;
                                        j10 = j12;
                                    } else {
                                        long j13 = j10;
                                        int i34 = iB3 >> 3;
                                        long j14 = jArr2[i34];
                                        int i35 = (iB3 & 7) << 3;
                                        if (((j14 >> i35) & j2) == 128) {
                                            iArr = iArr2;
                                            jArr2[i34] = ((~(j2 << i35)) & j14) | (((long) (i31 & 127)) << i35);
                                            jArr2[i29] = (jArr2[i29] & (~(j2 << i30))) | (128 << i30);
                                            iArr[iB3] = iArr[i28];
                                            iArr[i28] = i3;
                                            objArr[iB3] = objArr[i28];
                                            objArr[i28] = null;
                                        } else {
                                            iArr = iArr2;
                                            jArr2[i34] = (((long) (i31 & 127)) << i35) | ((~(j2 << i35)) & j14);
                                            int i36 = iArr[iB3];
                                            iArr[iB3] = iArr[i28];
                                            iArr[i28] = i36;
                                            Object obj2 = objArr[iB3];
                                            objArr[iB3] = objArr[i28];
                                            objArr[i28] = obj2;
                                            i28--;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[i3] & j13) | Long.MIN_VALUE;
                                        i28++;
                                        j10 = j13;
                                        i25 = i25;
                                        i21 = i21;
                                        iArr2 = iArr;
                                    }
                                } else {
                                    i28++;
                                }
                            }
                            int i37 = this.d;
                            this.f = (i37 == 7 ? 6 : i37 - (i37 / 8)) - this.e;
                        }
                        iB = b(i7);
                    } else {
                        j = j5;
                        j3 = 128;
                    }
                    j2 = 255;
                    i2 = 1;
                    i3 = 0;
                    int i38 = this.d;
                    int i39 = i38 == 0 ? 6 : (i38 * 2) + 1;
                    long[] jArr3 = this.a;
                    int[] iArr3 = this.b;
                    Object[] objArr2 = this.c;
                    d(i39);
                    long[] jArr4 = this.a;
                    int[] iArr4 = this.b;
                    Object[] objArr3 = this.c;
                    int i40 = this.d;
                    int i41 = 0;
                    while (i41 < i38) {
                        if (((jArr3[i41 >> 3] >> ((i41 & 7) << 3)) & 255) < j3) {
                            int i42 = iArr3[i41];
                            int iHashCode3 = Integer.hashCode(i42) * i18;
                            int i43 = iHashCode3 ^ (iHashCode3 << 16);
                            int iB4 = b(i43 >>> 7);
                            long j15 = i43 & 127;
                            int i44 = iB4 >> 3;
                            int i45 = (iB4 & 7) << 3;
                            long j16 = (jArr4[i44] & (~(255 << i45))) | (j15 << i45);
                            jArr4[i44] = j16;
                            jArr4[(((iB4 - 7) & i40) + (i40 & 7)) >> 3] = j16;
                            iArr4[iB4] = i42;
                            objArr3[iB4] = objArr2[i41];
                        }
                        i41++;
                        i38 = i38;
                    }
                    iB = b(i7);
                }
                this.e++;
                int i46 = this.f;
                long[] jArr5 = this.a;
                int i47 = iB >> 3;
                long j17 = jArr5[i47];
                int i48 = (iB & 7) << 3;
                this.f = i46 - (((j17 >> i48) & j2) == j3 ? i2 : i3);
                int i49 = this.d;
                long j18 = (j17 & (~(j2 << i48))) | (j << i48);
                jArr5[i47] = j18;
                jArr5[(((iB - 7) & i49) + (i49 & 7)) >> 3] = j18;
                break;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
            i4 = i;
            i5 = i18;
        }
        this.b[iB] = i;
        this.c[iB] = obj;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        Object obj = objArr[i4];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i5);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return iHashCode;
                }
            }
            if (i == length) {
                return iHashCode;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a */
    /* JADX WARN: Code duplicated, block: B:24:0x006c */
    /* JADX WARN: Code duplicated, block: B:28:0x006f */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            sb.append(i6);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i2++;
                            if (i2 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
