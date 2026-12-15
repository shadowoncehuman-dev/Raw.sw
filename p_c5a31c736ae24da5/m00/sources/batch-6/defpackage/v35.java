package defpackage;

import expo.modules.video.VideoView;
import expo.modules.video.player.VideoPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v35 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ w35 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v35(w35 w35Var, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = w35Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        w35 w35Var = this.y;
        switch (i) {
            case 0:
                return new v35(w35Var, rt0Var, 0);
            default:
                return new v35(w35Var, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((v35) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086 */
    /* JADX WARN: Code duplicated, block: B:34:0x008d */
    /* JADX WARN: Code duplicated, block: B:36:0x0093 */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 */
    /* JADX WARN: Code duplicated, block: B:39:0x0099 */
    /* JADX WARN: Code duplicated, block: B:42:0x009f */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        wx1 wx1Var;
        VideoView videoView;
        l35 pipParams;
        boolean z2;
        VideoPlayer videoPlayer;
        boolean z3;
        int i = this.x;
        w35 w35Var = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                for (VideoView videoView2 : w35Var.d()) {
                    if (videoView2.isInFullscreen()) {
                        z = false;
                    } else {
                        ArrayList arrayListD = w35Var.d();
                        if (arrayListD.isEmpty()) {
                            videoView = (VideoView) w35Var.B.get();
                            pipParams = videoView2.getPipParams();
                            if (!pipParams.a || pipParams.c) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean zEquals = videoView2.equals(videoView);
                            if (videoView == null) {
                                videoPlayer = videoView2.getVideoPlayer();
                                if (videoPlayer != null) {
                                    z3 = videoPlayer.Q;
                                } else {
                                    z3 = false;
                                }
                                z = !z3;
                            } else if (z2 || zEquals) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            Iterator it = arrayListD.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    videoView = (VideoView) w35Var.B.get();
                                    pipParams = videoView2.getPipParams();
                                    if (pipParams.a) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    boolean zEquals2 = videoView2.equals(videoView);
                                    if (videoView == null) {
                                        videoPlayer = videoView2.getVideoPlayer();
                                        if (videoPlayer != null) {
                                            z3 = videoPlayer.Q;
                                        } else {
                                            z3 = false;
                                        }
                                        z = !z3;
                                    } else {
                                        if (z2) {
                                        }
                                        z = false;
                                    }
                                } else if (!((VideoView) it.next()).isInFullscreen()) {
                                    continue;
                                }
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        VideoPlayer videoPlayer2 = videoView2.getVideoPlayer();
                        if (videoPlayer2 != null && (wx1Var = videoPlayer2.F) != null) {
                            wx1Var.S(false);
                        }
                        videoView2.setWasAutoPaused(true);
                    }
                    videoView2.getPlayerView().setUseController(false);
                }
                break;
            default:
                tn2.C(obj);
                for (VideoView videoView3 : w35Var.d()) {
                    videoView3.getPlayerView().setUseController(videoView3.getUseNativeControls());
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
