package defpackage;

import expo.modules.video.player.VideoPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vu7 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ mh y;
    public final /* synthetic */ VideoPlayer z;

    public /* synthetic */ vu7(mh mhVar, VideoPlayer videoPlayer, int i) {
        this.x = i;
        this.y = mhVar;
        this.z = videoPlayer;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        VideoPlayer videoPlayer = this.z;
        mh mhVar = this.y;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                Float f = (Float) obj2;
                f.getClass();
                wj3[] wj3VarArr = VideoPlayer.j0;
                qj8.q(mhVar.h, null, null, new gp(videoPlayer, fFloatValue, null, 2), 3);
                videoPlayer.N = videoPlayer.M0();
                videoPlayer.Q0(new f75(fFloatValue, f));
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                wj3[] wj3VarArr2 = VideoPlayer.j0;
                qj8.q(mhVar.h, null, null, new ju7(videoPlayer, zBooleanValue, null, 1), 3);
                videoPlayer.Q0(new s65(zBooleanValue, bool));
                break;
            default:
                b55 b55Var = (b55) obj;
                b55 b55Var2 = (b55) obj2;
                wj3[] wj3VarArr3 = VideoPlayer.j0;
                b55Var.getClass();
                b55Var2.getClass();
                qj8.q(mhVar.h, null, null, new xu7(videoPlayer, b55Var, null, 0), 3);
                float f2 = b55Var2.a;
                float f3 = b55Var.a;
                if (f2 != f3) {
                    videoPlayer.Q0(new t65(f3, Float.valueOf(f2)));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
