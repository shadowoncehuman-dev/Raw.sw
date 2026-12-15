package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l28 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final y05 a = new y05();
    public final StringBuilder b = new StringBuilder();

    public static String a(y05 y05Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = y05Var.b;
        int i2 = y05Var.c;
        while (i < i2 && !z) {
            char c2 = (char) y05Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        y05Var.O(i - y05Var.b);
        return sb.toString();
    }

    public static String b(y05 y05Var, StringBuilder sb) {
        c(y05Var);
        if (y05Var.a() == 0) {
            return null;
        }
        String strA = a(y05Var, sb);
        if (!strA.isEmpty()) {
            return strA;
        }
        return "" + ((char) y05Var.A());
    }

    public static void c(y05 y05Var) {
        while (true) {
            for (boolean z = true; y05Var.a() > 0 && z; z = false) {
                int i = y05Var.b;
                byte[] bArr = y05Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    y05Var.O(1);
                } else {
                    int i2 = y05Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            y05Var.O(i2 - y05Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
