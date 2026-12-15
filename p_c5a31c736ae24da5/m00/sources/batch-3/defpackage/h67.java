package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class h67 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ k67 y;

    public /* synthetic */ h67(k67 k67Var, int i) {
        this.x = i;
        this.y = k67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        k67 k67Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                k67Var.f();
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                k67Var.f();
                break;
            default:
                k67Var.requestLayout();
                break;
        }
    }
}
