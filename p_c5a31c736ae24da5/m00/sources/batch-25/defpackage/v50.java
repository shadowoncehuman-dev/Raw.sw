package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v50 implements q60, p60, Cloneable, ByteChannel {
    public hi6 x;
    public long y;

    @Override // defpackage.q60
    public final long A0() {
        int i;
        if (this.y == 0) {
            p70.p();
            return 0L;
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            hi6 hi6Var = this.x;
            hi6Var.getClass();
            byte[] bArr = hi6Var.a;
            int i3 = hi6Var.b;
            int i4 = hi6Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i2 != 0) {
                            break;
                        }
                        char[] cArr = to.b;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    v50 v50Var = new v50();
                    v50Var.H0(j);
                    v50Var.F0(b);
                    throw new NumberFormatException("Number too large: ".concat(v50Var.u0()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.x = hi6Var.a();
                pi6.a(hi6Var);
            } else {
                hi6Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.x != null);
        this.y -= (long) i2;
        return j;
    }

    public final long B(byte b, long j, long j2) {
        hi6 hi6Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.y + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.y;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (hi6Var = this.x) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                hi6Var = hi6Var.g;
                hi6Var.getClass();
                j4 -= (long) (hi6Var.c - hi6Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = hi6Var.a;
                int iMin = (int) Math.min(hi6Var.c, (((long) hi6Var.b) + j2) - j4);
                for (int i = (int) ((((long) hi6Var.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - hi6Var.b)) + j4;
                    }
                }
                j4 += (long) (hi6Var.c - hi6Var.b);
                hi6Var = hi6Var.f;
                hi6Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (hi6Var.c - hi6Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            hi6Var = hi6Var.f;
            hi6Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = hi6Var.a;
            int iMin2 = (int) Math.min(hi6Var.c, (((long) hi6Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) hi6Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - hi6Var.b)) + j3;
                }
            }
            j3 += (long) (hi6Var.c - hi6Var.b);
            hi6Var = hi6Var.f;
            hi6Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.q60
    public final void C0(v50 v50Var, long j) {
        long j2 = this.y;
        if (j2 >= j) {
            v50Var.write(this, j);
        } else {
            v50Var.write(this, j2);
            p70.p();
        }
    }

    @Override // defpackage.p60
    public final long D(at6 at6Var) {
        at6Var.getClass();
        long j = 0;
        while (true) {
            long j2 = at6Var.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public final hi6 D0(int i) {
        if (i < 1 || i > 8192) {
            p70.s("unexpected capacity");
            return null;
        }
        hi6 hi6Var = this.x;
        if (hi6Var == null) {
            hi6 hi6VarB = pi6.b();
            this.x = hi6VarB;
            hi6VarB.g = hi6VarB;
            hi6VarB.f = hi6VarB;
            return hi6VarB;
        }
        hi6 hi6Var2 = hi6Var.g;
        hi6Var2.getClass();
        if (hi6Var2.c + i <= 8192 && hi6Var2.e) {
            return hi6Var2;
        }
        hi6 hi6VarB2 = pi6.b();
        hi6Var2.b(hi6VarB2);
        return hi6VarB2;
    }

    @Override // defpackage.q60
    public final byte[] E() {
        return Z(this.y);
    }

    public final void E0(x80 x80Var) {
        x80Var.getClass();
        x80Var.l(this, x80Var.c());
    }

    @Override // defpackage.q60
    public final boolean F() {
        return this.y == 0;
    }

    public final void F0(int i) {
        hi6 hi6VarD0 = D0(1);
        byte[] bArr = hi6VarD0.a;
        int i2 = hi6VarD0.c;
        hi6VarD0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.y++;
    }

    public final void G0(long j) {
        boolean z;
        if (j == 0) {
            F0(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                L0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = g.a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > g.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        hi6 hi6VarD0 = D0(i);
        byte[] bArr2 = hi6VarD0.a;
        int i2 = hi6VarD0.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = g.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        hi6VarD0.c += i;
        this.y += (long) i;
    }

    @Override // defpackage.q60
    public final int H(gy4 gy4Var) {
        gy4Var.getClass();
        int iD = g.d(this, gy4Var, false);
        if (iD == -1) {
            return -1;
        }
        skip(gy4Var.x[iD].c());
        return iD;
    }

    public final void H0(long j) {
        if (j == 0) {
            F0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        hi6 hi6VarD0 = D0(i);
        byte[] bArr = hi6VarD0.a;
        int i2 = hi6VarD0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = g.a[(int) (15 & j)];
            j >>>= 4;
        }
        hi6VarD0.c += i;
        this.y += (long) i;
    }

    public final void I0(int i) {
        hi6 hi6VarD0 = D0(4);
        byte[] bArr = hi6VarD0.a;
        int i2 = hi6VarD0.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        hi6VarD0.c = i2 + 4;
        this.y += 4;
    }

    public final boolean J(long j, x80 x80Var, int i) {
        x80Var.getClass();
        if (i >= 0 && j >= 0 && ((long) i) + j <= this.y && i <= x80Var.c()) {
            return i == 0 || g.a(this, x80Var, j, j + 1, i) != -1;
        }
        return false;
    }

    public final void J0(int i) {
        hi6 hi6VarD0 = D0(2);
        byte[] bArr = hi6VarD0.a;
        int i2 = hi6VarD0.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        hi6VarD0.c = i2 + 2;
        this.y += 2;
    }

    public final s50 K(s50 s50Var) {
        s50Var.getClass();
        byte[] bArr = g.a;
        if (s50Var == vv.b) {
            s50Var = new s50();
        }
        if (s50Var.x != null) {
            a66.m("already attached to a buffer");
            return null;
        }
        s50Var.x = this;
        s50Var.y = true;
        return s50Var;
    }

    public final void K0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            p70.q(pa3.g(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            p70.q(bv0.f("endIndex < beginIndex: ", i2, i, " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sbL = d37.l("endIndex > string.length: ", i2, " > ");
            sbL.append(str.length());
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                hi6 hi6VarD0 = D0(1);
                byte[] bArr = hi6VarD0.a;
                int i3 = hi6VarD0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = hi6VarD0.c;
                int i6 = (i3 + i) - i5;
                hi6VarD0.c = i5 + i6;
                this.y += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    hi6 hi6VarD1 = D0(2);
                    byte[] bArr2 = hi6VarD1.a;
                    int i7 = hi6VarD1.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    hi6VarD1.c = i7 + 2;
                    this.y += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    hi6 hi6VarD2 = D0(3);
                    byte[] bArr3 = hi6VarD2.a;
                    int i8 = hi6VarD2.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    hi6VarD2.c = i8 + 3;
                    this.y += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        F0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        hi6 hi6VarD3 = D0(4);
                        byte[] bArr4 = hi6VarD3.a;
                        int i11 = hi6VarD3.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        hi6VarD3.c = i11 + 4;
                        this.y += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void L0(String str) {
        str.getClass();
        K0(0, str.length(), str);
    }

    public final void M0(int i) {
        if (i < 128) {
            F0(i);
            return;
        }
        if (i < 2048) {
            hi6 hi6VarD0 = D0(2);
            byte[] bArr = hi6VarD0.a;
            int i2 = hi6VarD0.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            hi6VarD0.c = i2 + 2;
            this.y += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            F0(63);
            return;
        }
        if (i < 65536) {
            hi6 hi6VarD1 = D0(3);
            byte[] bArr2 = hi6VarD1.a;
            int i3 = hi6VarD1.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            hi6VarD1.c = i3 + 3;
            this.y += 3;
            return;
        }
        if (i > 1114111) {
            p70.s("Unexpected code point: 0x".concat(vv.I(i)));
            return;
        }
        hi6 hi6VarD2 = D0(4);
        byte[] bArr3 = hi6VarD2.a;
        int i4 = hi6VarD2.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        hi6VarD2.c = i4 + 4;
        this.y += 4;
    }

    @Override // defpackage.q60
    public final String O(long j) throws EOFException {
        if (j < 0) {
            p70.q(dr0.g(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jB = B((byte) 10, 0L, j2);
        if (jB != -1) {
            return g.c(this, jB);
        }
        if (j2 < this.y && w(j2 - 1) == 13 && w(j2) == 10) {
            return g.c(this, j2);
        }
        v50 v50Var = new v50();
        q(v50Var, 0L, Math.min(32L, this.y));
        throw new EOFException("\\n not found: limit=" + Math.min(this.y, j) + " content=" + v50Var.t(v50Var.y).d() + (char) 8230);
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 T(String str) {
        L0(str);
        return this;
    }

    @Override // defpackage.q60
    public final long U(yq6 yq6Var) {
        long j = this.y;
        if (j > 0) {
            yq6Var.write(this, j);
        }
        return j;
    }

    @Override // defpackage.q60
    public final String W(Charset charset) {
        charset.getClass();
        return o0(this.y, charset);
    }

    public final byte[] Z(long j) {
        if (j < 0 || j > 2147483647L) {
            p70.q(dr0.g(j, "byteCount: "));
            return null;
        }
        if (this.y < j) {
            p70.p();
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 c0(long j) {
        H0(j);
        return this;
    }

    public final Object clone() {
        v50 v50Var = new v50();
        if (this.y == 0) {
            return v50Var;
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        hi6 hi6VarC = hi6Var.c();
        v50Var.x = hi6VarC;
        hi6VarC.g = hi6VarC;
        hi6VarC.f = hi6VarC;
        for (hi6 hi6Var2 = hi6Var.f; hi6Var2 != hi6Var; hi6Var2 = hi6Var2.f) {
            hi6 hi6Var3 = hi6VarC.g;
            hi6Var3.getClass();
            hi6Var2.getClass();
            hi6Var3.b(hi6Var2.c());
        }
        v50Var.y = this.y;
        return v50Var;
    }

    public final void e() {
        skip(this.y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v50)) {
            return false;
        }
        long j = this.y;
        v50 v50Var = (v50) obj;
        if (j != v50Var.y) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        hi6 hi6Var2 = v50Var.x;
        hi6Var2.getClass();
        int i = hi6Var.b;
        int i2 = hi6Var2.b;
        long j2 = 0;
        while (j2 < this.y) {
            long jMin = Math.min(hi6Var.c - i, hi6Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (hi6Var.a[i] != hi6Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == hi6Var.c) {
                hi6Var = hi6Var.f;
                hi6Var.getClass();
                i = hi6Var.b;
            }
            if (i2 == hi6Var2.c) {
                hi6Var2 = hi6Var2.f;
                hi6Var2.getClass();
                i2 = hi6Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.q60
    public final boolean f0(long j) {
        return this.y >= j;
    }

    public final int hashCode() {
        hi6 hi6Var = this.x;
        if (hi6Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = hi6Var.c;
            for (int i3 = hi6Var.b; i3 < i2; i3++) {
                i = (i * 31) + hi6Var.a[i3];
            }
            hi6Var = hi6Var.f;
            hi6Var.getClass();
        } while (hi6Var != this.x);
        return i;
    }

    @Override // defpackage.q60
    public final String i0() {
        return O(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final long m0() {
        long j;
        char c;
        int i;
        byte b;
        long j2 = 0;
        if (this.y == 0) {
            p70.p();
            return 0L;
        }
        long j3 = -7;
        long j4 = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        loop0: while (true) {
            hi6 hi6Var = this.x;
            hi6Var.getClass();
            byte[] bArr = hi6Var.a;
            int i3 = hi6Var.b;
            int i4 = hi6Var.c;
            while (true) {
                if (i3 >= i4) {
                    j = j2;
                    c = 0;
                    i = 1;
                    break;
                }
                c = 0;
                b = bArr[i3];
                i = 1;
                if (b >= 48 && b <= 57) {
                    int i5 = 48 - b;
                    if (j4 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j4 == -922337203685477580L && i5 < j3) {
                        break loop0;
                    }
                    j4 = (j4 * 10) + ((long) i5);
                } else {
                    j = j2;
                    if (b != 45 || i2 != 0) {
                        z2 = true;
                        break;
                    }
                    j3--;
                    z = true;
                }
                i3++;
                i2++;
                j2 = j;
            }
            if (i3 == i4) {
                this.x = hi6Var.a();
                pi6.a(hi6Var);
            } else {
                hi6Var.b = i3;
            }
            if (z2 || this.x == null) {
                long j5 = this.y - ((long) i2);
                this.y = j5;
                if (i2 >= (z ? 2 : i)) {
                    return z ? j4 : -j4;
                }
                if (j5 == j) {
                    p70.p();
                    return 0L;
                }
                StringBuilder sbO = pa3.o(z ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                byte bW = w(j);
                char[] cArr = to.b;
                char c2 = cArr[(bW >> 4) & 15];
                char c3 = cArr[bW & 15];
                char[] cArr2 = new char[2];
                cArr2[c] = c2;
                cArr2[i] = c3;
                sbO.append(new String(cArr2));
                throw new NumberFormatException(sbO.toString());
            }
            j2 = j;
        }
        v50 v50Var = new v50();
        v50Var.G0(j4);
        v50Var.F0(b);
        if (!z) {
            v50Var.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(v50Var.u0()));
    }

    @Override // defpackage.q60
    public final InputStream n() {
        return new t50(this, 0);
    }

    public final String o0(long j, Charset charset) {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            p70.q(dr0.g(j, "byteCount: "));
            return null;
        }
        if (this.y < j) {
            p70.p();
            return null;
        }
        if (j == 0) {
            return "";
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        int i = hi6Var.b;
        if (((long) i) + j > hi6Var.c) {
            return new String(Z(j), charset);
        }
        int i2 = (int) j;
        String str = new String(hi6Var.a, i, i2, charset);
        int i3 = hi6Var.b + i2;
        hi6Var.b = i3;
        this.y -= j;
        if (i3 == hi6Var.c) {
            this.x = hi6Var.a();
            pi6.a(hi6Var);
        }
        return str;
    }

    public final long p() {
        long j = this.y;
        if (j == 0) {
            return 0L;
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        hi6 hi6Var2 = hi6Var.g;
        hi6Var2.getClass();
        int i = hi6Var2.c;
        return (i >= 8192 || !hi6Var2.e) ? j : j - ((long) (i - hi6Var2.b));
    }

    @Override // defpackage.q60
    public final mv5 peek() {
        return new mv5(new y15(this));
    }

    public final void q(v50 v50Var, long j, long j2) {
        v50Var.getClass();
        long j3 = j;
        vv.g(this.y, j3, j2);
        if (j2 == 0) {
            return;
        }
        v50Var.y += j2;
        hi6 hi6Var = this.x;
        while (true) {
            hi6Var.getClass();
            long j4 = hi6Var.c - hi6Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            hi6Var = hi6Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            hi6Var.getClass();
            hi6 hi6VarC = hi6Var.c();
            int i = hi6VarC.b + ((int) j3);
            hi6VarC.b = i;
            hi6VarC.c = Math.min(i + ((int) j5), hi6VarC.c);
            hi6 hi6Var2 = v50Var.x;
            if (hi6Var2 == null) {
                hi6VarC.g = hi6VarC;
                hi6VarC.f = hi6VarC;
                v50Var.x = hi6VarC;
            } else {
                hi6 hi6Var3 = hi6Var2.g;
                hi6Var3.getClass();
                hi6Var3.b(hi6VarC);
            }
            j5 -= (long) (hi6VarC.c - hi6VarC.b);
            hi6Var = hi6Var.f;
            j3 = 0;
        }
    }

    @Override // defpackage.q60
    public final boolean r(long j, x80 x80Var) {
        x80Var.getClass();
        return J(j, x80Var, x80Var.c());
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        vv.g(bArr.length, i, i2);
        hi6 hi6Var = this.x;
        if (hi6Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, hi6Var.c - hi6Var.b);
        byte[] bArr2 = hi6Var.a;
        int i3 = hi6Var.b;
        zk.U(bArr2, bArr, i, i3, i3 + iMin);
        int i4 = hi6Var.b + iMin;
        hi6Var.b = i4;
        this.y -= (long) iMin;
        if (i4 == hi6Var.c) {
            this.x = hi6Var.a();
            pi6.a(hi6Var);
        }
        return iMin;
    }

    @Override // defpackage.q60
    public final byte readByte() {
        if (this.y == 0) {
            p70.p();
            return (byte) 0;
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        int i = hi6Var.b;
        int i2 = hi6Var.c;
        int i3 = i + 1;
        byte b = hi6Var.a[i];
        this.y--;
        if (i3 != i2) {
            hi6Var.b = i3;
            return b;
        }
        this.x = hi6Var.a();
        pi6.a(hi6Var);
        return b;
    }

    @Override // defpackage.q60
    public final void readFully(byte[] bArr) {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                p70.p();
                return;
            }
            i += i2;
        }
    }

    @Override // defpackage.q60
    public final int readInt() {
        if (this.y < 4) {
            p70.p();
            return 0;
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        int i = hi6Var.b;
        int i2 = hi6Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = hi6Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.y -= 4;
        if (i5 != i2) {
            hi6Var.b = i5;
            return i6;
        }
        this.x = hi6Var.a();
        pi6.a(hi6Var);
        return i6;
    }

    @Override // defpackage.q60
    public final long readLong() {
        if (this.y < 8) {
            p70.p();
            return 0L;
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        int i = hi6Var.b;
        int i2 = hi6Var.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = hi6Var.a;
        int i3 = i + 7;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (((long) bArr[i3]) & 255);
        this.y -= 8;
        if (i4 != i2) {
            hi6Var.b = i4;
            return j2;
        }
        this.x = hi6Var.a();
        pi6.a(hi6Var);
        return j2;
    }

    @Override // defpackage.q60
    public final short readShort() {
        if (this.y < 2) {
            p70.p();
            return (short) 0;
        }
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        int i = hi6Var.b;
        int i2 = hi6Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = hi6Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.y -= 2;
        if (i5 == i2) {
            this.x = hi6Var.a();
            pi6.a(hi6Var);
        } else {
            hi6Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 s0(x80 x80Var) {
        E0(x80Var);
        return this;
    }

    @Override // defpackage.q60
    public final void skip(long j) {
        while (j > 0) {
            hi6 hi6Var = this.x;
            if (hi6Var == null) {
                p70.p();
                return;
            }
            int iMin = (int) Math.min(j, hi6Var.c - hi6Var.b);
            long j2 = iMin;
            this.y -= j2;
            j -= j2;
            int i = hi6Var.b + iMin;
            hi6Var.b = i;
            if (i == hi6Var.c) {
                this.x = hi6Var.a();
                pi6.a(hi6Var);
            }
        }
    }

    @Override // defpackage.q60
    public final x80 t(long j) {
        if (j < 0 || j > 2147483647L) {
            p70.q(dr0.g(j, "byteCount: "));
            return null;
        }
        if (this.y < j) {
            p70.p();
            return null;
        }
        if (j < 4096) {
            return new x80(Z(j));
        }
        x80 x80VarX0 = x0((int) j);
        skip(j);
        return x80VarX0;
    }

    public final nb7 timeout() {
        return nb7.d;
    }

    public final String toString() {
        long j = this.y;
        if (j <= 2147483647L) {
            return x0((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.y).toString());
    }

    public final String u0() {
        return o0(this.y, qf0.a);
    }

    public final byte w(long j) {
        vv.g(this.y, j, 1L);
        hi6 hi6Var = this.x;
        hi6Var.getClass();
        long j2 = this.y;
        if (j2 - j < j) {
            while (j2 > j) {
                hi6Var = hi6Var.g;
                hi6Var.getClass();
                j2 -= (long) (hi6Var.c - hi6Var.b);
            }
            return hi6Var.a[(int) ((((long) hi6Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = hi6Var.c;
            int i2 = hi6Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return hi6Var.a[(int) ((((long) i2) + j) - j3)];
            }
            hi6Var = hi6Var.f;
            hi6Var.getClass();
            j3 = j4;
        }
    }

    @Override // defpackage.q60
    public final void w0(long j) {
        if (this.y >= j) {
            return;
        }
        p70.p();
    }

    public final void write(v50 v50Var, long j) {
        hi6 hi6VarB;
        v50Var.getClass();
        if (v50Var == this) {
            p70.s("source == this");
            return;
        }
        vv.g(v50Var.y, 0L, j);
        while (j > 0) {
            hi6 hi6Var = v50Var.x;
            hi6Var.getClass();
            int i = hi6Var.c;
            hi6 hi6Var2 = v50Var.x;
            hi6Var2.getClass();
            long j2 = i - hi6Var2.b;
            int i2 = 0;
            if (j < j2) {
                hi6 hi6Var3 = this.x;
                hi6 hi6Var4 = hi6Var3 != null ? hi6Var3.g : null;
                if (hi6Var4 != null && hi6Var4.e) {
                    if ((((long) hi6Var4.c) + j) - ((long) (hi6Var4.d ? 0 : hi6Var4.b)) <= 8192) {
                        hi6 hi6Var5 = v50Var.x;
                        hi6Var5.getClass();
                        hi6Var5.d(hi6Var4, (int) j);
                        v50Var.y -= j;
                        this.y += j;
                        return;
                    }
                }
                hi6 hi6Var6 = v50Var.x;
                hi6Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > hi6Var6.c - hi6Var6.b) {
                    p70.s("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    hi6VarB = hi6Var6.c();
                } else {
                    hi6VarB = pi6.b();
                    byte[] bArr = hi6Var6.a;
                    byte[] bArr2 = hi6VarB.a;
                    int i4 = hi6Var6.b;
                    zk.U(bArr, bArr2, 0, i4, i4 + i3);
                }
                hi6VarB.c = hi6VarB.b + i3;
                hi6Var6.b += i3;
                hi6 hi6Var7 = hi6Var6.g;
                hi6Var7.getClass();
                hi6Var7.b(hi6VarB);
                v50Var.x = hi6VarB;
            }
            hi6 hi6Var8 = v50Var.x;
            hi6Var8.getClass();
            long j3 = hi6Var8.c - hi6Var8.b;
            v50Var.x = hi6Var8.a();
            hi6 hi6Var9 = this.x;
            if (hi6Var9 == null) {
                this.x = hi6Var8;
                hi6Var8.g = hi6Var8;
                hi6Var8.f = hi6Var8;
            } else {
                hi6 hi6Var10 = hi6Var9.g;
                hi6Var10.getClass();
                hi6Var10.b(hi6Var8);
                hi6 hi6Var11 = hi6Var8.g;
                if (hi6Var11 == hi6Var8) {
                    a66.m("cannot compact");
                    return;
                }
                hi6Var11.getClass();
                if (hi6Var11.e) {
                    int i5 = hi6Var8.c - hi6Var8.b;
                    hi6 hi6Var12 = hi6Var8.g;
                    hi6Var12.getClass();
                    int i6 = 8192 - hi6Var12.c;
                    hi6 hi6Var13 = hi6Var8.g;
                    hi6Var13.getClass();
                    if (!hi6Var13.d) {
                        hi6 hi6Var14 = hi6Var8.g;
                        hi6Var14.getClass();
                        i2 = hi6Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        hi6 hi6Var15 = hi6Var8.g;
                        hi6Var15.getClass();
                        hi6Var8.d(hi6Var15, i5);
                        hi6Var8.a();
                        pi6.a(hi6Var8);
                    }
                }
            }
            v50Var.y -= j3;
            this.y += j3;
            j -= j3;
        }
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 writeByte(int i) {
        F0(i);
        return this;
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 writeInt(int i) {
        I0(i);
        return this;
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 writeShort(int i) {
        J0(i);
        return this;
    }

    public final x80 x0(int i) {
        if (i == 0) {
            return x80.A;
        }
        vv.g(this.y, 0L, i);
        hi6 hi6Var = this.x;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            hi6Var.getClass();
            int i5 = hi6Var.c;
            int i6 = hi6Var.b;
            if (i5 == i6) {
                p70.g("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            hi6Var = hi6Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        hi6 hi6Var2 = this.x;
        int i7 = 0;
        while (i2 < i) {
            hi6Var2.getClass();
            bArr[i7] = hi6Var2.a;
            i2 += hi6Var2.c - hi6Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = hi6Var2.b;
            hi6Var2.d = true;
            i7++;
            hi6Var2 = hi6Var2.f;
        }
        return new qi6(bArr, iArr);
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 y0(long j) {
        G0(j);
        return this;
    }

    @Override // defpackage.p60
    public final OutputStream z0() {
        return new u50(this, 0);
    }

    @Override // defpackage.p60
    public final p60 L() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    @Override // defpackage.q60
    public final v50 f() {
        return this;
    }

    @Override // defpackage.p60, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.q60
    public final v50 s() {
        return this;
    }

    @Override // defpackage.p60
    public final p60 v() {
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        hi6 hi6Var = this.x;
        if (hi6Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), hi6Var.c - hi6Var.b);
        byteBuffer.put(hi6Var.a, hi6Var.b, iMin);
        int i = hi6Var.b + iMin;
        hi6Var.b = i;
        this.y -= (long) iMin;
        if (i == hi6Var.c) {
            this.x = hi6Var.a();
            pi6.a(hi6Var);
        }
        return iMin;
    }

    public final long read(v50 v50Var, long j) {
        v50Var.getClass();
        if (j >= 0) {
            long j2 = this.y;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            v50Var.write(this, j);
            return j;
        }
        p70.q(dr0.g(j, "byteCount < 0: "));
        return 0L;
    }

    @Override // defpackage.p60
    public final /* bridge */ /* synthetic */ p60 write(byte[] bArr, int i, int i2) {
        m29write(bArr, i, i2);
        return this;
    }

    @Override // defpackage.p60
    public final p60 write(byte[] bArr) {
        bArr.getClass();
        m29write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            hi6 hi6VarD0 = D0(1);
            int iMin = Math.min(i, 8192 - hi6VarD0.c);
            byteBuffer.get(hi6VarD0.a, hi6VarD0.c, iMin);
            i -= iMin;
            hi6VarD0.c += iMin;
        }
        this.y += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m29write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        vv.g(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            hi6 hi6VarD0 = D0(1);
            int iMin = Math.min(i3 - i, 8192 - hi6VarD0.c);
            int i4 = i + iMin;
            zk.U(bArr, hi6VarD0.a, hi6VarD0.c, i, i4);
            hi6VarD0.c += iMin;
            i = i4;
        }
        this.y += j;
    }
}
