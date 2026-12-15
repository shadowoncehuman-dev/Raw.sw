package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import io.sentry.a2;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class df3 implements Closeable, Flushable {
    public static final Pattern F = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] G = new String[StringScratchKt.STRING_SCRATCH_MIN_CAPACITY];
    public static final String[] H;
    public final String A;
    public boolean B;
    public boolean C;
    public String D;
    public boolean E;
    public final Writer x;
    public int[] y;
    public int z;

    static {
        for (int i = 0; i <= 31; i++) {
            G[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = G;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        H = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public df3(Writer writer) {
        int[] iArr = new int[32];
        this.y = iArr;
        this.z = 0;
        if (iArr.length == 0) {
            this.y = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.y;
        int i = this.z;
        this.z = i + 1;
        iArr2[i] = 6;
        this.A = ":";
        this.E = true;
        Objects.requireNonNull(writer, "out == null");
        this.x = writer;
    }

    public final int B() {
        int i = this.z;
        if (i != 0) {
            return this.y[i - 1];
        }
        a66.m("JsonWriter is closed.");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034 */
    public final void G(String str) throws IOException {
        String str2;
        String[] strArr = this.C ? H : G;
        Writer writer = this.x;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public void J(double d) throws IOException {
        q0();
        if (this.B || !(Double.isNaN(d) || Double.isInfinite(d))) {
            e();
            this.x.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    public void K(long j) throws IOException {
        q0();
        e();
        this.x.write(Long.toString(j));
    }

    public void Z(Number number) throws IOException {
        if (number == null) {
            w();
            return;
        }
        q0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !F.matcher(string).matches()) {
                of7.k(cls, " is not a valid JSON number: ", string, "String created by ");
                return;
            }
        } else if (!this.B) {
            p70.s("Numeric values must be finite, but was ".concat(string));
            return;
        }
        e();
        this.x.append((CharSequence) string);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.x.close();
        int i = this.z;
        if (i > 1 || (i == 1 && this.y[i - 1] != 7)) {
            c82.l("Incomplete document");
        } else {
            this.z = 0;
        }
    }

    public final void e() throws IOException {
        int iB = B();
        if (iB == 1) {
            this.y[this.z - 1] = 2;
            q();
            return;
        }
        Writer writer = this.x;
        if (iB == 2) {
            writer.append(',');
            q();
            return;
        }
        if (iB == 4) {
            writer.append((CharSequence) this.A);
            this.y[this.z - 1] = 5;
            return;
        }
        if (iB != 6) {
            if (iB != 7) {
                a66.m("Nesting problem.");
                return;
            } else if (!this.B) {
                a66.m("JSON must have only one top-level value.");
                return;
            }
        }
        this.y[this.z - 1] = 7;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.z != 0) {
            this.x.flush();
        } else {
            a66.m("JsonWriter is closed.");
        }
    }

    public final void i(int i, int i2, char c) throws IOException {
        int iB = B();
        if (iB != i2 && iB != i) {
            a66.m("Nesting problem.");
            return;
        }
        if (this.D != null) {
            a66.e(this.D, "Dangling name: ");
            return;
        }
        this.z--;
        if (iB == i2) {
            q();
        }
        this.x.write(c);
    }

    public void j() throws IOException {
        i(3, 5, '}');
    }

    public void l() throws IOException {
        q0();
        e();
        int i = this.z;
        int[] iArr = this.y;
        if (i == iArr.length) {
            this.y = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.y;
        int i2 = this.z;
        this.z = i2 + 1;
        iArr2[i2] = 3;
        this.x.write(123);
    }

    public void m0(String str) throws IOException {
        if (str == null) {
            w();
            return;
        }
        q0();
        e();
        G(str);
    }

    public void n0() throws IOException {
        i(1, 2, ']');
    }

    public void o0(boolean z) throws IOException {
        q0();
        e();
        this.x.write(z ? "true" : "false");
    }

    public void p(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.D != null) {
            a2.f();
        } else if (this.z != 0) {
            this.D = str;
        } else {
            a66.m("JsonWriter is closed.");
        }
    }

    public final void q0() throws IOException {
        if (this.D != null) {
            int iB = B();
            if (iB == 5) {
                this.x.write(44);
            } else if (iB != 3) {
                a66.m("Nesting problem.");
                return;
            }
            q();
            this.y[this.z - 1] = 4;
            G(this.D);
            this.D = null;
        }
    }

    public void t0() throws IOException {
        q0();
        e();
        int i = this.z;
        int[] iArr = this.y;
        if (i == iArr.length) {
            this.y = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.y;
        int i2 = this.z;
        this.z = i2 + 1;
        iArr2[i2] = 1;
        this.x.write(91);
    }

    public df3 w() throws IOException {
        if (this.D != null) {
            if (!this.E) {
                this.D = null;
                return this;
            }
            q0();
        }
        e();
        this.x.write("null");
        return this;
    }

    public final void q() {
    }
}
