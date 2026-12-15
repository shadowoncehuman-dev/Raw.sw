package defpackage;

import android.content.Context;
import android.util.Log;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.ajit.reactnativetruecaller.TruecallerModule;
import com.akvelon.reactnativesmsuserconsent.ReactNativeSmsUserConsentModule;
import com.facebook.react.bridge.ReactApplicationContext;
import io.invertase.firebase.analytics.ReactNativeFirebaseAnalyticsModule;
import io.invertase.firebase.app.ReactNativeFirebaseAppModule;
import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingModule;
import io.invertase.firebase.utils.ReactNativeFirebaseUtilsModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.reactnative.maskedview.RNCMaskedViewManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tz3 implements cs5 {
    public final /* synthetic */ int a;

    public /* synthetic */ tz3(int i) {
        this.a = i;
    }

    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case 0:
                reactApplicationContext.getClass();
                return dr1.x;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return Collections.EMPTY_LIST;
            case 2:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ReactNativeFirebaseAnalyticsModule(reactApplicationContext));
                return arrayList;
            case 3:
                if (qs5.e == null) {
                    Context applicationContext = reactApplicationContext.getApplicationContext();
                    Log.d("ReactNativeFirebaseApp", "received application context.");
                    qs5.e = applicationContext;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new ReactNativeFirebaseAppModule(reactApplicationContext));
                arrayList2.add(new ReactNativeFirebaseUtilsModule(reactApplicationContext));
                return arrayList2;
            case 4:
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new ReactNativeFirebaseMessagingModule(reactApplicationContext));
                return arrayList3;
            case 5:
                return Arrays.asList(new ReactNativeSmsUserConsentModule(reactApplicationContext));
            default:
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(new TruecallerModule(reactApplicationContext));
                return arrayList4;
        }
    }

    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case 0:
                return hl0.S(new LottieAnimationViewManager());
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return Arrays.asList(new RNCMaskedViewManager());
            case 2:
                return Collections.EMPTY_LIST;
            case 3:
                return Collections.EMPTY_LIST;
            case 4:
                return Collections.EMPTY_LIST;
            case 5:
                return Collections.EMPTY_LIST;
            default:
                return Collections.EMPTY_LIST;
        }
    }
}
