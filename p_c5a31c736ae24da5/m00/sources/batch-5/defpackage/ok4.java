package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ok4 extends i47 implements Function1 {
    public final /* synthetic */ boolean A;
    public int x;
    public final /* synthetic */ pk4 y;
    public final /* synthetic */ xj4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok4(rt0 rt0Var, xj4 xj4Var, pk4 pk4Var, boolean z) {
        super(1, rt0Var);
        this.y = pk4Var;
        this.z = xj4Var;
        this.A = z;
    }

    public final rt0 create(rt0 rt0Var) {
        return new ok4(rt0Var, this.z, this.y, this.A);
    }

    public final Object invoke(Object obj) {
        return ((ok4) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        if (i == 0) {
            tn2.C(obj);
            xj4 xj4Var = this.z;
            xj4Var.getClass();
            this.x = 1;
            Object objEnableAsync = this.y.enableAsync(xj4Var, this.A, this);
            ov0 ov0Var = ov0.x;
            if (objEnableAsync == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
        }
        return Unit.INSTANCE;
    }
}
