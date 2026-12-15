package defpackage;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vh8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ai8 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vh8(ai8 ai8Var, String str, int i) {
        this.a = i;
        this.b = ai8Var;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        String str = this.c;
        ai8 ai8Var = this.b;
        switch (i) {
            case 0:
                return new hk8(new vh8(ai8Var, str, 1));
            case 1:
                ec8 ec8Var = ((eo8) ai8Var).z.z;
                fp8.R(ec8Var);
                fh8 fh8VarI2 = ec8Var.i2(str);
                HashMap map = new HashMap();
                map.put("platform", "android");
                map.put("package_name", str);
                ((ni8) ((ko8) ai8Var).y).A.l1();
                map.put("gmp_version", 133005L);
                if (fh8VarI2 != null) {
                    String strN = fh8VarI2.N();
                    if (strN != null) {
                        map.put("app_version", strN);
                    }
                    map.put("app_version_int", Long.valueOf(fh8VarI2.P()));
                    map.put("dynamite_version", Long.valueOf(fh8VarI2.b()));
                }
                return map;
            default:
                p07 p07Var = new p07(ai8Var, str, false);
                sm8 sm8Var = new sm8("internal.remoteConfig", 0);
                ((jb8) sm8Var).y.put("getValue", new hk8(sm8Var, p07Var));
                return sm8Var;
        }
    }
}
