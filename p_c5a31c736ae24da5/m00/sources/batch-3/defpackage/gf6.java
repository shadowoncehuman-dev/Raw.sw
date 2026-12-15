package defpackage;

import com.swmansion.rnscreens.ScreenStackFragment;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gf6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ yx5 y;

    public /* synthetic */ gf6(int i, yx5 yx5Var) {
        this.x = i;
        this.y = yx5Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        boolean z = false;
        yx5 yx5Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ScreenStackFragment screenStackFragment = (ScreenStackFragment) obj;
                screenStackFragment.getClass();
                if (screenStackFragment != yx5Var.x && screenStackFragment.b()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case NotificationsService.ERROR_CODE /* 1 */:
                af6 af6Var = (af6) obj;
                af6Var.getClass();
                return Boolean.valueOf(af6Var != yx5Var.x);
            case 2:
                af6 af6Var2 = (af6) obj;
                af6Var2.getClass();
                return Boolean.valueOf(af6Var2 != yx5Var.x);
            default:
                md3 md3Var = (md3) obj;
                md3Var.getClass();
                yx5Var.x = md3Var;
                return Unit.INSTANCE;
        }
    }
}
