package expo.modules.notifications.service.delegates;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import expo.modules.notifications.notifications.NotificationManager;
import expo.modules.notifications.notifications.debug.DebugLogging;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lexpo/modules/notifications/service/delegates/ExpoNotificationLifecycleListener;", "Ldn5;", "<init>", "()V", "Landroid/os/Bundle;", "extras", "", "isFCMIntent", "(Landroid/os/Bundle;)Z", "Landroid/app/Activity;", "activity", "savedInstanceState", "", "onCreate", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)Z", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ExpoNotificationLifecycleListener implements dn5 {
    private final boolean isFCMIntent(Bundle extras) {
        return extras.containsKey(NotificationsService.GOOGLE_MESSAGE_ID_KEY);
    }

    public /* bridge */ /* synthetic */ boolean onBackPressed() {
        return false;
    }

    public void onCreate(Activity activity, Bundle savedInstanceState) {
        Bundle extras;
        activity.getClass();
        Intent intent = activity.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        if (extras.containsKey(NotificationsService.NOTIFICATION_RESPONSE_KEY) || extras.containsKey(NotificationsService.TEXT_INPUT_NOTIFICATION_RESPONSE_KEY)) {
            Log.d("ReactNativeJS", "[native] ExpoNotificationLifecycleListener contains an unmarshalled notification response. Skipping.");
        } else if (isFCMIntent(extras)) {
            DebugLogging.logBundle("ExpoNotificationLifeCycleListener.onCreate:", extras);
            NotificationManager.INSTANCE.onNotificationResponseFromExtras(extras);
        }
    }

    public boolean onNewIntent(Intent intent) {
        intent.getClass();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.containsKey(NotificationsService.NOTIFICATION_RESPONSE_KEY) || extras.containsKey(NotificationsService.TEXT_INPUT_NOTIFICATION_RESPONSE_KEY)) {
                intent.removeExtra(NotificationsService.NOTIFICATION_RESPONSE_KEY);
                intent.removeExtra(NotificationsService.TEXT_INPUT_NOTIFICATION_RESPONSE_KEY);
            } else {
                if (!isFCMIntent(extras)) {
                    return false;
                }
                DebugLogging.logBundle("ExpoNotificationLifeCycleListener.onNewIntent:", extras);
                NotificationManager.INSTANCE.onNotificationResponseFromExtras(extras);
            }
        }
        return false;
    }

    public /* bridge */ /* synthetic */ void onContentChanged(Activity activity) {
    }

    public /* bridge */ /* synthetic */ void onDestroy(Activity activity) {
    }

    public /* bridge */ /* synthetic */ void onPause(Activity activity) {
    }

    public /* bridge */ /* synthetic */ void onResume(Activity activity) {
    }

    public /* bridge */ /* synthetic */ void onUserLeaveHint(Activity activity) {
    }
}
