package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nl1 implements fv0 {
    public final /* synthetic */ fv0 x;
    public final Throwable y;

    public nl1(fv0 fv0Var, Throwable th) {
        this.x = fv0Var;
        this.y = th;
    }

    public final Object fold(Object obj, Function2 function2) {
        return this.x.fold(obj, function2);
    }

    public final dv0 get(ev0 ev0Var) {
        return this.x.get(ev0Var);
    }

    public final fv0 minusKey(ev0 ev0Var) {
        return this.x.minusKey(ev0Var);
    }

    public final fv0 plus(fv0 fv0Var) {
        return this.x.plus(fv0Var);
    }
}
