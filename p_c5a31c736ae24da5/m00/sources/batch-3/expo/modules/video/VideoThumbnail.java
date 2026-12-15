package expo.modules.video;

import android.graphics.Bitmap;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lexpo/modules/video/VideoThumbnail;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Landroid/graphics/Bitmap;", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class VideoThumbnail extends SharedRef<Bitmap> {
    public final long B;
    public final long C;
    public final int D;
    public final int E;
    public final String F;

    public VideoThumbnail(Bitmap bitmap, long j, long j2) {
        super(bitmap, null);
        this.B = j;
        this.C = j2;
        this.D = bitmap.getWidth();
        this.E = bitmap.getHeight();
        this.F = "image";
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final String getF() {
        return this.F;
    }

    public final int q0() {
        return ((Bitmap) ((SharedRef) this).z).getByteCount();
    }
}
