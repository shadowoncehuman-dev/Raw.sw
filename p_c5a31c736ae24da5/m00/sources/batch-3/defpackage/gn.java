package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gn implements fs6 {
    public int A;
    public final /* synthetic */ int x = 1;
    public int y;
    public long z;

    public gn(int i, int i2, long j) {
        this.y = i;
        this.z = j;
        this.A = i2;
    }

    public String toString() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
                sb.append(sq7.a0(this.y));
                sb.append(", size=");
                sb.append(this.z);
                sb.append(", minHeaderSize=");
                return dr0.l(sb, this.A, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ gn() {
    }
}
