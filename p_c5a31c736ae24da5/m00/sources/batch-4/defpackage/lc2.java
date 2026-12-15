package defpackage;

import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lc2 {
    public final synchronized Object get(String str) {
        str.getClass();
        if (!u17.h0(str, "__expo_dynamic_extension__#", false)) {
            throw new d83("Invalid folly::dynamic extension format", null);
        }
        return FollyDynamicExtensionConverter.b.remove(Integer.valueOf(Integer.parseInt(str.substring(27))));
    }

    public final synchronized String put(Object obj) {
        int i;
        obj.getClass();
        i = FollyDynamicExtensionConverter.c;
        FollyDynamicExtensionConverter.c = i + 1;
        FollyDynamicExtensionConverter.b.put(Integer.valueOf(i), obj);
        return "__expo_dynamic_extension__#" + i;
    }
}
