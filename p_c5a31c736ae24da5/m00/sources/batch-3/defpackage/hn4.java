package defpackage;

import expo.modules.appmetrics.networkrequests.NetworkRequestObserver;
import expo.modules.notifications.service.NotificationsService;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hn4 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ NetworkRequestObserver y;

    public /* synthetic */ hn4(NetworkRequestObserver networkRequestObserver, int i) {
        this.x = i;
        this.y = networkRequestObserver;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        boolean z = true;
        NetworkRequestObserver networkRequestObserver = this.y;
        WeakReference weakReference = (WeakReference) obj;
        weakReference.getClass();
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                NetworkRequestObserver networkRequestObserver2 = (NetworkRequestObserver) weakReference.get();
                if (networkRequestObserver2 != networkRequestObserver && networkRequestObserver2 != null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                NetworkRequestObserver networkRequestObserver3 = (NetworkRequestObserver) weakReference.get();
                if (networkRequestObserver3 != networkRequestObserver && networkRequestObserver3 != null) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
