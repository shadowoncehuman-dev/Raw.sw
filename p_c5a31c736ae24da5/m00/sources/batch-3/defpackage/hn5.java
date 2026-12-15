package defpackage;

import com.facebook.react.bridge.UiThreadUtil;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hn5 implements Runnable {
    public final /* synthetic */ int x = 1;
    public final /* synthetic */ jn5 y;

    public /* synthetic */ hn5(jn5 jn5Var) {
        this.y = jn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        jn5 jn5Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                UiThreadUtil.assertOnUiThread();
                jn5Var.a = new no2(3);
                return;
            default:
                synchronized (jn5Var.b) {
                    jn5Var.c();
                }
                return;
        }
    }

    public /* synthetic */ hn5(jn5 jn5Var, mg0 mg0Var) {
        this.y = jn5Var;
    }
}
