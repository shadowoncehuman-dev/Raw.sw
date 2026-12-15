package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ph7 {
    public final LinkedHashMap a;

    public ph7(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public final ph7 a() {
        LinkedHashMap linkedHashMap = this.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            lb3 lb3Var = (lb3) entry.getValue();
            linkedHashMap2.put(key, new lb3(lb3Var.a, lb3Var.b, lb3Var.c, true));
        }
        return new ph7(linkedHashMap2);
    }
}
