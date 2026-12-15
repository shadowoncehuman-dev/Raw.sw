package defpackage;

import java.util.Locale;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class x94 {
    public static final Map a = x14.U(new Pair[]{new Pair("mkv", "video/x-matroska"), new Pair("glb", "model/gltf-binary")});

    public static final String a(String str) {
        str.getClass();
        int iU0 = m17.u0(str, '.', 0, 6);
        String strSubstring = (iU0 < 0 || iU0 == str.length() + (-1)) ? null : str.substring(iU0 + 1);
        if (strSubstring == null) {
            return null;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strSubstring.toLowerCase(locale);
        lowerCase.getClass();
        String mimeTypeFromExtension = (String) ie4.b.get(lowerCase);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = ie4.a.getMimeTypeFromExtension(lowerCase);
        }
        return mimeTypeFromExtension == null ? (String) a.get(lowerCase) : mimeTypeFromExtension;
    }
}
