package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xo1 {
    public static yo1 a(zd4 zd4Var) {
        ge3 ge3Var;
        zd4Var.getClass();
        String str = zd4Var.b;
        String str2 = zd4Var.c;
        String str3 = zd4Var.d;
        String str4 = zd4Var.e;
        double d = zd4Var.f;
        String str5 = zd4Var.g;
        String str6 = zd4Var.h;
        String str7 = zd4Var.i;
        if (str7 != null) {
            rc3 rc3Var = sc3.d;
            rc3Var.getClass();
            ge3Var = (ge3) rc3Var.b(ge3.Companion.serializer(), str7);
        } else {
            ge3Var = null;
        }
        return new yo1(str, str2, str3, str4, d, str5, str6, ge3Var);
    }

    public final ek3 serializer() {
        return wo1.a;
    }
}
