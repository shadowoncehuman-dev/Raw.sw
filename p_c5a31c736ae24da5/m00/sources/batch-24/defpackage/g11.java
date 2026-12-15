package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class g11 {
    public static final w01 a;
    public static final x01 b;

    static {
        w01 w01Var = new w01();
        w01Var.z = -1;
        a = w01Var;
        x01 x01Var = new x01();
        x01Var.A = -1;
        b = x01Var;
    }

    public static w01 a(z zVar) {
        if (zVar.a < 1) {
            return a;
        }
        w01 w01Var = new w01(zVar, 1);
        w01Var.z = -1;
        return w01Var;
    }

    public static x01 b(z zVar) {
        if (zVar.a < 1) {
            return b;
        }
        x01 x01Var = new x01(zVar);
        x01Var.A = -1;
        return x01Var;
    }
}
