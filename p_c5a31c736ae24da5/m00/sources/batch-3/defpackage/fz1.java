package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.types.Either;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fz1 extends i47 implements dk2 {
    public final /* synthetic */ kz1 A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fz1(rt0 rt0Var, kz1 kz1Var, int i) {
        super(3, rt0Var);
        this.x = i;
        this.A = kz1Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        kz1 kz1Var = this.A;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                fz1 fz1Var = new fz1(rt0Var, kz1Var, 0);
                fz1Var.z = objArr;
                return fz1Var.invokeSuspend(Unit.INSTANCE);
            case NotificationsService.ERROR_CODE /* 1 */:
                fz1 fz1Var2 = new fz1(rt0Var, kz1Var, 1);
                fz1Var2.z = objArr;
                return fz1Var2.invokeSuspend(Unit.INSTANCE);
            default:
                fz1 fz1Var3 = new fz1(rt0Var, kz1Var, 2);
                fz1Var3.z = objArr;
                return fz1Var3.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        kz1 kz1Var = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Object[] objArr = this.z;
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
                Either either = (Either) objArr[0];
                qc qcVar = qc.T;
                this.z = null;
                this.y = 1;
                Object objA = kz1.a(kz1Var, either, qcVar, this);
                return objA == ov0Var ? ov0Var : objA;
            case NotificationsService.ERROR_CODE /* 1 */:
                Object[] objArr2 = this.z;
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    String str = (String) objArr2[0];
                    ReactApplicationContext reactApplicationContextF = kz1Var.getAppContext().b.f();
                    if (reactApplicationContextF != null) {
                        ra1 ra1Var = xj1.a;
                        m91 m91Var = m91.x;
                        li liVar = new li(reactApplicationContextF, str, null, 7);
                        this.z = null;
                        this.y = 1;
                        Object objF = qj8.F(m91Var, liVar, this);
                        return objF == ov0Var ? ov0Var : objF;
                    }
                    of7.o();
                } else {
                    if (i3 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            default:
                Object[] objArr3 = this.z;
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
                Object obj2 = objArr3[0];
                c1 c1Var = new c1(13, (Pair) objArr3[1]);
                this.z = null;
                this.y = 1;
                Object objA2 = kz1.a(kz1Var, (Either) obj2, c1Var, this);
                return objA2 == ov0Var ? ov0Var : objA2;
        }
    }
}
