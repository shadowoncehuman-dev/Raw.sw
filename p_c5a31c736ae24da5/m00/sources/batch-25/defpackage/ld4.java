package defpackage;

import com.facebook.react.bridge.ReadableArray;
import expo.modules.observe.BundleDefaults;
import expo.modules.observe.Config;
import expo.modules.screenorientation.enums.OrientationAttr;
import expo.modules.screenorientation.enums.OrientationLock;
import expo.modules.securestore.SecureStoreOptions;
import expo.modules.sharing.SharingOptions;
import java.util.List;
import java.util.ServiceLoader;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ld4 implements pj2 {
    public final /* synthetic */ int x;
    public static final ld4 y = new ld4(0);
    public static final ld4 z = new ld4(1);
    public static final ld4 A = new ld4(2);
    public static final ld4 B = new ld4(3);
    public static final ld4 C = new ld4(4);
    public static final ld4 D = new ld4(5);
    public static final ld4 E = new ld4(6);
    public static final ld4 F = new ld4(7);
    public static final ld4 G = new ld4(8);
    public static final ld4 H = new ld4(9);
    public static final ld4 I = new ld4(10);
    public static final ld4 J = new ld4(11);
    public static final ld4 K = new ld4(12);
    public static final ld4 L = new ld4(13);
    public static final ld4 M = new ld4(14);
    public static final ld4 N = new ld4(15);
    public static final ld4 O = new ld4(16);
    public static final ld4 P = new ld4(17);
    public static final ld4 Q = new ld4(18);
    public static final ld4 R = new ld4(19);
    public static final ld4 S = new ld4(20);
    public static final ld4 T = new ld4(21);
    public static final ld4 U = new ld4(22);
    public static final ld4 V = new ld4(23);
    public static final ld4 W = new ld4(24);
    public static final ld4 X = new ld4(25);
    public static final ld4 Y = new ld4(26);
    public static final ld4 Z = new ld4(27);
    public static final ld4 a0 = new ld4(28);
    public static final ld4 b0 = new ld4(29);

    public /* synthetic */ ld4(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                md4 md4Var = md4.a;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(nd4.class, nd4.class.getClassLoader());
                serviceLoaderLoad.getClass();
                List listB1 = gl0.b1(serviceLoaderLoad);
                if (!listB1.isEmpty()) {
                    return listB1;
                }
                a66.m("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                return null;
            case 1:
                return iz5.d(String.class);
            case 2:
                return iz5.d(String.class);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return iz5.d(ReadableArray.class);
            case 4:
                return iz5.d(String.class);
            case 5:
                return iz5.d(String.class);
            case 6:
                return iz5.d(String.class);
            case 7:
                return iz5.d(Config.class);
            case 8:
                return iz5.d(BundleDefaults.class);
            case 9:
                return iz5.d(cd5.class);
            case 10:
                return iz5.d(cd5.class);
            case 11:
                return iz5.d(Integer.TYPE);
            case 12:
                return iz5.d(OrientationLock.class);
            case 13:
                return iz5.d(OrientationAttr.class);
            case 14:
                return iz5.d(String.class);
            case 15:
                return iz5.d(SecureStoreOptions.class);
            case 16:
                return iz5.b(String.class);
            case 17:
                return iz5.b(String.class);
            case 18:
                return iz5.d(SecureStoreOptions.class);
            case 19:
                return iz5.d(String.class);
            case 20:
                return iz5.d(SecureStoreOptions.class);
            case 21:
                return iz5.b(String.class);
            case 22:
                return iz5.b(String.class);
            case 23:
                return iz5.d(SecureStoreOptions.class);
            case 24:
                return iz5.d(String.class);
            case 25:
                return iz5.d(SecureStoreOptions.class);
            case 26:
                return iz5.b(String.class);
            case 27:
                return iz5.d(SharingOptions.class);
            case 28:
                return iz5.d(cd5.class);
            default:
                return iz5.d(String.class);
        }
    }
}
