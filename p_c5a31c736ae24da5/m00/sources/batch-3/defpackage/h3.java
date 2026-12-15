package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h3 extends AbstractMap {
    public final /* synthetic */ uh4 A;
    public transient f3 x;
    public transient u3 y;
    public final transient Map z;

    public h3(uh4 uh4Var, Map map) {
        this.A = uh4Var;
        this.z = map;
    }

    public final z23 a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z = list instanceof RandomAccess;
        uh4 uh4Var = this.A;
        return new z23(key, z ? new l3(uh4Var, key, list, null) : new p3(uh4Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        uh4 uh4Var = this.A;
        if (this.z == uh4Var.B) {
            uh4Var.clear();
            return;
        }
        g3 g3Var = new g3(this);
        while (g3Var.hasNext()) {
            g3Var.next();
            g3Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.z;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        f3 f3Var = this.x;
        if (f3Var != null) {
            return f3Var;
        }
        f3 f3Var2 = new f3(this, 0);
        this.x = f3Var2;
        return f3Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.z.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.z;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        uh4 uh4Var = this.A;
        return z ? new l3(uh4Var, obj, list, null) : new p3(uh4Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.z.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.A.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.z.remove(obj);
        if (collection == null) {
            return null;
        }
        uh4 uh4Var = this.A;
        Collection collectionG = uh4Var.g();
        collectionG.addAll(collection);
        uh4Var.C -= collection.size();
        collection.clear();
        return collectionG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.z.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.z.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        u3 u3Var = this.y;
        if (u3Var != null) {
            return u3Var;
        }
        u3 u3Var2 = new u3(this);
        this.y = u3Var2;
        return u3Var2;
    }
}
