package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e01 extends i47 implements Function1 {
    public final /* synthetic */ Function1 A;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ e66 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e01(int i, rt0 rt0Var, e66 e66Var, Function1 function1) {
        super(1, rt0Var);
        this.x = i;
        this.z = e66Var;
        this.A = function1;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        Function1 function1 = this.A;
        e66 e66Var = this.z;
        switch (i) {
            case 0:
                return new e01(0, rt0Var, e66Var, function1);
            default:
                return new e01(1, rt0Var, e66Var, function1);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
        }
        return ((e01) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        Function1 function1 = this.A;
        ov0 ov0Var = ov0.x;
        e66 e66Var = this.z;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                d01 d01Var = new d01(0, null, e66Var, function1);
                this.y = 1;
                Object objV = e66Var.v(false, d01Var, this);
                return objV == ov0Var ? ov0Var : objV;
            default:
                int i3 = this.y;
                try {
                    if (i3 == 0) {
                        tn2.C(obj);
                        e66Var.c();
                        this.y = 1;
                        obj = function1.invoke(this);
                        if (obj == ov0Var) {
                            return ov0Var;
                        }
                    } else {
                        if (i3 != 1) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tn2.C(obj);
                    }
                    e66Var.u();
                    e66Var.h();
                    return obj;
                } catch (Throwable th) {
                    e66Var.h();
                    throw th;
                }
        }
    }
}
