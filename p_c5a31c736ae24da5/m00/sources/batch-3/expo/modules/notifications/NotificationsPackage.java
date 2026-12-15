package expo.modules.notifications;

import android.content.Context;
import defpackage.hl0;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.notifications.service.delegates.ExpoNotificationLifecycleListener;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lexpo/modules/notifications/NotificationsPackage;", "Lnz4;", "<init>", "()V", "Landroid/content/Context;", "activityContext", "", "Ldn5;", "createReactActivityLifecycleListeners", "(Landroid/content/Context;)Ljava/util/List;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NotificationsPackage implements nz4 {
    public List createApplicationLifecycleListeners(Context context) {
        return Collections.EMPTY_LIST;
    }

    public List createInternalModules(Context context) {
        return Collections.EMPTY_LIST;
    }

    public List createReactActivityHandlers(Context context) {
        return Collections.EMPTY_LIST;
    }

    public List<dn5> createReactActivityLifecycleListeners(Context activityContext) {
        activityContext.getClass();
        return hl0.S(new ExpoNotificationLifecycleListener());
    }

    public List createReactNativeHostHandlers(Context context) {
        return Collections.EMPTY_LIST;
    }

    public List createSingletonModules(Context context) {
        return Collections.EMPTY_LIST;
    }
}
