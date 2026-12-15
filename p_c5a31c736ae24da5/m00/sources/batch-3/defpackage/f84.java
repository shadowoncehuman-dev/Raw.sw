package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class f84 implements v84 {
    public final /* synthetic */ int x;
    public final /* synthetic */ y54 y;

    public /* synthetic */ f84(int i, y54 y54Var) {
        this.x = i;
        this.y = y54Var;
    }

    public final Object m(l74 l74Var, r64 r64Var, int i) {
        int i2 = this.x;
        y54 y54Var = this.y;
        switch (i2) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                break;
        }
        return l74Var.l(r64Var, e33.o(y54Var));
    }
}
