package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vw7 {
    public static final vw7 a = new vw7();
    public static final fa2 b;

    static {
        fa2 fa2Var = new fa2();
        fa2Var.x = 3;
        b = fa2Var;
    }

    public final int a() {
        fa2 fa2Var = b;
        int i = fa2Var.x;
        int i2 = i + 2;
        fa2Var.x = i2;
        if (i2 % 10 == 1) {
            fa2Var.x = i + 4;
        }
        return i;
    }
}
