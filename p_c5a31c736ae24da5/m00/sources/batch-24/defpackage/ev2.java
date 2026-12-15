package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ev2 {
    static {
        x80 x80Var = x80.A;
        pr2.j("\"\\");
        pr2.j("\t ,=");
    }

    public static final boolean a(m46 m46Var) {
        if (t73.d((String) m46Var.x.z, "HEAD")) {
            return false;
        }
        int i = m46Var.A;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || rq7.j(m46Var) != -1) {
            return true;
        }
        String strA = m46Var.C.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        return "chunked".equalsIgnoreCase(strA);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01db */
    /* JADX WARN: Code duplicated, block: B:104:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:106:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:18:0x0074 */
    /* JADX WARN: Code duplicated, block: B:97:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:98:0x01d6 */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x01d6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(du0 du0Var, jv2 jv2Var, fr2 fr2Var) {
        List listUnmodifiableList;
        int i;
        cu0 cu0Var;
        long j;
        cu0 cu0Var2;
        String strSubstring;
        du0Var.getClass();
        jv2Var.getClass();
        fr2Var.getClass();
        if (du0Var == du0.e) {
            return;
        }
        Pattern pattern = cu0.j;
        List listG = fr2Var.g("Set-Cookie");
        int size = listG.size();
        int i2 = 0;
        int i3 = 0;
        ArrayList arrayList = null;
        while (i3 < size) {
            String str = (String) listG.get(i3);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iG = rq7.g(str, ';', i2, i2, 6);
            char c2 = '=';
            int iG2 = rq7.g(str, '=', i2, iG, 2);
            if (iG2 == iG) {
                i = i2;
                cu0Var = null;
            } else {
                int iM = rq7.m(i2, iG2, str);
                String strSubstring2 = str.substring(iM, rq7.n(iM, iG2, str));
                if (strSubstring2.length() != 0 && rq7.l(strSubstring2) == -1) {
                    int iM2 = rq7.m(iG2 + 1, iG, str);
                    String strSubstring3 = str.substring(iM2, rq7.n(iM2, iG, str));
                    if (rq7.l(strSubstring3) == -1) {
                        int i4 = iG + 1;
                        int length = str.length();
                        int i5 = i2;
                        int i6 = i5;
                        int i7 = i6;
                        long j2 = -1;
                        long jX = 253402300799999L;
                        String strSubstring4 = null;
                        String str2 = null;
                        boolean z = true;
                        while (true) {
                            if (i4 >= length) {
                                if (j2 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    j = (j3 < jCurrentTimeMillis || j3 > 253402300799999L) ? 253402300799999L : j3;
                                } else {
                                    j = jX;
                                }
                                String str3 = jv2Var.d;
                                if (str2 == null) {
                                    str2 = str3;
                                    if (str3.length() == str2.length() && PublicSuffixDatabase.g.a(str2) == null) {
                                        i = 0;
                                        cu0Var2 = null;
                                    } else {
                                        i = 0;
                                        if (strSubstring4 != null || !u17.h0(strSubstring4, "/", false)) {
                                            String strB = jv2Var.b();
                                            int iU0 = m17.u0(strB, '/', 0, 6);
                                            strSubstring4 = iU0 != 0 ? strB.substring(0, iU0) : "/";
                                        }
                                        cu0Var2 = new cu0(strSubstring2, strSubstring3, j, str2, strSubstring4, i7, i5, i6, z);
                                    }
                                } else if (!t73.d(str3, str2) && (!u17.a0(str3, str2, false) || str3.charAt((str3.length() - str2.length()) - 1) != '.' || rq7.f.b(str3))) {
                                    i = 0;
                                    cu0Var2 = null;
                                } else if (str3.length() == str2.length()) {
                                    i = 0;
                                    if (strSubstring4 != null) {
                                        String strB2 = jv2Var.b();
                                        int iU1 = m17.u0(strB2, '/', 0, 6);
                                        strSubstring4 = iU1 != 0 ? strB2.substring(0, iU1) : "/";
                                    } else {
                                        String strB3 = jv2Var.b();
                                        int iU2 = m17.u0(strB3, '/', 0, 6);
                                        strSubstring4 = iU2 != 0 ? strB3.substring(0, iU2) : "/";
                                    }
                                    cu0Var2 = new cu0(strSubstring2, strSubstring3, j, str2, strSubstring4, i7, i5, i6, z);
                                } else {
                                    i = 0;
                                    if (strSubstring4 != null) {
                                        String strB4 = jv2Var.b();
                                        int iU3 = m17.u0(strB4, '/', 0, 6);
                                        strSubstring4 = iU3 != 0 ? strB4.substring(0, iU3) : "/";
                                    } else {
                                        String strB5 = jv2Var.b();
                                        int iU4 = m17.u0(strB5, '/', 0, 6);
                                        strSubstring4 = iU4 != 0 ? strB5.substring(0, iU4) : "/";
                                    }
                                    cu0Var2 = new cu0(strSubstring2, strSubstring3, j, str2, strSubstring4, i7, i5, i6, z);
                                }
                                cu0Var = cu0Var2;
                                break;
                            }
                            int iE = rq7.e(str, c, i4, length);
                            int iE2 = rq7.e(str, c2, i4, iE);
                            int iM3 = rq7.m(i4, iE2, str);
                            String strSubstring5 = str.substring(iM3, rq7.n(iM3, iE2, str));
                            if (iE2 < iE) {
                                int iM4 = rq7.m(iE2 + 1, iE, str);
                                strSubstring = str.substring(iM4, rq7.n(iM4, iE, str));
                            } else {
                                strSubstring = "";
                            }
                            try {
                                if (strSubstring5.equalsIgnoreCase("expires")) {
                                    jX = sn2.x(strSubstring.length(), strSubstring);
                                } else {
                                    if (strSubstring5.equalsIgnoreCase("max-age")) {
                                        try {
                                            j2 = Long.parseLong(strSubstring);
                                            if (j2 <= 0) {
                                                j2 = Long.MIN_VALUE;
                                            }
                                        } catch (NumberFormatException e) {
                                            Pattern patternCompile = Pattern.compile("-?\\d+");
                                            patternCompile.getClass();
                                            if (!patternCompile.matcher(strSubstring).matches()) {
                                                throw e;
                                            }
                                            j2 = u17.h0(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                        }
                                    } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                        if (u17.a0(strSubstring, ".", false)) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        String strH = zj4.H(m17.z0(strSubstring, "."));
                                        if (strH == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        str2 = strH;
                                        z = false;
                                    } else if (strSubstring5.equalsIgnoreCase("path")) {
                                        strSubstring4 = strSubstring;
                                    } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                        i7 = 1;
                                    } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                        i5 = 1;
                                    }
                                    i4 = iE + 1;
                                    c = ';';
                                    c2 = '=';
                                }
                                i6 = 1;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                            }
                            i4 = iE + 1;
                            c = ';';
                            c2 = '=';
                        }
                    } else {
                        i = i2;
                        cu0Var = null;
                    }
                } else {
                    i = i2;
                    cu0Var = null;
                }
            }
            if (cu0Var != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cu0Var);
            }
            i3++;
            i2 = i;
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = dr1.x;
        }
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        du0Var.k(jv2Var, listUnmodifiableList);
    }
}
