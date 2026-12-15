package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class at implements tu4 {
    public static final at a = new at();
    public static final j32 b = j32.a("requestTimeMs");
    public static final j32 c = j32.a("requestUptimeMs");
    public static final j32 d = j32.a("clientInfo");
    public static final j32 e = j32.a("logSource");
    public static final j32 f = j32.a("logSourceName");
    public static final j32 g = j32.a("logEvent");
    public static final j32 h = j32.a("qosTier");

    @Override // defpackage.rr1
    public final void a(Object obj, Object obj2) {
        fx3 fx3Var = (fx3) obj;
        uu4 uu4Var = (uu4) obj2;
        uu4Var.e(b, ((eu) fx3Var).a);
        eu euVar = (eu) fx3Var;
        uu4Var.e(c, euVar.b);
        uu4Var.a(d, euVar.c);
        uu4Var.a(e, euVar.d);
        uu4Var.a(f, euVar.e);
        uu4Var.a(g, euVar.f);
        uu4Var.a(h, lh5.x);
    }
}
