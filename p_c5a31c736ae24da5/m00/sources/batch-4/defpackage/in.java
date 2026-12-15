package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class in {
    public static final List a = hl0.T(new wz5[]{new wz5("^expo\\..+"), new wz5("^session\\.id$"), new wz5("^event\\.name$")});

    public static final vc6 a(Map map) {
        int size = 0;
        if (map == null) {
            return new vc6(null, 0);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            String string = m17.O0(str).toString();
            if (string.length() != 0) {
                List list = a;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((wz5) it.next()).b(string)) {
                                arrayList.add(str);
                                break;
                            }
                        }
                    }
                }
                linkedHashMap.put(string, value);
                break;
            }
            i++;
        }
        if (linkedHashMap.size() > 128) {
            Set setF1 = gl0.f1(gl0.x0(128, gl0.V0(linkedHashMap.keySet())));
            size = setF1.size();
            linkedHashMap.keySet().removeAll(setF1);
        }
        if (i > 0) {
            Log.w("ExpoAppMetrics", "[AppMetrics] logEvent dropped " + i + " attribute(s) with empty or whitespace-only keys.");
        }
        if (!arrayList.isEmpty()) {
            Log.w("ExpoAppMetrics", "[AppMetrics] logEvent dropped attributes that overlap SDK-set keys or use the reserved `expo.` namespace: " + gl0.H0(gl0.V0(arrayList), ", ", null, null, new ul(1), 30) + ".");
        }
        if (size > 0) {
            Log.w("ExpoAppMetrics", "[AppMetrics] logEvent dropped " + size + " attribute(s) past the 128-attribute per-record cap.");
        }
        return new vc6(linkedHashMap.isEmpty() ? null : linkedHashMap, arrayList.size() + i + size);
    }
}
