package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n7 extends f7 {
    public static final io.sentry.protocol.h0 P = io.sentry.protocol.h0.CUSTOM;
    public String M;
    public io.sentry.protocol.h0 N;
    public final x3 O;

    public n7(String str, io.sentry.protocol.h0 h0Var, String str2, x3 x3Var) {
        super(new io.sentry.protocol.w(), new h7(), str2, null);
        this.M = str;
        this.N = h0Var;
        a(x3Var);
        this.J = io.sentry.util.c.h(null, x3Var == null ? null : (Boolean) x3Var.a, x3Var == null ? null : (Double) x3Var.b, x3Var == null ? null : (Double) x3Var.c);
    }

    public static n7 b(x3 x3Var) {
        x3 x3Var2;
        Boolean bool = (Boolean) x3Var.a;
        c cVar = (c) x3Var.e;
        Double d = cVar.c;
        if (bool == null) {
            x3Var2 = null;
        } else {
            Double d2 = cVar.d;
            x3Var2 = new x3(bool, d, Double.valueOf(d2 == null ? 0.0d : d2.doubleValue()));
        }
        return new n7((io.sentry.protocol.w) x3Var.b, (h7) x3Var.c, (h7) x3Var.d, x3Var2, cVar);
    }

    public n7(io.sentry.protocol.w wVar, h7 h7Var, h7 h7Var2, x3 x3Var, c cVar) {
        super(wVar, h7Var, "default", h7Var2);
        this.M = "<unlabeled transaction>";
        this.O = x3Var;
        this.N = P;
        this.J = io.sentry.util.c.h(cVar, x3Var == null ? null : (Boolean) x3Var.a, x3Var == null ? null : (Double) x3Var.b, x3Var != null ? (Double) x3Var.c : null);
    }
}
