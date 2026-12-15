package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z60 {
    public static final z60 m = new z60();
    public final q02 a;
    public final wl2 b;
    public final wl2 c;
    public final wl2 d;
    public final wl2 e;
    public final wl2 f;
    public final wl2 g;
    public final wl2 h;
    public final wl2 i;
    public final wl2 j;
    public final wl2 k;
    public final wl2 l;

    public z60() {
        q02 q02Var = new q02();
        g70.a(q02Var);
        g70.a.getClass();
        wl2 wl2Var = g70.c;
        wl2Var.getClass();
        wl2 wl2Var2 = g70.b;
        wl2Var2.getClass();
        wl2 wl2Var3 = g70.d;
        wl2Var3.getClass();
        wl2 wl2Var4 = g70.e;
        wl2Var4.getClass();
        wl2 wl2Var5 = g70.f;
        wl2Var5.getClass();
        wl2 wl2Var6 = g70.g;
        wl2Var6.getClass();
        wl2 wl2Var7 = g70.i;
        wl2Var7.getClass();
        wl2 wl2Var8 = g70.h;
        wl2Var8.getClass();
        wl2 wl2Var9 = g70.j;
        wl2Var9.getClass();
        wl2 wl2Var10 = g70.k;
        wl2Var10.getClass();
        wl2 wl2Var11 = g70.l;
        wl2Var11.getClass();
        this.a = q02Var;
        this.b = wl2Var;
        this.c = wl2Var2;
        this.d = wl2Var3;
        this.e = wl2Var4;
        this.f = wl2Var5;
        this.g = wl2Var6;
        this.h = wl2Var7;
        this.i = wl2Var8;
        this.j = wl2Var9;
        this.k = wl2Var10;
        this.l = wl2Var11;
    }

    public static String a(nf2 nf2Var) {
        String strB;
        nf2Var.getClass();
        StringBuilder sb = new StringBuilder();
        of2 of2Var = nf2Var.a;
        sb.append(u17.e0(of2Var.a, '.', '/'));
        sb.append('/');
        if (of2Var.c()) {
            strB = "default-package";
        } else {
            strB = of2Var.f().b();
            strB.getClass();
        }
        sb.append(strB.concat(".kotlin_builtins"));
        return sb.toString();
    }
}
