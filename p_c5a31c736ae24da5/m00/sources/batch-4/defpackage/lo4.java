package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.PictureInPictureParams;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class lo4 {
    public static /* synthetic */ NotificationChannel b() {
        return new NotificationChannel("expo-observe-background", "Metrics dispatch", 2);
    }

    public static /* bridge */ /* synthetic */ NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ NotificationChannelGroup d(Object obj) {
        return (NotificationChannelGroup) obj;
    }

    public static /* synthetic */ PictureInPictureParams.Builder e() {
        return new PictureInPictureParams.Builder();
    }

    public static /* bridge */ /* synthetic */ Path j(Object obj) {
        return (Path) obj;
    }
}
