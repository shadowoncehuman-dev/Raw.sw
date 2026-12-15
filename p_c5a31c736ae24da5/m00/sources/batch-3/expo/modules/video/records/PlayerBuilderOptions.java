package expo.modules.video.records;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.enums.VideoChangeFrameRateStrategy;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB+\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u000e\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0018\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lexpo/modules/video/records/PlayerBuilderOptions;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "Lyn1;", "seekBackwardIncrement", "seekForwardIncrement", "Lexpo/modules/video/enums/VideoChangeFrameRateStrategy;", "videoChangeFrameRateStrategy", "<init>", "(Lyn1;Lyn1;Lexpo/modules/video/enums/VideoChangeFrameRateStrategy;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Lyn1;", "getSeekBackwardIncrement-FghU774", "()Lyn1;", "setSeekBackwardIncrement-BwNAW2A", "(Lyn1;)V", "getSeekBackwardIncrement-FghU774$annotations", "()V", "getSeekForwardIncrement-FghU774", "setSeekForwardIncrement-BwNAW2A", "getSeekForwardIncrement-FghU774$annotations", "Lexpo/modules/video/enums/VideoChangeFrameRateStrategy;", "getVideoChangeFrameRateStrategy", "()Lexpo/modules/video/enums/VideoChangeFrameRateStrategy;",
    "setVideoChangeFrameRateStrategy", "(Lexpo/modules/video/enums/VideoChangeFrameRateStrategy;)V", "getVideoChangeFrameRateStrategy$annotations", "r55", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class PlayerBuilderOptions implements Record, Serializable, az4 {
    public yn1 seekBackwardIncrement;
    public yn1 seekForwardIncrement;
    public VideoChangeFrameRateStrategy videoChangeFrameRateStrategy;

    public /* synthetic */ PlayerBuilderOptions(yn1 yn1Var, yn1 yn1Var2, VideoChangeFrameRateStrategy videoChangeFrameRateStrategy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : yn1Var, (i & 2) != 0 ? null : yn1Var2, (i & 4) != 0 ? null : videoChangeFrameRateStrategy, null);
    }

    public zy4 getIntrospectionData() {
        return r55.a;
    }

    /* JADX INFO: renamed from: getSeekBackwardIncrement-FghU774, reason: not valid java name and from getter */
    public final yn1 getSeekBackwardIncrement() {
        return this.seekBackwardIncrement;
    }

    /* JADX INFO: renamed from: getSeekForwardIncrement-FghU774, reason: not valid java name and from getter */
    public final yn1 getSeekForwardIncrement() {
        return this.seekForwardIncrement;
    }

    public final VideoChangeFrameRateStrategy getVideoChangeFrameRateStrategy() {
        return this.videoChangeFrameRateStrategy;
    }

    /* JADX INFO: renamed from: setSeekBackwardIncrement-BwNAW2A, reason: not valid java name */
    public final void m72setSeekBackwardIncrementBwNAW2A(yn1 yn1Var) {
        this.seekBackwardIncrement = yn1Var;
    }

    /* JADX INFO: renamed from: setSeekForwardIncrement-BwNAW2A, reason: not valid java name */
    public final void m73setSeekForwardIncrementBwNAW2A(yn1 yn1Var) {
        this.seekForwardIncrement = yn1Var;
    }

    public final void setVideoChangeFrameRateStrategy(VideoChangeFrameRateStrategy videoChangeFrameRateStrategy) {
        this.videoChangeFrameRateStrategy = videoChangeFrameRateStrategy;
    }

    private PlayerBuilderOptions(yn1 yn1Var, yn1 yn1Var2, VideoChangeFrameRateStrategy videoChangeFrameRateStrategy) {
        this.seekBackwardIncrement = yn1Var;
        this.seekForwardIncrement = yn1Var2;
        this.videoChangeFrameRateStrategy = videoChangeFrameRateStrategy;
    }

    @Field
    /* JADX INFO: renamed from: getSeekBackwardIncrement-FghU774$annotations, reason: not valid java name */
    public static /* synthetic */ void m68getSeekBackwardIncrementFghU774$annotations() {
    }

    @Field
    /* JADX INFO: renamed from: getSeekForwardIncrement-FghU774$annotations, reason: not valid java name */
    public static /* synthetic */ void m69getSeekForwardIncrementFghU774$annotations() {
    }

    @Field
    public static /* synthetic */ void getVideoChangeFrameRateStrategy$annotations() {
    }

    public /* synthetic */ PlayerBuilderOptions(yn1 yn1Var, yn1 yn1Var2, VideoChangeFrameRateStrategy videoChangeFrameRateStrategy, DefaultConstructorMarker defaultConstructorMarker) {
        this(yn1Var, yn1Var2, videoChangeFrameRateStrategy);
    }
}
