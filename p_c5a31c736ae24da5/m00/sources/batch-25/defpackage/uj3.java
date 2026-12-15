package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uj3 extends ak3 implements Function2 {
    public final vj3 G;

    public uj3(vj3 vj3Var) {
        this.G = vj3Var;
    }

    public final wj3 d() {
        return this.G;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((uj3) this.G.K.getValue()).call(new Object[]{obj, obj2});
    }

    public final dk3 w() {
        return this.G;
    }
}
