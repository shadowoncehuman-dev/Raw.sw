package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qi3 extends ck3 implements Function1 {
    public final ri3 G;

    public qi3(ri3 ri3Var) {
        this.G = ri3Var;
    }

    public final wj3 d() {
        return this.G;
    }

    public final Object invoke(Object obj) {
        ((qi3) this.G.M.getValue()).call(new Object[]{obj});
        return Unit.INSTANCE;
    }

    public final dk3 w() {
        return this.G;
    }
}
