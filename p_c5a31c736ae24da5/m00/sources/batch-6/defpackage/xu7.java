package defpackage;

import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.VideoSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xu7 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ VideoPlayer y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu7(VideoPlayer videoPlayer, Object obj, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = videoPlayer;
        this.z = obj;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.z;
        VideoPlayer videoPlayer = this.y;
        switch (i) {
            case 0:
                return new xu7(videoPlayer, (b55) obj2, rt0Var, 0);
            default:
                return new xu7(videoPlayer, (VideoSize) obj2, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((xu7) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        Object obj2 = this.z;
        VideoPlayer videoPlayer = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                videoPlayer.F.a((b55) obj2);
                break;
            default:
                tn2.C(obj);
                wx1 wx1Var = videoPlayer.F;
                wb1 wb1Var = (wb1) wx1Var.G0();
                wb1Var.getClass();
                vb1 vb1Var = new vb1(wb1Var);
                VideoSize videoSize = (VideoSize) obj2;
                if (videoSize != null) {
                    int width = videoSize.getWidth();
                    int height = videoSize.getHeight();
                    vb1Var.a = width;
                    vb1Var.b = height;
                } else {
                    vb1Var.h(Integer.MAX_VALUE, Integer.MAX_VALUE);
                }
                wx1Var.J(new wb1(vb1Var));
                break;
        }
        return Unit.INSTANCE;
    }
}
