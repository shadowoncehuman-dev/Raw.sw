package defpackage;

import com.facebook.react.bridge.ReadableArray;
import expo.modules.audio.AudioStream;
import expo.modules.audio.AudioStreamFileRecordingOptions;
import expo.modules.blur.ExpoBlurTargetView;
import expo.modules.blur.ExpoBlurView;
import expo.modules.blur.enums.BlurMethod;
import expo.modules.blur.enums.TintStyle;
import expo.modules.clipboard.GetImageOptions;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.SetImageOptions;
import expo.modules.clipboard.SetStringOptions;
import java.util.ServiceLoader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xp implements pj2 {
    public final /* synthetic */ int x;
    public static final xp y = new xp(0);
    public static final xp z = new xp(1);
    public static final xp A = new xp(2);
    public static final xp B = new xp(3);
    public static final xp C = new xp(4);
    public static final xp D = new xp(5);
    public static final xp E = new xp(6);
    public static final xp F = new xp(7);
    public static final xp G = new xp(8);
    public static final xp H = new xp(9);
    public static final xp I = new xp(10);
    public static final xp J = new xp(11);
    public static final xp K = new xp(12);
    public static final xp L = new xp(13);
    public static final xp M = new xp(14);
    public static final xp N = new xp(15);
    public static final xp O = new xp(16);
    public static final xp P = new xp(17);
    public static final xp Q = new xp(18);
    public static final xp R = new xp(19);
    public static final xp S = new xp(20);
    public static final xp T = new xp(21);
    public static final xp U = new xp(22);
    public static final xp V = new xp(23);
    public static final xp W = new xp(24);
    public static final xp X = new xp(25);
    public static final xp Y = new xp(26);
    public static final xp Z = new xp(27);
    public static final xp a0 = new xp(28);
    public static final xp b0 = new xp(29);

    public /* synthetic */ xp(int i) {
        this.x = i;
    }

    public final Object invoke() {
        int i = this.x;
        Class cls = Float.TYPE;
        switch (i) {
            case 0:
                return iz5.b(AudioStreamFileRecordingOptions.class);
            case 1:
                return iz5.d(AudioStream.class);
            case 2:
                return iz5.d(AudioStream.class);
            case 3:
                return iz5.d(ExpoBlurView.class);
            case 4:
                return iz5.d(ExpoBlurTargetView.class);
            case 5:
                return iz5.b(Integer.class);
            case 6:
                return iz5.d(cls);
            case 7:
                return iz5.d(TintStyle.class);
            case 8:
                return iz5.d(cls);
            case 9:
                return iz5.b(float[].class);
            case 10:
                return iz5.d(BlurMethod.class);
            case 11:
                b70 b70Var = b70.a;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(c70.class, c70.class.getClassLoader());
                serviceLoaderLoad.getClass();
                c70 c70Var = (c70) gl0.C0(serviceLoaderLoad);
                if (c70Var != null) {
                    return c70Var;
                }
                a66.m("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                return null;
            case 12:
                return iz5.b(Integer.class);
            case 13:
                return iz5.b(Integer.class);
            case 14:
                return iz5.b(Float.class);
            case 15:
                return iz5.b(String.class);
            case 16:
                return iz5.b(Float.class);
            case 17:
                return iz5.b(ReadableArray.class);
            case 18:
                return iz5.d(String.class);
            case 19:
                return iz5.d(GetStringOptions.class);
            case 20:
                return iz5.d(String.class);
            case 21:
                return iz5.d(SetStringOptions.class);
            case 22:
                return iz5.d(GetImageOptions.class);
            case 23:
                return iz5.d(String.class);
            case 24:
                return iz5.d(SetImageOptions.class);
            case 25:
                return iz5.d(String.class);
            case 26:
                return iz5.d(String.class);
            case 27:
                return iz5.d(String.class);
            case 28:
                return iz5.d(String.class);
            default:
                return iz5.b(String.class);
        }
    }
}
