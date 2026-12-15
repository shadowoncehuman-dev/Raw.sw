package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l1 implements dv0 {
    private final ev0 key;

    public l1(ev0 ev0Var) {
        this.key = ev0Var;
    }

    public /* bridge */ <R> R fold(R r, Function2 function2) {
        return (R) u53.o(this, r, function2);
    }

    public /* bridge */ dv0 get(ev0 ev0Var) {
        return u53.p(this, ev0Var);
    }

    public ev0 getKey() {
        return this.key;
    }

    public /* bridge */ fv0 minusKey(ev0 ev0Var) {
        return u53.z(this, ev0Var);
    }

    public /* bridge */ fv0 plus(fv0 fv0Var) {
        return u53.D(this, fv0Var);
    }
}
