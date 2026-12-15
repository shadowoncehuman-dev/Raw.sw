package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f01 extends i47 implements Function2 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ Function1 B;
    public int x;
    public final /* synthetic */ e66 y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f01(rt0 rt0Var, e66 e66Var, Function1 function1, boolean z, boolean z2) {
        super(2, rt0Var);
        this.y = e66Var;
        this.z = z;
        this.A = z2;
        this.B = function1;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        boolean z = this.A;
        return new f01(rt0Var, this.y, this.B, this.z, z);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((f01) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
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
        Function1 function1 = this.B;
        e66 e66Var = this.y;
        boolean z = this.A;
        boolean z2 = this.z;
        i01 i01Var = new i01(null, e66Var, function1, z, z2);
        this.x = 1;
        Object objV = e66Var.v(z2, i01Var, this);
        ov0 ov0Var = ov0.x;
        return objV == ov0Var ? ov0Var : objV;
    }
}
