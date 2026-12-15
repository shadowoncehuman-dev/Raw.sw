package expo.modules.notifications;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/notifications/ExactAlarmPermissionNotDeclaredException;", "Lexpo/modules/kotlin/exception/CodedException;", "<init>", "()V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ExactAlarmPermissionNotDeclaredException extends CodedException {
    public ExactAlarmPermissionNotDeclaredException() {
        super("Cannot request the exact alarm permission because the app does not declare android.permission.SCHEDULE_EXACT_ALARM. Add it to `android.permissions` in your app config and rebuild the app.", null);
    }
}
