package defpackage;

import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.runtime.ReactHostImpl;
import expo.modules.notifications.service.NotificationsService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hj implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;

    public /* synthetic */ hj(String str, int i) {
        this.x = i;
        this.y = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.x;
        String str = this.y;
        switch (i2) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                AppearanceModule.a(str);
                break;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                if (t73.d(str, "dark")) {
                    i = 2;
                } else {
                    i = t73.d(str, "light") ? 1 : -1;
                }
                cf.l(i);
                break;
        }
    }
}
