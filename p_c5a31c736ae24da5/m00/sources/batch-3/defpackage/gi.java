package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gi implements dn5 {
    public final void onPause(Activity activity) {
        activity.getClass();
        dj djVar = dj.a;
        if (dj.i == iz6.x) {
            dj.i = iz6.z;
            dj.k.a();
        }
    }

    public final void onResume(Activity activity) {
        activity.getClass();
        dj djVar = dj.a;
        if (dj.f != null) {
            return;
        }
        db7 db7Var = eb7.a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        dj.f = Long.valueOf(jUptimeMillis);
        zh2 zh2Var = dj.k;
        zh2Var.getClass();
        synchronized (bi2.a) {
            bi2.d.add(new WeakReference(zh2Var));
            if (bi2.b == null) {
                bi2.c = new WeakReference(activity);
                ai2 ai2Var = new ai2();
                bi2.b = ai2Var;
                activity.getWindow().addOnFrameMetricsAvailableListener(ai2Var, new Handler(Looper.getMainLooper()));
            }
        }
        zo1 zo1VarA = dj.j;
        if (zo1VarA == null) {
            return;
        }
        if (jUptimeMillis - Process.getStartUptimeMillis() > 60000 && zo1VarA.a == zi.x) {
            zo1VarA = zo1.a(zo1VarA, null, 6);
            dj.j = zo1VarA;
        }
        if (dj.i != iz6.x || zo1VarA.c == null) {
            Log.w("ExpoAppMetrics", "markLoadedIfNeeded: activityCreateTimestamp is null, skipping metric");
            return;
        }
        int iOrdinal = zo1VarA.a.ordinal();
        if (iOrdinal == 0) {
            dj.b(ej.A, SystemClock.uptimeMillis() - Process.getStartUptimeMillis(), 8);
        } else if (iOrdinal == 1) {
            dj.b(ej.B, jUptimeMillis - zo1VarA.c.longValue(), 12);
        } else {
            c82.b();
        }
    }
}
