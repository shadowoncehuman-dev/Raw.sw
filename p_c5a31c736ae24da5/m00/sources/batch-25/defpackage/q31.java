package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q31 implements sb2 {
    public final /* synthetic */ int x;
    public final Object y;

    public /* synthetic */ q31(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c */
    public final Object b(ub2 ub2Var, rt0 rt0Var) throws Throwable {
        u1 u1Var;
        ac6 ac6Var;
        Throwable th;
        int i = this.x;
        ov0 ov0Var = ov0.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                Object objB = ((bc2) obj).b(new p31(0, ub2Var), rt0Var);
                return objB == ov0Var ? objB : Unit.INSTANCE;
            case 1:
                if (rt0Var instanceof u1) {
                    u1Var = (u1) rt0Var;
                    int i2 = u1Var.A;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        u1Var.A = i2 - Integer.MIN_VALUE;
                    } else {
                        u1Var = new u1(this, rt0Var);
                    }
                } else {
                    u1Var = new u1(this, rt0Var);
                }
                Object obj2 = u1Var.y;
                int i3 = u1Var.A;
                if (i3 != 0) {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac6Var = u1Var.x;
                    try {
                        tn2.C(obj2);
                        ac6Var.releaseIntercepted();
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        ac6Var.releaseIntercepted();
                        throw th;
                    }
                }
                tn2.C(obj2);
                ac6 ac6Var2 = new ac6(ub2Var, u1Var.getContext());
                try {
                    u1Var.x = ac6Var2;
                    u1Var.A = 1;
                    Object objInvoke = ((Function2) obj).invoke(ac6Var2, u1Var);
                    if (objInvoke != ov0Var) {
                        objInvoke = Unit.INSTANCE;
                        break;
                    }
                    if (objInvoke == ov0Var) {
                        return ov0Var;
                    }
                    ac6Var = ac6Var2;
                    ac6Var.releaseIntercepted();
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    ac6Var = ac6Var2;
                    th = th3;
                    ac6Var.releaseIntercepted();
                    throw th;
                }
            default:
                sb2[] sb2VarArr = (sb2[]) obj;
                hm0 hm0Var = new hm0(sb2VarArr, new h52(3, sb2VarArr), new vl(3, null), ub2Var, null);
                vb2 vb2Var = new vb2(rt0Var, rt0Var.getContext());
                Object objU = qx4.U(vb2Var, true, vb2Var, hm0Var);
                if (objU != ov0Var) {
                    objU = Unit.INSTANCE;
                }
                return objU == ov0Var ? objU : Unit.INSTANCE;
        }
    }
}
