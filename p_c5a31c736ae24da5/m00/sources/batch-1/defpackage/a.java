package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.hardware.HardwareBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ boolean B(Object obj) {
        return obj instanceof NotificationChannel;
    }

    public static /* synthetic */ NotificationChannel c(int i, CharSequence charSequence, String str) {
        return new NotificationChannel(str, charSequence, i);
    }

    public static /* synthetic */ NotificationChannelGroup d(String str, CharSequence charSequence) {
        return new NotificationChannelGroup(str, charSequence);
    }

    public static /* bridge */ /* synthetic */ HardwareBuffer f(Object obj) {
        return (HardwareBuffer) obj;
    }

    public static /* bridge */ /* synthetic */ boolean x(Object obj) {
        return obj instanceof NotificationChannelGroup;
    }
}
