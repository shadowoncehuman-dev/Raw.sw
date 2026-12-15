package defpackage;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wj4 extends i47 implements Function1 {
    public final /* synthetic */ Serializable A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj4(xj4 xj4Var, uk4 uk4Var, yx5 yx5Var, rt0 rt0Var) {
        super(1, rt0Var);
        this.x = 1;
        this.z = xj4Var;
        this.B = uk4Var;
        this.A = yx5Var;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        Object obj = this.B;
        Serializable serializable = this.A;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                return new wj4((xj4) obj2, (yx5) serializable, (yx5) obj, rt0Var, 0);
            case 1:
                return new wj4((xj4) obj2, (uk4) obj, (yx5) serializable, rt0Var);
            default:
                return new wj4((k15) obj2, (be7) serializable, (Function2) obj, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((wj4) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        Object obj2 = this.B;
        Serializable serializable = this.A;
        Object obj3 = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    String str = (String) ((yx5) serializable).x;
                    String str2 = (String) ((yx5) obj2).x;
                    this.y = 1;
                    if (((xj4) obj3).loadExtensionAsync(str, str2, this) == ov0Var) {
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
            case 1:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    uk4 uk4Var = (uk4) obj2;
                    uk4Var.getClass();
                    String str3 = (String) ((yx5) serializable).x;
                    this.y = 1;
                    if (((xj4) obj3).prepareAsync(uk4Var, str3, this) == ov0Var) {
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
            default:
                int i4 = this.y;
                if (i4 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    Object objE = ((k15) obj3).e((be7) serializable, (Function2) obj2, this);
                    return objE == ov0Var ? ov0Var : objE;
                }
                if (i4 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wj4(Object obj, Serializable serializable, Object obj2, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = serializable;
        this.B = obj2;
    }
}
