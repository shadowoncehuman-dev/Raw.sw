package defpackage;

import android.os.Bundle;
import expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule;
import expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule;
import expo.modules.notifications.notifications.scheduling.NotificationScheduler;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zz1 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ cd5 y;

    public /* synthetic */ zz1(cd5 cd5Var, int i) {
        this.x = i;
        this.y = cd5Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        cd5 cd5Var = this.y;
        int iIntValue = ((Integer) obj).intValue();
        Bundle bundle = (Bundle) obj2;
        switch (i) {
            case 0:
                return ExpoNotificationCategoriesModule.a(cd5Var, iIntValue, bundle);
            case 1:
                return ExpoNotificationPresentationModule.a(cd5Var, iIntValue, bundle);
            case 2:
                return ExpoNotificationPresentationModule.b(cd5Var, iIntValue, bundle);
            case 3:
                return NotificationScheduler.a(cd5Var, iIntValue, bundle);
            default:
                return NotificationScheduler.b(cd5Var, iIntValue, bundle);
        }
    }
}
