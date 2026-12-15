package io.sentry.vendor.gson.stream;

import io.sentry.a2;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements Closeable {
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

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.I = iArr;
        iArr[0] = 6;
        this.K = new String[32];
        this.L = new int[32];
        this.x = reader;
    }

    public final int B(boolean z) throws IOException {
        int i = this.A;
        int i2 = this.B;
        while (true) {
            if (i == i2) {
                this.A = i;
                if (!p(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(w()));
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
                                q0("Unterminated comment");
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
                        o0();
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
                    o0();
                    i = this.A;
                    i2 = this.B;
                }
            }
            i = i3;
        }
    }

    public final String G(char c) throws d {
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
                            sb.append(Z());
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
        q0("Unterminated string");
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    public final String J() throws d {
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

    public final void K(int i) {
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

    public final String S() throws IOException {
        String strG;
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        if (i == 14) {
            strG = J();
        } else if (i == 12) {
            strG = G('\'');
        } else {
            if (i != 13) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(peek());
                a2.j(sb, w());
                return null;
            }
            strG = G('\"');
        }
        this.E = 0;
        this.K[this.J - 1] = strG;
        return strG;
    }

    public final char Z() throws d {
        int i;
        if (this.A == this.B && !p(1)) {
            q0("Unterminated escape sequence");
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
            q0("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.B && !p(4)) {
            q0("Unterminated escape sequence");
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.E = 0;
        this.I[0] = 8;
        this.J = 1;
        this.x.close();
    }

    public final void e() throws d {
        if (this.y) {
            return;
        }
        q0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final boolean hasNext() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0179 */
    /* JADX WARN: Code duplicated, block: B:116:0x017a */
    /* JADX WARN: Code duplicated, block: B:119:0x018b */
    /* JADX WARN: Code duplicated, block: B:122:0x0191 */
    /* JADX WARN: Code duplicated, block: B:125:0x019c */
    /* JADX WARN: Code duplicated, block: B:126:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:128:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:130:0x01ac */
    /* JADX WARN: Code duplicated, block: B:169:0x020f */
    /* JADX WARN: Code duplicated, block: B:170:0x0211 */
    /* JADX WARN: Code duplicated, block: B:182:0x0232 */
    /* JADX WARN: Code duplicated, block: B:183:0x0234 */
    /* JADX WARN: Code duplicated, block: B:196:0x0252 */
    /* JADX WARN: Code duplicated, block: B:198:0x0256 */
    /* JADX WARN: Code duplicated, block: B:201:0x025b */
    /* JADX WARN: Code duplicated, block: B:206:0x0265 */
    /* JADX WARN: Code duplicated, block: B:207:0x0266 */
    /* JADX WARN: Code duplicated, block: B:209:0x0270 */
    /* JADX WARN: Code duplicated, block: B:211:0x0276 */
    /* JADX WARN: Code duplicated, block: B:271:0x018e */
    /* JADX WARN: Code duplicated, block: B:272:0x018e */
    /* JADX WARN: Code duplicated, block: B:273:0x0199 */
    public final int i() throws IOException {
        int iB;
        String str;
        String str2;
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        boolean z;
        int i5;
        char c2;
        char c3;
        char c4;
        int i6;
        char c5;
        int[] iArr = this.I;
        int i7 = this.J - 1;
        int i8 = iArr[i7];
        char[] cArr = this.z;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else if (i8 == 2) {
            int iB2 = B(true);
            if (iB2 != 44) {
                if (iB2 != 59) {
                    if (iB2 == 93) {
                        this.E = 4;
                        return 4;
                    }
                    q0("Unterminated array");
                    throw null;
                }
                e();
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7] = 4;
                if (i8 == 5 && (iB = B(true)) != 44) {
                    if (iB != 59) {
                        if (iB == 125) {
                            this.E = 2;
                            return 2;
                        }
                        q0("Unterminated object");
                        throw null;
                    }
                    e();
                }
                int iB3 = B(true);
                if (iB3 == 34) {
                    this.E = 13;
                    return 13;
                }
                if (iB3 == 39) {
                    e();
                    this.E = 12;
                    return 12;
                }
                if (iB3 == 125) {
                    if (i8 != 5) {
                        this.E = 2;
                        return 2;
                    }
                    q0("Expected name");
                    throw null;
                }
                e();
                this.A--;
                if (q((char) iB3)) {
                    this.E = 14;
                    return 14;
                }
                q0("Expected name");
                throw null;
            }
            if (i8 == 4) {
                iArr[i7] = 5;
                int iB4 = B(true);
                if (iB4 != 58) {
                    if (iB4 != 61) {
                        q0("Expected ':'");
                        throw null;
                    }
                    e();
                    if (this.A < this.B || p(1)) {
                        int i9 = this.A;
                        if (cArr[i9] == '>') {
                            this.A = i9 + 1;
                        }
                    }
                }
            } else if (i8 == 6) {
                if (this.y) {
                    B(true);
                    int i10 = this.A;
                    int i11 = i10 - 1;
                    this.A = i11;
                    if ((i10 + 4 <= this.B || p(5)) && cArr[i11] == ')' && cArr[i10] == ']' && cArr[i10 + 1] == '}' && cArr[i10 + 2] == '\'' && cArr[i10 + 3] == '\n') {
                        this.A += 5;
                    }
                }
                this.I[this.J - 1] = 7;
            } else if (i8 == 7) {
                if (B(false) == -1) {
                    this.E = 17;
                    return 17;
                }
                e();
                this.A--;
            } else if (i8 == 8) {
                a66.m("JsonReader is closed");
                return 0;
            }
        }
        int iB5 = B(true);
        if (iB5 == 34) {
            this.E = 9;
            return 9;
        }
        if (iB5 == 39) {
            e();
            this.E = 8;
            return 8;
        }
        if (iB5 != 44 && iB5 != 59) {
            if (iB5 == 91) {
                this.E = 3;
                return 3;
            }
            if (iB5 != 93) {
                if (iB5 == 123) {
                    this.E = 1;
                    return 1;
                }
                int i12 = this.A - 1;
                this.A = i12;
                char c6 = cArr[i12];
                if (c6 == 't' || c6 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i = 5;
                } else {
                    if (c6 != 'f' && c6 != 'F') {
                        if (c6 != 'n' && c6 != 'N') {
                            i2 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        i = 7;
                        if (i2 != 0) {
                            return i2;
                        }
                        i3 = this.A;
                        i4 = this.B;
                        z = true;
                        i5 = 0;
                        boolean z2 = false;
                        c2 = 0;
                        long j = 0;
                        while (true) {
                            if (i3 + i5 != i4) {
                                c3 = cArr[i3 + i5];
                                if (c3 != '+') {
                                    if (c3 != 'E' || c3 == 'e') {
                                        if (c2 != 2 || c2 == 4) {
                                            c2 = 5;
                                            i5++;
                                        }
                                    } else if (c3 == '-') {
                                        c4 = 6;
                                        if (c2 == 0) {
                                            z2 = true;
                                            c2 = 1;
                                        } else {
                                            if (c2 != 5) {
                                            }
                                            c2 = c4;
                                        }
                                        i5++;
                                    } else if (c3 != '.') {
                                        if (c3 >= '0' && c3 <= '9') {
                                            if (c2 == 1 || c2 == 0) {
                                                j = -(c3 - '0');
                                                c2 = 2;
                                            } else if (c2 == 2) {
                                                if (j != 0) {
                                                    long j2 = (10 * j) - ((long) (c3 - '0'));
                                                    z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                    j = j2;
                                                }
                                            } else if (c2 == 3) {
                                                c2 = 4;
                                            } else if (c2 == 5 || c2 == 6) {
                                                c2 = 7;
                                            }
                                            i5++;
                                        } else if (!q(c3)) {
                                            c5 = 2;
                                            if (c2 != 2) {
                                                if (c2 != c5 || c2 == 4 || c2 == 7) {
                                                    this.G = i5;
                                                    i6 = 16;
                                                    this.E = 16;
                                                }
                                            } else if (z || ((j == Long.MIN_VALUE && !z2) || (j == 0 && z2))) {
                                                c5 = 2;
                                                if (c2 != c5) {
                                                }
                                                this.G = i5;
                                                i6 = 16;
                                                this.E = 16;
                                            } else {
                                                if (!z2) {
                                                    j = -j;
                                                }
                                                this.F = j;
                                                this.A += i5;
                                                i6 = 15;
                                                this.E = 15;
                                            }
                                        }
                                    } else if (c2 == 2) {
                                        c2 = 3;
                                        i5++;
                                    }
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (q(cArr[this.A])) {
                                        q0("Expected value");
                                        throw null;
                                    }
                                    e();
                                    this.E = 10;
                                    return 10;
                                }
                                c4 = 6;
                                if (c2 != 5) {
                                }
                                c2 = c4;
                                i5++;
                            } else if (i5 != cArr.length) {
                                if (!p(i5 + 1)) {
                                    i3 = this.A;
                                    i4 = this.B;
                                    c3 = cArr[i3 + i5];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i5++;
                                        } else {
                                            if (c2 != 2) {
                                            }
                                            c2 = 5;
                                            i5++;
                                        }
                                        if (i6 != 0) {
                                            return i6;
                                        }
                                        if (q(cArr[this.A])) {
                                            q0("Expected value");
                                            throw null;
                                        }
                                        e();
                                        this.E = 10;
                                        return 10;
                                    }
                                    c4 = 6;
                                    if (c2 != 5) {
                                    }
                                    c2 = c4;
                                    i5++;
                                }
                                c5 = 2;
                                if (c2 != 2) {
                                    if (c2 != c5) {
                                    }
                                    this.G = i5;
                                    i6 = 16;
                                    this.E = 16;
                                } else {
                                    if (z) {
                                    }
                                    c5 = 2;
                                    if (c2 != c5) {
                                    }
                                    this.G = i5;
                                    i6 = 16;
                                    this.E = 16;
                                }
                                if (i6 != 0) {
                                    return i6;
                                }
                                if (q(cArr[this.A])) {
                                    q0("Expected value");
                                    throw null;
                                }
                                e();
                                this.E = 10;
                                return 10;
                            }
                            i6 = 0;
                            if (i6 != 0) {
                                return i6;
                            }
                            if (q(cArr[this.A])) {
                                q0("Expected value");
                                throw null;
                            }
                            e();
                            this.E = 10;
                            return 10;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i = 6;
                }
                int length = str.length();
                int i13 = 1;
                while (true) {
                    int i14 = this.A;
                    int i15 = this.B;
                    if (i13 >= length) {
                        if ((i14 + length >= i15 && !p(length + 1)) || !q(cArr[this.A + length])) {
                            this.A += length;
                            this.E = i;
                            i2 = i;
                            break;
                        }
                        break;
                    }
                    if ((i14 + i13 < i15 || p(i13 + 1)) && ((c = cArr[this.A + i13]) == str.charAt(i13) || c == str2.charAt(i13))) {
                        i13++;
                    }
                    i2 = 0;
                    break;
                }
                if (i2 != 0) {
                    return i2;
                }
                i3 = this.A;
                i4 = this.B;
                z = true;
                i5 = 0;
                boolean z3 = false;
                c2 = 0;
                long j3 = 0;
                while (true) {
                    if (i3 + i5 != i4) {
                        c3 = cArr[i3 + i5];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i5++;
                            } else {
                                if (c2 != 2) {
                                }
                                c2 = 5;
                                i5++;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (q(cArr[this.A])) {
                                q0("Expected value");
                                throw null;
                            }
                            e();
                            this.E = 10;
                            return 10;
                        }
                        c4 = 6;
                        if (c2 != 5) {
                        }
                        c2 = c4;
                        i5++;
                    } else if (i5 != cArr.length) {
                        if (!p(i5 + 1)) {
                            i3 = this.A;
                            i4 = this.B;
                            c3 = cArr[i3 + i5];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i5++;
                                } else {
                                    if (c2 != 2) {
                                    }
                                    c2 = 5;
                                    i5++;
                                }
                                if (i6 != 0) {
                                    return i6;
                                }
                                if (q(cArr[this.A])) {
                                    q0("Expected value");
                                    throw null;
                                }
                                e();
                                this.E = 10;
                                return 10;
                            }
                            c4 = 6;
                            if (c2 != 5) {
                            }
                            c2 = c4;
                            i5++;
                        }
                        c5 = 2;
                        if (c2 != 2) {
                            if (c2 != c5) {
                            }
                            this.G = i5;
                            i6 = 16;
                            this.E = 16;
                        } else {
                            if (z) {
                            }
                            c5 = 2;
                            if (c2 != c5) {
                            }
                            this.G = i5;
                            i6 = 16;
                            this.E = 16;
                        }
                        if (i6 != 0) {
                            return i6;
                        }
                        if (q(cArr[this.A])) {
                            q0("Expected value");
                            throw null;
                        }
                        e();
                        this.E = 10;
                        return 10;
                    }
                    i6 = 0;
                    if (i6 != 0) {
                        return i6;
                    }
                    if (q(cArr[this.A])) {
                        q0("Expected value");
                        throw null;
                    }
                    e();
                    this.E = 10;
                    return 10;
                }
            }
            if (i8 == 1) {
                this.E = 4;
                return 4;
            }
        }
        if (i8 != 1 && i8 != 2) {
            q0("Unexpected value");
            throw null;
        }
        e();
        this.A--;
        this.E = 7;
        return 7;
    }

    public final void m0(char c) throws d {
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
                    Z();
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
        q0("Unterminated string");
        throw null;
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
            this.H = G(i == 8 ? '\'' : '\"');
        } else if (i == 10) {
            this.H = J();
        } else if (i != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(peek());
            a2.j(sb, w());
            return 0.0d;
        }
        this.E = 11;
        double d = Double.parseDouble(this.H);
        if (!this.y && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new d("JSON forbids NaN and infinities: " + d + w());
        }
        this.H = null;
        this.E = 0;
        int[] iArr2 = this.L;
        int i3 = this.J - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return d;
    }

    public final void o0() {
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

    public final b peek() throws IOException {
        int i = this.E;
        if (i == 0) {
            i = i();
        }
        switch (i) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final boolean q(char c) throws d {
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

    public final void q0(String str) throws d {
        throw new d(str.concat(w()));
    }

    public final String toString() {
        return a.class.getSimpleName().concat(w());
    }

    public final String w() {
        StringBuilder sbN = dr0.n(this.C + 1, " at line ", (this.A - this.D) + 1, " column ", " path ");
        StringBuilder sb = new StringBuilder("$");
        int i = this.J;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.I[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.L[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.K[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        sbN.append(sb.toString());
        return sbN.toString();
    }
}
