package defpackage;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hm extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ gm y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm(gm gmVar, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = gmVar;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        gm gmVar = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new hm(gmVar, rt0Var, 0);
            default:
                return new hm(gmVar, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return ((hm) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        gm gmVar = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                tn2.C(obj);
                gmVar.invoke();
                break;
            default:
                tn2.C(obj);
                gmVar.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
