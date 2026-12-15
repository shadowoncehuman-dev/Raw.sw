package defpackage;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class i33 implements Map, Serializable {
    public transient s33 x;
    public transient s33 y;
    public transient y23 z;

    public static i33 a(Map map) {
        if ((map instanceof i33) && !(map instanceof SortedMap)) {
            return (i33) map;
        }
        Set setEntrySet = map.entrySet();
        qi2 qi2Var = new qi2(setEntrySet != null ? setEntrySet.size() : 4);
        qi2Var.S(setEntrySet);
        return qi2Var.h(true);
    }

    public abstract i06 b();

    public abstract j06 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract y23 d();

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public y23 values() {
        y23 y23Var = this.z;
        if (y23Var != null) {
            return y23Var;
        }
        y23 y23VarD = d();
        this.z = y23VarD;
        return y23VarD;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        s33 s33Var = this.x;
        if (s33Var != null) {
            return s33Var;
        }
        i06 i06VarB = b();
        this.x = i06VarB;
        return i06VarB;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return lq7.v(this, obj);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        s33 s33VarB = this.x;
        if (s33VarB == null) {
            s33VarB = b();
            this.x = s33VarB;
        }
        return ej2.s(s33VarB);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        s33 s33Var = this.y;
        if (s33Var != null) {
            return s33Var;
        }
        j06 j06VarC = c();
        this.y = j06VarC;
        return j06VarC;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        ek8.f(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
