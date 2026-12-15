package defpackage;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h01 extends i47 implements Function2 {
    public final /* synthetic */ int x = 1;
    public /* synthetic */ Object y;
    public final /* synthetic */ Function1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h01(rt0 rt0Var, Function1 function1) {
        super(2, rt0Var);
        this.z = function1;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Function1 function1 = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                h01 h01Var = new h01(rt0Var, function1);
                h01Var.y = obj;
                return h01Var;
            default:
                h01 h01Var2 = new h01(function1, rt0Var);
                h01Var2.y = obj;
                return h01Var2;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return ((h01) create((g15) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((h01) create((ii4) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        Function1 function1 = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                tn2.C(obj);
                g15 g15Var = (g15) this.y;
                g15Var.getClass();
                return function1.invoke(g15Var.d());
            default:
                tn2.C(obj);
                function1.invoke((ii4) this.y);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h01(Function1 function1, rt0 rt0Var) {
        super(2, rt0Var);
        this.z = function1;
    }
}
