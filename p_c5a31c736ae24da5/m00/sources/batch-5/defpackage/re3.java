package defpackage;

import io.sentry.a2;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class re3 implements Closeable {
    public long F;
    public int G;
    public String H;
    public int[] I;
    public String[] K;
    public int[] L;
    public final Reader x;
    public boolean y = false;
    public final char[] z = new char[1024];
    public int A = 0;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public int E = 0;
    public int J = 1;

    static {
        vo4.L = new vo4(27);
    }

    public re3(Reader reader) {
        int[] iArr = new int[32];
        this.I = iArr;
        iArr[0] = 6;
        this.K = new String[32];
        this.L = new int[32];
        this.x = reader;
    }

    public final String B() {
        StringBuilder sbN = dr0.n(this.C + 1, " at line ", (this.A - this.D) + 1, " column ", " path ");
        sbN.append(q(false));
        return sbN.toString();
    }

    public final void D0() {
        char c;
        do {
            if (this.A >= this.B && !p(1)) {
                return;
            }
            int i = this.A;
            int i2 = i + 1;
            this.A = i2;
            c = this.z[i];
            if (c == '\n') {
                this.C++;
                this.D = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void E0() throws v04 {
        do {
            int i = 0;
            while (true) {
                int i2 = this.A + i;
                if (i2 < this.B) {
                    char c = this.z[i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        e();
                    }
                    this.A += i;
                    return;
                }
                this.A = i2;
            }
        } while (p(1));
    }

    public final void F0(String str) throws v04 {
        throw new v04(str.concat(B()));
    }

    public final boolean G() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i == 5) {
            this.E = 0;
            int[] iArr = this.L;
            int i2 = this.J - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (i != 6) {
            a66.n(pa3.q(o0()), B(), "Expected a boolean but was ");
            return false;
        }
        this.E = 0;
        int[] iArr2 = this.L;
        int i3 = this.J - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    public final int J(boolean z) throws IOException {
        int i = this.A;
        int i2 = this.B;
        while (true) {
            if (i == i2) {
                this.A = i;
                if (!p(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(B()));
                    }
                    return -1;
                }
                i = this.A;
                i2 = this.B;
            }
            int i3 = i + 1;
            char[] cArr = this.z;
            char c = cArr[i];
            if (c == '\n') {
                this.C++;
                this.D = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.A = i3;
                    if (i3 == i2) {
                        this.A = i;
                        boolean zP = p(2);
                        this.A++;
                        if (!zP) {
                        }
                        return c;
                    }
                    e();
                    int i4 = this.A;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.A = i4 + 1;
                        while (true) {
                            if (this.A + 2 > this.B && !p(2)) {
                                F0("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.A;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    int i7 = this.A;
                                    if (i6 >= 2) {
                                        i = i7 + 2;
                                        i2 = this.B;
                                        break;
                                    }
                                    if (cArr[i7 + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.C++;
                                this.D = i5 + 1;
                            }
                            this.A++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.A = i4 + 1;
                        D0();
                        i = this.A;
                        i2 = this.B;
                    }
                } else {
                    if (c != '#') {
                        this.A = i3;
                        return c;
                    }
                    this.A = i3;
                    e();
                    D0();
                    i = this.A;
                    i2 = this.B;
                }
            }
            i = i3;
        }
    }

    public final void K() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i != 7) {
            a66.n(pa3.q(o0()), B(), "Expected null but was ");
            return;
        }
        this.E = 0;
        int[] iArr = this.L;
        int i2 = this.J - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public final String S() throws IOException {
        String strZ;
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i == 14) {
            strZ = m0();
        } else if (i == 12) {
            strZ = Z('\'');
        } else {
            if (i != 13) {
                a66.n(pa3.q(o0()), B(), "Expected a name but was ");
                return null;
            }
            strZ = Z('\"');
        }
        this.E = 0;
        this.K[this.J - 1] = strZ;
        return strZ;
    }

    public final String Z(char c) throws v04 {
        int i;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i2 = this.A;
            int i3 = this.B;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    cArr = this.z;
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.A = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.A = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 * 2, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(u0());
                            i2 = this.A;
                            i3 = this.B;
                        } else {
                            if (c2 == '\n') {
                                this.C++;
                                this.D = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.A = i2;
        } while (p(1));
        F0("Unterminated string");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.E = 0;
        this.I[0] = 8;
        this.J = 1;
        this.x.close();
    }

    public final void e() throws v04 {
        if (this.y) {
            return;
        }
        F0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final boolean hasNext() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        return (i == 2 || i == 4 || i == 17) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x017b */
    /* JADX WARN: Code duplicated, block: B:116:0x017c */
    /* JADX WARN: Code duplicated, block: B:119:0x018d */
    /* JADX WARN: Code duplicated, block: B:122:0x0193 */
    /* JADX WARN: Code duplicated, block: B:126:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:127:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:129:0x01ac */
    /* JADX WARN: Code duplicated, block: B:131:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:172:0x021e */
    /* JADX WARN: Code duplicated, block: B:173:0x0220 */
    /* JADX WARN: Code duplicated, block: B:186:0x0243 */
    /* JADX WARN: Code duplicated, block: B:187:0x0245 */
    /* JADX WARN: Code duplicated, block: B:200:0x0261 */
    /* JADX WARN: Code duplicated, block: B:202:0x0264 */
    /* JADX WARN: Code duplicated, block: B:205:0x0269 */
    /* JADX WARN: Code duplicated, block: B:209:0x0275 */
    /* JADX WARN: Code duplicated, block: B:210:0x0276 */
    /* JADX WARN: Code duplicated, block: B:212:0x0280 */
    /* JADX WARN: Code duplicated, block: B:214:0x0288 */
    /* JADX WARN: Code duplicated, block: B:276:0x0190 */
    /* JADX WARN: Code duplicated, block: B:277:0x0190 */
    /* JADX WARN: Code duplicated, block: B:278:0x019b */
    public final int i() throws IOException {
        int iJ;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        char c;
        int i4;
        int i5;
        boolean z;
        int i6;
        char c2;
        char c3;
        int i7;
        char c4;
        int[] iArr = this.I;
        boolean z2 = true;
        int i8 = this.J - 1;
        int i9 = iArr[i8];
        char[] cArr = this.z;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iJ2 = J(true);
            if (iJ2 != 44) {
                if (iJ2 != 59) {
                    if (iJ2 == 93) {
                        this.E = 4;
                        return 4;
                    }
                    F0("Unterminated array");
                    throw null;
                }
                e();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iJ = J(true)) != 44) {
                    if (iJ != 59) {
                        if (iJ == 125) {
                            this.E = 2;
                            return 2;
                        }
                        F0("Unterminated object");
                        throw null;
                    }
                    e();
                }
                int iJ3 = J(true);
                if (iJ3 == 34) {
                    this.E = 13;
                    return 13;
                }
                if (iJ3 == 39) {
                    e();
                    this.E = 12;
                    return 12;
                }
                if (iJ3 == 125) {
                    if (i9 != 5) {
                        this.E = 2;
                        return 2;
                    }
                    F0("Expected name");
                    throw null;
                }
                e();
                this.A--;
                if (w((char) iJ3)) {
                    this.E = 14;
                    return 14;
                }
                F0("Expected name");
                throw null;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iJ4 = J(true);
                if (iJ4 != 58) {
                    if (iJ4 != 61) {
                        F0("Expected ':'");
                        throw null;
                    }
                    e();
                    if (this.A < this.B || p(1)) {
                        int i10 = this.A;
                        if (cArr[i10] == '>') {
                            this.A = i10 + 1;
                        }
                    }
                }
            } else if (i9 == 6) {
                if (this.y) {
                    J(true);
                    int i11 = this.A;
                    this.A = i11 - 1;
                    if (i11 + 4 <= this.B || p(5)) {
                        int i12 = this.A;
                        if (cArr[i12] == ')' && cArr[i12 + 1] == ']' && cArr[i12 + 2] == '}' && cArr[i12 + 3] == '\'' && cArr[i12 + 4] == '\n') {
                            this.A = i12 + 5;
                        }
                    }
                }
                this.I[this.J - 1] = 7;
            } else if (i9 == 7) {
                if (J(false) == -1) {
                    this.E = 17;
                    return 17;
                }
                e();
                this.A--;
            } else if (i9 == 8) {
                a66.m("JsonReader is closed");
                return 0;
            }
        }
        int iJ5 = J(true);
        if (iJ5 == 34) {
            this.E = 9;
            return 9;
        }
        if (iJ5 == 39) {
            e();
            this.E = 8;
            return 8;
        }
        if (iJ5 == 44 || iJ5 == 59) {
            i = 1;
        } else {
            if (iJ5 == 91) {
                this.E = 3;
                return 3;
            }
            if (iJ5 != 93) {
                if (iJ5 == 123) {
                    this.E = 1;
                    return 1;
                }
                int i13 = this.A - 1;
                this.A = i13;
                char c5 = cArr[i13];
                if (c5 == 't' || c5 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i2 = 5;
                } else {
                    if (c5 != 'f' && c5 != 'F') {
                        if (c5 != 'n' && c5 != 'N') {
                            i3 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        i2 = 7;
                        if (i3 != 0) {
                            return i3;
                        }
                        i4 = this.A;
                        i5 = this.B;
                        z = true;
                        i6 = 0;
                        long j = 0;
                        boolean z3 = false;
                        c2 = 0;
                        while (true) {
                            if (i4 + i6 != i5) {
                                c3 = cArr[i4 + i6];
                                if (c3 != '+') {
                                    if (c3 != 'E' || c3 == 'e') {
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        }
                                    } else if (c3 == '-') {
                                        if (c2 == 0) {
                                            z3 = true;
                                            c2 = 1;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = 6;
                                        }
                                        i6++;
                                        z2 = true;
                                    } else if (c3 != '.') {
                                        if (c3 >= '0' && c3 <= '9') {
                                            if (c2 == (z2 ? 1 : 0) || c2 == 0) {
                                                j = -(c3 - '0');
                                                c2 = 2;
                                            } else if (c2 != 2) {
                                                long j2 = j;
                                                if (c2 == 3) {
                                                    j = j2;
                                                    c2 = 4;
                                                } else if (c2 == 5 || c2 == 6) {
                                                    j = j2;
                                                    c2 = 7;
                                                } else {
                                                    j = j2;
                                                }
                                            } else if (j != 0) {
                                                long j3 = j;
                                                long j4 = (10 * j) - ((long) (c3 - '0'));
                                                z &= j3 > -922337203685477580L || (j3 == -922337203685477580L && j4 < j3);
                                                j = j4;
                                            }
                                            i6++;
                                            z2 = true;
                                        } else if (!w(c3)) {
                                            c4 = 2;
                                            if (c2 != 2) {
                                                if (c2 != c4 || c2 == 4 || c2 == 7) {
                                                    this.G = i6;
                                                    i7 = 16;
                                                    this.E = 16;
                                                }
                                            } else if (z || ((j == Long.MIN_VALUE && !z3) || (j == 0 && z3))) {
                                                c4 = 2;
                                                if (c2 != c4) {
                                                }
                                                this.G = i6;
                                                i7 = 16;
                                                this.E = 16;
                                            } else {
                                                long j5 = j;
                                                if (!z3) {
                                                    j5 = -j5;
                                                }
                                                this.F = j5;
                                                this.A += i6;
                                                i7 = 15;
                                                this.E = 15;
                                            }
                                        }
                                    } else if (c2 == 2) {
                                        c2 = 3;
                                        i6++;
                                        z2 = true;
                                    }
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    if (w(cArr[this.A])) {
                                        F0("Expected value");
                                        throw null;
                                    }
                                    e();
                                    this.E = 10;
                                    return 10;
                                }
                                if (c2 != 5) {
                                }
                                c2 = 6;
                                i6++;
                                z2 = true;
                            } else if (i6 != cArr.length) {
                                if (!p(i6 + 1)) {
                                    i4 = this.A;
                                    i5 = this.B;
                                    c3 = cArr[i4 + i6];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        } else {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i6++;
                                            z2 = true;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (w(cArr[this.A])) {
                                            F0("Expected value");
                                            throw null;
                                        }
                                        e();
                                        this.E = 10;
                                        return 10;
                                    }
                                    if (c2 != 5) {
                                    }
                                    c2 = 6;
                                    i6++;
                                    z2 = true;
                                }
                                c4 = 2;
                                if (c2 != 2) {
                                    if (c2 != c4) {
                                    }
                                    this.G = i6;
                                    i7 = 16;
                                    this.E = 16;
                                } else {
                                    if (z) {
                                    }
                                    c4 = 2;
                                    if (c2 != c4) {
                                    }
                                    this.G = i6;
                                    i7 = 16;
                                    this.E = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (w(cArr[this.A])) {
                                    F0("Expected value");
                                    throw null;
                                }
                                e();
                                this.E = 10;
                                return 10;
                            }
                            i7 = 0;
                            if (i7 != 0) {
                                return i7;
                            }
                            if (w(cArr[this.A])) {
                                F0("Expected value");
                                throw null;
                            }
                            e();
                            this.E = 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i2 = 6;
                }
                int length = str.length();
                int i14 = 1;
                while (true) {
                    int i15 = this.A;
                    int i16 = this.B;
                    if (i14 >= length) {
                        if ((i15 + length >= i16 && !p(length + 1)) || !w(cArr[this.A + length])) {
                            this.A += length;
                            this.E = i2;
                            i3 = i2;
                            break;
                        }
                        break;
                    }
                    if ((i15 + i14 < i16 || p(i14 + 1)) && ((c = cArr[this.A + i14]) == str.charAt(i14) || c == str2.charAt(i14))) {
                        i14++;
                    }
                    i3 = 0;
                    break;
                }
                if (i3 != 0) {
                    return i3;
                }
                i4 = this.A;
                i5 = this.B;
                z = true;
                i6 = 0;
                long j6 = 0;
                boolean z4 = false;
                c2 = 0;
                while (true) {
                    if (i4 + i6 != i5) {
                        c3 = cArr[i4 + i6];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6++;
                                z2 = true;
                            } else {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i6++;
                                z2 = true;
                            }
                            if (i7 != 0) {
                                return i7;
                            }
                            if (w(cArr[this.A])) {
                                F0("Expected value");
                                throw null;
                            }
                            e();
                            this.E = 10;
                            return 10;
                        }
                        if (c2 != 5) {
                        }
                        c2 = 6;
                        i6++;
                        z2 = true;
                    } else if (i6 != cArr.length) {
                        if (!p(i6 + 1)) {
                            i4 = this.A;
                            i5 = this.B;
                            c3 = cArr[i4 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i6++;
                                    z2 = true;
                                } else {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i6++;
                                    z2 = true;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (w(cArr[this.A])) {
                                    F0("Expected value");
                                    throw null;
                                }
                                e();
                                this.E = 10;
                                return 10;
                            }
                            if (c2 != 5) {
                            }
                            c2 = 6;
                            i6++;
                            z2 = true;
                        }
                        c4 = 2;
                        if (c2 != 2) {
                            if (c2 != c4) {
                            }
                            this.G = i6;
                            i7 = 16;
                            this.E = 16;
                        } else {
                            if (z) {
                            }
                            c4 = 2;
                            if (c2 != c4) {
                            }
                            this.G = i6;
                            i7 = 16;
                            this.E = 16;
                        }
                        if (i7 != 0) {
                            return i7;
                        }
                        if (w(cArr[this.A])) {
                            F0("Expected value");
                            throw null;
                        }
                        e();
                        this.E = 10;
                        return 10;
                    }
                    i7 = 0;
                    if (i7 != 0) {
                        return i7;
                    }
                    if (w(cArr[this.A])) {
                        F0("Expected value");
                        throw null;
                    }
                    e();
                    this.E = 10;
                    return 10;
                }
            }
            i = 1;
            if (i9 == 1) {
                this.E = 4;
                return 4;
            }
        }
        if (i9 != i && i9 != 2) {
            F0("Unexpected value");
            throw null;
        }
        e();
        this.A -= i;
        this.E = 7;
        return 7;
    }

    public final void j() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i != 2) {
            a66.n(pa3.q(o0()), B(), "Expected END_OBJECT but was ");
            return;
        }
        int i2 = this.J;
        int i3 = i2 - 1;
        this.J = i3;
        this.K[i3] = null;
        int[] iArr = this.L;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.E = 0;
    }

    public final void l() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i != 1) {
            a66.n(pa3.q(o0()), B(), "Expected BEGIN_OBJECT but was ");
        } else {
            q0(3);
            this.E = 0;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    public final String m0() throws v04 {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.A + i2;
                int i4 = this.B;
                char[] cArr = this.z;
                if (i3 < i4) {
                    char c = cArr[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        e();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.A, i2);
                    this.A += i2;
                    if (!p(1)) {
                    }
                } else if (!p(i2 + 1)) {
                    i = i2;
                }
                int i5 = this.A;
                if (sb == null) {
                    string = new String(cArr, i5, i);
                } else {
                    sb.append(cArr, i5, i);
                    string = sb.toString();
                }
                this.A += i;
                return string;
            }
        }
    }

    public final void n0() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i != 4) {
            a66.n(pa3.q(o0()), B(), "Expected END_ARRAY but was ");
            return;
        }
        int i2 = this.J;
        this.J = i2 - 1;
        int[] iArr = this.L;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.E = 0;
    }

    public final double nextDouble() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i == 15) {
            this.E = 0;
            int[] iArr = this.L;
            int i2 = this.J - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.F;
        }
        if (i == 16) {
            this.H = new String(this.z, this.A, this.G);
            this.A += this.G;
        } else if (i == 8 || i == 9) {
            this.H = Z(i == 8 ? '\'' : '\"');
        } else if (i == 10) {
            this.H = m0();
        } else if (i != 11) {
            a66.n(pa3.q(o0()), B(), "Expected a double but was ");
            return 0.0d;
        }
        this.E = 11;
        double d = Double.parseDouble(this.H);
        if (!this.y && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new v04("JSON forbids NaN and infinities: " + d + B());
        }
        this.H = null;
        this.E = 0;
        int[] iArr2 = this.L;
        int i3 = this.J - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return d;
    }

    public final int nextInt() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i == 15) {
            long j = this.F;
            int i2 = (int) j;
            if (j == i2) {
                this.E = 0;
                int[] iArr = this.L;
                int i3 = this.J - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.F + B());
        }
        if (i == 16) {
            this.H = new String(this.z, this.A, this.G);
            this.A += this.G;
        } else {
            if (i != 8 && i != 9 && i != 10) {
                a66.n(pa3.q(o0()), B(), "Expected an int but was ");
                return 0;
            }
            if (i == 10) {
                this.H = m0();
            } else {
                this.H = Z(i == 8 ? '\'' : '\"');
            }
            try {
                int i4 = Integer.parseInt(this.H);
                this.E = 0;
                int[] iArr2 = this.L;
                int i5 = this.J - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        }
        this.E = 11;
        double d = Double.parseDouble(this.H);
        int i6 = (int) d;
        if (i6 != d) {
            a2.h(this.H, B(), "Expected an int but was ");
            return 0;
        }
        this.H = null;
        this.E = 0;
        int[] iArr3 = this.L;
        int i7 = this.J - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return i6;
    }

    public final long nextLong() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i == 15) {
            this.E = 0;
            int[] iArr = this.L;
            int i2 = this.J - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.F;
        }
        if (i == 16) {
            this.H = new String(this.z, this.A, this.G);
            this.A += this.G;
        } else {
            if (i != 8 && i != 9 && i != 10) {
                a66.n(pa3.q(o0()), B(), "Expected a long but was ");
                return 0L;
            }
            if (i == 10) {
                this.H = m0();
            } else {
                this.H = Z(i == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.H);
                this.E = 0;
                int[] iArr2 = this.L;
                int i3 = this.J - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.E = 11;
        double d = Double.parseDouble(this.H);
        long j2 = (long) d;
        if (j2 != d) {
            a2.h(this.H, B(), "Expected a long but was ");
            return 0L;
        }
        this.H = null;
        this.E = 0;
        int[] iArr3 = this.L;
        int i4 = this.J - 1;
        iArr3[i4] = iArr3[i4] + 1;
        return j2;
    }

    public final String nextString() throws IOException {
        String str;
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i == 10) {
            str = m0();
        } else if (i == 8) {
            str = Z('\'');
        } else if (i == 9) {
            str = Z('\"');
        } else if (i == 11) {
            str = this.H;
            this.H = null;
        } else if (i == 15) {
            str = Long.toString(this.F);
        } else {
            if (i != 16) {
                a66.n(pa3.q(o0()), B(), "Expected a string but was ");
                return null;
            }
            str = new String(this.z, this.A, this.G);
            this.A += this.G;
        }
        this.E = 0;
        int[] iArr = this.L;
        int i2 = this.J - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public final int o0() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return 3;
            case 2:
                return 4;
            case 3:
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
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final boolean p(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.D;
        int i5 = this.A;
        this.D = i4 - i5;
        int i6 = this.B;
        char[] cArr = this.z;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.B = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.B = 0;
        }
        this.A = 0;
        do {
            int i8 = this.B;
            int i9 = this.x.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.B + i9;
            this.B = i2;
            if (this.C == 0 && (i3 = this.D) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.A++;
                this.D = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final String q(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.J;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.I[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.L[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append('[');
                sb.append(i4);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.K[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final void q0(int i) {
        int i2 = this.J;
        int[] iArr = this.I;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.I = Arrays.copyOf(iArr, i3);
            this.L = Arrays.copyOf(this.L, i3);
            this.K = (String[]) Arrays.copyOf(this.K, i3);
        }
        int[] iArr2 = this.I;
        int i4 = this.J;
        this.J = i4 + 1;
        iArr2[i4] = i;
    }

    public final void t0() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i != 3) {
            a66.n(pa3.q(o0()), B(), "Expected BEGIN_ARRAY but was ");
            return;
        }
        q0(1);
        this.L[this.J - 1] = 0;
        this.E = 0;
    }

    public final String toString() {
        return re3.class.getSimpleName().concat(B());
    }

    public final char u0() throws v04 {
        int i;
        if (this.A == this.B && !p(1)) {
            F0("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.A;
        int i3 = i2 + 1;
        this.A = i3;
        char[] cArr = this.z;
        char c = cArr[i2];
        if (c == '\n') {
            this.C++;
            this.D = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            F0("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.B && !p(4)) {
            F0("Unterminated escape sequence");
            throw null;
        }
        int i4 = this.A;
        int i5 = i4 + 4;
        char c2 = 0;
        while (i4 < i5) {
            char c3 = cArr[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.A, 4)));
                }
                i = c3 - '7';
            }
            c2 = (char) (i + c4);
            i4++;
        }
        this.A += 4;
        return c2;
    }

    public final boolean w(char c) throws v04 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        e();
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void x() throws IOException {
        int i = 0;
        do {
            int i2 = this.E;
            if (i2 == 0) {
                i2 = i();
            }
            switch (i2) {
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    q0(3);
                    i++;
                    this.E = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.K[this.J - 1] = null;
                    }
                    this.J--;
                    i--;
                    this.E = 0;
                    break;
                case 3:
                    q0(1);
                    i++;
                    this.E = 0;
                    break;
                case 4:
                    this.J--;
                    i--;
                    this.E = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.E = 0;
                    break;
                case 8:
                    x0('\'');
                    this.E = 0;
                    break;
                case 9:
                    x0('\"');
                    this.E = 0;
                    break;
                case 10:
                    E0();
                    this.E = 0;
                    break;
                case 12:
                    x0('\'');
                    if (i == 0) {
                        this.K[this.J - 1] = "<skipped>";
                    }
                    this.E = 0;
                    break;
                case 13:
                    x0('\"');
                    if (i == 0) {
                        this.K[this.J - 1] = "<skipped>";
                    }
                    this.E = 0;
                    break;
                case 14:
                    E0();
                    if (i == 0) {
                        this.K[this.J - 1] = "<skipped>";
                    }
                    this.E = 0;
                    break;
                case 16:
                    this.A += this.G;
                    this.E = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.L;
        int i3 = this.J - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    public final void x0(char c) throws v04 {
        do {
            int i = this.A;
            int i2 = this.B;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.z[i];
                if (c2 == c) {
                    this.A = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.A = i3;
                    u0();
                    i = this.A;
                    i2 = this.B;
                } else {
                    if (c2 == '\n') {
                        this.C++;
                        this.D = i3;
                    }
                    i = i3;
                }
            }
            this.A = i;
        } while (p(1));
        F0("Unterminated string");
        throw null;
    }
}
