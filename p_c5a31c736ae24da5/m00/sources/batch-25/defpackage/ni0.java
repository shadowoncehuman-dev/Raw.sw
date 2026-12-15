package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ni0 {
    public static final ni0 b = new ni0(0);
    public static final ni0 c = new ni0(1);
    public static final ni0 d = new ni0(2);
    public final /* synthetic */ int a;

    public /* synthetic */ ni0(int i) {
        this.a = i;
    }

    public static String a(li0 li0Var) {
        String strY;
        vi4 name = li0Var.getName();
        name.getClass();
        String strX = x78.x(name);
        if (!(li0Var instanceof ai7)) {
            f51 f51VarH = li0Var.h();
            f51VarH.getClass();
            if (f51VarH instanceof if4) {
                strY = a((li0) f51VarH);
            } else if (f51VarH instanceof oz4) {
                of2 of2Var = ((pz4) ((oz4) f51VarH)).C.a;
                of2Var.getClass();
                strY = x78.y(of2.e(of2Var));
            } else {
                strY = null;
            }
            if (strY != null && !strY.equals("")) {
                return strY + '.' + strX;
            }
        }
        return strX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [f51, li0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [f51] */
    /* JADX WARN: Type inference failed for: r2v3, types: [f51] */
    public final String b(li0 li0Var, se1 se1Var) {
        switch (this.a) {
            case 0:
                if (li0Var instanceof ai7) {
                    vi4 name = ((ai7) li0Var).getName();
                    name.getClass();
                    return se1Var.O(name, false);
                }
                of2 of2VarG = ye1.g(li0Var);
                of2VarG.getClass();
                return se1Var.o(x78.y(of2.e(of2VarG)));
            case 1:
                if (li0Var instanceof ai7) {
                    vi4 name2 = ((ai7) li0Var).getName();
                    name2.getClass();
                    return se1Var.O(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(li0Var.getName());
                    li0Var = li0Var.h();
                } while (li0Var instanceof if4);
                return x78.y(new t56(arrayList));
            default:
                return a(li0Var);
        }
    }
}
