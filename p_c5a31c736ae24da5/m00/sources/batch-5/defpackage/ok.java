package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ok extends np6 implements Map {
    public ik A;
    public kk B;
    public mk C;

    public ok(ok okVar) {
        super(0);
        g(okVar);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ik ikVar = this.A;
        if (ikVar != null) {
            return ikVar;
        }
        ik ikVar2 = new ik(0, this);
        this.A = ikVar2;
        return ikVar2;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        kk kkVar = this.B;
        if (kkVar != null) {
            return kkVar;
        }
        kk kkVar2 = new kk(this);
        this.B = kkVar2;
        return kkVar2;
    }

    public final boolean l(Collection collection) {
        int i = this.z;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.z;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.z);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        mk mkVar = this.C;
        if (mkVar != null) {
            return mkVar;
        }
        mk mkVar2 = new mk(this);
        this.C = mkVar2;
        return mkVar2;
    }

    public ok() {
        super(0);
    }
}
