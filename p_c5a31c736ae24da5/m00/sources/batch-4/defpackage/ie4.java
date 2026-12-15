package defpackage;

import android.webkit.MimeTypeMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ie4 {
    public static final MimeTypeMap a;
    public static final Map b;

    static {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        singleton.getClass();
        a = singleton;
        j33.b("image/heif", "heif", "image/heic", "heic").getClass();
        Map mapB = j33.b("heif", "image/heif", "heic", "image/heic");
        mapB.getClass();
        b = mapB;
    }
}
