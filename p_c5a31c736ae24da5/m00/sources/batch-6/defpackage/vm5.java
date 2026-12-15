package defpackage;

import android.os.Build;
import android.text.StaticLayout;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.soloader.SoLoader;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vm5 implements pj2 {
    public final /* synthetic */ int x;

    public /* synthetic */ vm5(int i) {
        this.x = i;
    }

    public final Object invoke() {
        Object z46Var;
        int i;
        switch (this.x) {
            case 0:
                ra1 ra1Var = xj1.a;
                return zj4.c(n04.a);
            case 1:
                return new gr5();
            case 2:
                if (Build.VERSION.SDK_INT < 29) {
                    i = -1;
                } else {
                    try {
                        Method method = Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE);
                        method.setAccessible(true);
                        i = 104857600;
                        Object objInvoke = method.invoke(null, "ro.hwui.max_texture_allocation_size", 104857600);
                        objInvoke.getClass();
                        int iIntValue = ((Integer) objInvoke).intValue();
                        if (iIntValue >= 104857600) {
                            i = iIntValue;
                        }
                    } catch (Throwable unused) {
                        i = -1;
                    }
                }
                return Integer.valueOf(i);
            case 3:
                ue6 ue6Var = ScreenDummyLayoutHelper.G;
                return "[RNScreens] ReactContext missing in onHostResume! This should not happen.";
            case 4:
                try {
                    return StaticLayout.Builder.class.getMethod("setUseBoundsForWidth", Boolean.TYPE);
                } catch (ReflectiveOperationException unused2) {
                    return null;
                }
            case 5:
                return Boolean.TRUE;
            case 6:
                throw new IllegalStateException("Star projection doesn't have type");
            case 7:
                return UiThreadUtil.a();
            case 8:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                return simpleDateFormat;
            case 9:
                return Pattern.compile(";\\s*(?:\\s*([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)\\s*=\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?\\s*");
            default:
                try {
                    z46Var = Boolean.valueOf(SoLoader.m("expo-modules-worklets"));
                    break;
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                return Boolean.valueOf(!(z46Var instanceof z46));
        }
    }
}
