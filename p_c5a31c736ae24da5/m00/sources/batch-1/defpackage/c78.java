package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c78 implements iz2 {
    public final Resources a;
    public final ConcurrentHashMap b;

    public c78(Resources resources) {
        resources.getClass();
        this.a = resources;
        this.b = new ConcurrentHashMap();
    }

    @Override // defpackage.iz2
    public final bk0 a(or1 or1Var, int i, q33 q33Var, hz2 hz2Var) {
        or1Var.getClass();
        hz2Var.getClass();
        try {
            String str = or1Var.H;
            if (str == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            int iB = b(str);
            Resources resources = this.a;
            ThreadLocal threadLocal = i46.a;
            Drawable drawable = resources.getDrawable(iB, null);
            if (drawable == null) {
                return null;
            }
            u71 u71Var = new u71();
            u71Var.A = drawable;
            return u71Var;
        } catch (Throwable th) {
            g12.h("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }

    public final int b(String str) {
        Integer numY;
        ConcurrentHashMap concurrentHashMap = this.b;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Uri uri = Uri.parse(str);
            uri.getClass();
            if (!"res".equals(dq7.b(uri)) && !"android.resource".equals(dq7.b(uri))) {
                c82.q(uri, "Unsupported uri ");
                return 0;
            }
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.getClass();
            String str2 = (String) gl0.K0(pathSegments);
            if (str2 == null || (numY = t17.Y(str2)) == null) {
                jf4.q(uri.getPath(), "Unable to read resource ID from ");
                return 0;
            }
            concurrentHashMap.put(str, numY);
            obj = numY;
        }
        return ((Number) obj).intValue();
    }
}
