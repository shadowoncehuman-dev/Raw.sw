package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gf0 extends if0 {
    public final String x;
    public final /* synthetic */ int y;
    public static final gf0 z = new gf0("CharMatcher.any()", 0);
    public static final gf0 A = new gf0("CharMatcher.ascii()", 1);
    public static final gf0 B = new gf0("CharMatcher.javaIsoControl()", 2);
    public static final gf0 C = new gf0("CharMatcher.none()", 3);

    public gf0(String str, int i) {
        this.y = i;
        this.x = str;
    }

    @Override // defpackage.mf0
    public final boolean c(char c) {
        switch (this.y) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            case NotificationsService.ERROR_CODE /* 1 */:
                return c <= 127;
            case 2:
                return c <= 31 || (c >= 127 && c <= 159);
            default:
                return false;
        }
    }

    @Override // defpackage.if0, defpackage.mf0
    public mf0 d() {
        switch (this.y) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return C;
            case 3:
                return z;
            default:
                return super.d();
        }
    }

    public final String toString() {
        return this.x;
    }
}
