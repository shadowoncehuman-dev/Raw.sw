package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a46 {
    public static final a46 a = new a46();
    public static final LinkedHashMap b = new LinkedHashMap();

    public final int a(Context context, String str, String str2) {
        if (str.length() == 0) {
            return -1;
        }
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String strF0 = u17.f0(lowerCase, "-", "_");
        String strI = bv0.i(str2, "/", strF0);
        synchronized (this) {
            LinkedHashMap linkedHashMap = b;
            Integer num = (Integer) linkedHashMap.get(strI);
            if (num != null) {
                return num.intValue();
            }
            int identifier = context.getResources().getIdentifier(strF0, str2, context.getPackageName());
            linkedHashMap.put(strI, Integer.valueOf(identifier));
            return identifier;
        }
    }
}
