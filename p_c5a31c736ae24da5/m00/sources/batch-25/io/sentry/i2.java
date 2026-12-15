package io.sentry;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i2 {
    public final ArrayList a;

    public i2(List list) {
        this.a = new ArrayList(list == null ? new ArrayList(0) : list);
    }

    public d2 a() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (d2) bv0.d(1, arrayList);
    }

    public boolean b() {
        if (this.a.size() == 1) {
            return true;
        }
        d2 d2VarA = a();
        d();
        if (!(a() instanceof g2)) {
            if (!(a() instanceof e2)) {
                return false;
            }
            e2 e2Var = (e2) a();
            if (d2VarA == null || e2Var == null) {
                return false;
            }
            e2Var.a.add(d2VarA.getValue());
            return false;
        }
        g2 g2Var = (g2) a();
        d();
        f2 f2Var = (f2) a();
        if (g2Var == null || d2VarA == null || f2Var == null) {
            return false;
        }
        f2Var.a.put(g2Var.a, d2VarA.getValue());
        return false;
    }

    public boolean c(c2 c2Var) {
        Object objA = c2Var.a();
        if (a() == null && objA != null) {
            this.a.add(new h2(objA));
            return true;
        }
        if (a() instanceof g2) {
            g2 g2Var = (g2) a();
            d();
            ((f2) a()).a.put(g2Var.a, objA);
            return false;
        }
        if (!(a() instanceof e2)) {
            return false;
        }
        ((e2) a()).a.add(objA);
        return false;
    }

    public void d() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }

    public i2() {
        this.a = new ArrayList();
    }
}
