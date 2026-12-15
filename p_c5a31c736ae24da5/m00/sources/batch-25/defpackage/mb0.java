package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mb0 extends se0 {
    public final ii A;
    public final ii B;

    public mb0(ii iiVar, fv0 fv0Var, int i, c60 c60Var) {
        super(fv0Var, i, c60Var);
        this.A = iiVar;
        this.B = iiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    @Override // defpackage.se0
    public final Object c(vb5 vb5Var, rt0 rt0Var) {
        lb0 lb0Var;
        if (rt0Var instanceof lb0) {
            lb0Var = (lb0) rt0Var;
            int i = lb0Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                lb0Var.A = i - Integer.MIN_VALUE;
            } else {
                lb0Var = new lb0(this, (tt0) rt0Var);
            }
        } else {
            lb0Var = new lb0(this, (tt0) rt0Var);
        }
        Object obj = lb0Var.y;
        int i2 = lb0Var.A;
        if (i2 == 0) {
            tn2.C(obj);
            lb0Var.x = vb5Var;
            lb0Var.A = 1;
            Object objInvoke = this.A.invoke(vb5Var, lb0Var);
            ov0 ov0Var = ov0.x;
            if (objInvoke != ov0Var) {
                objInvoke = Unit.INSTANCE;
            }
            if (objInvoke == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vb5Var = lb0Var.x;
            tn2.C(obj);
        }
        if (vb5Var.C.A()) {
            return Unit.INSTANCE;
        }
        a66.m("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.se0
    public final se0 d(fv0 fv0Var, int i, c60 c60Var) {
        return new mb0(this.B, fv0Var, i, c60Var);
    }

    @Override // defpackage.se0
    public final String toString() {
        return "block[" + this.A + "] -> " + super.toString();
    }
}
