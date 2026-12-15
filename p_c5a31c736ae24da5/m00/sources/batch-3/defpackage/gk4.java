package defpackage;

import com.swmansion.reanimated.NativeProxy;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gk4 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ NativeProxy y;

    public /* synthetic */ gk4(NativeProxy nativeProxy, int i) {
        this.x = i;
        this.y = nativeProxy;
    }

    public final Object invoke() {
        int i = this.x;
        NativeProxy nativeProxy = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return NativeProxy.e(nativeProxy);
            case NotificationsService.ERROR_CODE /* 1 */:
                return NativeProxy.c(nativeProxy);
            case 2:
                return NativeProxy.d(nativeProxy);
            default:
                return Boolean.valueOf(NativeProxy.a(nativeProxy));
        }
    }
}
