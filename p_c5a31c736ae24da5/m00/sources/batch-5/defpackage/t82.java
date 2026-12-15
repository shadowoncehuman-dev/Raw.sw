package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum t82 {
    OBJECT_BOUNDING_BOX("objectBoundingBox"),
    USER_SPACE_ON_USE("userSpaceOnUse");

    public static final HashMap A = new HashMap();
    public final String x;

    static {
        for (t82 t82Var : values()) {
            A.put(t82Var.x, t82Var);
        }
    }

    t82(String str) {
        this.x = str;
    }

    public static t82 a(String str) {
        HashMap map = A;
        if (map.containsKey(str)) {
            return (t82) map.get(str);
        }
        p70.s(dr0.i("Unknown 'Unit' Value: ", str));
        return null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.x;
    }
}
