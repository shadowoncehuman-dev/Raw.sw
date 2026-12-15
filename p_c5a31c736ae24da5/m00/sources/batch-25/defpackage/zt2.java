package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class zt2 {
    public static final cr2[] a;
    public static final Map b;

    static {
        cr2 cr2Var = new cr2("", cr2.i);
        x80 x80Var = cr2.f;
        cr2 cr2Var2 = new cr2("GET", x80Var);
        cr2 cr2Var3 = new cr2("POST", x80Var);
        x80 x80Var2 = cr2.g;
        cr2 cr2Var4 = new cr2("/", x80Var2);
        cr2 cr2Var5 = new cr2("/index.html", x80Var2);
        x80 x80Var3 = cr2.h;
        cr2 cr2Var6 = new cr2("http", x80Var3);
        cr2 cr2Var7 = new cr2("https", x80Var3);
        x80 x80Var4 = cr2.e;
        cr2[] cr2VarArr = {cr2Var, cr2Var2, cr2Var3, cr2Var4, cr2Var5, cr2Var6, cr2Var7, new cr2("200", x80Var4), new cr2("204", x80Var4), new cr2("206", x80Var4), new cr2("304", x80Var4), new cr2("400", x80Var4), new cr2("404", x80Var4), new cr2("500", x80Var4), new cr2("accept-charset", ""), new cr2("accept-encoding", "gzip, deflate"), new cr2("accept-language", ""), new cr2("accept-ranges", ""), new cr2("accept", ""), new cr2("access-control-allow-origin", ""), new cr2("age", ""), new cr2("allow", ""), new cr2("authorization", ""), new cr2("cache-control", ""), new cr2("content-disposition", ""), new cr2("content-encoding", ""), new cr2("content-language", ""), new cr2("content-length", ""), new cr2("content-location", ""), new cr2("content-range", ""), new cr2("content-type", ""), new cr2("cookie", ""), new cr2("date", ""), new cr2("etag", ""), new cr2("expect", ""), new cr2("expires", ""), new cr2("from", ""), new cr2("host", ""), new cr2("if-match", ""), new cr2("if-modified-since", ""), new cr2("if-none-match", ""), new cr2("if-range", ""), new cr2("if-unmodified-since", ""), new cr2("last-modified", ""), new cr2("link", ""), new cr2("location", ""), new cr2("max-forwards", ""), new cr2("proxy-authenticate", ""), new cr2("proxy-authorization", ""), new cr2("range", ""), new cr2("referer", ""), new cr2("refresh", ""), new cr2("retry-after", ""), new cr2("server", ""), new cr2("set-cookie", ""), new cr2("strict-transport-security", ""), new cr2("transfer-encoding", ""), new cr2("user-agent", ""), new cr2("vary", ""), new cr2("via", ""), new cr2("www-authenticate", "")};
        a = cr2VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(cr2VarArr[i].a)) {
                linkedHashMap.put(cr2VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(x80 x80Var) {
        x80Var.getClass();
        int iC = x80Var.c();
        for (int i = 0; i < iC; i++) {
            byte bF = x80Var.f(i);
            if (65 <= bF && bF < 91) {
                c82.l("PROTOCOL_ERROR response malformed: mixed case name: ".concat(x80Var.k()));
                return;
            }
        }
    }
}
