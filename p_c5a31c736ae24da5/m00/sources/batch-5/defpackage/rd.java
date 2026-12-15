package defpackage;

import com.margelo.nitro.core.AnyMap;
import com.margelo.nitro.core.AnyValue;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rd {
    public static AnyValue a(Object obj) {
        if (obj == null) {
            return new AnyValue();
        }
        if (obj instanceof Double) {
            return new AnyValue(((Number) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return new AnyValue(((Number) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return new AnyValue(((Number) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return new AnyValue(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Long) {
            return new AnyValue(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            return new AnyValue((String) obj);
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                AnyValue.Companion.getClass();
                arrayList.add(a(obj2));
            }
            return new AnyValue((AnyValue[]) arrayList.toArray(new AnyValue[0]));
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList2 = new ArrayList(il0.j0(iterable, 10));
            for (Object obj3 : iterable) {
                AnyValue.Companion.getClass();
                arrayList2.add(a(obj3));
            }
            return new AnyValue((AnyValue[]) arrayList2.toArray(new AnyValue[0]));
        }
        if (!(obj instanceof Map)) {
            if ((obj instanceof AnyValue) || (obj instanceof AnyMap)) {
                throw new Error("Cannot box AnyValue (" + obj + ") twice!");
            }
            throw new Error("Value \"" + obj + "\" cannot be represented as AnyValue!");
        }
        Map map = (Map) obj;
        ArrayList arrayList3 = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String strValueOf = String.valueOf(key);
            AnyValue.Companion.getClass();
            arrayList3.add(new Pair(strValueOf, a(value)));
        }
        return new AnyValue(x14.a0(arrayList3));
    }
}
