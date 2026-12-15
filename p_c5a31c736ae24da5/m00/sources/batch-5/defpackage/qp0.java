package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qp0 implements dv0 {
    public final ev0 x;
    public final a95 y;

    public qp0(ev0 ev0Var, a95 a95Var) {
        a95Var.getClass();
        this.x = ev0Var;
        this.y = a95Var;
    }

    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final dv0 get(ev0 ev0Var) {
        return u53.p(this, ev0Var);
    }

    public final ev0 getKey() {
        return this.x;
    }

    public final fv0 minusKey(ev0 ev0Var) {
        return u53.z(this, ev0Var);
    }

    public final fv0 plus(fv0 fv0Var) {
        return u53.D(this, fv0Var);
    }
}
