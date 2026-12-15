package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class am5 extends hi7 {
    public static final ib3 c;
    public static final ib3 d;
    public final dz6 b = new dz6(new ta4(4));

    static {
        mi7 mi7Var = mi7.y;
        c = ib3.a(ak4.x(mi7Var, false, null, 5), jb3.z, false, null, null, 61);
        d = ib3.a(ak4.x(mi7Var, false, null, 5), jb3.y, false, null, null, 61);
    }

    @Override // defpackage.hi7
    public final ei7 d(vn3 vn3Var) {
        return new xy6(h(vn3Var, new ib3(mi7.y, false, false, null, 62)));
    }

    public final Pair g(bq6 bq6Var, if4 if4Var, ib3 ib3Var) {
        if (bq6Var.L().getParameters().isEmpty()) {
            return new Pair(bq6Var, Boolean.FALSE);
        }
        if (gn3.z(bq6Var)) {
            ei7 ei7Var = (ei7) bq6Var.z().get(0);
            fs7 fs7VarA = ei7Var.a();
            vn3 vn3VarB = ei7Var.b();
            vn3VarB.getClass();
            return new Pair(l70.G(bq6Var.J(), bq6Var.L(), hl0.S(new xy6(h(vn3VarB, ib3Var), fs7VarA)), bq6Var.N()), Boolean.FALSE);
        }
        if (a51.n(bq6Var)) {
            return new Pair(au1.c(zt1.K, bq6Var.L().toString()), Boolean.FALSE);
        }
        ja4 ja4VarY = if4Var.y(this);
        ja4VarY.getClass();
        zg7 zg7VarJ = bq6Var.J();
        eh7 eh7VarO = if4Var.o();
        eh7VarO.getClass();
        List<ai7> parameters = if4Var.o().getParameters();
        parameters.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(parameters, 10));
        for (ai7 ai7Var : parameters) {
            ai7Var.getClass();
            dz6 dz6Var = this.b;
            arrayList.add(ta4.i(ai7Var, ib3Var, dz6Var, dz6Var.g(ai7Var, ib3Var)));
        }
        return new Pair(l70.I(zg7VarJ, eh7VarO, arrayList, bq6Var.N(), ja4VarY, new z45(if4Var, this, bq6Var, ib3Var)), Boolean.TRUE);
    }

    public final vn3 h(vn3 vn3Var, ib3 ib3Var) {
        li0 li0VarA = vn3Var.L().a();
        if (li0VarA instanceof ai7) {
            ib3Var.getClass();
            return h(this.b.g((ai7) li0VarA, ib3.a(ib3Var, null, true, null, null, 59)), ib3Var);
        }
        if (!(li0VarA instanceof if4)) {
            c82.q(li0VarA, "Unexpected declaration kind: ");
            return null;
        }
        li0 li0VarA2 = f66.E(vn3Var).L().a();
        if (li0VarA2 instanceof if4) {
            Pair pairG = g(f66.v(vn3Var), (if4) li0VarA, c);
            bq6 bq6Var = (bq6) pairG.x;
            boolean zBooleanValue = ((Boolean) pairG.y).booleanValue();
            Pair pairG2 = g(f66.E(vn3Var), (if4) li0VarA2, d);
            bq6 bq6Var2 = (bq6) pairG2.x;
            return (zBooleanValue || ((Boolean) pairG2.y).booleanValue()) ? new fm5(bq6Var, bq6Var2) : l70.k(bq6Var, bq6Var2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + li0VarA2 + "\" while for lower it's \"" + li0VarA + '\"').toString());
    }
}
