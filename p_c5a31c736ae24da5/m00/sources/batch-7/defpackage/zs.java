package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zs implements tu4 {
    public static final zs a = new zs();
    public static final j32 b = j32.a("eventTimeMs");
    public static final j32 c = j32.a("eventCode");
    public static final j32 d = j32.a("eventUptimeMs");
    public static final j32 e = j32.a("sourceExtension");
    public static final j32 f = j32.a("sourceExtensionJsonProto3");
    public static final j32 g = j32.a("timezoneOffsetSeconds");
    public static final j32 h = j32.a("networkConnectionInfo");

    public final void a(Object obj, Object obj2) {
        yw3 yw3Var = (yw3) obj;
        uu4 uu4Var = (uu4) obj2;
        uu4Var.e(b, ((du) yw3Var).a);
        du duVar = (du) yw3Var;
        uu4Var.a(c, duVar.b);
        uu4Var.e(d, duVar.c);
        uu4Var.a(e, duVar.d);
        uu4Var.a(f, duVar.e);
        uu4Var.e(g, duVar.f);
        uu4Var.a(h, duVar.g);
    }
}
