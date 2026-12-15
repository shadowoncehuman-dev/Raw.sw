package defpackage;

import expo.modules.haptics.HapticsModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vq2 extends i47 implements Function1 {
    public final /* synthetic */ yx5 A;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ HapticsModule z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vq2(HapticsModule hapticsModule, yx5 yx5Var, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.z = hapticsModule;
        this.A = yx5Var;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        yx5 yx5Var = this.A;
        HapticsModule hapticsModule = this.z;
        switch (i) {
            case 0:
                return new vq2(hapticsModule, yx5Var, rt0Var, 0);
            case 1:
                return new vq2(hapticsModule, yx5Var, rt0Var, 1);
            default:
                return new vq2(hapticsModule, yx5Var, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((vq2) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        yx5 yx5Var = this.A;
        HapticsModule hapticsModule = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    u33 u33Var = (u33) yx5Var.x;
                    this.y = 1;
                    if (hapticsModule.impactAsync(u33Var, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 1:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    nq4 nq4Var = (nq4) yx5Var.x;
                    this.y = 1;
                    if (hapticsModule.notificationAsync(nq4Var, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            default:
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    tq2 tq2Var = (tq2) yx5Var.x;
                    this.y = 1;
                    if (hapticsModule.performHapticsAsync(tq2Var, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i4 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
