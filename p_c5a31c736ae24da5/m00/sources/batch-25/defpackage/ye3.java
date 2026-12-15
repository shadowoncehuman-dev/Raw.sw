package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ye3 extends y46 implements dk2 {
    public final /* synthetic */ sw A;
    public int y;
    public /* synthetic */ q61 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye3(sw swVar, rt0 rt0Var) {
        super(3, rt0Var);
        this.A = swVar;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        ye3 ye3Var = new ye3(this.A, (rt0) obj3);
        ye3Var.z = (q61) obj;
        return ye3Var.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        sw swVar = this.A;
        wd7 wd7Var = (wd7) swVar.z;
        q61 q61Var = this.z;
        int i = this.y;
        if (i == 0) {
            tn2.C(obj);
            byte bV = wd7Var.v();
            if (bV == 1) {
                return swVar.C(true);
            }
            if (bV == 0) {
                return swVar.C(false);
            }
            if (bV != 6) {
                if (bV == 8) {
                    return swVar.y();
                }
                wd7.q(wd7Var, "Can't begin reading element, unexpected token", 0, 6);
                throw null;
            }
            this.z = null;
            this.y = 1;
            obj = sw.a(swVar, q61Var, this);
            ov0 ov0Var = ov0.x;
            if (obj == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
        }
        return (md3) obj;
    }
}
