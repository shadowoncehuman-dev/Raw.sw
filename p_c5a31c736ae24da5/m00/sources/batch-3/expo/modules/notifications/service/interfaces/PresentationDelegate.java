package expo.modules.notifications.service.interfaces;

import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.model.NotificationBehaviorRecord;
import expo.modules.notifications.service.NotificationsService;
import java.util.Collection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lexpo/modules/notifications/service/interfaces/PresentationDelegate;", "", "presentNotification", "", NotificationsService.NOTIFICATION_KEY, "Lexpo/modules/notifications/notifications/model/Notification;", "behavior", "Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;", "getAllPresentedNotifications", "", "dismissNotifications", NotificationsService.IDENTIFIERS_KEY, "", "dismissAllNotifications", "removeOrphanedGroupSummaries", "dismissed", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public interface PresentationDelegate {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void removeOrphanedGroupSummaries(PresentationDelegate presentationDelegate, Notification notification) {
            notification.getClass();
            PresentationDelegate.super.removeOrphanedGroupSummaries(notification);
        }
    }

    void dismissAllNotifications();

    void dismissNotifications(Collection<String> identifiers);

    Collection<Notification> getAllPresentedNotifications();

    void presentNotification(Notification notification, NotificationBehaviorRecord behavior);

    default void removeOrphanedGroupSummaries(Notification dismissed) {
        dismissed.getClass();
    }
}
