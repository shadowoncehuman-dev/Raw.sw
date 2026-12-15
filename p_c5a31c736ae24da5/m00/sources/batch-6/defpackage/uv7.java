package defpackage;

import expo.modules.video.VideoView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class uv7 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ VideoView y;

    public /* synthetic */ uv7(VideoView videoView, int i) {
        this.x = i;
        this.y = videoView;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        VideoView videoView = this.y;
        switch (i) {
            case 0:
                return VideoView.b(videoView, (l35) obj, (l35) obj2);
            default:
                return VideoView.h(videoView, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
        }
    }
}
