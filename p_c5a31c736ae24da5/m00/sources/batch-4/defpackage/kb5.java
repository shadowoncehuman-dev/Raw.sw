package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kb5 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(hb5.x, 0);
        map.put(hb5.y, 1);
        map.put(hb5.z, 2);
        for (hb5 hb5Var : map.keySet()) {
            a.append(((Integer) b.get(hb5Var)).intValue(), hb5Var);
        }
    }

    public static int a(hb5 hb5Var) {
        Integer num = (Integer) b.get(hb5Var);
        if (num != null) {
            return num.intValue();
        }
        p70.r(hb5Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static hb5 b(int i) {
        hb5 hb5Var = (hb5) a.get(i);
        if (hb5Var != null) {
            return hb5Var;
        }
        p70.s(pa3.g(i, "Unknown Priority for value "));
        return null;
    }
}
