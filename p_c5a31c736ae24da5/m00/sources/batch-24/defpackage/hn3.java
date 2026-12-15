package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum hn3 {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);

    public static final v60 y = new v60(28);
    public static final LinkedHashMap z;
    public final int x;

    static {
        hn3[] hn3VarArrValues = values();
        int iQ = y14.Q(hn3VarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        for (hn3 hn3Var : hn3VarArrValues) {
            linkedHashMap.put(Integer.valueOf(hn3Var.x), hn3Var);
        }
        z = linkedHashMap;
    }

    hn3(int i) {
        this.x = i;
    }
}
