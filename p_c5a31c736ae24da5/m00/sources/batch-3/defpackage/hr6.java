package defpackage;

import android.view.View;
import android.view.ViewGroup;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hr6 extends e74 {
    public final /* synthetic */ int i;

    public /* synthetic */ hr6(int i) {
        this.i = i;
    }

    public final float b(ViewGroup viewGroup, View view) {
        switch (this.i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return view.getTranslationX() - viewGroup.getWidth();
            case NotificationsService.ERROR_CODE /* 1 */:
                return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
            case 2:
                return view.getTranslationX() + viewGroup.getWidth();
            default:
                return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }
}
