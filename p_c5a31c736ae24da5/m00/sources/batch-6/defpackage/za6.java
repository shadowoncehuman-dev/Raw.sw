package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class za6 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(13);
        a = map;
        map.put("normal", 400);
        map.put("bold", 700);
        bv0.s(1, map, "bolder", -1, "lighter");
        bv0.s(100, map, "100", 200, "200");
        map.put("300", 300);
        map.put("400", 400);
        bv0.s(500, map, "500", 600, "600");
        bv0.w(map, "700", 700, 800, "800");
        map.put("900", 900);
    }
}
