package defpackage;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i13 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ n13 y;

    public /* synthetic */ i13(n13 n13Var, int i) {
        this.x = i;
        this.y = n13Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        n13 n13Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                p25.e(n13Var.getAppContext().g(), (cd5) objArr[0], new String[]{"android.permission.CAMERA"});
                break;
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                p25.b(n13Var.getAppContext().g(), (cd5) objArr2[0], new String[]{"android.permission.CAMERA"});
                break;
        }
        return Unit.INSTANCE;
    }
}
