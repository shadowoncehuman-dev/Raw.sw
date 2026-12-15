package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class up2 extends rg7 {
    public rg7 a;

    public final Object a(re3 re3Var) {
        rg7 rg7Var = this.a;
        if (rg7Var != null) {
            return rg7Var.a(re3Var);
        }
        a66.m("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    public final void b(df3 df3Var, Object obj) {
        rg7 rg7Var = this.a;
        if (rg7Var != null) {
            rg7Var.b(df3Var, obj);
        } else {
            a66.m("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }
}
