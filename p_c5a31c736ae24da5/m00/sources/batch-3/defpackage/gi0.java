package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gi0 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public gi0(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            uq3 uq3Var = (uq3) entry.getValue();
            List arrayList = (List) this.a.get(uq3Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(uq3Var, arrayList);
            }
            arrayList.add((hi0) entry.getKey());
        }
    }

    public static void a(List list, gr3 gr3Var, uq3 uq3Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                hi0 hi0Var = (hi0) list.get(size);
                Method method = hi0Var.b;
                try {
                    int i = hi0Var.a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, gr3Var);
                    } else if (i == 2) {
                        method.invoke(obj, gr3Var, uq3Var);
                    }
                } catch (IllegalAccessException e) {
                    c82.o(e);
                    return;
                } catch (InvocationTargetException e2) {
                    a66.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
