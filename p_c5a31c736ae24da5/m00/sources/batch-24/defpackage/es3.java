package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class es3 extends j1 {
    public final ek3 a;
    public final ds3 b;

    public es3(ek3 ek3Var) {
        g17 g17Var = g17.a;
        this.a = ek3Var;
        this.b = new ds3(g17.b, ek3Var.d());
    }

    @Override // defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        int iH = h(obj);
        ds3 ds3Var = this.b;
        io0 io0VarD = sr1Var.D(ds3Var, iH);
        Iterator itG = g(obj);
        int i = 0;
        while (itG.hasNext()) {
            Map.Entry entry = (Map.Entry) itG.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            io0VarD.n(ds3Var, i, g17.a, key);
            i += 2;
            io0VarD.n(ds3Var, i2, this.a, value);
        }
        io0VarD.a(ds3Var);
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return this.b;
    }

    @Override // defpackage.j1
    public final Object e() {
        return new LinkedHashMap();
    }

    @Override // defpackage.j1
    public final int f(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.j1
    public final Iterator g(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // defpackage.j1
    public final int h(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.size();
    }

    @Override // defpackage.j1
    public final void j(ho0 ho0Var, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        g17 g17Var = g17.a;
        ds3 ds3Var = this.b;
        Object objQ = ho0Var.q(ds3Var, i, g17Var, null);
        int iH = ho0Var.h(ds3Var);
        if (iH != i + 1) {
            p70.q(bv0.f("Value must follow key in a map, index for key: ", i, iH, ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objQ);
        ek3 ek3Var = this.a;
        map.put(objQ, (!zContainsKey || (ek3Var.d().k() instanceof ab5)) ? ho0Var.q(ds3Var, iH, ek3Var, null) : ho0Var.q(ds3Var, iH, ek3Var, x14.S(map, objQ)));
    }

    @Override // defpackage.j1
    public final Object k(Object obj) {
        throw null;
    }

    @Override // defpackage.j1
    public final Object l(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap;
    }
}
