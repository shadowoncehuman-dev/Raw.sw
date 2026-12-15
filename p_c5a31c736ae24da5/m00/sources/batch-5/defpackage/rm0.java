package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rm0 extends AbstractSet {
    public final /* synthetic */ int x;
    public final /* synthetic */ tm0 y;

    public /* synthetic */ rm0(tm0 tm0Var, int i) {
        this.x = i;
        this.y = tm0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.x;
        tm0 tm0Var = this.y;
        switch (i) {
            case 0:
                tm0Var.clear();
                break;
            default:
                tm0Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.x;
        tm0 tm0Var = this.y;
        switch (i) {
            case 0:
                Map mapC = tm0Var.c();
                if (mapC != null) {
                    return mapC.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iE = tm0Var.e(entry.getKey());
                    if (iE != -1 && vl8.g(tm0Var.k()[iE], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return tm0Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.x;
        tm0 tm0Var = this.y;
        switch (i) {
            case 0:
                Map mapC = tm0Var.c();
                return mapC != null ? mapC.entrySet().iterator() : new qm0(tm0Var, 1);
            default:
                Map mapC2 = tm0Var.c();
                return mapC2 != null ? mapC2.keySet().iterator() : new qm0(tm0Var, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.x;
        tm0 tm0Var = this.y;
        switch (i) {
            case 0:
                Map mapC = tm0Var.c();
                if (mapC != null) {
                    return mapC.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (tm0Var.g()) {
                    return false;
                }
                int iD = tm0Var.d();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = tm0Var.x;
                Objects.requireNonNull(obj2);
                int iY = l70.y(key, value, iD, obj2, tm0Var.i(), tm0Var.j(), tm0Var.k());
                if (iY == -1) {
                    return false;
                }
                tm0Var.f(iY, iD);
                tm0Var.C--;
                tm0Var.B += 32;
                return true;
            default:
                Map mapC2 = tm0Var.c();
                if (mapC2 != null) {
                    return mapC2.keySet().remove(obj);
                }
                return tm0Var.h(obj) != tm0.G;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.x;
        tm0 tm0Var = this.y;
        switch (i) {
            case 0:
                break;
        }
        return tm0Var.size();
    }
}
