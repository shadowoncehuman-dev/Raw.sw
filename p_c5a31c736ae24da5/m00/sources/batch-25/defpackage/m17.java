package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class m17 extends u17 {
    public static String A0(String str, String str2) {
        str.getClass();
        return u17.a0(str, str2, false) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static final void B0(int i) {
        if (i >= 0) {
            return;
        }
        p70.q(pa3.g(i, "Limit must be non-negative, but was "));
    }

    public static final List C0(int i, CharSequence charSequence, String str) {
        B0(i);
        int iO0 = o0(charSequence, str, 0, false);
        if (iO0 == -1 || i == 1) {
            return hl0.S(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iO0).toString());
            length = str.length() + iO0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iO0 = o0(charSequence, str, length, false);
        } while (iO0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List D0(CharSequence charSequence, String[] strArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return C0(i2, charSequence, str);
            }
        }
        B0(i2);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        td1<l63> td1Var = new td1(charSequence, i2, new l82(7, listAsList));
        ArrayList arrayList = new ArrayList(il0.j0(new bl(5, td1Var), 10));
        for (l63 l63Var : td1Var) {
            l63Var.getClass();
            arrayList.add(charSequence.subSequence(l63Var.x, l63Var.y + 1).toString());
        }
        return arrayList;
    }

    public static List E0(String str, char[] cArr) {
        str.getClass();
        if (cArr.length == 1) {
            return C0(0, str, String.valueOf(cArr[0]));
        }
        B0(0);
        td1<l63> td1Var = new td1(str, 0, new l82(6, cArr));
        ArrayList arrayList = new ArrayList(il0.j0(new bl(5, td1Var), 10));
        for (l63 l63Var : td1Var) {
            l63Var.getClass();
            arrayList.add(str.subSequence(l63Var.x, l63Var.y + 1).toString());
        }
        return arrayList;
    }

    public static boolean F0(String str, char c) {
        return str.length() > 0 && f66.m(str.charAt(0), c, false);
    }

    public static String G0(String str, String str2, String str3) {
        int iQ0 = q0(str, str2, 0, false, 6);
        return iQ0 == -1 ? str3 : str.substring(str2.length() + iQ0, str.length());
    }

    public static String H0(String str, char c) {
        str.getClass();
        str.getClass();
        int iU0 = u0(str, c, 0, 6);
        return iU0 == -1 ? str : str.substring(iU0 + 1, str.length());
    }

    public static String I0(String str, String str2) {
        int iV0 = v0(str, 0, 6, str2);
        return iV0 == -1 ? str : str.substring(str2.length() + iV0, str.length());
    }

    public static String J0(String str, char c) {
        str.getClass();
        str.getClass();
        int iP0 = p0(str, c, 0, 6);
        return iP0 == -1 ? str : str.substring(0, iP0);
    }

    public static String K0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iQ0 = q0(str, str2, 0, false, 6);
        return iQ0 == -1 ? str : str.substring(0, iQ0);
    }

    public static String L0(char c, String str, String str2) {
        int iU0 = u0(str, c, 0, 6);
        return iU0 == -1 ? str2 : str.substring(0, iU0);
    }

    public static String M0(int i, String str) {
        str.getClass();
        if (i < 0) {
            p70.q(bv0.g("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static Boolean N0(String str) {
        str.getClass();
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static CharSequence O0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zU = f66.u(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zU) {
                    break;
                }
                length--;
            } else if (zU) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String P0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static ArrayList i0(String str) {
        str.getClass();
        ak4.g(2, 2);
        int length = str.length();
        int i = 0;
        ArrayList arrayList = new ArrayList((length / 2) + (length % 2 == 0 ? 0 : 1));
        while (i >= 0 && i < length) {
            int i2 = i + 2;
            CharSequence charSequenceSubSequence = str.subSequence(i, (i2 < 0 || i2 > length) ? length : i2);
            charSequenceSubSequence.getClass();
            arrayList.add(charSequenceSubSequence.toString());
            i = i2;
        }
        return arrayList;
    }

    public static boolean j0(CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        return q0(charSequence, str, 0, z, 2) >= 0;
    }

    public static boolean k0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return p0(charSequence, c, 0, 2) >= 0;
    }

    public static String l0(int i, String str) {
        str.getClass();
        if (i < 0) {
            p70.q(bv0.g("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String m0(int i, String str) {
        str.getClass();
        if (i < 0) {
            p70.q(bv0.g("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return M0(length, str);
    }

    public static boolean n0(String str, char c) {
        return str.length() > 0 && f66.m(str.charAt(str.length() - 1), c, false);
    }

    public static final int o0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        l63 l63Var = new l63(i, length, 1);
        boolean z2 = charSequence instanceof String;
        int i2 = l63Var.z;
        int i3 = l63Var.y;
        int i4 = l63Var.x;
        if (!z2 || !(str instanceof String)) {
            boolean z3 = z;
            if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
                while (true) {
                    CharSequence charSequence2 = charSequence;
                    boolean z4 = z3;
                    int i5 = i4;
                    if (y0(str, 0, charSequence2, i5, str.length(), z4)) {
                        return i5;
                    }
                    if (i5 != i3) {
                        i4 = i5 + i2;
                        charSequence = charSequence2;
                        z3 = z4;
                    }
                }
            }
        } else if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
            int i6 = i4;
            while (true) {
                String str2 = str;
                boolean z5 = z;
                if (u17.c0(0, i6, str.length(), str2, (String) charSequence, z5)) {
                    return i6;
                }
                if (i6 != i3) {
                    i6 += i2;
                    str = str2;
                    z = z5;
                }
            }
        }
        return -1;
    }

    public static int p0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? r0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int q0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o0(charSequence, str, i, z);
    }

    public static final int r0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(zk.o0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (f66.m(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static boolean s0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!f66.u(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char t0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        a66.k("Char sequence is empty.");
        return (char) 0;
    }

    public static int u0(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            str.getClass();
            i = str.length() - 1;
        }
        str.getClass();
        return str.lastIndexOf(c, i);
    }

    public static int v0(String str, int i, int i2, String str2) {
        if ((i2 & 2) != 0) {
            str.getClass();
            i = str.length() - 1;
        }
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, i);
    }

    public static List w0(String str) {
        bs3 bs3Var = new bs3(str);
        if (!bs3Var.hasNext()) {
            return dr1.x;
        }
        Object next = bs3Var.next();
        if (!bs3Var.hasNext()) {
            return hl0.S(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (bs3Var.hasNext()) {
            arrayList.add(bs3Var.next());
        }
        return arrayList;
    }

    public static String x0(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            p70.s(bv0.g("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean y0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!f66.m(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String z0(String str, String str2) {
        str.getClass();
        return u17.h0(str, str2, false) ? str.substring(str2.length()) : str;
    }
}
