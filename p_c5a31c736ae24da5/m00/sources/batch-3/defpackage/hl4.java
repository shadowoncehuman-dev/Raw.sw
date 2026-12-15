package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hl4 extends jy4 implements Serializable {
    public static final hl4 y = new hl4(0);
    public static final hl4 z = new hl4(1);
    public final /* synthetic */ int x;

    public /* synthetic */ hl4(int i) {
        this.x = i;
    }

    @Override // defpackage.jy4
    public final jy4 a() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return z;
            default:
                return y;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
