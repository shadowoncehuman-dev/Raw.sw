package androidx.media3.exoplayer;

import android.os.Build;
import androidx.media3.exoplayer.image.ImageOutput;
import defpackage.q55;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface ExoPlayer extends q55 {
    public static final int a;

    static {
        String str = sq7.a;
        String strQ = ml6.Q(Build.DEVICE);
        a = (strQ.contains("emulator") || strQ.contains("emu64a") || strQ.contains("emu64x") || strQ.contains("generic")) ? 30000 : 10000;
    }

    boolean isScrubbingModeEnabled();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z);
}
