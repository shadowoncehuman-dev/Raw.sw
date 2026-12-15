package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ab {
    public static final s58 a = s58.n(new String[]{"k", "x", "y"});

    public static za a(af3 af3Var, zy3 zy3Var) throws ud3, EOFException {
        ArrayList arrayList = new ArrayList();
        if (af3Var.p() == 1) {
            af3Var.t0();
            while (af3Var.hasNext()) {
                af3 af3Var2 = af3Var;
                zy3 zy3Var2 = zy3Var;
                arrayList.add(new t15(zy3Var2, il3.b(af3Var2, zy3Var2, cr7.c(), lp1.I, af3Var.p() == 3, false)));
                af3Var = af3Var2;
                zy3Var = zy3Var2;
            }
            af3Var.n0();
            jl3.b(arrayList);
        } else {
            arrayList.add(new gl3(bf3.b(af3Var, cr7.c())));
        }
        return new za(arrayList);
    }

    public static fb b(af3 af3Var, zy3 zy3Var) throws ud3, EOFException {
        af3Var.l();
        za zaVarA = null;
        ya yaVarW = null;
        boolean z = false;
        ya yaVarW2 = null;
        while (af3Var.p() != 4) {
            int iW = af3Var.w(a);
            if (iW == 0) {
                zaVarA = a(af3Var, zy3Var);
            } else if (iW != 1) {
                if (iW != 2) {
                    af3Var.B();
                    af3Var.x();
                } else if (af3Var.p() == 6) {
                    af3Var.x();
                    z = true;
                } else {
                    yaVarW = ek8.w(af3Var, zy3Var, true);
                }
            } else if (af3Var.p() == 6) {
                af3Var.x();
                z = true;
            } else {
                yaVarW2 = ek8.w(af3Var, zy3Var, true);
            }
        }
        af3Var.j();
        if (z) {
            zy3Var.a("Lottie doesn't support expressions.");
        }
        return zaVarA != null ? zaVarA : new bb(yaVarW2, yaVarW);
    }
}
