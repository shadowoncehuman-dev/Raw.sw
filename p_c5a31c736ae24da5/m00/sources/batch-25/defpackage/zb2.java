package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zb2 implements sb2 {
    public final /* synthetic */ q31 x;
    public final /* synthetic */ n31 y;

    public zb2(q31 q31Var, n31 n31Var) {
        this.x = q31Var;
        this.y = n31Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object b(ub2 ub2Var, rt0 rt0Var) throws Throwable {
        yb2 yb2Var;
        ac6 ac6Var;
        Throwable th;
        ac6 ac6Var2;
        if (rt0Var instanceof yb2) {
            yb2Var = (yb2) rt0Var;
            int i = yb2Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                yb2Var.y = i - Integer.MIN_VALUE;
            } else {
                yb2Var = new yb2(this, rt0Var);
            }
        } else {
            yb2Var = new yb2(this, rt0Var);
        }
        Object obj = yb2Var.x;
        int i2 = yb2Var.y;
        ov0 ov0Var = ov0.x;
        try {
            try {
                if (i2 == 0) {
                    tn2.C(obj);
                    q31 q31Var = this.x;
                    yb2Var.A = this;
                    yb2Var.B = ub2Var;
                    yb2Var.y = 1;
                    if (q31Var.b(ub2Var, yb2Var) != ov0Var) {
                    }
                    return ov0Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        Throwable th2 = (Throwable) yb2Var.A;
                        tn2.C(obj);
                        throw th2;
                    }
                    if (i2 != 3) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac6Var2 = (ac6) yb2Var.A;
                    try {
                        tn2.C(obj);
                        ac6Var2.releaseIntercepted();
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        ac6Var2.releaseIntercepted();
                        throw th;
                    }
                }
                ub2Var = yb2Var.B;
                this = (zb2) yb2Var.A;
                tn2.C(obj);
                n31 n31Var = this.y;
                yb2Var.A = ac6Var;
                yb2Var.B = null;
                yb2Var.y = 3;
                if (n31Var.g(ac6Var, null, yb2Var) != ov0Var) {
                    ac6Var2 = ac6Var;
                    ac6Var2.releaseIntercepted();
                    return Unit.INSTANCE;
                }
            } catch (Throwable th4) {
                th = th4;
                ac6Var2 = ac6Var;
                ac6Var2.releaseIntercepted();
                throw th;
            }
            ac6Var = new ac6(ub2Var, yb2Var.getContext());
        } catch (Throwable th5) {
            zb2 zb2Var = this;
            ma7 ma7Var = new ma7(th5);
            n31 n31Var2 = zb2Var.y;
            yb2Var.A = th5;
            yb2Var.B = null;
            yb2Var.y = 2;
            if (eo7.b(ma7Var, n31Var2, th5, yb2Var) != ov0Var) {
                throw th5;
            }
        }
        return ov0Var;
    }
}
