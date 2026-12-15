package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w36 {
    public static final w36 a = new w36();
    public static final HashMap b = new HashMap();

    public static final Drawable a(Context context, String str) {
        int iB = b(context, str);
        if (iB <= 0) {
            return null;
        }
        Resources resources = context.getResources();
        ThreadLocal threadLocal = i46.a;
        return resources.getDrawable(iB, null);
    }

    public static final int b(Context context, String str) {
        context.getClass();
        if (str == null || str.length() == 0) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strF0 = u17.f0(lowerCase, "-", "_");
        try {
            return Integer.parseInt(strF0);
        } catch (NumberFormatException unused) {
            synchronized (a) {
                try {
                    HashMap map = b;
                    Integer num = (Integer) map.get(strF0);
                    if (num != null) {
                        return num.intValue();
                    }
                    int identifier = context.getResources().getIdentifier(strF0, "drawable", context.getPackageName());
                    map.put(strF0, Integer.valueOf(identifier));
                    return identifier;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final Uri c(Context context, String str) {
        context.getClass();
        int iB = b(context, str);
        if (iB > 0) {
            Uri uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(iB)).build();
            uriBuild.getClass();
            return uriBuild;
        }
        Uri uri = Uri.EMPTY;
        uri.getClass();
        return uri;
    }
}
