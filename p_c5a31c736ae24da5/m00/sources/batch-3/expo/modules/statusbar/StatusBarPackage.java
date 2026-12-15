package expo.modules.statusbar;

import android.content.Context;
import defpackage.hl0;
import expo.modules.core.BasePackage;
import expo.modules.notifications.service.NotificationsService;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/statusbar/StatusBarPackage;", "Lexpo/modules/core/BasePackage;", "expo-status-bar_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class StatusBarPackage extends BasePackage {
    public final List createReactActivityLifecycleListeners(Context context) {
        context.getClass();
        return hl0.S(new jp1(1));
    }
}
