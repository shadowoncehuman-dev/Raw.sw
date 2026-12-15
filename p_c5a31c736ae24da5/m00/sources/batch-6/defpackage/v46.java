package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class v46 implements w63 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ v46(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final m46 a(vv5 vv5Var) {
        nc1 nc1VarS0 = vv5Var.e.s0();
        nc1VarS0.a("sdkVersion", this.a);
        nc1VarS0.a("sdkVariant", this.b);
        nc1VarS0.a("sdkVariantVersion", this.c);
        return vv5Var.b(nc1VarS0.c());
    }
}
