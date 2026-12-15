package defpackage;

import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class jo implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ VideoPlayer y;

    public /* synthetic */ jo(VideoPlayer videoPlayer, int i) {
        this.x = i;
        this.y = videoPlayer;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        VideoPlayer videoPlayer = this.y;
        switch (i) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(t73.d(weakReference.get(), videoPlayer));
            default:
                b55 b55Var = (b55) obj;
                wj3[] wj3VarArr = VideoPlayer.j0;
                b55Var.getClass();
                float f = b55Var.a;
                return new b55(f, videoPlayer.R ? 1.0f : f);
        }
    }
}
