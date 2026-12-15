package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class xa2 {
    public final int a;
    public final int b;

    public xa2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static va2 a(xa2 xa2Var) {
        return new va2(xa2Var.a + xa2Var.b, 1);
    }

    public static va2 b() {
        return new va2(0, 1);
    }

    public abstract Object c(int i);
}
