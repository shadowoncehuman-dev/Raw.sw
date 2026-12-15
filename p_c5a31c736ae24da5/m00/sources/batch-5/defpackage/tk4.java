package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tk4 extends i47 implements Function1 {
    public final /* synthetic */ Map A;
    public final /* synthetic */ yx5 B;
    public final /* synthetic */ boolean C;
    public int x;
    public final /* synthetic */ uk4 y;
    public final /* synthetic */ xj4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk4(uk4 uk4Var, xj4 xj4Var, Map map, yx5 yx5Var, boolean z, rt0 rt0Var) {
        super(1, rt0Var);
        this.y = uk4Var;
        this.z = xj4Var;
        this.A = map;
        this.B = yx5Var;
        this.C = z;
    }

    public final rt0 create(rt0 rt0Var) {
        return new tk4(this.y, this.z, this.A, this.B, this.C, rt0Var);
    }

    public final Object invoke(Object obj) {
        return ((tk4) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        if (i != 0) {
            if (i == 1) {
                tn2.C(obj);
                return obj;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tn2.C(obj);
        xj4 xj4Var = this.z;
        xj4Var.getClass();
        Map map = this.A;
        map.getClass();
        Map map2 = (Map) this.B.x;
        this.x = 1;
        Object objRunAsync = this.y.runAsync(xj4Var, map, map2, this.C, this);
        ov0 ov0Var = ov0.x;
        return objRunAsync == ov0Var ? ov0Var : objRunAsync;
    }
}
