package expo.modules.notifications.notifications.debug;

import android.os.Bundle;
import defpackage.i16;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lexpo/modules/notifications/notifications/debug/DebugLogging;", "", "<init>", "()V", "", "caller", "Landroid/os/Bundle;", "bundleToLog", "", "logBundle", "(Ljava/lang/String;Landroid/os/Bundle;)V", "ignoredCaller", "", "indent", "bundleString", "(Ljava/lang/String;Landroid/os/Bundle;I)Ljava/lang/String;", "Li16;", "message", "logRemoteMessage", "(Ljava/lang/String;Li16;)V", "Lexpo/modules/notifications/notifications/model/Notification;", NotificationsService.NOTIFICATION_KEY, "logNotification", "(Ljava/lang/String;Lexpo/modules/notifications/notifications/model/Notification;)V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class DebugLogging {
    public static final DebugLogging INSTANCE = new DebugLogging();

    private DebugLogging() {
    }

    private final String bundleString(String ignoredCaller, Bundle bundleToLog, int indent) {
        StringBuilder sb = new StringBuilder();
        bundleToLog.keySet().forEach(new x41(bundleToLog, sb, indent, ignoredCaller));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bundleString$lambda$1$lambda$0(Bundle bundle, StringBuilder sb, int i, String str, String str2) {
        String string;
        str2.getClass();
        Object obj = bundle.get(str2);
        if (obj instanceof Bundle) {
            sb.append(u17.d0(i, " ") + str2 + "\n");
            sb.append(INSTANCE.bundleString(str, (Bundle) obj, i + 2));
            return;
        }
        if (obj == null || (string = obj.toString()) == null) {
            string = "(null)";
        }
        sb.append(u17.d0(i, " ") + str2 + ": " + string + "\n");
    }

    public static final void logBundle(String caller, Bundle bundleToLog) {
        caller.getClass();
        bundleToLog.getClass();
    }

    public final void logNotification(String caller, Notification notification) {
        caller.getClass();
        notification.getClass();
    }

    public final void logRemoteMessage(String caller, i16 message) {
        caller.getClass();
        message.getClass();
    }
}
