package defpackage;

import android.util.StateSet;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class iv2 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public iv2(u8 u8Var, rr5 rr5Var, ya0 ya0Var, vu1 vu1Var) {
        List listK;
        this.a = 1;
        rr5Var.getClass();
        vu1Var.getClass();
        this.d = u8Var;
        this.e = rr5Var;
        this.f = ya0Var;
        this.g = vu1Var;
        dr1 dr1Var = dr1.x;
        this.h = dr1Var;
        this.i = dr1Var;
        this.c = new ArrayList();
        jv2 jv2Var = u8Var.i;
        Proxy proxy = u8Var.g;
        jv2Var.getClass();
        if (proxy != null) {
            listK = hl0.S(proxy);
        } else {
            URI uriI = jv2Var.i();
            if (uriI.getHost() == null) {
                listK = rq7.k(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = u8Var.h.select(uriI);
                listK = (listSelect == null || listSelect.isEmpty()) ? rq7.k(Proxy.NO_PROXY) : rq7.w(listSelect);
            }
        }
        this.h = listK;
        this.b = 0;
    }

    public void a(int[] iArr, am6 am6Var) {
        int i = this.b;
        if (i == 0 || iArr.length == 0) {
            this.d = am6Var;
        }
        int[][] iArr2 = (int[][]) this.e;
        if (i >= iArr2.length) {
            int i2 = i + 10;
            int[][] iArr3 = new int[i2][];
            System.arraycopy(iArr2, 0, iArr3, 0, i);
            this.e = iArr3;
            am6[] am6VarArr = new am6[i2];
            System.arraycopy((am6[]) this.f, 0, am6VarArr, 0, i);
            this.f = am6VarArr;
        }
        int[][] iArr4 = (int[][]) this.e;
        int i3 = this.b;
        iArr4[i3] = iArr;
        ((am6[]) this.f)[i3] = am6Var;
        this.b = i3 + 1;
    }

    public jv2 b() {
        ArrayList arrayList;
        String str = (String) this.d;
        if (str == null) {
            a66.m("scheme == null");
            return null;
        }
        String strY = wo4.y((String) this.e, 0, 0, 7);
        String strY2 = wo4.y((String) this.f, 0, 0, 7);
        String str2 = (String) this.g;
        if (str2 == null) {
            a66.m("host == null");
            return null;
        }
        int iC = c();
        ArrayList arrayList2 = (ArrayList) this.c;
        ArrayList arrayList3 = new ArrayList(il0.j0(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(wo4.y((String) it.next(), 0, 0, 7));
        }
        ArrayList<String> arrayList4 = (ArrayList) this.i;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(il0.j0(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList5.add(str3 != null ? wo4.y(str3, 0, 0, 3) : null);
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        String str4 = (String) this.h;
        return new jv2(str, strY, strY2, str2, iC, arrayList3, arrayList, str4 != null ? wo4.y(str4, 0, 0, 7) : null, toString());
    }

    public int c() {
        int i = this.b;
        if (i != -1) {
            return i;
        }
        String str = (String) this.d;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public void d(String str) {
        this.i = str != null ? wo4.A(wo4.i(str, 0, 0, " \"'<>#", 211)) : null;
    }

    public boolean e() {
        return this.b < ((List) this.h).size() || !((ArrayList) this.c).isEmpty();
    }

    public void f() {
        this.d = new am6();
        this.e = new int[10][];
        this.f = new am6[10];
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007f */
    public void g(jv2 jv2Var, String str) {
        int i;
        byte b;
        int i2;
        byte b2;
        int iF;
        int i3;
        char cCharAt;
        ArrayList arrayList = (ArrayList) this.c;
        str.getClass();
        byte[] bArr = rq7.a;
        int iM = rq7.m(0, str.length(), str);
        int iN = rq7.n(iM, str.length(), str);
        byte b3 = -1;
        if (iN - iM >= 2) {
            char cCharAt2 = str.charAt(iM);
            if ((t73.g(cCharAt2, 97) >= 0 && t73.g(cCharAt2, 122) <= 0) || (t73.g(cCharAt2, 65) >= 0 && t73.g(cCharAt2, 90) <= 0)) {
                i = iM + 1;
                while (true) {
                    if (i < iN) {
                        char cCharAt3 = str.charAt(i);
                        if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            if (cCharAt3 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i++;
                    }
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        int i4 = 1;
        if (i != -1) {
            if (u17.g0(iM, str, "https:", true)) {
                this.d = "https";
                iM += 6;
            } else {
                if (!u17.g0(iM, str, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + '\'');
                }
                this.d = "http";
                iM += 5;
            }
        } else {
            if (jv2Var == null) {
                p70.s("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? m17.M0(6, str).concat("...") : str));
                return;
            }
            this.d = jv2Var.a;
        }
        int i5 = iM;
        int i6 = 0;
        while (true) {
            b = 47;
            i2 = i4;
            b2 = 92;
            if (i5 >= iN || !((cCharAt = str.charAt(i5)) == '\\' || cCharAt == '/')) {
                break;
            }
            i6++;
            i5++;
            i4 = i2;
        }
        byte b4 = 35;
        if (i6 >= 2 || jv2Var == null || !t73.d(jv2Var.a, (String) this.d)) {
            int i7 = iM + i6;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                iF = rq7.f(str, i7, iN, "@/\\?#");
                byte bCharAt = iF != iN ? str.charAt(iF) : b3;
                if (bCharAt == b3 || bCharAt == b4 || bCharAt == b || bCharAt == b2 || bCharAt == 63) {
                    break;
                }
                if (bCharAt != 64) {
                    b4 = 35;
                } else {
                    if (i8 == 0) {
                        int iE = rq7.e(str, ':', i7, iF);
                        String strI = wo4.i(str, i7, iE, " \"':;<=>@[]^`{}|/\\?#", 240);
                        if (i9 != 0) {
                            strI = pa3.n(new StringBuilder(), (String) this.e, "%40", strI);
                        }
                        this.e = strI;
                        if (iE != iF) {
                            this.f = wo4.i(str, iE + 1, iF, " \"':;<=>@[]^`{}|/\\?#", 240);
                            i8 = i2;
                        }
                        i9 = i2;
                    } else {
                        this.f = ((String) this.f) + "%40" + wo4.i(str, i7, iF, " \"':;<=>@[]^`{}|/\\?#", 240);
                    }
                    i7 = iF + 1;
                    b = 47;
                    b4 = 35;
                    b3 = -1;
                    b2 = 92;
                }
            }
            int i10 = i7;
            while (true) {
                if (i10 >= iF) {
                    i10 = iF;
                    break;
                }
                char cCharAt4 = str.charAt(i10);
                if (cCharAt4 == '[') {
                    do {
                        i10++;
                        if (i10 >= iF) {
                            break;
                        }
                    } while (str.charAt(i10) != ']');
                } else if (cCharAt4 == ':') {
                    break;
                }
                i10++;
            }
            int i11 = i10 + 1;
            if (i11 < iF) {
                this.g = zj4.H(wo4.y(str, i7, i10, 4));
                try {
                    i3 = Integer.parseInt(wo4.i(str, i11, iF, "", 248));
                    if (i2 > i3 || i3 >= 65536) {
                        i3 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.b = i3;
                if (i3 == -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i11, iF) + '\"').toString());
                }
            } else {
                int i12 = -1;
                this.g = zj4.H(wo4.y(str, i7, i10, 4));
                String str2 = (String) this.d;
                str2.getClass();
                if (str2.equals("http")) {
                    i12 = 80;
                } else if (str2.equals("https")) {
                    i12 = 443;
                }
                this.b = i12;
            }
            if (((String) this.g) == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i7, i10) + '\"').toString());
            }
            iM = iF;
        } else {
            this.e = jv2Var.e();
            this.f = jv2Var.a();
            this.g = jv2Var.d;
            this.b = jv2Var.e;
            arrayList.clear();
            arrayList.addAll(jv2Var.c());
            if (iM == iN || str.charAt(iM) == '#') {
                d(jv2Var.d());
            }
        }
        int iF2 = rq7.f(str, iM, iN, "?#");
        if (iM != iF2) {
            char cCharAt5 = str.charAt(iM);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList.clear();
                arrayList.add("");
                iM++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (iM < iF2) {
                int iF3 = rq7.f(str, iM, iF2, "/\\");
                boolean z = iF3 < iF2;
                String strI2 = wo4.i(str, iM, iF3, " \"<>^`{}|/\\?#", 240);
                if (!strI2.equals(".") && !strI2.equalsIgnoreCase("%2e")) {
                    if (!strI2.equals("..") && !strI2.equalsIgnoreCase("%2e.") && !strI2.equalsIgnoreCase(".%2e") && !strI2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) bv0.d(1, arrayList)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, strI2);
                        } else {
                            arrayList.add(strI2);
                        }
                        if (z) {
                            arrayList.add("");
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add("");
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                }
                iM = z ? iF3 + 1 : iF3;
            }
        }
        if (iF2 < iN && str.charAt(iF2) == '?') {
            int iE2 = rq7.e(str, '#', iF2, iN);
            this.i = wo4.A(wo4.i(str, iF2 + 1, iE2, " \"'<>#", 208));
            iF2 = iE2;
        }
        if (iF2 >= iN || str.charAt(iF2) != '#') {
            return;
        }
        this.h = wo4.i(str, iF2 + 1, iN, "", 176);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ab */
    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                String str = (String) this.d;
                if (str != null) {
                    sb.append(str);
                    sb.append("://");
                } else {
                    sb.append("//");
                }
                if (((String) this.e).length() > 0 || ((String) this.f).length() > 0) {
                    sb.append((String) this.e);
                    if (((String) this.f).length() > 0) {
                        sb.append(':');
                        sb.append((String) this.f);
                    }
                    sb.append('@');
                }
                String str2 = (String) this.g;
                if (str2 != null) {
                    if (m17.k0(str2, ':')) {
                        sb.append('[');
                        sb.append((String) this.g);
                        sb.append(']');
                    } else {
                        sb.append((String) this.g);
                    }
                }
                int i = -1;
                if (this.b != -1 || ((String) this.d) != null) {
                    int iC = c();
                    String str3 = (String) this.d;
                    if (str3 == null) {
                        sb.append(':');
                        sb.append(iC);
                    } else {
                        if (str3.equals("http")) {
                            i = 80;
                        } else if (str3.equals("https")) {
                            i = 443;
                        }
                        if (iC != i) {
                            sb.append(':');
                            sb.append(iC);
                        }
                    }
                }
                ArrayList arrayList = (ArrayList) this.c;
                arrayList.getClass();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sb.append('/');
                    sb.append((String) arrayList.get(i2));
                }
                if (((ArrayList) this.i) != null) {
                    sb.append('?');
                    ArrayList arrayList2 = (ArrayList) this.i;
                    arrayList2.getClass();
                    wo4.B(sb, arrayList2);
                }
                if (((String) this.h) != null) {
                    sb.append('#');
                    sb.append((String) this.h);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public iv2(am6 am6Var) {
        this.a = 2;
        f();
        a(StateSet.WILD_CARD, am6Var);
    }

    public iv2(int i) {
        this.a = i;
        switch (i) {
            case 2:
                break;
            default:
                this.e = "";
                this.f = "";
                this.b = -1;
                ArrayList arrayList = new ArrayList();
                this.c = arrayList;
                arrayList.add("");
                break;
        }
    }
}
