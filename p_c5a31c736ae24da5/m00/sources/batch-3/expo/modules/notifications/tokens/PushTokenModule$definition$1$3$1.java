package expo.modules.notifications.tokens;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class PushTokenModule$definition$1$3$1<TResult> implements xw4 {
    final /* synthetic */ cd5 $promise;
    final /* synthetic */ lf4 $this_ModuleDefinition;
    final /* synthetic */ PushTokenModule this$0;

    public PushTokenModule$definition$1$3$1(cd5 cd5Var, lf4 lf4Var, PushTokenModule pushTokenModule) {
        this.$promise = cd5Var;
        this.$this_ModuleDefinition = lf4Var;
        this.this$0 = pushTokenModule;
    }

    public final void onComplete(p77 p77Var) {
        String message;
        p77Var.getClass();
        if (!p77Var.g()) {
            Exception excD = p77Var.d();
            cd5 cd5Var = this.$promise;
            if (excD == null || (message = excD.getMessage()) == null) {
                message = "unknown";
            }
            cd5Var.reject("E_REGISTRATION_FAILED", "Fetching the token failed: ".concat(message), excD);
            return;
        }
        String str = (String) p77Var.e();
        cd5 cd5Var2 = this.$promise;
        if (str == null) {
            cd5Var2.reject("E_REGISTRATION_FAILED", "Fetching the token failed. Invalid token.", null);
        } else {
            cd5Var2.resolve(str);
            this.this$0.onNewToken(str);
        }
    }
}
