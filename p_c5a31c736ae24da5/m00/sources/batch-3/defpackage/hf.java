package defpackage;

import android.window.OnBackInvokedCallback;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hf implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((qf) obj).E();
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((k24) obj).a();
                break;
            case 2:
                ((ow4) obj).invoke();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
