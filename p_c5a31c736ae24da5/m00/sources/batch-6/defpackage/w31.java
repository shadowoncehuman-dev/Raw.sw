package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w31 extends i47 implements Function1 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w31(Object obj, Object obj2, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = obj2;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        Object obj = this.A;
        switch (i) {
            case 0:
                return new w31((c41) obj, rt0Var);
            case 1:
                return new w31((n13) this.z, (mc0) obj, rt0Var, 1);
            case 2:
                return new w31((n13) this.z, (b03) obj, rt0Var, 2);
            default:
                return new w31((kt6) this.z, (ht6) obj, rt0Var, 3);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((w31) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Exception {
        Throwable th;
        mz6 zu5Var;
        int i = this.x;
        Object obj2 = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                c41 c41Var = (c41) obj2;
                int i2 = this.y;
                try {
                    if (i2 == 0) {
                        tn2.C(obj);
                        this.y = 1;
                        obj = c41.e(c41Var, true, this);
                        if (obj == ov0Var) {
                            return ov0Var;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            th = (Throwable) this.z;
                            tn2.C(obj);
                            zu5Var = new zu5(th, ((Number) obj).intValue());
                            return new Pair(zu5Var, Boolean.TRUE);
                        }
                        tn2.C(obj);
                    }
                    zu5Var = (mz6) obj;
                    break;
                } catch (Throwable th2) {
                    mq6 mq6VarF = c41Var.f();
                    this.z = th2;
                    this.y = 2;
                    Integer numA = mq6VarF.a();
                    if (numA == ov0Var) {
                        return ov0Var;
                    }
                    obj = numA;
                    th = th2;
                }
                return new Pair(zu5Var, Boolean.TRUE);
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
                xh xhVar = ((n13) this.z).b;
                if (xhVar == null) {
                    t73.J("cameraLauncher");
                    throw null;
                }
                this.y = 1;
                Object objA = xhVar.a((mc0) obj2, this);
                return objA == ov0Var ? ov0Var : objA;
            case 2:
                int i4 = this.y;
                if (i4 != 0) {
                    if (i4 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                xh xhVar2 = ((n13) this.z).c;
                if (xhVar2 == null) {
                    t73.J("imageLibraryLauncher");
                    throw null;
                }
                this.y = 1;
                Object objA2 = xhVar2.a((b03) obj2, this);
                return objA2 == ov0Var ? ov0Var : objA2;
            default:
                int i5 = this.y;
                if (i5 == 0) {
                    tn2.C(obj);
                    this.y = 1;
                    Object objA3 = kt6.a((kt6) this.z, (ht6) obj2, this);
                    return objA3 == ov0Var ? ov0Var : objA3;
                }
                if (i5 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w31(c41 c41Var, rt0 rt0Var) {
        super(1, rt0Var);
        this.x = 0;
        this.A = c41Var;
    }
}
