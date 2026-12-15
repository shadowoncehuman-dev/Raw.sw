package defpackage;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tz5 extends sz5 {
    public final ou4 b;

    public tz5(ou4 ou4Var, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.b = ou4Var;
    }

    @Override // defpackage.sz5
    public final Object c() {
        return this.b.t0();
    }

    @Override // defpackage.sz5
    public final void e(Object obj, re3 re3Var, rz5 rz5Var) throws IllegalAccessException {
        Field field = rz5Var.b;
        Object objA = rz5Var.h.a(re3Var);
        if (objA == null && rz5Var.k) {
            return;
        }
        if (rz5Var.l) {
            throw new wd3("Cannot set value of 'static final' ".concat(nz5.d(field, false)));
        }
        field.set(obj, objA);
    }

    @Override // defpackage.sz5
    public final Object d(Object obj) {
        return obj;
    }
}
