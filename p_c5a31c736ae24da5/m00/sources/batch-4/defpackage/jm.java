package defpackage;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class jm {
    public static /* synthetic */ NotificationChannel d(int i, String str) {
        return new NotificationChannel("expo_notifications_fallback_notification_channel", str, i);
    }

    public static /* synthetic */ AudioFocusRequest.Builder g(int i) {
        return new AudioFocusRequest.Builder(i);
    }

    public static /* bridge */ /* synthetic */ AudioFocusRequest l(Object obj) {
        return (AudioFocusRequest) obj;
    }

    public static /* bridge */ /* synthetic */ Class m() {
        return BasicFileAttributes.class;
    }
}
