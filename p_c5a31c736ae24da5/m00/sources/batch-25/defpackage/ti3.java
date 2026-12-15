package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ti3 extends ck3 implements Function2 {
    public final ui3 G;

    public ti3(ui3 ui3Var) {
        this.G = ui3Var;
    }

    public final wj3 d() {
        return this.G;
    }

    public final Object invoke(Object obj, Object obj2) {
        ((ti3) this.G.M.getValue()).call(new Object[]{obj, obj2});
        return Unit.INSTANCE;
    }

    public final dk3 w() {
        return this.G;
    }
}
