package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class da7 implements dv0 {
    public final Object x;
    public final ThreadLocal y;
    public final fa7 z;

    public da7(Object obj, ThreadLocal threadLocal) {
        this.x = obj;
        this.y = threadLocal;
        this.z = new fa7(threadLocal);
    }

    @Override // defpackage.fv0
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // defpackage.fv0
    public final dv0 get(ev0 ev0Var) {
        if (this.z.equals(ev0Var)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.dv0
    public final ev0 getKey() {
        return this.z;
    }

    @Override // defpackage.fv0
    public final fv0 minusKey(ev0 ev0Var) {
        return this.z.equals(ev0Var) ? ar1.x : this;
    }

    @Override // defpackage.fv0
    public final fv0 plus(fv0 fv0Var) {
        return u53.D(this, fv0Var);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.x + ", threadLocal = " + this.y + ')';
    }
}
