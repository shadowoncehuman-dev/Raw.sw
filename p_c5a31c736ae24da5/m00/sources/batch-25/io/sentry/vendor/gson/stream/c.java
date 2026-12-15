package io.sentry.vendor.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements Closeable, Flushable {
    public static final String[] F = new String[128];
    public String A;
    public String B;
    public boolean C;
    public String D;
    public final boolean E;
    public final Writer x;
    public int[] y;
    public int z;

    static {
        for (int i = 0; i <= 31; i++) {
            F[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = F;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[8];
        this.y = iArr;
        this.z = 0;
        if (iArr.length == 0) {
            this.y = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.y;
        int i = this.z;
        this.z = i + 1;
        iArr2[i] = 6;
        this.B = ":";
        this.E = true;
        this.x = writer;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d */
    public final void B(String str) throws IOException {
        String str2;
        Writer writer = this.x;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = F[cCharAt];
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

    public final void G() throws IOException {
        if (this.D != null) {
            int iW = w();
            if (iW == 5) {
                this.x.write(44);
            } else if (iW != 3) {
                a66.m("Nesting problem.");
                return;
            }
            p();
            this.y[this.z - 1] = 4;
            B(this.D);
            this.D = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.x.close();
        int i = this.z;
        if (i > 1 || (i == 1 && this.y[i - 1] != 7)) {
            c82.l("Incomplete document");
        } else {
            this.z = 0;
        }
    }

    public final void e() throws IOException {
        int iW = w();
        if (iW == 1) {
            this.y[this.z - 1] = 2;
            p();
            return;
        }
        Writer writer = this.x;
        if (iW == 2) {
            writer.append(',');
            p();
            return;
        }
        if (iW == 4) {
            writer.append((CharSequence) this.B);
            this.y[this.z - 1] = 5;
            return;
        }
        if (iW != 6) {
            if (iW != 7) {
                a66.m("Nesting problem.");
                return;
            } else if (!this.C) {
                a66.m("JSON must have only one top-level value.");
                return;
            }
        }
        this.y[this.z - 1] = 7;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.z != 0) {
            this.x.flush();
        } else {
            a66.m("JsonWriter is closed.");
        }
    }

    public final void i(int i, int i2, char c) throws IOException {
        int iW = w();
        if (iW != i2 && iW != i) {
            a66.m("Nesting problem.");
            return;
        }
        if (this.D != null) {
            a66.e(this.D, "Dangling name: ");
            return;
        }
        this.z--;
        if (iW == i2) {
            p();
        }
        this.x.write(c);
    }

    public final void p() throws IOException {
        if (this.A == null) {
            return;
        }
        Writer writer = this.x;
        writer.write(10);
        int i = this.z;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.A);
        }
    }

    public final void q() throws IOException {
        if (this.D != null) {
            if (!this.E) {
                this.D = null;
                return;
            }
            G();
        }
        e();
        this.x.write("null");
    }

    public final int w() {
        int i = this.z;
        if (i != 0) {
            return this.y[i - 1];
        }
        a66.m("JsonWriter is closed.");
        return 0;
    }
}
