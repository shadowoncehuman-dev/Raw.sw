package defpackage;

import android.text.TextUtils;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zv3 {
    public static final List a = hl0.T(new String[]{"US", "LR", "MM"});
    public static final List b = hl0.T(new String[]{"AG", "BZ", "VG", "FM", "MH", "MS", "KN", "BS", "CY", "TC", "US", "LR", "PW", "KY"});

    public static final String a(Locale locale) {
        Object z46Var;
        try {
            String country = locale.getCountry();
            boolean zIsEmpty = TextUtils.isEmpty(country);
            z46Var = country;
            if (zIsEmpty) {
                z46Var = null;
            }
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        return (String) (z46Var instanceof z46 ? null : z46Var);
    }

    public static final String b(Locale locale) {
        Object z46Var;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("get", String.class).invoke(cls, "ro.miui.region");
            objInvoke.getClass();
            z46Var = (String) objInvoke;
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            z46Var = null;
        }
        String str = (String) z46Var;
        if (str == null) {
            str = "";
        }
        return str.length() == 0 ? a(locale) : str;
    }
}
