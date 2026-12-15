package defpackage;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class af1 {
    public static final /* synthetic */ int a = 0;

    static {
        vi4.e("value");
    }

    public static final boolean a(bs7 bs7Var) {
        Boolean boolX = hj7.x(hl0.S(bs7Var), lp1.B, ze1.x);
        boolX.getClass();
        return boolX.booleanValue();
    }

    public static fb0 b(fb0 fb0Var, Function1 function1) {
        fb0Var.getClass();
        return (fb0) hj7.l(hl0.S(fb0Var), new uo4(21), new d11(new yx5(), function1));
    }

    public static final nf2 c(h51 h51Var) {
        h51Var.getClass();
        of2 of2VarG = ye1.g(h51Var);
        of2VarG.getClass();
        if (!of2VarG.d()) {
            of2VarG = null;
        }
        if (of2VarG != null) {
            return of2VarG.g();
        }
        return null;
    }

    public static final if4 d(rc rcVar) {
        rcVar.getClass();
        li0 li0VarA = rcVar.getType().L().a();
        if (li0VarA instanceof if4) {
            return (if4) li0VarA;
        }
        return null;
    }

    public static final gn3 e(f51 f51Var) {
        f51Var.getClass();
        nf4 nf4VarD = ye1.d(f51Var);
        nf4VarD.getClass();
        return nf4VarD.g();
    }

    public static final uh0 f(li0 li0Var) {
        f51 f51VarH;
        uh0 uh0VarF;
        if (li0Var == null || (f51VarH = li0Var.h()) == null) {
            return null;
        }
        if (f51VarH instanceof oz4) {
            nf2 nf2Var = ((pz4) ((oz4) f51VarH)).C;
            vi4 name = li0Var.getName();
            name.getClass();
            return new uh0(nf2Var, name);
        }
        if (!(f51VarH instanceof mi0) || (uh0VarF = f((li0) f51VarH)) == null) {
            return null;
        }
        vi4 name2 = li0Var.getName();
        name2.getClass();
        return uh0VarF.d(name2);
    }

    public static final nf2 g(f51 f51Var) {
        f51Var.getClass();
        nf2 nf2VarH = ye1.h(f51Var);
        return nf2VarH != null ? nf2VarH : ye1.g(f51Var.h()).a(f51Var.getName()).g();
    }

    public static final void h(nf4 nf4Var) {
        nf4Var.getClass();
        if (nf4Var.n0(x78.b) == null) {
            return;
        }
        q80.b();
    }

    public static final fb0 i(fb0 fb0Var) {
        fb0Var.getClass();
        if (!(fb0Var instanceof ld5)) {
            return fb0Var;
        }
        rd5 rd5VarJ1 = ((ld5) fb0Var).j1();
        rd5VarJ1.getClass();
        return rd5VarJ1;
    }

    public static final b82 j(fb0 fb0Var) {
        fb0Var.getClass();
        dj6 dj6VarQ = zk.Q(new fb0[]{fb0Var});
        Collection collectionI = fb0Var.i();
        collectionI.getClass();
        return ij6.R(zk.Q(new dj6[]{dj6VarQ, new b82(new cl(1, collectionI), new zp(10), nj6.x)}));
    }
}
