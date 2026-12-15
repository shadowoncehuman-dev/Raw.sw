package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.testranker.android.MainApplication;
import java.io.File;
import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hi implements pj {
    @Override // defpackage.pj
    public final void a(MainApplication mainApplication) {
        ActivityManager activityManager;
        zi ziVar = zi.y;
        dj djVar = dj.a;
        db7 db7Var = eb7.a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        if (runningAppProcessInfo.importance == 100 && Build.VERSION.SDK_INT >= 35 && (activityManager = (ActivityManager) mainApplication.getSystemService(ActivityManager.class)) != null) {
            List listE = aj.e(activityManager);
            listE.getClass();
            ApplicationStartInfo applicationStartInfoB = aj.b(gl0.D0(listE));
            if (applicationStartInfoB != null && ((aj.a(applicationStartInfoB) == 6 || aj.a(applicationStartInfoB) == 7) && aj.k(applicationStartInfoB) == 1)) {
                ziVar = zi.x;
            }
        }
        dj.j = new zo1(ziVar, jUptimeMillis, null);
        AtomicBoolean atomicBoolean = vf3.B;
        yd3 yd3Var = bw0.a;
        k66 k66Var = new k66(new File(mainApplication.getNoBackupFilesDir(), "expo-app-metrics/crashes"));
        if (vf3.B.compareAndSet(false, true)) {
            vf3.C = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new vf3(k66Var, vf3.C));
        }
        if (x78.e) {
            return;
        }
        x78.e = true;
        try {
            Field declaredField = zv4.class.getDeclaredField("b");
            declaredField.setAccessible(true);
            if (declaredField.get(zv4.a) != null) {
                Log.w("ExpoAppMetrics", "OkHttpClientProvider.client was already created before expo-app-metrics could install its factory. Network requests that went through the existing client won't be observed. Either move expo-app-metrics earlier in your initialization or add NetworkRequestInterceptor.instance to your custom OkHttp client manually.");
            }
        } catch (Throwable unused) {
        }
        zv4.c = new ck4(1);
    }
}
