package defpackage;

import expo.modules.video.VideoView;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.VideoSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class uu7 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ VideoPlayer y;

    public /* synthetic */ uu7(VideoPlayer videoPlayer, int i) {
        this.x = i;
        this.y = videoPlayer;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        VideoPlayer videoPlayer = this.y;
        switch (i) {
            case 0:
                wj3[] wj3VarArr = VideoPlayer.j0;
                videoPlayer.Q0(new z65((VideoView) obj, (VideoView) obj2));
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                wj3[] wj3VarArr2 = VideoPlayer.j0;
                videoPlayer.Q0(new r65(zBooleanValue, bool));
                break;
            default:
                wj3[] wj3VarArr3 = VideoPlayer.j0;
                videoPlayer.Q0(new w65((VideoSource) obj, (VideoSource) obj2));
                break;
        }
        return Unit.INSTANCE;
    }
}
