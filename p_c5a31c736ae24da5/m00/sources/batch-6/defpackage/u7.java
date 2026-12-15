package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.util.Log;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.react.bridge.ModuleSpec;
import expo.modules.crypto.CryptoModule;
import expo.modules.notifications.notifications.channels.AndroidXNotificationsChannelsProvider;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class u7 implements pj2 {
    public final /* synthetic */ int x;

    public /* synthetic */ u7(wi1 wi1Var, vi1 vi1Var) {
        this.x = 11;
    }

    public final Object invoke() {
        Class<?> returnType;
        switch (this.x) {
            case 0:
                y3 y3Var = pl5.x;
                return Integer.valueOf(pl5.x.a().nextInt(2147418112) + 65536);
            case 1:
                return new SecureRandom();
            case 2:
                return AndroidXNotificationsChannelsProvider.a();
            case 3:
                HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case 4:
                db7 db7Var = eb7.a;
                return Long.valueOf(System.currentTimeMillis());
            case 5:
                BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
                return new d95(12);
            case 6:
                return Pattern.compile("[-/ ]");
            case 7:
                return new hk(hw0.a);
            case 8:
                return new hk(lw0.a);
            case 9:
                TypeDescriptor.Simple simple = CryptoModule.b;
                return new SecureRandom();
            case 10:
                return y14.R(new Pair("DebuggingOverlay", ModuleSpec.Companion.viewManagerSpec(new q80(12))));
            case 11:
                return er1.x;
            case 12:
                return new hk(wo1.a);
            case 13:
                return new hk(vw3.a);
            case 14:
                try {
                    wz1 wz1Var = xz1.Companion;
                    Object objNewInstance = xz1.class.getConstructor(null).newInstance(null);
                    objNewInstance.getClass();
                    return (yf4) objNewInstance;
                } catch (Exception e) {
                    Log.e("ExpoModulesHelper", "Couldn't get expo modules list.", e);
                    return null;
                }
            case 15:
                try {
                    wz1 wz1Var2 = xz1.Companion;
                    Object objInvoke = xz1.class.getMethod("getPackageList", null).invoke(null, null);
                    objInvoke.getClass();
                    return gl0.W0((List) objInvoke, new y94(6));
                } catch (Exception e2) {
                    Log.e("ExpoModulesPackage", "Couldn't get expo package list.", e2);
                    return dr1.x;
                }
            case 16:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 17:
                try {
                    String[] strArr = ti2.y;
                    Method method = (Method) ti2.A.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 18:
                return new tz2();
            case 19:
                return Boolean.TRUE;
            case 20:
                throw new IllegalStateException("CT type can't be obtain as KType");
            case 21:
                return Unit.INSTANCE;
            case 22:
                return Unit.INSTANCE;
            case 23:
                return qe3.b;
            case 24:
                return ee3.b;
            case 25:
                return ae3.b;
            case 26:
                return je3.b;
            case 27:
                return yc3.b;
            case 28:
                return Integer.valueOf(Process.myPid());
            default:
                return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ u7(int i, Object obj) {
        this.x = i;
    }

    public /* synthetic */ u7(int i) {
        this.x = i;
    }
}
