package defpackage;

import expo.modules.video.player.VideoPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ku7 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ VideoPlayer y;
    public final /* synthetic */ double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ku7(VideoPlayer videoPlayer, double d, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = videoPlayer;
        this.z = d;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case 0:
                return new ku7(this.y, this.z, rt0Var, 0);
            default:
                return new ku7(this.y, this.z, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((ku7) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        double d = this.z;
        VideoPlayer videoPlayer = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                videoPlayer.F.o1(videoPlayer.F.Q0() + ((long) (d * 1000.0d)));
                break;
            default:
                tn2.C(obj);
                videoPlayer.F.o1((long) (d * 1000.0d));
                break;
        }
        return Unit.INSTANCE;
    }
}
