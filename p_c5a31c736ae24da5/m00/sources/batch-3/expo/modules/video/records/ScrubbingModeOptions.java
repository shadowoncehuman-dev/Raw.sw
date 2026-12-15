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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001*B9\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0017\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u0017\u0012\u0004\b \u0010\u001d\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR(\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0017\u0012\u0004\b#\u0010\u001d\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR(\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0017\u0012\u0004\b&\u0010\u001d\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR(\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u0017\u0012\u0004\b)\u0010\u001d\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001b¨\u0006+"}, d2 = {"Lexpo/modules/video/records/ScrubbingModeOptions;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "", "scrubbingModeEnabled", "increaseCodecOperatingRate", "enableDynamicScheduling", "useDecodeOnlyFlag", "allowSkippingMediaCodecFlush",
    "<init>", "(ZZZZZ)V", "Lqg6;", "toScrubbingModeParameters", "()Lqg6;", "Lexpo/modules/video/player/VideoPlayer;", "videoPlayer", "", "applyToPlayer", "(Lexpo/modules/video/player/VideoPlayer;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Z", "getScrubbingModeEnabled", "()Z", "setScrubbingModeEnabled", "(Z)V", "getScrubbingModeEnabled$annotations", "()V", "getIncreaseCodecOperatingRate", "setIncreaseCodecOperatingRate", "getIncreaseCodecOperatingRate$annotations", "getEnableDynamicScheduling", "setEnableDynamicScheduling", "getEnableDynamicScheduling$annotations", "getUseDecodeOnlyFlag", "setUseDecodeOnlyFlag", "getUseDecodeOnlyFlag$annotations", "getAllowSkippingMediaCodecFlush", "setAllowSkippingMediaCodecFlush", "getAllowSkippingMediaCodecFlush$annotations", "og6", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ScrubbingModeOptions implements Record, Serializable, az4 {
    public boolean allowSkippingMediaCodecFlush;
    public boolean enableDynamicScheduling;
    public boolean increaseCodecOperatingRate;
    public boolean scrubbingModeEnabled;
    public boolean useDecodeOnlyFlag;

    public /* synthetic */ ScrubbingModeOptions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4, (i & 16) != 0 ? true : z5);
    }

    private final qg6 toScrubbingModeParameters() {
        pg6 pg6Var = new pg6();
        pg6Var.f = this.useDecodeOnlyFlag;
        pg6Var.c = this.allowSkippingMediaCodecFlush;
        pg6Var.b = this.increaseCodecOperatingRate;
        pg6Var.e = this.enableDynamicScheduling;
        return new qg6(pg6Var);
    }

    public final void applyToPlayer(VideoPlayer videoPlayer) {
        videoPlayer.getClass();
        wx1 wx1Var = videoPlayer.F;
        wx1Var.setScrubbingModeEnabled(this.scrubbingModeEnabled);
        qg6 scrubbingModeParameters = toScrubbingModeParameters();
        cc1 cc1Var = wx1Var.j;
        wx1Var.z1();
        if (wx1Var.P.equals(scrubbingModeParameters)) {
            return;
        }
        qg6 qg6Var = wx1Var.P;
        wx1Var.P = scrubbingModeParameters;
        wx1Var.m.E.a(38, scrubbingModeParameters).b();
        if (wx1Var.N) {
            cc1Var.getClass();
            if (qg6Var.a.equals(scrubbingModeParameters.a)) {
                return;
            }
            vd7 vd7VarT0 = wx1.T0(wx1Var.G0(), scrubbingModeParameters.a);
            if (vd7VarT0.equals(cc1Var.d())) {
                return;
            }
            cc1Var.j(vd7VarT0);
        }
    }

    public final boolean getAllowSkippingMediaCodecFlush() {
        return this.allowSkippingMediaCodecFlush;
    }

    public final boolean getEnableDynamicScheduling() {
        return this.enableDynamicScheduling;
    }

    public final boolean getIncreaseCodecOperatingRate() {
        return this.increaseCodecOperatingRate;
    }

    public zy4 getIntrospectionData() {
        return og6.a;
    }

    public final boolean getScrubbingModeEnabled() {
        return this.scrubbingModeEnabled;
    }

    public final boolean getUseDecodeOnlyFlag() {
        return this.useDecodeOnlyFlag;
    }

    public final void setAllowSkippingMediaCodecFlush(boolean z) {
        this.allowSkippingMediaCodecFlush = z;
    }

    public final void setEnableDynamicScheduling(boolean z) {
        this.enableDynamicScheduling = z;
    }

    public final void setIncreaseCodecOperatingRate(boolean z) {
        this.increaseCodecOperatingRate = z;
    }

    public final void setScrubbingModeEnabled(boolean z) {
        this.scrubbingModeEnabled = z;
    }

    public final void setUseDecodeOnlyFlag(boolean z) {
        this.useDecodeOnlyFlag = z;
    }

    @Field
    public static /* synthetic */ void getAllowSkippingMediaCodecFlush$annotations() {
    }

    @Field
    public static /* synthetic */ void getEnableDynamicScheduling$annotations() {
    }

    @Field
    public static /* synthetic */ void getIncreaseCodecOperatingRate$annotations() {
    }

    @Field
    public static /* synthetic */ void getScrubbingModeEnabled$annotations() {
    }

    @Field
    public static /* synthetic */ void getUseDecodeOnlyFlag$annotations() {
    }

    public ScrubbingModeOptions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.scrubbingModeEnabled = z;
        this.increaseCodecOperatingRate = z2;
        this.enableDynamicScheduling = z3;
        this.useDecodeOnlyFlag = z4;
        this.allowSkippingMediaCodecFlush = z5;
    }

    public ScrubbingModeOptions() {
        this(false, false, false, false, false, 31, null);
    }
}
