package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class n17 extends vv {
    public static String S(String str) {
        return ij6.U(new se7(new cl(6, str), new tw0("    ", 12)), "\n");
    }

    public static String T(String str) {
        int length;
        Comparable comparable;
        List listW0 = m17.w0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listW0) {
            if (!m17.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!f66.u(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listW0.size();
        int size = listW0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listW0) {
            int i = length + 1;
            if (length < 0) {
                hl0.c0();
                throw null;
            }
            String str3 = (String) obj2;
            String strL0 = ((length == 0 || length == size) && m17.s0(str3)) ? null : m17.l0(iIntValue, str3);
            if (strL0 != null) {
                arrayList3.add(strL0);
            }
            length = i;
        }
        StringBuilder sb = new StringBuilder(length3);
        gl0.G0(arrayList3, sb, "\n", null, null, null, 124);
        return sb.toString();
    }

    public static String U(String str) {
        if (m17.s0("|")) {
            p70.s("marginPrefix must be non-blank string.");
            return null;
        }
        List listW0 = m17.w0(str);
        int length = str.length();
        listW0.size();
        int size = listW0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listW0) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && m17.s0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!f66.u(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && u17.g0(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        gl0.G0(arrayList, sb, "\n", null, null, null, 124);
        return sb.toString();
    }
}
