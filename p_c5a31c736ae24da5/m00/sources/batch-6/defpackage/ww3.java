package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ww3 {
    public static xw3 a(ex3 ex3Var) {
        Object z46Var;
        ex3Var.getClass();
        String str = ex3Var.b;
        String str2 = ex3Var.c;
        String str3 = ex3Var.d;
        String str4 = ex3Var.e;
        String str5 = ex3Var.f;
        String str6 = ex3Var.g;
        ge3 ge3Var = null;
        if (str6 != null) {
            try {
                rc3 rc3Var = sc3.d;
                rc3Var.getClass();
                z46Var = (ge3) rc3Var.b(ge3.Companion.serializer(), str6);
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            ge3Var = (ge3) (z46Var instanceof z46 ? null : z46Var);
        }
        return new xw3(str, str2, str3, str4, str5, ge3Var, ex3Var.h);
    }

    public final ek3 serializer() {
        return vw3.a;
    }
}
