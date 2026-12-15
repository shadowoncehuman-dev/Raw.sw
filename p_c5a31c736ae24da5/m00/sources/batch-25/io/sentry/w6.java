package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w6 implements g0 {
    public final String a;
    public final String b;

    public w6() {
        String property = System.getProperty("java.version");
        String property2 = System.getProperty("java.vendor");
        this.a = property;
        this.b = property2;
    }

    public final h5 b(h5 h5Var, l0 l0Var) {
        d(h5Var);
        return h5Var;
    }

    public final io.sentry.protocol.f0 c(io.sentry.protocol.f0 f0Var, l0 l0Var) {
        d(f0Var);
        return f0Var;
    }

    public final void d(v4 v4Var) {
        io.sentry.protocol.e eVar = v4Var.y;
        if (eVar.i() == null) {
            eVar.v(new io.sentry.protocol.y());
        }
        io.sentry.protocol.y yVarI = eVar.i();
        if (yVarI != null && yVarI.x == null && yVarI.y == null) {
            yVarI.x = this.b;
            yVarI.y = this.a;
        }
    }
}
