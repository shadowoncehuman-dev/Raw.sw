package defpackage;

import com.facebook.imageutils.JfifUtil;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ca5 extends i47 implements Function2 {
    public final /* synthetic */ Function2 A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca5(Function2 function2, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.A = function2;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Function2 function2 = this.A;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ca5 ca5Var = new ca5(function2, rt0Var, 0);
                ca5Var.z = obj;
                return ca5Var;
            default:
                ca5 ca5Var2 = new ca5(function2, rt0Var, 1);
                ca5Var2.z = obj;
                return ca5Var2;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        ii4 ii4Var = (ii4) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                break;
        }
        return ((ca5) create(ii4Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        Function2 function2 = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    ii4 ii4Var = (ii4) this.z;
                    this.y = 1;
                    obj = function2.invoke(ii4Var, this);
                    if (obj == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                ii4 ii4Var2 = (ii4) obj;
                ii4Var2.getClass();
                ((AtomicBoolean) ii4Var2.b.y).set(true);
                return ii4Var2;
            default:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    ii4 ii4Var3 = new ii4(new LinkedHashMap(((ii4) this.z).a()), false);
                    this.z = ii4Var3;
                    this.y = 1;
                    return function2.invoke(ii4Var3, this) == ov0Var ? ov0Var : ii4Var3;
                }
                if (i3 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ii4 ii4Var4 = (ii4) this.z;
                tn2.C(obj);
                return ii4Var4;
        }
    }
}
