package defpackage;

import com.facebook.imageutils.JfifUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c01 extends i47 implements Function2 {
    public final /* synthetic */ Function1 A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c01(Function1 function1, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 2;
        this.A = function1;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                c01 c01Var = new c01(rt0Var, this.A, 0);
                c01Var.z = obj;
                return c01Var;
            case 1:
                c01 c01Var2 = new c01(rt0Var, this.A, 1);
                c01Var2.z = obj;
                return c01Var2;
            default:
                c01 c01Var3 = new c01(this.A, rt0Var);
                c01Var3.z = obj;
                return c01Var3;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return ((c01) create((g15) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((c01) create((g15) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((c01) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        Function1 function1 = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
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
                this.y = 1;
                Object objInvoke = function1.invoke(this);
                return objInvoke == ov0Var ? ov0Var : objInvoke;
            case 1:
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
                this.y = 1;
                Object objInvoke2 = function1.invoke(this);
                return objInvoke2 == ov0Var ? ov0Var : objInvoke2;
            default:
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    if (((nv0) this.z).a().get(ae7.y) != null) {
                        this.y = 1;
                        Object objInvoke3 = function1.invoke(this);
                        return objInvoke3 == ov0Var ? ov0Var : objInvoke3;
                    }
                    a66.m("Expected a TransactionElement in the CoroutineContext but none was found.");
                } else {
                    if (i4 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c01(rt0 rt0Var, Function1 function1, int i) {
        super(2, rt0Var);
        this.x = i;
        this.A = function1;
    }
}
