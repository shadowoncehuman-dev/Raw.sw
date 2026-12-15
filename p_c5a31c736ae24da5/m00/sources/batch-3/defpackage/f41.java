package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f41 implements ef4 {
    public final /* synthetic */ int a;
    public final Object b;

    public f41(int i) {
        this.a = i;
        switch (i) {
            case NotificationsService.ERROR_CODE /* 1 */:
                this.b = new pm4(22);
                break;
            default:
                this.b = new s9(20);
                break;
        }
    }

    public final df4 a(r57 r57Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new y70(1, (s9) obj);
            default:
                return new dv2((pm4) obj);
        }
    }
}
