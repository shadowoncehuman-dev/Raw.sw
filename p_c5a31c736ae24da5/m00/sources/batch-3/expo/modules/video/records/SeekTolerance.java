package expo.modules.video.records;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.player.VideoPlayer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB\u001b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0014\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u0014\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lexpo/modules/video/records/SeekTolerance;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "", "toleranceBefore", "toleranceAfter", "<init>", "(DD)V", "Lai6;", "toSeekParameters", "()Lai6;", "Lexpo/modules/video/player/VideoPlayer;", "videoPlayer", "", "applyToPlayer", "(Lexpo/modules/video/player/VideoPlayer;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "D", "getToleranceBefore", "()D", "setToleranceBefore", "(D)V", "getToleranceBefore$annotations", "()V", "getToleranceAfter", "setToleranceAfter", "getToleranceAfter$annotations", "ci6", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class SeekTolerance implements Record, Serializable, az4 {
    public double toleranceAfter;
    public double toleranceBefore;

    public /* synthetic */ SeekTolerance(double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2);
    }

    private final ai6 toSeekParameters() {
        return new ai6(sq7.O((long) (this.toleranceBefore * 1000.0d)), sq7.O((long) (this.toleranceAfter * 1000.0d)));
    }

    public final void applyToPlayer(VideoPlayer videoPlayer) {
        videoPlayer.getClass();
        wx1 wx1Var = videoPlayer.F;
        ai6 seekParameters = toSeekParameters();
        wx1Var.z1();
        if (seekParameters == null) {
            seekParameters = ai6.d;
        }
        if (wx1Var.Q.equals(seekParameters)) {
            return;
        }
        wx1Var.Q = seekParameters;
        wx1Var.m.E.a(5, seekParameters).b();
    }

    public zy4 getIntrospectionData() {
        return ci6.a;
    }

    public final double getToleranceAfter() {
        return this.toleranceAfter;
    }

    public final double getToleranceBefore() {
        return this.toleranceBefore;
    }

    public final void setToleranceAfter(double d) {
        this.toleranceAfter = d;
    }

    public final void setToleranceBefore(double d) {
        this.toleranceBefore = d;
    }

    public SeekTolerance(double d, double d2) {
        this.toleranceBefore = d;
        this.toleranceAfter = d2;
    }

    public SeekTolerance() {
        this(0.0d, 0.0d, 3, null);
    }

    @Field
    public static /* synthetic */ void getToleranceAfter$annotations() {
    }

    @Field
    public static /* synthetic */ void getToleranceBefore$annotations() {
    }
}
