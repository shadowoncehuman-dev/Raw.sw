package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hi4 {
    public final /* synthetic */ int a = 0;
    public String b;
    public String c;

    public hi4(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public boolean equals(Object obj) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                if (!(obj instanceof b05)) {
                    return false;
                }
                if (this.b == null && this.c == null) {
                    return true;
                }
                throw null;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                String str = this.b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return "Pair{" + ((Object) this.b) + " " + ((Object) this.c) + "}";
            default:
                return this.b + ", " + this.c;
        }
    }

    public /* synthetic */ hi4() {
    }
}
