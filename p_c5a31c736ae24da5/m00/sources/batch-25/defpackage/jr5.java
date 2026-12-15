package defpackage;

import com.facebook.react.bridge.Promise;
import io.invertase.firebase.analytics.ReactNativeFirebaseAnalyticsModule;
import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingModule;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class jr5 implements xw4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Promise y;

    public /* synthetic */ jr5(Promise promise, int i) {
        this.x = i;
        this.y = promise;
    }

    public final void onComplete(p77 p77Var) {
        int i = this.x;
        Promise promise = this.y;
        switch (i) {
            case 0:
                ReactNativeFirebaseAnalyticsModule.j(promise, p77Var);
                break;
            case 1:
                ReactNativeFirebaseAnalyticsModule.c(promise, p77Var);
                break;
            case 2:
                ReactNativeFirebaseAnalyticsModule.b(promise, p77Var);
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ReactNativeFirebaseAnalyticsModule.k(promise, p77Var);
                break;
            case 4:
                ReactNativeFirebaseAnalyticsModule.h(promise, p77Var);
                break;
            case 5:
                ReactNativeFirebaseAnalyticsModule.g(promise, p77Var);
                break;
            case 6:
                ReactNativeFirebaseAnalyticsModule.a(promise, p77Var);
                break;
            case 7:
                ReactNativeFirebaseAnalyticsModule.f(promise, p77Var);
                break;
            case 8:
                ReactNativeFirebaseAnalyticsModule.i(promise, p77Var);
                break;
            case 9:
                ReactNativeFirebaseAnalyticsModule.e(promise, p77Var);
                break;
            case 10:
                ReactNativeFirebaseAnalyticsModule.d(promise, p77Var);
                break;
            case 11:
                ReactNativeFirebaseMessagingModule.d(promise, p77Var);
                break;
            case 12:
                ReactNativeFirebaseMessagingModule.b(promise, p77Var);
                break;
            case 13:
                ReactNativeFirebaseMessagingModule.o(promise, p77Var);
                break;
            case 14:
                ReactNativeFirebaseMessagingModule.f(promise, p77Var);
                break;
            case 15:
                ReactNativeFirebaseMessagingModule.q(promise, p77Var);
                break;
            case 16:
                ReactNativeFirebaseMessagingModule.a(promise, p77Var);
                break;
            case 17:
                ReactNativeFirebaseMessagingModule.l(promise, p77Var);
                break;
            case 18:
                ReactNativeFirebaseMessagingModule.h(promise, p77Var);
                break;
            case 19:
                ReactNativeFirebaseMessagingModule.c(promise, p77Var);
                break;
            default:
                ReactNativeFirebaseMessagingModule.j(promise, p77Var);
                break;
        }
    }
}
