package defpackage;

import expo.modules.notifications.service.NotificationsService;
import expo.modules.sqlite.SQLiteModule;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gc implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ gc(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Thread thread = new Thread(runnable);
                thread.setPriority(1);
                return thread;
            case NotificationsService.ERROR_CODE /* 1 */:
                Thread thread2 = new Thread(runnable, "NotificationImage");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                TypeDescriptor.Parametrized parametrized = SQLiteModule.e;
                return new Thread(runnable, "expo-sqlite-change-events");
            default:
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
        }
    }
}
