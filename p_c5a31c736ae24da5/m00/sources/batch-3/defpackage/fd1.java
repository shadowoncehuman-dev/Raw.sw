package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fd1 implements Runnable {
    public final /* synthetic */ r21 A;
    public final /* synthetic */ int x;
    public final /* synthetic */ gd1 y;
    public final /* synthetic */ Runnable z;

    public /* synthetic */ fd1(gd1 gd1Var, Runnable runnable, r21 r21Var, int i) {
        this.x = i;
        this.y = gd1Var;
        this.z = runnable;
        this.A = r21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        r21 r21Var = this.A;
        Runnable runnable = this.z;
        gd1 gd1Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                gd1Var.x.execute(new dd1(runnable, r21Var, 0));
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                gd1Var.x.execute(new dd1(runnable, r21Var, 2));
                break;
            default:
                gd1Var.x.execute(new dd1(runnable, r21Var, 1));
                break;
        }
    }
}
