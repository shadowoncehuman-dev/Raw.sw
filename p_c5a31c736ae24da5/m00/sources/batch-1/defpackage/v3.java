package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class v3 implements sh4 {
    public transient Map A;
    public transient Collection x;
    public transient Set y;
    public transient Collection z;

    @Override // defpackage.sh4
    public Collection a() {
        Collection collection = this.x;
        if (collection != null) {
            return collection;
        }
        Collection collectionD = d();
        this.x = collectionD;
        return collectionD;
    }

    @Override // defpackage.sh4
    public Map asMap() {
        Map map = this.A;
        if (map != null) {
            return map;
        }
        Map mapC = c();
        this.A = mapC;
        return mapC;
    }

    public boolean b(Object obj) {
        Iterator it = asMap().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map c();

    public abstract Collection d();

    public abstract Set e();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sh4) {
            return asMap().equals(((sh4) obj).asMap());
        }
        return false;
    }

    public abstract Iterator f();

    public final int hashCode() {
        return asMap().hashCode();
    }

    @Override // defpackage.sh4
    public Set keySet() {
        Set set = this.y;
        if (set != null) {
            return set;
        }
        Set setE = e();
        this.y = setE;
        return setE;
    }

    @Override // defpackage.sh4
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return asMap().toString();
    }
}
