package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class x14 extends y14 {
    public static Object S(Map map, Object obj) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap T(Pair... pairArr) {
        HashMap map = new HashMap(y14.Q(pairArr.length));
        Y(map, pairArr);
        return map;
    }

    public static Map U(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return er1.x;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(pairArr.length));
        Y(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap V(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(pairArr.length));
        Y(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap W(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map X(Map map, Pair pair) {
        map.getClass();
        if (map.isEmpty()) {
            return y14.R(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.x, pair.y);
        return linkedHashMap;
    }

    public static final void Y(HashMap map, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            map.put(pair.x, pair.y);
        }
    }

    public static List Z(Map map) {
        map.getClass();
        int size = map.size();
        dr1 dr1Var = dr1.x;
        if (size == 0) {
            return dr1Var;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return dr1Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return hl0.S(new Pair(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    public static Map a0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return er1.x;
        }
        if (size == 1) {
            return y14.R((Pair) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.x, pair.y);
        }
        return linkedHashMap;
    }

    public static Map b0(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        int size = linkedHashMap.size();
        if (size == 0) {
            return er1.x;
        }
        if (size != 1) {
            return new LinkedHashMap(linkedHashMap);
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
