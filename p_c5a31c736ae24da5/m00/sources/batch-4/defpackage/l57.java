package defpackage;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l57 implements Runnable {
    public final /* synthetic */ SystemForegroundService A;
    public final /* synthetic */ int x;
    public final /* synthetic */ Notification y;
    public final /* synthetic */ int z;

    public l57(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.A = systemForegroundService;
        this.x = i;
        this.y = notification;
        this.z = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = Build.VERSION.SDK_INT;
        int i2 = this.z;
        SystemForegroundService systemForegroundService = this.A;
        Notification notification = this.y;
        int i3 = this.x;
        if (i >= 31) {
            n57.a(systemForegroundService, i3, notification, i2);
        } else if (i >= 29) {
            m57.a(systemForegroundService, i3, notification, i2);
        } else {
            systemForegroundService.startForeground(i3, notification);
        }
    }
}
