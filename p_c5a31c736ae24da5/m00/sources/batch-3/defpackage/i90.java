package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i90 implements g90 {
    public final /* synthetic */ int a;

    public /* synthetic */ i90(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.g90
    public final boolean a(q96 q96Var) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return !(q96Var instanceof o96) || ((o96) q96Var).a().size() == 0;
            case NotificationsService.ERROR_CODE /* 1 */:
                return ((s96) q96Var).b == null;
            default:
                return false;
        }
    }

    public final String toString() {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return "empty";
            case NotificationsService.ERROR_CODE /* 1 */:
                return "root";
            default:
                return "target";
        }
    }
}
