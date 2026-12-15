package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rk4 extends i47 implements Function1 {
    public final /* synthetic */ xj4 A;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ uk4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rk4(int i, rt0 rt0Var, xj4 xj4Var, uk4 uk4Var) {
        super(1, rt0Var);
        this.x = i;
        this.z = uk4Var;
        this.A = xj4Var;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        xj4 xj4Var = this.A;
        uk4 uk4Var = this.z;
        switch (i) {
            case 0:
                return new rk4(0, rt0Var, xj4Var, uk4Var);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new rk4(1, rt0Var, xj4Var, uk4Var);
            case 2:
                return new rk4(2, rt0Var, xj4Var, uk4Var);
            default:
                return new rk4(3, rt0Var, xj4Var, uk4Var);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                break;
            case 2:
                break;
        }
        return ((rk4) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        xj4 xj4Var = this.A;
        uk4 uk4Var = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    xj4Var.getClass();
                    this.y = 1;
                    if (uk4Var.finalizeAsync(xj4Var, this) == ov0Var) {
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
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                int i3 = this.y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                xj4Var.getClass();
                this.y = 1;
                Object allAsync = uk4Var.getAllAsync(xj4Var, this);
                return allAsync == ov0Var ? ov0Var : allAsync;
            case 2:
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    xj4Var.getClass();
                    this.y = 1;
                    if (uk4Var.resetAsync(xj4Var, this) == ov0Var) {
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
            default:
                int i5 = this.y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                xj4Var.getClass();
                this.y = 1;
                Object objStepAsync = uk4Var.stepAsync(xj4Var, this);
                return objStepAsync == ov0Var ? ov0Var : objStepAsync;
        }
    }
}
