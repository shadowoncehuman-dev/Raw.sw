package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fv7 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ hv7 y;

    public /* synthetic */ fv7(hv7 hv7Var, int i, long j) {
        this.x = 3;
        this.y = hv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        hv7 hv7Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                rx1 rx1Var = (rx1) hv7Var.y;
                String str = sq7.a;
                y61 y61Var = rx1Var.x.t;
                y61Var.W(y61Var.V(), 1016, new u61(3));
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                rx1 rx1Var2 = (rx1) hv7Var.y;
                String str2 = sq7.a;
                y61 y61Var2 = rx1Var2.x.t;
                y61Var2.W(y61Var2.V(), 1030, new q80(16));
                break;
            case 2:
                rx1 rx1Var3 = (rx1) hv7Var.y;
                String str3 = sq7.a;
                y61 y61Var3 = rx1Var3.x.t;
                y61Var3.W(y61Var3.V(), 1019, new q80(22));
                break;
            case 3:
                rx1 rx1Var4 = (rx1) hv7Var.y;
                String str4 = sq7.a;
                y61 y61Var4 = rx1Var4.x.t;
                y61Var4.W(y61Var4.S((z84) y61Var4.A.C), 1018, new u61(10));
                break;
            case 4:
                rx1 rx1Var5 = (rx1) hv7Var.y;
                String str5 = sq7.a;
                y61 y61Var5 = rx1Var5.x.t;
                y61Var5.W(y61Var5.S((z84) y61Var5.A.C), 1021, new u61(11));
                break;
            default:
                rx1 rx1Var6 = (rx1) hv7Var.y;
                String str6 = sq7.a;
                y61 y61Var6 = rx1Var6.x.t;
                y61Var6.W(y61Var6.V(), 1015, new u61(21));
                break;
        }
    }

    public /* synthetic */ fv7(hv7 hv7Var, long j, int i) {
        this.x = 4;
        this.y = hv7Var;
    }

    public /* synthetic */ fv7(hv7 hv7Var, Object obj, int i) {
        this.x = i;
        this.y = hv7Var;
    }

    public /* synthetic */ fv7(hv7 hv7Var, String str, long j, long j2) {
        this.x = 0;
        this.y = hv7Var;
    }
}
