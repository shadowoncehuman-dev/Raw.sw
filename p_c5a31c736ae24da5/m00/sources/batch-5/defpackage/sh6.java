package defpackage;

import expo.modules.securestore.SecureStoreOptions;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sh6 extends i47 implements dk2 {
    public final /* synthetic */ wh6 A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh6(rt0 rt0Var, wh6 wh6Var, int i) {
        super(3, rt0Var);
        this.x = i;
        this.A = wh6Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        wh6 wh6Var = this.A;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                sh6 sh6Var = new sh6(rt0Var, wh6Var, 0);
                sh6Var.z = objArr;
                return sh6Var.invokeSuspend(Unit.INSTANCE);
            default:
                sh6 sh6Var2 = new sh6(rt0Var, wh6Var, 1);
                sh6Var2.z = objArr;
                return sh6Var2.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws rq4 {
        int i = this.x;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                Object[] objArr = this.z;
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[2];
                    String str = (String) obj3;
                    String str2 = (String) obj2;
                    if (str == null) {
                        throw new rq4();
                    }
                    this.z = null;
                    this.y = 1;
                    if (this.A.l(str, str2, secureStoreOptions, false, this) == ov0Var) {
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
            default:
                Object[] objArr2 = this.z;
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
                Object obj4 = objArr2[0];
                SecureStoreOptions secureStoreOptions2 = (SecureStoreOptions) objArr2[1];
                this.z = null;
                this.y = 1;
                Object objA = wh6.a(this.A, (String) obj4, secureStoreOptions2, this);
                return objA == ov0Var ? ov0Var : objA;
        }
    }
}
