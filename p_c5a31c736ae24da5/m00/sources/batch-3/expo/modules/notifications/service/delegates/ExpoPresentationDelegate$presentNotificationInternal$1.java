package expo.modules.notifications.service.delegates;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
@y41(c = "expo.modules.notifications.service.delegates.ExpoPresentationDelegate", f = "ExpoPresentationDelegate.kt", l = {125, 347}, m = "presentNotificationInternal$expo_notifications_release")
public final class ExpoPresentationDelegate$presentNotificationInternal$1 extends tt0 {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExpoPresentationDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpoPresentationDelegate$presentNotificationInternal$1(ExpoPresentationDelegate expoPresentationDelegate, rt0<? super ExpoPresentationDelegate$presentNotificationInternal$1> rt0Var) {
        super(rt0Var);
        this.this$0 = expoPresentationDelegate;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.presentNotificationInternal$expo_notifications_release(null, null, this);
    }
}
