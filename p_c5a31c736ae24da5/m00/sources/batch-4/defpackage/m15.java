package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m15 implements rp0 {
    public final z47 A = new z47(new gf4(3, this));
    public final x76 x;
    public final String y;
    public final Function2 z;

    public m15(x76 x76Var, String str, Function2 function2) {
        this.x = x76Var;
        this.y = str;
        this.z = function2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        z47 z47Var = this.A;
        if (z47Var.b()) {
            ((w76) z47Var.getValue()).close();
        }
    }

    @Override // defpackage.rp0
    public final Object o(boolean z, Function2 function2, tt0 tt0Var) {
        l15 l15Var = (l15) tt0Var.getContext().get(l15.y);
        k15 k15Var = l15Var != null ? l15Var.x : null;
        if (k15Var != null) {
            return function2.invoke(k15Var, tt0Var);
        }
        k15 k15Var2 = new k15(this.z, (w76) this.A.getValue());
        return qj8.F(new l15(k15Var2), new ii(function2, k15Var2, null, 25), tt0Var);
    }
}
