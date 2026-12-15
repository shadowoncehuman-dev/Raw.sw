package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class zc {
    public static final vi4 a = vi4.e("message");
    public static final vi4 b = vi4.e("replaceWith");
    public static final vi4 c = vi4.e("level");
    public static final vi4 d = vi4.e("expression");
    public static final vi4 e = vi4.e("imports");

    public static final u60 a(gn3 gn3Var, String str, String str2, String str3) {
        gn3Var.getClass();
        u60 u60Var = new u60(gn3Var, uy6.o, x14.U(new Pair(d, new i17(str2)), new Pair(e, new xk(dr1.x, new yc(gn3Var, 0)))));
        nf2 nf2Var = uy6.m;
        Pair pair = new Pair(a, new i17(str));
        Pair pair2 = new Pair(b, new ad(u60Var));
        nf2 nf2Var2 = uy6.n;
        nf2Var2.getClass();
        return new u60(gn3Var, nf2Var, x14.U(pair, pair2, new Pair(c, new zs1(new uh0(nf2Var2.b(), nf2Var2.a.f()), vi4.e(str3)))));
    }
}
