package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class es2 {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final long[] d;

    static {
        int[] iArr = new int[CppType.NULLABLE];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = "0123456789abcdef".charAt(i2 & 15) | ("0123456789abcdef".charAt(i2 >> 4) << '\b');
        }
        a = iArr;
        int[] iArr2 = new int[CppType.NULLABLE];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        b = iArr2;
        int[] iArr3 = new int[CppType.NULLABLE];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        c = iArr3;
        long[] jArr = new long[CppType.NULLABLE];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        d = jArr;
    }

    public static final int a(long j) {
        if (0 <= j && j <= 2147483647L) {
            return (int) j;
        }
        a2.i(ak7.a(j), "The resulting string length is too big: ");
        return 0;
    }

    public static final void b(int i, int i2, String str) {
        int i3 = i2 - i;
        if (i3 < 1) {
            h(str, i, i2, "at least", 1);
            throw null;
        }
        if (i3 > 16) {
            int i4 = (i3 + i) - 16;
            while (i < i4) {
                if (str.charAt(i) != '0') {
                    StringBuilder sbL = d37.l("Expected the hexadecimal digit '0' at index ", i, ", but was '");
                    sbL.append(str.charAt(i));
                    sbL.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(sbL.toString());
                }
                i++;
            }
        }
    }

    public static final int c(byte[] bArr, int i, int[] iArr, char[] cArr, int i2) {
        int i3 = iArr[bArr[i] & 255];
        cArr[i2] = (char) (i3 >> 8);
        cArr[i2 + 1] = (char) (i3 & BinaryTag.TAGGED);
        return i2 + 2;
    }

    public static long d(int i, int i2, String str) {
        hs2 hs2Var = hs2.d;
        hs2Var.getClass();
        g07.d(i, i2, str.length());
        if (hs2Var.c.a) {
            b(i, i2, str);
            return f(i, i2, str);
        }
        if (i2 - i <= 0) {
            throw new NumberFormatException("Expected a hexadecimal number with prefix \"\" and suffix \"\", but was ".concat(str.substring(i, i2)));
        }
        b(i, i2, str);
        return f(i, i2, str);
    }

    public static final byte e(int i, String str) {
        int[] iArr;
        int i2;
        int i3;
        char cCharAt = str.charAt(i);
        if ((cCharAt >>> '\b') != 0 || (i2 = (iArr = c)[cCharAt]) < 0) {
            g(i, str);
            throw null;
        }
        int i4 = i + 1;
        char cCharAt2 = str.charAt(i4);
        if ((cCharAt2 >>> '\b') == 0 && (i3 = iArr[cCharAt2]) >= 0) {
            return (byte) ((i2 << 4) | i3);
        }
        g(i4, str);
        throw null;
    }

    public static final long f(int i, int i2, String str) {
        long j = 0;
        while (i < i2) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') == 0) {
                long j3 = d[cCharAt];
                if (j3 >= 0) {
                    j = j2 | j3;
                    i++;
                    continue;
                }
            }
            g(i, str);
            throw null;
        }
        return j;
    }

    public static final void g(int i, String str) {
        StringBuilder sbL = d37.l("Expected a hexadecimal digit at index ", i, ", but was ");
        sbL.append(str.charAt(i));
        throw new NumberFormatException(sbL.toString());
    }

    public static final void h(String str, int i, int i2, String str2, int i3) {
        throw new NumberFormatException("Expected " + str2 + ' ' + i3 + " hexadecimal digits at index " + i + ", but was \"" + str.substring(i, i2) + "\" of length " + (i2 - i));
    }

    public static final int i(int i, String str, char[] cArr) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, str.length(), cArr, i);
            } else {
                cArr[i] = str.charAt(0);
            }
        }
        return str.length() + i;
    }

    public static String j(byte[] bArr) {
        hs2 hs2Var = hs2.d;
        hs2Var.getClass();
        int length = bArr.length;
        g07.d(0, length, bArr.length);
        if (length == 0) {
            return "";
        }
        int[] iArr = hs2Var.a ? b : a;
        fs2 fs2Var = hs2Var.b;
        if (fs2Var.a) {
            if (fs2Var.b) {
                char[] cArr = new char[a(((long) length) * 2)];
                int iC = 0;
                for (int i = 0; i < length; i++) {
                    iC = c(bArr, i, iArr, cArr, iC);
                }
                return new String(cArr);
            }
            if (length <= 0) {
                p70.s("Failed requirement.");
                return null;
            }
            char[] cArr2 = new char[a(((long) length) * 2)];
            int i2 = i(c(bArr, 0, iArr, cArr2, i(0, "", cArr2)), "", cArr2);
            for (int i3 = 1; i3 < length; i3++) {
                i2 = i(c(bArr, i3, iArr, cArr2, i(i(i2, "", cArr2), "", cArr2)), "", cArr2);
            }
            return new String(cArr2);
        }
        if (length <= 0) {
            p70.s("Failed requirement.");
            return null;
        }
        int i4 = (length - 1) / Integer.MAX_VALUE;
        int i5 = length % Integer.MAX_VALUE;
        if (i5 == 0) {
            i5 = Integer.MAX_VALUE;
        }
        int iA = a((2 * ((long) length)) + (((long) ((i5 - 1) / Integer.MAX_VALUE)) * 2) + ((long) i4));
        char[] cArr3 = new char[iA];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (i7 == Integer.MAX_VALUE) {
                cArr3[i6] = '\n';
                i8 = 0;
                i6++;
                i7 = 0;
            } else if (i8 == Integer.MAX_VALUE) {
                i6 = i(i6, "  ", cArr3);
                i8 = 0;
            }
            if (i8 != 0) {
                i6 = i(i6, "", cArr3);
            }
            i6 = i(c(bArr, i9, iArr, cArr3, i(i6, "", cArr3)), "", cArr3);
            i8++;
            i7++;
        }
        if (i6 == iA) {
            return new String(cArr3);
        }
        a66.m("Check failed.");
        return null;
    }

    public static final long k(long j, long j2, int i) {
        if (j <= 0 || j2 <= 0) {
            return 0L;
        }
        long j3 = i;
        return (j + j3) / (j2 + j3);
    }
}
