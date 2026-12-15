package defpackage;

import expo.modules.video.VideoView;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class tv7 implements n75 {
    public final /* synthetic */ int x;
    public final /* synthetic */ VideoView y;

    public /* synthetic */ tv7(VideoView videoView, int i) {
        this.x = i;
        this.y = videoView;
    }

    public final void a(boolean z) {
        int i = this.x;
        VideoView videoView = this.y;
        switch (i) {
            case 0:
                VideoView.f(videoView, z);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                VideoView.d(videoView, z);
                break;
            default:
                VideoView.g(videoView, z);
                break;
        }
    }
}
