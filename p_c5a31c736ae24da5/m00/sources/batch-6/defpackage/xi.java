package defpackage;

import android.os.SystemClock;
import com.testranker.android.MainActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xi implements cn5 {
    public final void b(MainActivity mainActivity) {
        zo1 zo1Var;
        if (mainActivity == null || (zo1Var = dj.j) == null || zo1Var.c != null) {
            return;
        }
        db7 db7Var = eb7.a;
        dj.j = zo1.a(zo1Var, Long.valueOf(SystemClock.uptimeMillis()), 3);
    }
}
