package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vj4 extends i47 implements Function1 {
    public final /* synthetic */ yx5 A;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ xj4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj4(xj4 xj4Var, yx5 yx5Var, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.z = xj4Var;
        this.A = yx5Var;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        yx5 yx5Var = this.A;
        xj4 xj4Var = this.z;
        switch (i) {
            case 0:
                return new vj4(xj4Var, yx5Var, rt0Var, 0);
            default:
                return new vj4(xj4Var, yx5Var, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
        }
        return ((vj4) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        yx5 yx5Var = this.A;
        xj4 xj4Var = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    String str = (String) yx5Var.x;
                    this.y = 1;
                    if (xj4Var.execAsync(str, this) == ov0Var) {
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
                if (i3 != 0) {
                    if (i3 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                String str2 = (String) yx5Var.x;
                this.y = 1;
                Object objSerializeAsync = xj4Var.serializeAsync(str2, this);
                return objSerializeAsync == ov0Var ? ov0Var : objSerializeAsync;
        }
    }
}
