package defpackage;

import expo.modules.notifications.service.NotificationsService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g15 implements ul5, t85 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g15(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final Object c(String str, Function1 function1, tt0 tt0Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return ((k15) obj).c(str, function1, tt0Var);
            default:
                return ((a95) obj).c(str, function1, tt0Var);
        }
    }

    public final w76 d() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return ((k15) obj).b;
            default:
                return ((a95) obj).b;
        }
    }
}
