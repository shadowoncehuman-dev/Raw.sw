package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u94 {
    public static final g33 f;
    public static final ff0 g;
    public static final HashMap h;
    public static final u94 i;
    public static final pm4 j;
    public final String a;
    public final String b;
    public final g33 c;
    public String d;
    public int e;

    static {
        g33 g33Var;
        String strQ = ml6.Q(StandardCharsets.UTF_8.name());
        ek8.d("charset", strQ);
        tm0 tm0VarA = tm0.a();
        x23 b33Var = (x23) tm0VarA.get("charset");
        if (b33Var == null) {
            c33 c33Var = e33.y;
            ek8.f(4, "expectedSize");
            b33Var = new b33(4);
            tm0VarA.put("charset", b33Var);
        }
        b33Var.a(strQ);
        Collection collectionEntrySet = tm0VarA.entrySet();
        if (((AbstractCollection) collectionEntrySet).isEmpty()) {
            g33Var = br1.D;
        } else {
            rm0<Map.Entry> rm0Var = (rm0) collectionEntrySet;
            qi2 qi2Var = new qi2(rm0Var.y.size());
            int i2 = 0;
            for (Map.Entry entry : rm0Var) {
                Object key = entry.getKey();
                g06 g06VarG = ((b33) entry.getValue()).g();
                qi2Var.Q(key, g06VarG);
                i2 += g06VarG.A;
            }
            g33Var = new g33(qi2Var.h(true), i2);
        }
        f = g33Var;
        gf0 gf0Var = gf0.A;
        gf0 gf0Var2 = gf0.B;
        gf0Var2.getClass();
        lf0 lf0Var = new lf0(gf0Var2);
        gf0Var.getClass();
        g = new ff0(new ff0(new ff0(gf0Var, lf0Var), new jf0(' ', 1)), mf0.b("()<>@,;:\\\"/[]?=").d());
        mf0.b("\"\\\r").d().getClass();
        mf0.b(" \t\r\n");
        h = new HashMap();
        a("*", "*");
        a("text", "*");
        a("image", "*");
        a("audio", "*");
        a("video", "*");
        a("application", "*");
        a("font", "*");
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", "html");
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a("audio", "mp4");
        a("audio", "mpeg");
        a("audio", "ogg");
        a("audio", "webm");
        a("audio", "l16");
        a("audio", "l24");
        a("audio", "basic");
        a("audio", "aac");
        a("audio", "vorbis");
        a("audio", "x-ms-wma");
        a("audio", "x-ms-wax");
        a("audio", "vnd.rn-realaudio");
        a("audio", "vnd.wave");
        a("video", "mp4");
        a("video", "mpeg");
        a("video", "ogg");
        a("video", "quicktime");
        a("video", "webm");
        a("video", "x-ms-wmv");
        a("video", "x-flv");
        a("video", "3gpp");
        a("video", "3gpp2");
        b("application", "xml");
        b("application", "atom+xml");
        a("application", "x-bzip2");
        b("application", "dart");
        a("application", "vnd.apple.pkpass");
        a("application", "vnd.ms-fontobject");
        a("application", "epub+zip");
        a("application", "x-www-form-urlencoded");
        a("application", "pkcs12");
        a("application", "binary");
        a("application", "geo+json");
        a("application", "x-gzip");
        a("application", "hal+json");
        b("application", "javascript");
        a("application", "jose");
        a("application", "jose+json");
        i = b("application", "json");
        a("application", "jwt");
        b("application", "manifest+json");
        a("application", "vnd.google-earth.kml+xml");
        a("application", "vnd.google-earth.kmz");
        a("application", "mbox");
        a("application", "x-apple-aspen-config");
        a("application", "vnd.ms-excel");
        a("application", "vnd.ms-outlook");
        a("application", "vnd.ms-powerpoint");
        a("application", "msword");
        a("application", "dash+xml");
        a("application", "wasm");
        a("application", "x-nacl");
        a("application", "x-pnacl");
        a("application", "octet-stream");
        a("application", "ogg");
        a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a("application", "vnd.oasis.opendocument.graphics");
        a("application", "vnd.oasis.opendocument.presentation");
        a("application", "vnd.oasis.opendocument.spreadsheet");
        a("application", "vnd.oasis.opendocument.text");
        b("application", "opensearchdescription+xml");
        a("application", "pdf");
        a("application", "postscript");
        a("application", "protobuf");
        b("application", "rdf+xml");
        b("application", "rtf");
        a("application", "font-sfnt");
        a("application", "x-shockwave-flash");
        a("application", "vnd.sketchup.skp");
        b("application", "soap+xml");
        a("application", "x-tar");
        a("application", "font-woff");
        a("application", "font-woff2");
        b("application", "xhtml+xml");
        b("application", "xrd+xml");
        a("application", "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        j = new pm4(18, new ic3("; ", 0));
    }

    public u94(String str, String str2, g33 g33Var) {
        this.a = str;
        this.b = str2;
        this.c = g33Var;
    }

    public static void a(String str, String str2) {
        u94 u94Var = new u94(str, str2, br1.D);
        h.put(u94Var, u94Var);
    }

    public static u94 b(String str, String str2) {
        u94 u94Var = new u94(str, str2, f);
        h.put(u94Var, u94Var);
        StandardCharsets.UTF_8.getClass();
        return u94Var;
    }

    public final w14 c() {
        return new w14(this.c.g(), new rr5(21, new g84(25)));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u94)) {
            return false;
        }
        u94 u94Var = (u94) obj;
        return this.a.equals(u94Var.a) && this.b.equals(u94Var.b) && c().equals(u94Var.c());
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.a, this.b, c()});
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        g33 g33Var = this.c;
        if (g33Var.C != 0) {
            sb.append("; ");
            Collection collectionA = new vh4(g33Var, new rr5(21, new g84(24))).a();
            pm4 pm4Var = j;
            pm4Var.getClass();
            try {
                pm4Var.l(sb, collectionA.iterator());
            } catch (IOException e) {
                p70.g(e);
                return null;
            }
        }
        String string = sb.toString();
        this.d = string;
        return string;
    }
}
