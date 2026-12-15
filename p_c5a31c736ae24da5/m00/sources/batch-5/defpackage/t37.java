package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t37 implements w76 {
    public final ti2 x;

    public t37(ti2 ti2Var) {
        ti2Var.getClass();
        this.x = ti2Var;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ca */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final j86 B0(String str) {
        y37 y37Var;
        int i;
        str.getClass();
        ti2 ti2Var = this.x;
        wo4 wo4Var = null;
        if (!ti2Var.isOpen()) {
            v05.b0(21, "connection is closed");
            throw null;
        }
        String upperCase = m17.O0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iP0 = 0;
            loop0: while (iP0 < length) {
                char cCharAt = upperCase.charAt(iP0);
                if (t73.g(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iP1 = iP0 + 1;
                            if (upperCase.charAt(iP1) == '*') {
                                do {
                                    iP1 = m17.p0(upperCase, '*', iP1 + 1, 4);
                                    if (iP1 < 0) {
                                        break loop0;
                                    }
                                    i = iP1 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iP0 = iP1 + 2;
                            }
                        }
                        i2 = iP0;
                        break;
                    }
                    if (upperCase.charAt(iP0 + 1) != '-') {
                        i2 = iP0;
                        break;
                    }
                    iP0 = m17.p0(upperCase, '\n', iP0 + 2, 4);
                    if (iP0 < 0) {
                        break;
                    }
                }
                iP0++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new z37(ti2Var, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    y37Var = null;
                } else if (!m17.j0(upperCase, "EXCLUSIVE", false)) {
                    y37Var = !m17.j0(upperCase, "IMMEDIATE", false) ? y37.B : y37.A;
                } else {
                    y37Var = y37.z;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    y37Var = null;
                } else {
                    y37Var = y37.x;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    y37Var = null;
                } else {
                    y37Var = y37.x;
                }
                break;
            case 81327:
                y37Var = (!strSubstring.equals("ROL") || m17.j0(upperCase, " TO ", false)) ? null : y37.y;
                break;
            default:
                y37Var = null;
                break;
        }
        if (y37Var != null) {
            return new z37(ti2Var, str, y37Var);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (m17.j0(m17.G0(lowerCase, "journal_mode", ""), "=", false)) {
                wo4Var = wo4.I;
            }
        }
        if (wo4Var != null) {
            return new z37(ti2Var, str, new a47(ti2Var, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new z37(ti2Var, str) : new a47(ti2Var, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.x.close();
    }

    public final boolean j0() {
        return this.x.j0();
    }
}
