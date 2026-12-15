package expo.modules.notifications.notifications;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lexpo/modules/notifications/notifications/SoundResolver;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "resolve", "Landroid/net/Uri;", "filename", "", "resourceExists", "", "filenameToBasename", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class SoundResolver {
    private final Context context;

    public SoundResolver(Context context) {
        context.getClass();
        this.context = context;
    }

    private final String filenameToBasename(String filename) {
        return !m17.j0(filename, ".", false) ? filename : filename.substring(0, m17.u0(filename, '.', 0, 6));
    }

    public final Uri resolve(String filename) {
        if (filename == null || filename.length() == 0) {
            return null;
        }
        String packageName = this.context.getPackageName();
        String strFilenameToBasename = filenameToBasename(filename);
        return this.context.getResources().getIdentifier(strFilenameToBasename, "raw", packageName) != 0 ? new Uri.Builder().scheme("android.resource").authority(packageName).appendPath("raw").appendPath(strFilenameToBasename).build() : Settings.System.DEFAULT_NOTIFICATION_URI;
    }

    public final boolean resourceExists(String filename) {
        if (filename != null && filename.length() != 0) {
            String packageName = this.context.getPackageName();
            if (this.context.getResources().getIdentifier(filenameToBasename(filename), "raw", packageName) != 0) {
                return true;
            }
        }
        return false;
    }
}
