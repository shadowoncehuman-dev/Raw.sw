package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uh4 extends v3 implements vs3, Serializable {
    public final transient Map B;
    public transient int C;
    public transient th4 D;

    public uh4(Map map) {
        t78.g(map.isEmpty());
        this.B = map;
    }

    public final Map c() {
        Map map = this.B;
        if (map instanceof NavigableMap) {
            return new j3(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new m3(this, (SortedMap) map) : new h3(this, map);
    }

    public final void clear() {
        Map map = this.B;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.C = 0;
    }

    public final Collection d() {
        return new u3(0, this);
    }

    public final Set e() {
        Map map = this.B;
        if (map instanceof NavigableMap) {
            return new k3(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new n3(this, (SortedMap) map) : new i3(this, map);
    }

    public final Iterator f() {
        return new e3(this, 1);
    }

    public final Collection g() {
        return (List) this.D.get();
    }

    public final Collection get(Object obj) {
        Collection collectionG = (Collection) this.B.get(obj);
        if (collectionG == null) {
            collectionG = g();
        }
        List list = (List) collectionG;
        return list instanceof RandomAccess ? new l3(this, obj, list, null) : new p3(this, obj, list, null);
    }

    public final int size() {
        return this.C;
    }
}
