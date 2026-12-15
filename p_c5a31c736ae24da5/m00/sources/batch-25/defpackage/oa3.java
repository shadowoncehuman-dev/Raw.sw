package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oa3 implements w02 {
    public final int a() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040 */
    /* JADX WARN: Code duplicated, block: B:16:0x004b */
    /* JADX WARN: Code duplicated, block: B:17:0x004f */
    /* JADX WARN: Code duplicated, block: B:28:0x006a */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 */
    /* JADX WARN: Multi-variable type inference failed */
    public final int b(db0 db0Var, db0 db0Var2, if4 if4Var) {
        boolean z;
        tk2 tk2Var;
        db0Var.getClass();
        db0Var2.getClass();
        if ((db0Var instanceof fb0) && (db0Var2 instanceof tk2) && !gn3.A(db0Var2)) {
            int i = j70.l;
            tk2 tk2Var2 = (tk2) db0Var2;
            g51 g51Var = (g51) tk2Var2;
            vi4 name = g51Var.getName();
            name.getClass();
            if (au6.e.contains(name)) {
                fb0 fb0VarQ = f66.q((fb0) db0Var);
                z = db0Var instanceof tk2;
                if (z) {
                    tk2Var = (tk2) db0Var;
                } else {
                    tk2Var = null;
                }
                if (tk2Var == null) {
                    if (if4Var instanceof bp3) {
                        if (e74.k(db0Var, db0Var2)) {
                            return 3;
                        }
                    } else if (e74.k(db0Var, db0Var2)) {
                        return 3;
                    }
                } else if (if4Var instanceof bp3) {
                    if (e74.k(db0Var, db0Var2)) {
                        return 3;
                    }
                } else if (e74.k(db0Var, db0Var2)) {
                    return 3;
                }
            } else {
                ArrayList arrayList = au6.a;
                vi4 name2 = g51Var.getName();
                name2.getClass();
                if (au6.j.contains(name2)) {
                    fb0 fb0VarQ2 = f66.q((fb0) db0Var);
                    z = db0Var instanceof tk2;
                    if (z) {
                        tk2Var = (tk2) db0Var;
                    } else {
                        tk2Var = null;
                    }
                    if ((tk2Var == null && tk2Var2.f0() == tk2Var.f0()) || (fb0VarQ2 != null && tk2Var2.f0())) {
                        if ((if4Var instanceof bp3) || tk2Var2.P() != null || fb0VarQ2 == null || f66.s(if4Var, fb0VarQ2)) {
                            if (e74.k(db0Var, db0Var2)) {
                                return 3;
                            }
                        } else if ((fb0VarQ2 instanceof tk2) && z && j70.a((tk2) fb0VarQ2) != null) {
                            String strL = zj4.l(tk2Var2, 2);
                            tk2 tk2VarA = ((tk2) db0Var).a();
                            tk2VarA.getClass();
                            if (strL.equals(zj4.l(tk2VarA, 2))) {
                                if (e74.k(db0Var, db0Var2)) {
                                    return 3;
                                }
                            }
                        }
                    }
                } else if (e74.k(db0Var, db0Var2)) {
                    return 3;
                }
            }
        } else if (e74.k(db0Var, db0Var2)) {
            return 3;
        }
        return 2;
    }
}
