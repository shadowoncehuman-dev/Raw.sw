package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class an5 extends i47 implements Function2 {
    public int x;
    public final /* synthetic */ bn5 y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an5(bn5 bn5Var, boolean z, rt0 rt0Var) {
        super(2, rt0Var);
        this.y = bn5Var;
        this.z = z;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new an5(this.y, this.z, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((an5) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        bn5 bn5Var = this.y;
        if (i == 0) {
            tn2.C(obj);
            zm0 zm0Var = bn5Var.m;
            this.x = 1;
            Object objM = zm0Var.m(this);
            ov0 ov0Var = ov0.x;
            if (objM == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
        }
        bn5Var.g.onWindowFocusChanged(this.z);
        return Unit.INSTANCE;
    }
}
