package expo.modules.notifications.tokens;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class PushTokenModule$definition$1$4$1<TResult> implements xw4 {
    final /* synthetic */ cd5 $promise;

    public PushTokenModule$definition$1$4$1(cd5 cd5Var) {
        this.$promise = cd5Var;
    }

    public final void onComplete(p77 p77Var) {
        String message;
        p77Var.getClass();
        if (p77Var.g()) {
            this.$promise.resolve(null);
            return;
        }
        Exception excD = p77Var.d();
        cd5 cd5Var = this.$promise;
        if (excD == null || (message = excD.getMessage()) == null) {
            message = "unknown";
        }
        cd5Var.reject("E_UNREGISTER_FOR_NOTIFICATIONS_FAILED", "Unregistering for notifications failed: ".concat(message), excD);
    }
}
