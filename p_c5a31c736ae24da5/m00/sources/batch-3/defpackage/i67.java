package defpackage;

import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import expo.modules.notifications.service.NotificationsService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class i67 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ v67 y;

    public /* synthetic */ i67(v67 v67Var, int i) {
        this.x = i;
        this.y = v67Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        v67 v67Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) obj;
                tabsScreenFragment.getClass();
                return Boolean.valueOf(tabsScreenFragment.t0 == v67Var);
            default:
                v67 v67Var2 = (v67) obj;
                v67Var2.getClass();
                return Boolean.valueOf(v67Var2 == v67Var);
        }
    }
}
