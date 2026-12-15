package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = fa2.r("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        fa2.m().a(a, "Received intent " + intent);
        try {
            o58 o58VarA = o58.a(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            o58VarA.getClass();
            synchronized (o58.m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = o58VarA.i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    o58VarA.i = pendingResultGoAsync;
                    if (o58VarA.h) {
                        pendingResultGoAsync.finish();
                        o58VarA.i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e) {
            fa2.m().l(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
