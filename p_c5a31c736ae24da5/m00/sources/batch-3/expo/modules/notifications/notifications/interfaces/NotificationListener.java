package expo.modules.notifications.notifications.interfaces;

import android.os.Bundle;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.model.NotificationResponse;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lexpo/modules/notifications/notifications/interfaces/NotificationListener;", "", "onNotificationReceived", "", NotificationsService.NOTIFICATION_KEY, "Lexpo/modules/notifications/notifications/model/Notification;", "onNotificationResponseReceived", "", "response", "Lexpo/modules/notifications/notifications/model/NotificationResponse;", "onNotificationResponseIntentReceived", "extras", "Landroid/os/Bundle;", "onNotificationsDropped", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public interface NotificationListener {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onNotificationReceived(NotificationListener notificationListener, Notification notification) {
            notification.getClass();
            NotificationListener.super.onNotificationReceived(notification);
        }

        @Deprecated
        public static boolean onNotificationResponseIntentReceived(NotificationListener notificationListener, Bundle bundle) {
            bundle.getClass();
            return NotificationListener.super.onNotificationResponseIntentReceived(bundle);
        }

        @Deprecated
        public static boolean onNotificationResponseReceived(NotificationListener notificationListener, NotificationResponse notificationResponse) {
            notificationResponse.getClass();
            return NotificationListener.super.onNotificationResponseReceived(notificationResponse);
        }

        @Deprecated
        public static void onNotificationsDropped(NotificationListener notificationListener) {
            NotificationListener.super.onNotificationsDropped();
        }
    }

    default void onNotificationReceived(Notification notification) {
        notification.getClass();
    }

    default boolean onNotificationResponseIntentReceived(Bundle extras) {
        extras.getClass();
        return false;
    }

    default boolean onNotificationResponseReceived(NotificationResponse response) {
        response.getClass();
        return false;
    }

    default void onNotificationsDropped() {
    }
}
