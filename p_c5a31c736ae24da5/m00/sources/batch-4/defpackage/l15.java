package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l15 implements dv0 {
    public static final ph4 y = new ph4(2);
    public final k15 x;

    public l15(k15 k15Var) {
        this.x = k15Var;
    }

    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final dv0 get(ev0 ev0Var) {
        return u53.p(this, ev0Var);
    }

    public final ev0 getKey() {
        return y;
    }

    public final fv0 minusKey(ev0 ev0Var) {
        return u53.z(this, ev0Var);
    }

    public final fv0 plus(fv0 fv0Var) {
        return u53.D(this, fv0Var);
    }
}
