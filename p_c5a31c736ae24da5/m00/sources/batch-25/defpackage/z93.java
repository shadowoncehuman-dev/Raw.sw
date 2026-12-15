package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class z93 {
    public static final vi4 a = vi4.e("message");
    public static final vi4 b = vi4.e("allowedTargets");
    public static final vi4 c = vi4.e("value");
    public static final Map d = x14.U(new Pair(uy6.t, gf3.c), new Pair(uy6.w, gf3.d), new Pair(uy6.x, gf3.f));

    public static f95 a(nf2 nf2Var, aa3 aa3Var, fk6 fk6Var) {
        cy5 cy5VarA;
        nf2Var.getClass();
        aa3Var.getClass();
        fk6Var.getClass();
        if (nf2Var.equals(uy6.m)) {
            nf2 nf2Var2 = gf3.e;
            nf2Var2.getClass();
            cy5 cy5VarA2 = aa3Var.a(nf2Var2);
            if (cy5VarA2 != null) {
                return new ja3(cy5VarA2, fk6Var);
            }
        }
        nf2 nf2Var3 = (nf2) d.get(nf2Var);
        if (nf2Var3 == null || (cy5VarA = aa3Var.a(nf2Var3)) == null) {
            return null;
        }
        return b(cy5VarA, fk6Var, false);
    }

    public static f95 b(cy5 cy5Var, fk6 fk6Var, boolean z) {
        cy5Var.getClass();
        fk6Var.getClass();
        uh0 uh0VarA = by5.a(yh7.q(yh7.m(cy5Var.a)));
        nf2 nf2Var = gf3.c;
        nf2Var.getClass();
        if (uh0VarA.equals(new uh0(nf2Var.b(), nf2Var.a.f()))) {
            return new ab3(cy5Var, fk6Var);
        }
        nf2 nf2Var2 = gf3.d;
        nf2Var2.getClass();
        if (uh0VarA.equals(new uh0(nf2Var2.b(), nf2Var2.a.f()))) {
            return new va3(cy5Var, fk6Var);
        }
        nf2 nf2Var3 = gf3.f;
        nf2Var3.getClass();
        if (uh0VarA.equals(new uh0(nf2Var3.b(), nf2Var3.a.f()))) {
            return new y93(fk6Var, cy5Var, uy6.x);
        }
        nf2 nf2Var4 = gf3.e;
        nf2Var4.getClass();
        if (uh0VarA.equals(new uh0(nf2Var4.b(), nf2Var4.a.f()))) {
            return null;
        }
        return new yo3(cy5Var, fk6Var, z);
    }
}
