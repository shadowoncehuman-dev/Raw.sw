package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sm0 extends q3 {
    public final Object x;
    public int y;
    public final /* synthetic */ tm0 z;

    public sm0(tm0 tm0Var, int i) {
        this.z = tm0Var;
        Object obj = tm0.G;
        this.x = tm0Var.j()[i];
        this.y = i;
    }

    public final void a() {
        int i = this.y;
        Object obj = this.x;
        tm0 tm0Var = this.z;
        if (i != -1 && i < tm0Var.size()) {
            if (vl8.g(obj, tm0Var.j()[this.y])) {
                return;
            }
        }
        Object obj2 = tm0.G;
        this.y = tm0Var.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.x;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        tm0 tm0Var = this.z;
        Map mapC = tm0Var.c();
        if (mapC != null) {
            return mapC.get(this.x);
        }
        a();
        int i = this.y;
        if (i == -1) {
            return null;
        }
        return tm0Var.k()[i];
    }

    @Override // defpackage.q3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        tm0 tm0Var = this.z;
        Map mapC = tm0Var.c();
        Object obj2 = this.x;
        if (mapC != null) {
            return mapC.put(obj2, obj);
        }
        a();
        int i = this.y;
        if (i == -1) {
            tm0Var.put(obj2, obj);
            return null;
        }
        Object obj3 = tm0Var.k()[i];
        tm0Var.k()[this.y] = obj;
        return obj3;
    }
}
