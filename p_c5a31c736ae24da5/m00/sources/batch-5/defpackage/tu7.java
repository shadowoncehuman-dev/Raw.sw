package defpackage;

import android.os.Build;
import android.speech.tts.TextToSpeech;
import com.facebook.react.bridge.ReactMarker;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.video.records.ButtonOptions;
import expo.modules.webbrowser.OpenBrowserOptions;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tu7 implements pj2 {
    public final /* synthetic */ int x;
    public static final tu7 y = new tu7(0);
    public static final tu7 z = new tu7(1);
    public static final tu7 A = new tu7(2);
    public static final tu7 B = new tu7(3);
    public static final tu7 C = new tu7(4);
    public static final tu7 D = new tu7(5);
    public static final tu7 E = new tu7(6);
    public static final tu7 F = new tu7(7);
    public static final tu7 G = new tu7(8);

    public /* synthetic */ tu7(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                return iz5.b(ButtonOptions.class);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return iz5.b(Boolean.class);
            case 2:
                return iz5.b(Boolean.class);
            case 3:
                return iz5.d(String.class);
            case 4:
                return iz5.d(OpenBrowserOptions.class);
            case 5:
                return iz5.b(String.class);
            case 6:
                return iz5.b(String.class);
            case 7:
                return iz5.d(String.class);
            case 8:
                return iz5.b(String.class);
            case 9:
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr == null) {
                    return null;
                }
                if (strArr.length == 0) {
                    return null;
                }
                return strArr;
            case 10:
                String str = Build.VERSION.BASE_OS;
                str.getClass();
                String str2 = str.length() > 0 ? str : null;
                return str2 == null ? "Android" : str2;
            case 11:
                return Build.VERSION.RELEASE;
            case 12:
                return Build.DISPLAY;
            case 13:
                return Build.ID;
            case 14:
                return Build.FINGERPRINT;
            case 15:
                return Integer.valueOf(Build.VERSION.SDK_INT);
            case 16:
                return Boolean.valueOf(!lp1.m());
            case 17:
                return Build.BRAND;
            case 18:
                return Build.MANUFACTURER;
            case 19:
                return Build.MODEL;
            case 20:
                return Build.DEVICE;
            case 21:
                return Build.PRODUCT;
            case 22:
                synchronized (wk1.a) {
                    wk1.b.clear();
                    wk1.c = 0;
                }
                return Unit.INSTANCE;
            case 23:
                ExpoImageViewWrapper.Companion.getClass();
                ExpoImageViewWrapper.access$getMemoryHandler$cp().removeCallbacks(ExpoImageViewWrapper.access$getReleaseRunnable$cp());
                Set setAccess$getLiveWrappers$cp = ExpoImageViewWrapper.access$getLiveWrappers$cp();
                setAccess$getLiveWrappers$cp.getClass();
                Iterator it = gl0.b1(setAccess$getLiveWrappers$cp).iterator();
                while (it.hasNext()) {
                    ((ExpoImageViewWrapper) it.next()).noteVisibilityOnBackground$expo_image_release();
                }
                ExpoImageViewWrapper.access$getMemoryHandler$cp().postDelayed(ExpoImageViewWrapper.access$getReleaseRunnable$cp(), 30000L);
                return Unit.INSTANCE;
            case 24:
                ExpoImageViewWrapper.Companion.getClass();
                ExpoImageViewWrapper.access$getMemoryHandler$cp().removeCallbacks(ExpoImageViewWrapper.access$getReleaseRunnable$cp());
                ExpoImageViewWrapper.access$getMemoryHandler$cp().post(new e9(5));
                return Unit.INSTANCE;
            case 25:
                return "asset:///";
            case 26:
                return "asset://";
            case 27:
                throw null;
            case 28:
                return Integer.valueOf(TextToSpeech.getMaxSpeechInputLength());
            default:
                ReactMarker.removeListener(wu6.d);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ tu7(int i, Object obj) {
        this.x = i;
    }
}
