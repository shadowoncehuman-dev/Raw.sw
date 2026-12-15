package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ac8 implements Iterable, vb8 {
    public final String x;

    public ac8(String str) {
        if (str != null) {
            this.x = str;
        } else {
            p70.s("StringValue cannot be null.");
            throw null;
        }
    }

    @Override // defpackage.vb8
    public final Boolean b() {
        return Boolean.valueOf(!this.x.isEmpty());
    }

    @Override // defpackage.vb8
    public final Iterator d() {
        return new xb8(0, this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ac8) {
            return this.x.equals(((ac8) obj).x);
        }
        return false;
    }

    @Override // defpackage.vb8
    public final Double g() {
        String str = this.x;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x02e4 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vb8
    public final vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        String str2;
        int i;
        int i2;
        int i3;
        fk6 fk6Var2;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                p70.s(str.concat(" is not a String function"));
                return null;
            }
        }
        int iHashCode = str.hashCode();
        String strJ = "undefined";
        String str3 = this.x;
        z = false;
        boolean z = false;
        switch (iHashCode) {
            case -1789698943:
                if (str.equals("hasOwnProperty")) {
                    oc8.G("hasOwnProperty", 1, arrayList);
                    vb8 vb8VarE = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0));
                    boolean zEquals = "length".equals(vb8VarE.j());
                    ab8 ab8Var = vb8.u;
                    if (zEquals) {
                        return ab8Var;
                    }
                    double dDoubleValue = vb8VarE.g().doubleValue();
                    return (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str3.length()) ? vb8.v : ab8Var;
                }
                p70.s("Command not supported");
                return null;
            case -1776922004:
                if (str.equals("toString")) {
                    oc8.G("toString", 0, arrayList);
                    return this;
                }
                p70.s("Command not supported");
                return null;
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    oc8.G("toLocaleLowerCase", 0, arrayList);
                    return new ac8(str3.toLowerCase());
                }
                p70.s("Command not supported");
                return null;
            case -1361633751:
                if (str.equals("charAt")) {
                    oc8.I("charAt", 1, arrayList);
                    int iN = arrayList.isEmpty() ? 0 : (int) oc8.N(((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue());
                    return (iN < 0 || iN >= str3.length()) ? vb8.w : new ac8(String.valueOf(str3.charAt(iN)));
                }
                p70.s("Command not supported");
                return null;
            case -1354795244:
                if (str.equals("concat")) {
                    if (!arrayList.isEmpty()) {
                        StringBuilder sb = new StringBuilder(str3);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            sb.append(((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(i4)).j());
                        }
                        return new ac8(sb.toString());
                    }
                    return this;
                }
                p70.s("Command not supported");
                return null;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    oc8.G("toLowerCase", 0, arrayList);
                    return new ac8(str3.toLowerCase(Locale.ENGLISH));
                }
                p70.s("Command not supported");
                return null;
            case -906336856:
                if (str.equals("search")) {
                    oc8.I("search", 1, arrayList);
                    Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j()).matcher(str3);
                    return matcher.find() ? new gb8(Double.valueOf(matcher.start())) : new gb8(Double.valueOf(-1.0d));
                }
                p70.s("Command not supported");
                return null;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    oc8.G("toLocaleUpperCase", 0, arrayList);
                    return new ac8(str3.toUpperCase());
                }
                p70.s("Command not supported");
                return null;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    oc8.I("lastIndexOf", 2, arrayList);
                    String strJ2 = arrayList.size() > 0 ? ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j() : "undefined";
                    double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue();
                    return new gb8(Double.valueOf(str3.lastIndexOf(strJ2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : oc8.N(dDoubleValue2)))));
                }
                p70.s("Command not supported");
                return null;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    oc8.G("toUpperCase", 0, arrayList);
                    return new ac8(str3.toUpperCase(Locale.ENGLISH));
                }
                p70.s("Command not supported");
                return null;
            case 3568674:
                if (str.equals(str2)) {
                    oc8.G("toUpperCase", 0, arrayList);
                    return new ac8(str3.trim());
                }
                p70.s("Command not supported");
                return null;
            case 103668165:
                if (str.equals("match")) {
                    oc8.I("match", 1, arrayList);
                    Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j()).matcher(str3);
                    return matcher2.find() ? new wa8(Arrays.asList(new ac8(matcher2.group()))) : vb8.q;
                }
                p70.s("Command not supported");
                return null;
            case 109526418:
                if (str.equals("slice")) {
                    oc8.I("slice", 2, arrayList);
                    double dN = oc8.N(!arrayList.isEmpty() ? ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue() : 0.0d);
                    double dMax = dN < 0.0d ? Math.max(((double) str3.length()) + dN, 0.0d) : Math.min(dN, str3.length());
                    double dN2 = oc8.N(arrayList.size() > 1 ? ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue() : str3.length());
                    int i5 = (int) dMax;
                    return new ac8(str3.substring(i5, Math.max(0, ((int) (dN2 < 0.0d ? Math.max(((double) str3.length()) + dN2, 0.0d) : Math.min(dN2, str3.length()))) - i5) + i5));
                }
                p70.s("Command not supported");
                return null;
            case 109648666:
                if (str.equals("split")) {
                    oc8.I("split", 2, arrayList);
                    if (str3.length() == 0) {
                        return new wa8(Arrays.asList(this));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList2.add(this);
                    } else {
                        String strJ3 = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j();
                        long jM = arrayList.size() > 1 ? ((long) oc8.M(((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue())) & 4294967295L : 2147483647L;
                        if (jM == 0) {
                            return new wa8();
                        }
                        String[] strArrSplit = str3.split(Pattern.quote(strJ3), ((int) jM) + 1);
                        int length = strArrSplit.length;
                        if (!strJ3.isEmpty() || length <= 0) {
                            i2 = length;
                            i3 = z;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i2 = length - 1;
                            i3 = zIsEmpty;
                            z = zIsEmpty;
                            if (!strArrSplit[i2].isEmpty()) {
                                i2 = length;
                                i3 = z;
                            }
                        }
                        if (length > jM) {
                            i2--;
                        }
                        while (i3 < i2) {
                            arrayList2.add(new ac8(strArrSplit[i3]));
                            i3++;
                        }
                    }
                    return new wa8(arrayList2);
                }
                p70.s("Command not supported");
                return null;
            case 530542161:
                if (str.equals("substring")) {
                    oc8.I("substring", 2, arrayList);
                    int iN2 = !arrayList.isEmpty() ? (int) oc8.N(((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).g().doubleValue()) : 0;
                    int iN3 = arrayList.size() > 1 ? (int) oc8.N(((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(1)).g().doubleValue()) : str3.length();
                    int iMin = Math.min(Math.max(iN2, 0), str3.length());
                    int iMin2 = Math.min(Math.max(iN3, 0), str3.length());
                    return new ac8(str3.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                }
                p70.s("Command not supported");
                return null;
            case 1094496948:
                if (str.equals("replace")) {
                    oc8.I("replace", 2, arrayList);
                    boolean zIsEmpty2 = arrayList.isEmpty();
                    vb8 vb8VarE2 = vb8.p;
                    if (!zIsEmpty2) {
                        strJ = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j();
                        if (arrayList.size() > 1) {
                            vb8VarE2 = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(1));
                        }
                    }
                    String str4 = strJ;
                    int iIndexOf = str3.indexOf(str4);
                    if (iIndexOf >= 0) {
                        if (vb8VarE2 instanceof jb8) {
                            vb8VarE2 = ((jb8) vb8VarE2).e(fk6Var, Arrays.asList(new ac8(str4), new gb8(Double.valueOf(iIndexOf)), this));
                        }
                        String strSubstring = str3.substring(0, iIndexOf);
                        String strJ4 = vb8VarE2.j();
                        String strSubstring2 = str3.substring(str4.length() + iIndexOf);
                        return new ac8(pa3.n(new StringBuilder(strSubstring.length() + String.valueOf(strJ4).length() + strSubstring2.length()), strSubstring, strJ4, strSubstring2));
                    }
                    return this;
                }
                p70.s("Command not supported");
                return null;
            case 1943291465:
                if (str.equals("indexOf")) {
                    oc8.I("indexOf", 2, arrayList);
                    if (arrayList.size() <= 0) {
                        fk6Var2 = fk6Var;
                    } else {
                        fk6Var2 = fk6Var;
                        strJ = ((ca7) fk6Var2.y).e(fk6Var2, (vb8) arrayList.get(0)).j();
                    }
                    return new gb8(Double.valueOf(str3.indexOf(strJ, (int) oc8.N(arrayList.size() < 2 ? 0.0d : ((ca7) fk6Var2.y).e(fk6Var2, (vb8) arrayList.get(1)).g().doubleValue()))));
                }
                p70.s("Command not supported");
                return null;
            default:
                p70.s("Command not supported");
                return null;
        }
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new xb8(1, this);
    }

    @Override // defpackage.vb8
    public final String j() {
        return this.x;
    }

    @Override // defpackage.vb8
    public final vb8 k() {
        return new ac8(this.x);
    }

    public final String toString() {
        String str = this.x;
        return pa3.n(new StringBuilder(str.length() + 2), "\"", str, "\"");
    }
}
