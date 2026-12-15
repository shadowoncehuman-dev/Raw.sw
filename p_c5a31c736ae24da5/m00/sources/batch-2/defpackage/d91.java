package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d91 extends t78 implements Map {
    public final Map A;

    public d91(Map map) {
        super(8);
        this.A = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.A.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.A.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((jl6) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return ej2.j(this.A.entrySet(), new c91(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && lq7.v(this, obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.A.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return ej2.s(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.A;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return ej2.j(this.A.keySet(), new c91(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.A.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.A.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.A.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.A;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // defpackage.t78
    public final Object v() {
        return this.A;
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.A.values();
    }
}
