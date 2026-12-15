package expo.modules.notifications.notifications.scheduling;

import android.os.Bundle;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NotificationScheduler$definition$1$1$1 implements Function2 {
    final /* synthetic */ cd5 $promise;
    final /* synthetic */ NotificationScheduler this$0;

    public NotificationScheduler$definition$1$1$1(cd5 cd5Var, NotificationScheduler notificationScheduler) {
        this.$promise = cd5Var;
        this.this$0 = notificationScheduler;
    }

    public final void invoke(int i, Bundle bundle) {
        if (i != 0) {
            Serializable serializable = bundle != null ? bundle.getSerializable(NotificationsService.EXCEPTION_KEY) : null;
            serializable.getClass();
            this.$promise.reject("ERR_NOTIFICATIONS_FAILED_TO_FETCH", "Failed to fetch scheduled notifications.", (Exception) serializable);
        } else {
            ArrayList parcelableArrayList = bundle != null ? bundle.getParcelableArrayList(NotificationsService.NOTIFICATION_REQUESTS_KEY) : null;
            cd5 cd5Var = this.$promise;
            if (parcelableArrayList == null) {
                cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_FETCH", "Failed to fetch scheduled notifications.", null);
            } else {
                cd5Var.f(this.this$0.serializeScheduledNotificationRequests(parcelableArrayList));
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), (Bundle) obj2);
        return Unit.INSTANCE;
    }
}
