package defpackage;

import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t28 implements a12 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final qb7 b;
    public final t27 d;
    public final boolean e;
    public c12 f;
    public int h;
    public final y05 c = new y05();
    public byte[] g = new byte[1024];

    public t28(String str, qb7 qb7Var, t27 t27Var, boolean z) {
        this.a = str;
        this.b = qb7Var;
        this.d = t27Var;
        this.e = z;
    }

    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        String strN;
        this.f.getClass();
        int length = (int) b12Var.getLength();
        int i2 = this.h;
        byte[] bArr = this.g;
        if (i2 == bArr.length) {
            this.g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.g;
        int i3 = this.h;
        int i4 = b12Var.read(bArr2, i3, bArr2.length - i3);
        if (i4 != -1) {
            int i5 = this.h + i4;
            this.h = i5;
            if (length == -1 || i5 != length) {
                return 0;
            }
        }
        y05 y05Var = new y05(this.g);
        u28.d(y05Var);
        String strN2 = y05Var.n(StandardCharsets.UTF_8);
        long jW = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strN2)) {
                while (true) {
                    String strN3 = y05Var.n(StandardCharsets.UTF_8);
                    if (strN3 == null) {
                        break;
                    }
                    if (u28.a.matcher(strN3).matches()) {
                        do {
                            strN = y05Var.n(StandardCharsets.UTF_8);
                            if (strN == null) {
                                break;
                            }
                        } while (!strN.isEmpty());
                    } else {
                        Matcher matcher2 = s28.a.matcher(strN3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    g(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = u28.c(strGroup);
                String str = sq7.a;
                long jB = this.b.b(sq7.W((jW + jC2) - jC, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                pd7 pd7VarG = g(jB - jC2);
                byte[] bArr3 = this.g;
                int i6 = this.h;
                y05 y05Var2 = this.c;
                y05Var2.L(bArr3, i6);
                pd7VarG.e(this.h, y05Var2);
                pd7VarG.a(jB, 1, this.h, 0, null);
                return -1;
            }
            if (strN2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(strN2);
                if (!matcher3.find()) {
                    throw b15.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strN2));
                }
                Matcher matcher4 = j.matcher(strN2);
                if (!matcher4.find()) {
                    throw b15.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strN2));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = u28.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                long j2 = Long.parseLong(strGroup3);
                String str2 = sq7.a;
                jW = sq7.W(j2, 1000000L, 90000L, RoundingMode.DOWN);
            }
            strN2 = y05Var.n(StandardCharsets.UTF_8);
        }
    }

    public final boolean c(b12 b12Var) {
        q81 q81Var = (q81) b12Var;
        q81Var.h(this.g, 0, 6, false);
        byte[] bArr = this.g;
        y05 y05Var = this.c;
        y05Var.L(bArr, 6);
        if (u28.a(y05Var)) {
            return true;
        }
        q81Var.h(this.g, 6, 3, false);
        y05Var.L(this.g, 9);
        return u28.a(y05Var);
    }

    public final void d(long j2, long j3) {
        throw new IllegalStateException();
    }

    public final void f(c12 c12Var) {
        if (this.e) {
            c12Var = new cj2(c12Var, this.d);
        }
        this.f = c12Var;
        c12Var.v(new tu(-9223372036854775807L));
    }

    public final pd7 g(long j2) {
        pd7 pd7VarU = this.f.u(0, 3);
        te2 te2Var = new te2();
        te2Var.m = je4.p("text/vtt");
        te2Var.d = this.a;
        te2Var.r = j2;
        d37.m(te2Var, pd7VarU);
        this.f.o();
        return pd7VarU;
    }

    public final void a() {
    }
}
