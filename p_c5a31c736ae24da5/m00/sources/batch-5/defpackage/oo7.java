package defpackage;

import expo.modules.video.VideoView;
import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oo7 implements pj2 {
    public final /* synthetic */ int x;

    public /* synthetic */ oo7(int i) {
        this.x = i;
    }

    public final Object invoke() {
        p07 p07VarE;
        wx1 wx1Var;
        switch (this.x) {
            case 0:
                fy2 fy2Var = eo7.b;
                if (fy2Var != null && (p07VarE = fy2Var.e()) != null) {
                    p07VarE.y = null;
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                for (VideoView videoView : gu7.d.values()) {
                    VideoPlayer videoPlayer = videoView.getVideoPlayer();
                    if (videoPlayer == null || videoPlayer.Q || videoView.getPipParams().a || videoView.getPipParams().c || videoView.isInFullscreen()) {
                        videoView.setWasAutoPaused(false);
                    } else {
                        VideoPlayer videoPlayer2 = videoView.getVideoPlayer();
                        if (videoPlayer2 != null && (wx1Var = videoPlayer2.F) != null && wx1Var.f0()) {
                            wx1Var.S(false);
                            videoView.setWasAutoPaused(true);
                        }
                    }
                }
                Iterator it = gu7.j.iterator();
                while (it.hasNext()) {
                    hu7 hu7Var = (hu7) ((WeakReference) it.next()).get();
                    if (hu7Var != null) {
                        hu7Var.e();
                    }
                }
                break;
            default:
                Iterator it2 = gu7.j.iterator();
                while (it2.hasNext()) {
                    hu7 hu7Var2 = (hu7) ((WeakReference) it2.next()).get();
                    if (hu7Var2 != null) {
                        hu7Var2.f();
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
