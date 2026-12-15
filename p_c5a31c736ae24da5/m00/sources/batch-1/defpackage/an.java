package defpackage;

import android.os.HandlerThread;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class an implements j37 {
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;

    public /* synthetic */ an(int i, int i2) {
        this.x = i2;
        this.y = i;
    }

    @Override // defpackage.j37
    public final Object get() {
        int i = this.x;
        int i2 = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new HandlerThread(bn.n(i2, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(bn.n(i2, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
