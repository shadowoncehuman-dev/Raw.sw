package defpackage;

import android.media.MediaDrm;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackStateEvent;
import android.os.VibratorManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class n82 {
    public static /* bridge */ /* synthetic */ MediaDrm.PlaybackComponent i(Object obj) {
        return (MediaDrm.PlaybackComponent) obj;
    }

    public static /* bridge */ /* synthetic */ MediaMetricsManager j(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ PlaybackStateEvent.Builder k() {
        return new PlaybackStateEvent.Builder();
    }

    public static /* bridge */ /* synthetic */ VibratorManager n(Object obj) {
        return (VibratorManager) obj;
    }
}
