package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hr implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ d74 y;

    public /* synthetic */ hr(d74 d74Var, ue2 ue2Var, k61 k61Var) {
        this.x = 9;
        this.y = d74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        d74 d74Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                rx1 rx1Var = (rx1) d74Var.z;
                String str = sq7.a;
                y61 y61Var = rx1Var.x.t;
                y61Var.W(y61Var.V(), 1029, new u61(2));
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                rx1 rx1Var2 = (rx1) d74Var.z;
                String str2 = sq7.a;
                y61 y61Var2 = rx1Var2.x.t;
                y61Var2.W(y61Var2.V(), 1011, new x61(1));
                break;
            case 2:
                rx1 rx1Var3 = (rx1) d74Var.z;
                String str3 = sq7.a;
                y61 y61Var3 = rx1Var3.x.t;
                y61Var3.W(y61Var3.V(), 1010, new x61(2));
                break;
            case 3:
                rx1 rx1Var4 = (rx1) d74Var.z;
                String str4 = sq7.a;
                y61 y61Var4 = rx1Var4.x.t;
                y61Var4.W(y61Var4.V(), 1032, new q80(13));
                break;
            case 4:
                rx1 rx1Var5 = (rx1) d74Var.z;
                String str5 = sq7.a;
                y61 y61Var5 = rx1Var5.x.t;
                y61Var5.W(y61Var5.V(), 1008, new q80(20));
                break;
            case 5:
                rx1 rx1Var6 = (rx1) d74Var.z;
                String str6 = sq7.a;
                y61 y61Var6 = rx1Var6.x.t;
                y61Var6.W(y61Var6.V(), 1012, new x61(4));
                break;
            case 6:
                rx1 rx1Var7 = (rx1) d74Var.z;
                String str7 = sq7.a;
                y61 y61Var7 = rx1Var7.x.t;
                y61Var7.W(y61Var7.V(), 1007, new u61(8));
                break;
            case 7:
                rx1 rx1Var8 = (rx1) d74Var.z;
                String str8 = sq7.a;
                y61 y61Var8 = rx1Var8.x.t;
                y61Var8.W(y61Var8.V(), 1031, new u61(17));
                break;
            case 8:
                rx1 rx1Var9 = (rx1) d74Var.z;
                String str9 = sq7.a;
                y61 y61Var9 = rx1Var9.x.t;
                y61Var9.W(y61Var9.V(), 1014, new u61(24));
                break;
            default:
                rx1 rx1Var10 = (rx1) d74Var.z;
                String str10 = sq7.a;
                y61 y61Var10 = rx1Var10.x.t;
                y61Var10.W(y61Var10.V(), 1009, new u61(20));
                break;
        }
    }

    public /* synthetic */ hr(d74 d74Var, long j) {
        this.x = 2;
        this.y = d74Var;
    }

    public /* synthetic */ hr(d74 d74Var, int i, long j, long j2) {
        this.x = 1;
        this.y = d74Var;
    }

    public /* synthetic */ hr(d74 d74Var, Object obj, int i) {
        this.x = i;
        this.y = d74Var;
    }

    public /* synthetic */ hr(d74 d74Var, String str, long j, long j2) {
        this.x = 4;
        this.y = d74Var;
    }
}
