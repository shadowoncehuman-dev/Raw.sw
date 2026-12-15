package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zn8 {
    public static final g06 a = e33.s("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"});

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final boolean b(sk8 sk8Var, l06 l06Var, l06 l06Var2, xq6 xq6Var, char[] cArr, int i, int i2, int i3, String str, String str2, String str3, boolean z, boolean z2) {
        yn8 yn8Var;
        char c;
        int iC = c(sk8Var);
        if (iC > 0 && (i2 != 1 || i != 1)) {
            cArr[iC] = '2';
        }
        if (g(sk8Var, l06Var2) == tk8.y) {
            c = '3';
        } else {
            if (sk8Var == sk8.y && i3 == 1 && xq6Var.A.equals(str)) {
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = '1';
                }
                return true;
            }
            if (l06Var.containsKey(sk8Var) && (yn8Var = (yn8) l06Var.get(sk8Var)) != null) {
                int iOrdinal = yn8Var.ordinal();
                tk8 tk8Var = tk8.A;
                if (iOrdinal != 0) {
                    tk8 tk8Var2 = tk8.z;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return g(sk8Var, l06Var2) == tk8Var ? f(sk8Var, cArr, str3, z2) : e(sk8Var, cArr, str2, z);
                        }
                        if (iOrdinal == 3) {
                            return g(sk8Var, l06Var2) == tk8Var2 ? e(sk8Var, cArr, str2, z) : f(sk8Var, cArr, str3, z2);
                        }
                        c = '0';
                    } else if (g(sk8Var, l06Var2) != tk8Var2) {
                        return f(sk8Var, cArr, str3, z2);
                    }
                } else if (g(sk8Var, l06Var2) != tk8Var) {
                    return e(sk8Var, cArr, str2, z);
                }
                c = '8';
            } else {
                c = '0';
            }
        }
        if (iC <= 0 || cArr[iC] == '2') {
            return false;
        }
        cArr[iC] = c;
        return false;
    }

    public static final int c(sk8 sk8Var) {
        if (sk8Var == sk8.y) {
            return 1;
        }
        if (sk8Var == sk8.A) {
            return 2;
        }
        if (sk8Var == sk8.B) {
            return 3;
        }
        return sk8Var == sk8.C ? 4 : -1;
    }

    public static final String d(sk8 sk8Var, String str, String str2) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < sk8Var.a()) ? "0" : String.valueOf(str.charAt(sk8Var.a() - 1));
        if (!TextUtils.isEmpty(str2) && str2.length() >= sk8Var.a()) {
            strValueOf = String.valueOf(str2.charAt(sk8Var.a() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    public static final boolean e(sk8 sk8Var, char[] cArr, String str, boolean z) {
        char c;
        int iC = c(sk8Var);
        if (!z) {
            c = '4';
        } else {
            if (str.length() >= sk8Var.a()) {
                char cCharAt = str.charAt(sk8Var.a() - 1);
                boolean z2 = cCharAt == '1';
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = cCharAt != '1' ? '6' : '1';
                }
                return z2;
            }
            c = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c;
        }
        return false;
    }

    public static final boolean f(sk8 sk8Var, char[] cArr, String str, boolean z) {
        char c;
        int iC = c(sk8Var);
        if (!z) {
            c = '5';
        } else {
            if (str.length() >= sk8Var.a()) {
                char cCharAt = str.charAt(sk8Var.a() - 1);
                boolean z2 = cCharAt == '1';
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = cCharAt != '1' ? '7' : '1';
                }
                return z2;
            }
            c = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c;
        }
        return false;
    }

    public static final tk8 g(sk8 sk8Var, l06 l06Var) {
        Object obj = l06Var.get(sk8Var);
        if (obj == null) {
            obj = tk8.B;
        }
        return (tk8) obj;
    }
}
