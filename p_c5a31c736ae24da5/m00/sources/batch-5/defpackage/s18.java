package defpackage;

import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s18 {
    /* JADX WARN: Code duplicated, block: B:21:0x0038 */
    /* JADX WARN: Code duplicated, block: B:28:0x0050 */
    public static final String a(s18 s18Var, String str) {
        String scheme;
        s18Var.getClass();
        try {
            URI uri = new URI(str);
            String scheme2 = uri.getScheme();
            if (scheme2 != null) {
                int iHashCode = scheme2.hashCode();
                scheme = "http";
                if (iHashCode != 3804) {
                    if (iHashCode != 118039) {
                        if (iHashCode != 3213448) {
                            if (iHashCode == 99617003 && scheme2.equals("https")) {
                                scheme = uri.getScheme();
                            } else {
                                scheme = "";
                            }
                        } else if (scheme2.equals("http")) {
                            scheme = uri.getScheme();
                        } else {
                            scheme = "";
                        }
                    } else if (scheme2.equals("wss")) {
                        scheme = "https";
                    } else {
                        scheme = "";
                    }
                } else if (!scheme2.equals("ws")) {
                    scheme = "";
                }
            } else {
                scheme = "";
            }
            if (uri.getPort() == -1) {
                return scheme + "://" + uri.getHost();
            }
            return scheme + "://" + uri.getHost() + ":" + uri.getPort();
        } catch (URISyntaxException unused) {
            p70.s(dr0.j("Unable to set ", str, " as default origin header"));
            return null;
        }
    }
}
