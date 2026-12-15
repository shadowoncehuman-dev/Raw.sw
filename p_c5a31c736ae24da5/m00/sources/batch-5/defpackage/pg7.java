package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pg7 implements v27 {
    public final int A;
    public final String B;
    public final float C;
    public final int D;
    public final y05 x = new y05();
    public final boolean y;
    public final int z;

    public pg7(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.z = 0;
            this.A = -1;
            this.B = "sans-serif";
            this.y = false;
            this.C = 0.85f;
            this.D = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.z = bArr[24];
        this.A = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.B = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.D = i;
        boolean z = (bArr[0] & 32) != 0;
        this.y = z;
        if (z) {
            this.C = sq7.i(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.C = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        String strY;
        int i3;
        y05 y05Var = this.x;
        y05Var.L(bArr, i + i2);
        y05Var.N(i);
        int i4 = 1;
        int i5 = 0;
        int i6 = 2;
        t78.g(y05Var.a() >= 2);
        int iH = y05Var.H();
        if (iH == 0) {
            strY = "";
        } else {
            int i7 = y05Var.b;
            Charset charsetJ = y05Var.J();
            int i8 = iH - (y05Var.b - i7);
            if (charsetJ == null) {
                charsetJ = StandardCharsets.UTF_8;
            }
            strY = y05Var.y(i8, charsetJ);
        }
        if (strY.isEmpty()) {
            c33 c33Var = e33.y;
            bs0Var.accept(new oy0(-9223372036854775807L, -9223372036854775807L, g06.B));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strY);
        b(spannableStringBuilder, this.z, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.A, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.B;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fI = this.C;
        while (y05Var.a() >= 8) {
            int i9 = y05Var.b;
            int iM = y05Var.m();
            int iM2 = y05Var.m();
            if (iM2 == 1937013100) {
                t78.g(y05Var.a() >= i6 ? i4 : i5);
                int iH2 = y05Var.H();
                int i10 = i5;
                while (i10 < iH2) {
                    t78.g(y05Var.a() >= 12 ? i4 : i5);
                    int iH3 = y05Var.H();
                    int iH4 = y05Var.H();
                    y05Var.O(i6);
                    int iA = y05Var.A();
                    y05Var.O(i4);
                    int iM3 = y05Var.m();
                    if (iH4 > spannableStringBuilder.length()) {
                        StringBuilder sbL = d37.l("Truncating styl end (", iH4, ") to cueText.length() (");
                        sbL.append(spannableStringBuilder.length());
                        sbL.append(").");
                        q40.I("Tx3gParser", sbL.toString());
                        iH4 = spannableStringBuilder.length();
                    }
                    if (iH3 >= iH4) {
                        q40.I("Tx3gParser", dr0.f(iH3, "Ignoring styl with start (", iH4, ") >= end (", ")."));
                    } else {
                        int i11 = iH4;
                        b(spannableStringBuilder, iA, this.z, iH3, i11, 0);
                        a(spannableStringBuilder, iM3, this.A, iH3, i11, 0);
                    }
                    i10++;
                    i4 = 1;
                    i5 = 0;
                    i6 = 2;
                }
                i3 = i6;
            } else if (iM2 == 1952608120 && this.y) {
                i3 = 2;
                t78.g(y05Var.a() >= 2);
                fI = sq7.i(y05Var.H() / this.D, 0.0f, 0.95f);
            } else {
                i3 = 2;
            }
            y05Var.N(i9 + iM);
            i6 = i3;
            i4 = 1;
            i5 = 0;
        }
        bs0Var.accept(new oy0(-9223372036854775807L, -9223372036854775807L, e33.o(new ly0(spannableStringBuilder, null, null, null, fI, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0))));
    }

    public final int g() {
        return 2;
    }
}
