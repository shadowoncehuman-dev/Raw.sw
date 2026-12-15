package expo.modules.notifications.notifications.emitting;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"NEW_MESSAGE_EVENT_NAME", "", "NEW_RESPONSE_EVENT_NAME", "MESSAGES_DELETED_EVENT_NAME", "expo-notifications_release"}, k = 2, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NotificationsEmitterKt {
    private static final String MESSAGES_DELETED_EVENT_NAME = "onNotificationsDeleted";
    private static final String NEW_MESSAGE_EVENT_NAME = "onDidReceiveNotification";
    private static final String NEW_RESPONSE_EVENT_NAME = "onDidReceiveNotificationResponse";
}
