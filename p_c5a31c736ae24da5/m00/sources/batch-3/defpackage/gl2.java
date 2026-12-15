package defpackage;

import android.view.View;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gl2 implements dk2 {
    public static final gl2 y = new gl2(0);
    public final /* synthetic */ int x;

    public /* synthetic */ gl2(int i) {
        this.x = i;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                View view = (View) obj;
                int iIntValue = ((Number) obj2).intValue();
                view.getClass();
                zx3.x.getClass();
                qx4.M(view, lp1.o(iIntValue), (Integer) obj3);
                break;
            case 2:
                View view2 = (View) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                Float f = (Float) obj3;
                view2.getClass();
                qx4.N(view2, (r30) r30.L.get(iIntValue2), f != null ? new pq3(f.floatValue(), qq3.x) : null);
                break;
            default:
                View view3 = (View) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                view3.getClass();
                qx4.P(view3, (zx3) zx3.L.get(iIntValue3), (Float) obj3);
                break;
        }
        return Unit.INSTANCE;
    }
}
