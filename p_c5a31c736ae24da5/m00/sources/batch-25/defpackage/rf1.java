package defpackage;

import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rf1 {
    public static final Set b = ml6.O(hn3.B);
    public static final Set c = zk.z0(new hn3[]{hn3.C, hn3.F});
    public static final td4 d;
    public static final td4 e;
    public df1 a;

    static {
        new td4(new int[]{1, 1, 2}, false);
        d = new td4(new int[]{1, 1, 11}, false);
        e = new td4(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 */
    public final yf1 a(oz4 oz4Var, dz5 dz5Var) {
        Pair pairH;
        dz5Var.getClass();
        fu2 fu2Var = dz5Var.b;
        td4 td4Var = (td4) fu2Var.d;
        String[] strArr = (String[]) fu2Var.e;
        if (strArr == null) {
            strArr = (String[]) fu2Var.f;
        }
        if (strArr != null) {
            if (!c.contains((hn3) fu2Var.c)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = (String[]) fu2Var.g;
            try {
                if (strArr2 != null) {
                    try {
                        pairH = bh3.h(strArr, strArr2);
                        if (pairH != null) {
                            gg3 gg3Var = (gg3) pairH.x;
                            ef5 ef5Var = (ef5) pairH.y;
                            d(dz5Var);
                            hg3 hg3Var = new hg3(dz5Var, ef5Var, gg3Var, f(dz5Var), b(dz5Var));
                            return new yf1(oz4Var, ef5Var, gg3Var, td4Var, hg3Var, c(), "scope for " + hg3Var + " in " + oz4Var, vu0.A);
                        }
                    } catch (l83 e2) {
                        throw new IllegalStateException("Could not read data from ".concat(dz5Var.a()), e2);
                    }
                }
            } catch (Throwable th) {
                ((pr2) c().c).getClass();
                if (td4Var.b(e())) {
                    throw th;
                }
                pairH = null;
            }
        }
        return null;
    }

    public final of1 b(dz5 dz5Var) {
        ((pr2) c().c).getClass();
        int i = dz5Var.b.b;
        return ((i & 16) == 0 || (i & 32) != 0) ? of1.x : of1.y;
    }

    public final df1 c() {
        df1 df1Var = this.a;
        if (df1Var != null) {
            return df1Var;
        }
        t73.J("components");
        throw null;
    }

    public final b43 d(dz5 dz5Var) {
        ((pr2) c().c).getClass();
        fu2 fu2Var = dz5Var.b;
        td4 td4Var = (td4) fu2Var.d;
        if (((td4) fu2Var.d).b(e())) {
            return null;
        }
        td4 td4Var2 = td4.g;
        td4 td4VarE = e();
        td4 td4VarE2 = e();
        boolean z = td4Var.f;
        td4VarE2.getClass();
        td4 td4Var3 = z ? td4Var2 : td4.h;
        int i = ((g00) td4Var3).b;
        int i2 = ((g00) td4VarE2).b;
        return new b43(td4Var, td4Var2, td4VarE, (i <= i2 && (i < i2 || ((g00) td4Var3).c <= ((g00) td4VarE2).c)) ? td4VarE2 : td4Var3, dz5Var.a());
    }

    public final td4 e() {
        ((pr2) c().c).getClass();
        return td4.g;
    }

    public final boolean f(dz5 dz5Var) {
        ((pr2) c().c).getClass();
        ((pr2) c().c).getClass();
        fu2 fu2Var = dz5Var.b;
        return (fu2Var.b & 2) != 0 && ((td4) fu2Var.d).equals(d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 */
    public final kh0 g(dz5 dz5Var) {
        Pair pairF;
        fu2 fu2Var = dz5Var.b;
        td4 td4Var = (td4) fu2Var.d;
        String[] strArr = (String[]) fu2Var.e;
        if (strArr == null) {
            strArr = (String[]) fu2Var.f;
        }
        if (strArr != null) {
            if (!b.contains((hn3) fu2Var.c)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = (String[]) fu2Var.g;
            try {
                if (strArr2 != null) {
                    try {
                        pairF = bh3.f(strArr, strArr2);
                        if (pairF != null) {
                            gg3 gg3Var = (gg3) pairF.x;
                            ke5 ke5Var = (ke5) pairF.y;
                            d(dz5Var);
                            return new kh0(gg3Var, ke5Var, td4Var, new on3(dz5Var, new k95(f(dz5Var)), b(dz5Var)));
                        }
                    } catch (l83 e2) {
                        throw new IllegalStateException("Could not read data from ".concat(dz5Var.a()), e2);
                    }
                }
            } catch (Throwable th) {
                ((pr2) c().c).getClass();
                if (td4Var.b(e())) {
                    throw th;
                }
                pairF = null;
            }
        }
        return null;
    }
}
