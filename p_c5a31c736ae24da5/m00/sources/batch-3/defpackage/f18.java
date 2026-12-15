package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f18 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ g18 y;

    public /* synthetic */ f18(g18 g18Var, int i) {
        this.x = i;
        this.y = g18Var;
    }

    public final Object invoke() {
        int i = this.x;
        g18 g18Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                g18Var.b().a();
                return Unit.INSTANCE;
            default:
                g18Var.a = new j18(g18Var.getAppContext());
                ReactApplicationContext reactApplicationContextF = g18Var.getAppContext().b.f();
                if (reactApplicationContextF != null) {
                    g18Var.b = new mz0(reactApplicationContextF);
                    return Unit.INSTANCE;
                }
                of7.o();
                return null;
        }
    }
}
