package defpackage;

import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class af3 extends se3 {
    public static final x80 I;
    public static final x80 J;
    public static final x80 K;
    public final mv5 C;
    public final v50 D;
    public int E;
    public long F;
    public int G;
    public String H;

    static {
        x80 x80Var = x80.A;
        I = pr2.j("'\\");
        J = pr2.j("\"\\");
        K = pr2.j("{}[]:, \n\t\r\f/\\;#=");
        pr2.j("\n\r");
        pr2.j("*/");
    }

    public af3(mv5 mv5Var) {
        this.y = new int[32];
        this.z = new String[32];
        this.A = new int[32];
        this.E = 0;
        this.C = mv5Var;
        this.D = mv5Var.y;
        q(6);
    }

    @Override // defpackage.se3
    public final void B() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK == 14) {
            long jI = this.C.i(K);
            v50 v50Var = this.D;
            if (jI == -1) {
                jI = v50Var.y;
            }
            v50Var.skip(jI);
        } else if (iK == 13) {
            D0(J);
        } else if (iK == 12) {
            D0(I);
        } else if (iK != 15) {
            p70.k(pa3.p(p()), e(), "Expected a name but was ");
            return;
        }
        this.E = 0;
        this.z[this.x - 1] = "null";
    }

    public final void D0(x80 x80Var) throws ud3, EOFException {
        while (true) {
            long jI = this.C.i(x80Var);
            if (jI == -1) {
                G("Unterminated string");
                throw null;
            }
            v50 v50Var = this.D;
            if (v50Var.w(jI) != 92) {
                v50Var.skip(jI + 1);
                return;
            } else {
                v50Var.skip(jI + 1);
                x0();
            }
        }
    }

    public final void J() throws ud3 {
        G("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:162:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:167:0x01ee */
    /* JADX WARN: Code duplicated, block: B:172:0x01fa */
    /* JADX WARN: Code duplicated, block: B:173:0x01fb */
    /* JADX WARN: Code duplicated, block: B:175:0x0207 */
    /* JADX WARN: Code duplicated, block: B:177:0x020d */
    /* JADX WARN: Code duplicated, block: B:230:0x0160 */
    /* JADX WARN: Code duplicated, block: B:231:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:87:0x011f */
    /* JADX WARN: Code duplicated, block: B:88:0x0120 */
    /* JADX WARN: Code duplicated, block: B:92:0x0132 */
    /* JADX WARN: Code duplicated, block: B:94:0x013b */
    public final int K() throws ud3, EOFException {
        int i;
        String str;
        String str2;
        long j;
        char cW;
        int i2;
        int i3;
        int i4;
        int i5;
        byte bW;
        int i6;
        int[] iArr = this.y;
        int i7 = this.x - 1;
        int i8 = iArr[i7];
        int i9 = 0;
        v50 v50Var = this.D;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else if (i8 == 2) {
            int iO0 = o0(true);
            v50Var.readByte();
            if (iO0 != 44) {
                if (iO0 == 59) {
                    J();
                    throw null;
                }
                if (iO0 == 93) {
                    this.E = 4;
                    return 4;
                }
                G("Unterminated array");
                throw null;
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7] = 4;
                if (i8 == 5) {
                    int iO1 = o0(true);
                    v50Var.readByte();
                    if (iO1 != 44) {
                        if (iO1 == 59) {
                            J();
                            throw null;
                        }
                        if (iO1 == 125) {
                            this.E = 2;
                            return 2;
                        }
                        G("Unterminated object");
                        throw null;
                    }
                }
                int iO2 = o0(true);
                if (iO2 == 34) {
                    v50Var.readByte();
                    this.E = 13;
                    return 13;
                }
                if (iO2 == 39) {
                    v50Var.readByte();
                    J();
                    throw null;
                }
                if (iO2 != 125) {
                    J();
                    throw null;
                }
                if (i8 == 5) {
                    G("Expected name");
                    throw null;
                }
                v50Var.readByte();
                this.E = 2;
                return 2;
            }
            if (i8 == 4) {
                iArr[i7] = 5;
                int iO3 = o0(true);
                v50Var.readByte();
                if (iO3 != 58) {
                    if (iO3 != 61) {
                        G("Expected ':'");
                        throw null;
                    }
                    J();
                    throw null;
                }
            } else if (i8 == 6) {
                iArr[i7] = 7;
            } else {
                if (i8 == 7) {
                    if (o0(false) == -1) {
                        this.E = 18;
                        return 18;
                    }
                    J();
                    throw null;
                }
                if (i8 == 8) {
                    a66.m("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iO4 = o0(true);
        if (iO4 == 34) {
            v50Var.readByte();
            this.E = 9;
            return 9;
        }
        if (iO4 == 39) {
            J();
            throw null;
        }
        if (iO4 != 44 && iO4 != 59) {
            if (iO4 == 91) {
                v50Var.readByte();
                this.E = 3;
                return 3;
            }
            if (iO4 != 93) {
                if (iO4 == 123) {
                    v50Var.readByte();
                    this.E = 1;
                    return 1;
                }
                byte bW2 = v50Var.w(0L);
                mv5 mv5Var = this.C;
                if (bW2 == 116 || bW2 == 84) {
                    i = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bW2 != 102 && bW2 != 70) {
                        if (bW2 == 110 || bW2 == 78) {
                            i = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j = 0;
                            i = 0;
                            i9 = 0;
                        }
                        if (i != 0) {
                            return i;
                        }
                        int i10 = 1;
                        i2 = i9;
                        i3 = i2;
                        int i11 = i3;
                        long j2 = j;
                        while (true) {
                            i4 = i3 + 1;
                            if (mv5Var.f0(i4)) {
                                bW = v50Var.w(i3);
                                if (bW != 43) {
                                    if (bW != 69 || bW == 101) {
                                        i6 = 6;
                                        if (i2 != 2 || i2 == 4) {
                                            i2 = 5;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    } else if (bW == 45) {
                                        i6 = 6;
                                        if (i2 == 0) {
                                            i2 = 1;
                                            i11 = 1;
                                        } else {
                                            if (i2 != 5) {
                                                i5 = i9;
                                            }
                                            i2 = i6;
                                        }
                                        i3 = i4;
                                    } else if (bW != 46) {
                                        if (bW >= 48 && bW <= 57) {
                                            if (i2 == 1 || i2 == 0) {
                                                i6 = 6;
                                                j2 = -(bW - 48);
                                                i2 = 2;
                                            } else {
                                                if (i2 == 2) {
                                                    if (j2 != j) {
                                                        long j3 = (10 * j2) - ((long) (bW - 48));
                                                        i10 &= (j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2)) ? 1 : i9;
                                                        j2 = j3;
                                                    }
                                                } else if (i2 == 3) {
                                                    i2 = 4;
                                                } else {
                                                    i6 = 6;
                                                    if (i2 == 5 || i2 == 6) {
                                                        i2 = 7;
                                                    }
                                                }
                                                i6 = 6;
                                                i3 = i4;
                                            }
                                            i3 = i4;
                                        } else if (!m0(bW)) {
                                        }
                                        i5 = i9;
                                    } else {
                                        i6 = 6;
                                        if (i2 == 2) {
                                            i2 = 3;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    }
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (m0(v50Var.w(j))) {
                                        J();
                                        throw null;
                                    }
                                    G("Expected value");
                                    throw null;
                                }
                                i6 = 6;
                                if (i2 != 5) {
                                    i5 = i9;
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (m0(v50Var.w(j))) {
                                        G("Expected value");
                                        throw null;
                                    }
                                    J();
                                    throw null;
                                }
                                i2 = i6;
                                i3 = i4;
                            }
                            if (i2 != 2 && i10 != 0 && ((j2 != Long.MIN_VALUE || i11 != 0) && (j2 != j || i11 == 0))) {
                                if (i11 == 0) {
                                    j2 = -j2;
                                }
                                this.F = j2;
                                v50Var.skip(i3);
                                i5 = 16;
                                this.E = 16;
                            } else if (i2 != 2 || i2 == 4 || i2 == 7) {
                                this.G = i3;
                                i5 = 17;
                                this.E = 17;
                            } else {
                                i5 = i9;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (m0(v50Var.w(j))) {
                                G("Expected value");
                                throw null;
                            }
                            J();
                            throw null;
                        }
                    }
                    i = 6;
                    str2 = "false";
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i12 = 1;
                while (true) {
                    if (i12 >= length) {
                        if (!mv5Var.f0(length + 1) || !m0(v50Var.w(length))) {
                            v50Var.skip(length);
                            this.E = i;
                            break;
                        }
                    } else {
                        int i13 = i12 + 1;
                        if (mv5Var.f0(i13) && ((cW = v50Var.w(i12)) == str2.charAt(i12) || cW == str.charAt(i12))) {
                            i12 = i13;
                        }
                    }
                    i = 0;
                    break;
                }
                if (i != 0) {
                    return i;
                }
                int i14 = 1;
                i2 = i9;
                i3 = i2;
                int i15 = i3;
                long j4 = j;
                while (true) {
                    i4 = i3 + 1;
                    if (mv5Var.f0(i4)) {
                        bW = v50Var.w(i3);
                        if (bW != 43) {
                            if (bW != 69) {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            } else {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (m0(v50Var.w(j))) {
                                G("Expected value");
                                throw null;
                            }
                            J();
                            throw null;
                        }
                        i6 = 6;
                        if (i2 != 5) {
                            i5 = i9;
                            if (i5 != 0) {
                                return i5;
                            }
                            if (m0(v50Var.w(j))) {
                                G("Expected value");
                                throw null;
                            }
                            J();
                            throw null;
                        }
                        i2 = i6;
                        i3 = i4;
                    }
                    if (i2 != 2) {
                        if (i2 != 2) {
                        }
                        this.G = i3;
                        i5 = 17;
                        this.E = 17;
                    } else {
                        if (i2 != 2) {
                        }
                        this.G = i3;
                        i5 = 17;
                        this.E = 17;
                    }
                    if (i5 != 0) {
                        return i5;
                    }
                    if (m0(v50Var.w(j))) {
                        G("Expected value");
                        throw null;
                    }
                    J();
                    throw null;
                }
            }
            if (i8 == 1) {
                v50Var.readByte();
                this.E = 4;
                return 4;
            }
        }
        if (i8 == 1 || i8 == 2) {
            J();
            throw null;
        }
        G("Unexpected value");
        throw null;
    }

    public final String S() throws ud3, EOFException {
        String strQ0;
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK == 14) {
            strQ0 = u0();
        } else if (iK == 13) {
            strQ0 = q0(J);
        } else if (iK == 12) {
            strQ0 = q0(I);
        } else {
            if (iK != 15) {
                p70.k(pa3.p(p()), e(), "Expected a name but was ");
                return null;
            }
            strQ0 = this.H;
        }
        this.E = 0;
        this.z[this.x - 1] = strQ0;
        return strQ0;
    }

    public final int Z(String str, s58 s58Var) {
        int length = ((String[]) s58Var.y).length;
        for (int i = 0; i < length; i++) {
            if (str.equals(((String[]) s58Var.y)[i])) {
                this.E = 0;
                this.z[this.x - 1] = str;
                return i;
            }
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.E = 0;
        this.y[0] = 8;
        this.x = 1;
        this.D.e();
        this.C.close();
    }

    @Override // defpackage.se3
    public final boolean hasNext() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        return (iK == 2 || iK == 4 || iK == 18) ? false : true;
    }

    @Override // defpackage.se3
    public final boolean i() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK == 5) {
            this.E = 0;
            int[] iArr = this.A;
            int i = this.x - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iK != 6) {
            p70.k(pa3.p(p()), e(), "Expected a boolean but was ");
            return false;
        }
        this.E = 0;
        int[] iArr2 = this.A;
        int i2 = this.x - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    @Override // defpackage.se3
    public final void j() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK != 2) {
            p70.k(pa3.p(p()), e(), "Expected END_OBJECT but was ");
            return;
        }
        int i = this.x;
        int i2 = i - 1;
        this.x = i2;
        this.z[i2] = null;
        int[] iArr = this.A;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.E = 0;
    }

    @Override // defpackage.se3
    public final void l() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK != 1) {
            p70.k(pa3.p(p()), e(), "Expected BEGIN_OBJECT but was ");
        } else {
            q(3);
            this.E = 0;
        }
    }

    public final boolean m0(int i) throws ud3 {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        J();
        throw null;
    }

    @Override // defpackage.se3
    public final void n0() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK != 4) {
            p70.k(pa3.p(p()), e(), "Expected END_ARRAY but was ");
            return;
        }
        int i = this.x;
        this.x = i - 1;
        int[] iArr = this.A;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.E = 0;
    }

    @Override // defpackage.se3
    public final double nextDouble() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK == 16) {
            this.E = 0;
            int[] iArr = this.A;
            int i = this.x - 1;
            iArr[i] = iArr[i] + 1;
            return this.F;
        }
        if (iK == 17) {
            long j = this.G;
            v50 v50Var = this.D;
            v50Var.getClass();
            this.H = v50Var.o0(j, qf0.a);
        } else if (iK == 9) {
            this.H = q0(J);
        } else if (iK == 8) {
            this.H = q0(I);
        } else if (iK == 10) {
            this.H = u0();
        } else if (iK != 11) {
            p70.k(pa3.p(p()), e(), "Expected a double but was ");
            return 0.0d;
        }
        this.E = 11;
        try {
            double d = Double.parseDouble(this.H);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new ud3("JSON forbids NaN and infinities: " + d + " at path " + e());
            }
            this.H = null;
            this.E = 0;
            int[] iArr2 = this.A;
            int i2 = this.x - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            p70.k(this.H, e(), "Expected a double but was ");
            return 0.0d;
        }
    }

    @Override // defpackage.se3
    public final int nextInt() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK == 16) {
            long j = this.F;
            int i = (int) j;
            if (j == i) {
                this.E = 0;
                int[] iArr = this.A;
                int i2 = this.x - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new hd3("Expected an int but was " + this.F + " at path " + e());
        }
        if (iK == 17) {
            long j2 = this.G;
            v50 v50Var = this.D;
            v50Var.getClass();
            this.H = v50Var.o0(j2, qf0.a);
        } else if (iK == 9 || iK == 8) {
            String strQ0 = iK == 9 ? q0(J) : q0(I);
            this.H = strQ0;
            try {
                int i3 = Integer.parseInt(strQ0);
                this.E = 0;
                int[] iArr2 = this.A;
                int i4 = this.x - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iK != 11) {
            p70.k(pa3.p(p()), e(), "Expected an int but was ");
            return 0;
        }
        this.E = 11;
        try {
            double d = Double.parseDouble(this.H);
            int i5 = (int) d;
            if (i5 != d) {
                p70.k(this.H, e(), "Expected an int but was ");
                return 0;
            }
            this.H = null;
            this.E = 0;
            int[] iArr3 = this.A;
            int i6 = this.x - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            p70.k(this.H, e(), "Expected an int but was ");
            return 0;
        }
    }

    @Override // defpackage.se3
    public final String nextString() throws ud3, EOFException {
        String strO0;
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK == 10) {
            strO0 = u0();
        } else if (iK == 9) {
            strO0 = q0(J);
        } else if (iK == 8) {
            strO0 = q0(I);
        } else if (iK == 11) {
            strO0 = this.H;
            this.H = null;
        } else if (iK == 16) {
            strO0 = Long.toString(this.F);
        } else {
            if (iK != 17) {
                p70.k(pa3.p(p()), e(), "Expected a string but was ");
                return null;
            }
            long j = this.G;
            v50 v50Var = this.D;
            v50Var.getClass();
            strO0 = v50Var.o0(j, qf0.a);
        }
        this.E = 0;
        int[] iArr = this.A;
        int i = this.x - 1;
        iArr[i] = iArr[i] + 1;
        return strO0;
    }

    public final int o0(boolean z) throws ud3, EOFException {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            mv5 mv5Var = this.C;
            if (!mv5Var.f0(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i;
            v50 v50Var = this.D;
            byte bW = v50Var.w(j);
            if (bW != 10 && bW != 32 && bW != 13 && bW != 9) {
                v50Var.skip(j);
                if (bW == 47) {
                    if (mv5Var.f0(2L)) {
                        J();
                        throw null;
                    }
                } else if (bW == 35) {
                    J();
                    throw null;
                }
                return bW;
            }
            i = i2;
        }
    }

    @Override // defpackage.se3
    public final int p() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        switch (iK) {
            case 1:
                return 3;
            case 2:
                return 4;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
            case 15:
                return 5;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final String q0(x80 x80Var) throws ud3 {
        StringBuilder sb = null;
        while (true) {
            long jI = this.C.i(x80Var);
            if (jI == -1) {
                G("Unterminated string");
                throw null;
            }
            v50 v50Var = this.D;
            if (v50Var.w(jI) != 92) {
                if (sb == null) {
                    String strO0 = v50Var.o0(jI, qf0.a);
                    v50Var.readByte();
                    return strO0;
                }
                sb.append(v50Var.o0(jI, qf0.a));
                v50Var.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(v50Var.o0(jI, qf0.a));
            v50Var.readByte();
            sb.append(x0());
        }
    }

    @Override // defpackage.se3
    public final void t0() throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK != 3) {
            p70.k(pa3.p(p()), e(), "Expected BEGIN_ARRAY but was ");
            return;
        }
        q(1);
        this.A[this.x - 1] = 0;
        this.E = 0;
    }

    public final String toString() {
        return "JsonReader(" + this.C + ")";
    }

    public final String u0() {
        long jI = this.C.i(K);
        v50 v50Var = this.D;
        if (jI == -1) {
            return v50Var.u0();
        }
        v50Var.getClass();
        return v50Var.o0(jI, qf0.a);
    }

    @Override // defpackage.se3
    public final int w(s58 s58Var) throws ud3, EOFException {
        int iK = this.E;
        if (iK == 0) {
            iK = K();
        }
        if (iK < 12 || iK > 15) {
            return -1;
        }
        if (iK == 15) {
            return Z(this.H, s58Var);
        }
        int iH = this.C.H((gy4) s58Var.z);
        if (iH != -1) {
            this.E = 0;
            this.z[this.x - 1] = ((String[]) s58Var.y)[iH];
            return iH;
        }
        String str = this.z[this.x - 1];
        String strS = S();
        int iZ = Z(strS, s58Var);
        if (iZ == -1) {
            this.E = 15;
            this.H = strS;
            this.z[this.x - 1] = str;
        }
        return iZ;
    }

    @Override // defpackage.se3
    public final void x() throws ud3, EOFException {
        int i = 0;
        do {
            int iK = this.E;
            if (iK == 0) {
                iK = K();
            }
            if (iK == 3) {
                q(1);
            } else {
                if (iK == 1) {
                    q(3);
                } else if (iK == 4) {
                    i--;
                    if (i < 0) {
                        p70.k(pa3.p(p()), e(), "Expected a value but was ");
                        return;
                    }
                    this.x--;
                } else if (iK == 2) {
                    i--;
                    if (i < 0) {
                        p70.k(pa3.p(p()), e(), "Expected a value but was ");
                        return;
                    }
                    this.x--;
                } else {
                    v50 v50Var = this.D;
                    if (iK == 14 || iK == 10) {
                        long jI = this.C.i(K);
                        if (jI == -1) {
                            jI = v50Var.y;
                        }
                        v50Var.skip(jI);
                    } else if (iK == 9 || iK == 13) {
                        D0(J);
                    } else if (iK == 8 || iK == 12) {
                        D0(I);
                    } else if (iK == 17) {
                        v50Var.skip(this.G);
                    } else if (iK == 18) {
                        p70.k(pa3.p(p()), e(), "Expected a value but was ");
                        return;
                    }
                }
                this.E = 0;
            }
            i++;
            this.E = 0;
        } while (i != 0);
        int[] iArr = this.A;
        int i2 = this.x - 1;
        iArr[i2] = iArr[i2] + 1;
        this.z[i2] = "null";
    }

    public final char x0() throws ud3, EOFException {
        int i;
        mv5 mv5Var = this.C;
        if (!mv5Var.f0(1L)) {
            G("Unterminated escape sequence");
            throw null;
        }
        v50 v50Var = this.D;
        byte b = v50Var.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            G("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!mv5Var.f0(4L)) {
            throw new EOFException("Unterminated escape sequence at path ".concat(e()));
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bW = v50Var.w(i2);
            char c2 = (char) (c << 4);
            if (bW >= 48 && bW <= 57) {
                i = bW - 48;
            } else if (bW >= 97 && bW <= 102) {
                i = bW - 87;
            } else {
                if (bW < 65 || bW > 70) {
                    G("\\u".concat(v50Var.o0(4L, qf0.a)));
                    throw null;
                }
                i = bW - 55;
            }
            c = (char) (i + c2);
        }
        v50Var.skip(4L);
        return c;
    }
}
