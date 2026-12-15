package defpackage;

import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.ScreenStackFragment;
import expo.modules.notifications.service.NotificationsService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ff6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ jf6 y;

    public /* synthetic */ ff6(jf6 jf6Var, int i) {
        this.x = i;
        this.y = jf6Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        ae6 ae6Var = ae6.x;
        boolean z = false;
        jf6 jf6Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                af6 af6Var = (af6) obj;
                af6Var.getClass();
                if (!gl0.w0(jf6Var.F, af6Var) && ((ScreenFragment) af6Var).e0().getActivityState() != ae6Var) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case NotificationsService.ERROR_CODE /* 1 */:
                ScreenStackFragment screenStackFragment = (ScreenStackFragment) obj;
                screenStackFragment.getClass();
                return Boolean.valueOf(!((pe6) jf6Var).x.contains(screenStackFragment) || jf6Var.F.contains(screenStackFragment));
            default:
                af6 af6Var2 = (af6) obj;
                af6Var2.getClass();
                if (!gl0.w0(jf6Var.F, af6Var2) && ((ScreenFragment) af6Var2).e0().getActivityState() != ae6Var) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
