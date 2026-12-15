package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class eb7 {
    public static final db7 a = new db7("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    public static final db7 b = new db7("yyyy-MM-dd'T'HH:mm:ss'Z'");

    public static String a(Date date) {
        date.getClass();
        Object obj = b.get();
        obj.getClass();
        String str = ((SimpleDateFormat) obj).format(date);
        str.getClass();
        return str;
    }

    public static String b(Date date) {
        Object obj = a.get();
        obj.getClass();
        String str = ((SimpleDateFormat) obj).format(date);
        str.getClass();
        return str;
    }

    public static String c() {
        return b(new Date());
    }
}
