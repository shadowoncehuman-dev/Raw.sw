package defpackage;

import android.webkit.CookieManager;
import java.net.CookieHandler;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ze2 extends CookieHandler {
    public CookieManager a;

    public final CookieManager a() {
        if (this.a == null) {
            try {
                this.a = CookieManager.getInstance();
            } catch (IllegalArgumentException | Exception unused) {
                return null;
            }
        }
        return this.a;
    }

    @Override // java.net.CookieHandler
    public final Map get(URI uri, Map map) {
        uri.getClass();
        map.getClass();
        CookieManager cookieManagerA = a();
        String cookie = cookieManagerA != null ? cookieManagerA.getCookie(uri.toString()) : null;
        return (cookie == null || cookie.length() == 0) ? er1.x : y14.R(new Pair("Cookie", hl0.S(cookie)));
    }

    @Override // java.net.CookieHandler
    public final void put(URI uri, Map map) {
        uri.getClass();
        map.getClass();
        String string = uri.toString();
        string.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            if (u17.b0(str, "Set-cookie", true) || u17.b0(str, "Set-cookie2", true)) {
                list.getClass();
                for (String str2 : list) {
                    CookieManager cookieManagerA = a();
                    if (cookieManagerA != null) {
                        cookieManagerA.setCookie(string, str2, null);
                    }
                }
                CookieManager cookieManagerA2 = a();
                if (cookieManagerA2 != null) {
                    cookieManagerA2.flush();
                }
            }
        }
    }
}
