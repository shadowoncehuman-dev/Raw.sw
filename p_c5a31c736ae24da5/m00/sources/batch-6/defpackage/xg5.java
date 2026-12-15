package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class xg5 implements Runnable {
    public final /* synthetic */ Context x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ t77 z;

    public /* synthetic */ xg5(Context context, boolean z, t77 t77Var) {
        this.x = context;
        this.y = z;
        this.z = t77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.x;
        t77 t77Var = this.z;
        try {
            if (!(Binder.getCallingUid() == context.getApplicationInfo().uid)) {
                Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                return;
            }
            SharedPreferences.Editor editorEdit = ve2.m(context).edit();
            editorEdit.putBoolean("proxy_notification_initialized", true);
            editorEdit.apply();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (this.y) {
                hh4.j(notificationManager);
            } else if ("com.google.android.gms".equals(hh4.i(notificationManager))) {
                hh4.v(notificationManager);
            }
        } finally {
            t77Var.d(null);
        }
    }
}
