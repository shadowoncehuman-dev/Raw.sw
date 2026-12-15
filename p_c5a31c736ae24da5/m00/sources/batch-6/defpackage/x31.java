package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x31 extends i47 implements Function2 {
    public final /* synthetic */ c41 A;
    public final /* synthetic */ int B;
    public Object C;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x31(c41 c41Var, int i, rt0 rt0Var, int i2) {
        super(2, rt0Var);
        this.x = i2;
        this.A = c41Var;
        this.B = i;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        int i2 = this.B;
        c41 c41Var = this.A;
        switch (i) {
            case 0:
                x31 x31Var = new x31(c41Var, i2, rt0Var, 0);
                x31Var.z = ((Boolean) obj).booleanValue();
                return x31Var;
            default:
                x31 x31Var2 = new x31(c41Var, i2, rt0Var, 1);
                x31Var2.z = ((Boolean) obj).booleanValue();
                return x31Var2;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        rt0 rt0Var = (rt0) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((x31) create(bool, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058 */
    /* JADX WARN: Code duplicated, block: B:23:0x005d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        Throwable th2;
        mz6 zu5Var;
        boolean z;
        boolean z2;
        Object obj2;
        int iHashCode;
        int i = this.x;
        int iIntValue = this.B;
        ov0 ov0Var = ov0.x;
        c41 c41Var = this.A;
        switch (i) {
            case 0:
                boolean z3 = this.y;
                try {
                    if (z3 == 0) {
                        tn2.C(obj);
                        boolean z4 = this.z;
                        this.z = z4;
                        this.y = 1;
                        obj = c41.e(c41Var, z4, this);
                        z3 = z4;
                        if (obj == ov0Var) {
                            return ov0Var;
                        }
                    } else {
                        if (z3 != 1) {
                            if (z3 != 2) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            boolean z5 = this.z;
                            th2 = (Throwable) this.C;
                            tn2.C(obj);
                            z3 = z5;
                            iIntValue = ((Number) obj).intValue();
                            th = th2;
                            zu5Var = new zu5(th, iIntValue);
                            z = z3;
                            return new Pair(zu5Var, Boolean.valueOf(z));
                        }
                        boolean z6 = this.z;
                        tn2.C(obj);
                        z3 = z6;
                    }
                    zu5Var = (mz6) obj;
                    z = z3;
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    if (z3 != 0) {
                        mq6 mq6VarF = c41Var.f();
                        this.C = th;
                        this.z = z3;
                        this.y = 2;
                        Integer numA = mq6VarF.a();
                        if (numA != ov0Var) {
                            obj = numA;
                            th2 = th;
                            z3 = z3;
                        }
                        return ov0Var;
                    }
                }
                return new Pair(zu5Var, Boolean.valueOf(z));
            default:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    z2 = this.z;
                    this.z = z2;
                    this.y = 1;
                    obj = c41Var.h(this);
                    if (obj != ov0Var) {
                    }
                    return ov0Var;
                }
                if (i2 == 1) {
                    z2 = this.z;
                    tn2.C(obj);
                } else {
                    if (i2 != 2) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.C;
                    tn2.C(obj);
                }
                iIntValue = ((Number) obj).intValue();
                obj = obj2;
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new b21(iHashCode, iIntValue, obj);
                if (z2) {
                    mq6 mq6VarF2 = c41Var.f();
                    this.C = obj;
                    this.y = 2;
                    Integer numA2 = mq6VarF2.a();
                    if (numA2 != ov0Var) {
                        Object obj3 = obj;
                        obj = numA2;
                        obj2 = obj3;
                        iIntValue = ((Number) obj).intValue();
                        obj = obj2;
                    }
                    return ov0Var;
                }
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new b21(iHashCode, iIntValue, obj);
        }
    }
}
