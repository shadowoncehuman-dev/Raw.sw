package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class te0 extends se0 {
    public final sb2 A;

    public te0(sb2 sb2Var, fv0 fv0Var, int i, c60 c60Var) {
        super(fv0Var, i, c60Var);
        this.A = sb2Var;
    }

    @Override // defpackage.se0
    public final Object b(ub2 ub2Var, rt0 rt0Var) {
        int i = this.y;
        ov0 ov0Var = ov0.x;
        if (i == -3) {
            fv0 context = rt0Var.getContext();
            Boolean bool = Boolean.FALSE;
            im0 im0Var = new im0(2);
            fv0 fv0Var = this.x;
            fv0 fv0VarPlus = !((Boolean) fv0Var.fold(bool, im0Var)).booleanValue() ? context.plus(fv0Var) : t73.k(context, fv0Var, false);
            if (t73.d(fv0VarPlus, context)) {
                Object objB = this.A.b(ub2Var, rt0Var);
                if (objB != ov0Var) {
                    objB = Unit.INSTANCE;
                }
                return objB == ov0Var ? objB : Unit.INSTANCE;
            }
            uo4 uo4Var = uo4.A;
            if (t73.d(fv0VarPlus.get(uo4Var), context.get(uo4Var))) {
                fv0 context2 = rt0Var.getContext();
                if (!(ub2Var instanceof cj6) && !(ub2Var instanceof lp4)) {
                    ub2Var = new dc2(ub2Var, context2);
                }
                Object objM0 = hm5.m0(fv0VarPlus, ub2Var, qj8.C(fv0VarPlus), new ii(7, null, this), rt0Var);
                return objM0 == ov0Var ? objM0 : Unit.INSTANCE;
            }
        }
        Object objB2 = super.b(ub2Var, rt0Var);
        return objB2 == ov0Var ? objB2 : Unit.INSTANCE;
    }

    @Override // defpackage.se0
    public final Object c(vb5 vb5Var, rt0 rt0Var) {
        Object objB = this.A.b(new cj6(vb5Var), rt0Var);
        ov0 ov0Var = ov0.x;
        if (objB != ov0Var) {
            objB = Unit.INSTANCE;
        }
        return objB == ov0Var ? objB : Unit.INSTANCE;
    }

    @Override // defpackage.se0
    public final se0 d(fv0 fv0Var, int i, c60 c60Var) {
        return new te0(this.A, fv0Var, i, c60Var);
    }

    @Override // defpackage.se0
    public final String toString() {
        return this.A + " -> " + super.toString();
    }
}
