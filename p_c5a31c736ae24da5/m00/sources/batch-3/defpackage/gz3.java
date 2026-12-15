package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gz3 implements nz3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ oz3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gz3(oz3 oz3Var, String str, int i) {
        this.a = i;
        this.b = oz3Var;
        this.c = str;
    }

    @Override // defpackage.nz3
    public final void run() {
        int i = this.a;
        String str = this.c;
        oz3 oz3Var = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                oz3Var.t(str);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                oz3Var.r(str);
                break;
            default:
                oz3Var.v(str);
                break;
        }
    }
}
