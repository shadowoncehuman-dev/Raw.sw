package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tj4 extends i47 implements Function1 {
    public final /* synthetic */ xj4 A;
    public final /* synthetic */ yx5 B;
    public final /* synthetic */ int x = 1;
    public int y;
    public final /* synthetic */ pk4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj4(xj4 xj4Var, pk4 pk4Var, yx5 yx5Var, rt0 rt0Var) {
        super(1, rt0Var);
        this.A = xj4Var;
        this.z = pk4Var;
        this.B = yx5Var;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        yx5 yx5Var = this.B;
        xj4 xj4Var = this.A;
        pk4 pk4Var = this.z;
        switch (i) {
            case 0:
                return new tj4(xj4Var, pk4Var, yx5Var, rt0Var);
            default:
                return new tj4(pk4Var, xj4Var, yx5Var, rt0Var);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
        }
        return ((tj4) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        yx5 yx5Var = this.B;
        xj4 xj4Var = this.A;
        pk4 pk4Var = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    pk4Var.getClass();
                    String str = (String) yx5Var.x;
                    this.y = 1;
                    if (xj4Var.createSessionAsync(pk4Var, str, this) == ov0Var) {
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
            default:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    xj4Var.getClass();
                    String str2 = (String) yx5Var.x;
                    this.y = 1;
                    if (pk4Var.attachAsync(xj4Var, str2, this) == ov0Var) {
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj4(pk4 pk4Var, xj4 xj4Var, yx5 yx5Var, rt0 rt0Var) {
        super(1, rt0Var);
        this.z = pk4Var;
        this.A = xj4Var;
        this.B = yx5Var;
    }
}
