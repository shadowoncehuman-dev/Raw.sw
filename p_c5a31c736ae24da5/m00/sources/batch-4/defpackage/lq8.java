package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lq8 {
    public static final nk8 a;
    public static final nk8 b;
    public static final nk8 c;
    public static final nk8 d;
    public static final nk8 e;
    public static final nk8 f;

    static {
        b40 b40Var = new b40(lk8.a(), true, true);
        a = b40Var.x("measurement.test.boolean_flag", false);
        b = b40Var.w(-1L, "measurement.test.cached_long_flag");
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = nk8.g;
        c = new nk8(b40Var, "measurement.test.double_flag", dValueOf, 2);
        d = b40Var.w(-2L, "measurement.test.int_flag");
        e = b40Var.w(-1L, "measurement.test.long_flag");
        f = b40Var.y("measurement.test.string_flag", "---");
    }
}
