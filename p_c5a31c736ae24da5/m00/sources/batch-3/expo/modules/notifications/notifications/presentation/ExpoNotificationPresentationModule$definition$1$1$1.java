package expo.modules.notifications.notifications.presentation;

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
public final class ExpoNotificationPresentationModule$definition$1$1$1 implements Function2 {
    final /* synthetic */ cd5 $promise;
    final /* synthetic */ ExpoNotificationPresentationModule this$0;

    public ExpoNotificationPresentationModule$definition$1$1$1(cd5 cd5Var, ExpoNotificationPresentationModule expoNotificationPresentationModule) {
        this.$promise = cd5Var;
        this.this$0 = expoNotificationPresentationModule;
    }

    public final void invoke(int i, Bundle bundle) {
        ArrayList parcelableArrayList = bundle != null ? bundle.getParcelableArrayList(NotificationsService.NOTIFICATIONS_KEY) : null;
        if (i == 0 && parcelableArrayList != null) {
            this.$promise.f(this.this$0.serializeNotifications(parcelableArrayList));
        } else {
            Serializable serializable = bundle != null ? bundle.getSerializable(NotificationsService.EXCEPTION_KEY) : null;
            this.$promise.reject("ERR_NOTIFICATIONS_FETCH_FAILED", "A list of displayed notifications could not be fetched.", serializable instanceof Exception ? (Exception) serializable : null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), (Bundle) obj2);
        return Unit.INSTANCE;
    }
}
