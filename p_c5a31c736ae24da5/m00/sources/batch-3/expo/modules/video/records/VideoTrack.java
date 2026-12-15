package expo.modules.video.records;

import android.net.Uri;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\b\u0007\u0018\u0000 C2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002DEB{\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010!\u0012\u0004\b$\u0010 \u001a\u0004\b\"\u0010#R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010%\u0012\u0004\b(\u0010 \u001a\u0004\b&\u0010'R\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u0012\u0004\b*\u0010 \u001a\u0004\b)\u0010\u001eR \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010+\u0012\u0004\b-\u0010 \u001a\u0004\b\f\u0010,R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010.\u0012\u0004\b1\u0010 \u001a\u0004\b/\u00100R\"\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010.\u0012\u0004\b3\u0010 \u001a\u0004\b2\u00100R\"\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010.\u0012\u0004\b5\u0010 \u001a\u0004\b4\u00100R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u00106\u0012\u0004\b9\u0010 \u001a\u0004\b7\u00108R \u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010:\u0012\u0004\b=\u0010 \u001a\u0004\b;\u0010<R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006F"},
    d2 = {"Lexpo/modules/video/records/VideoTrack;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "", "id", "Landroid/net/Uri;", "url", "Lexpo/modules/video/records/VideoSize;", "size", "mimeType", "", "isSupported", "", "bitrate", "averageBitrate", "peakBitrate", "", "frameRate", "Lexpo/modules/video/records/VideoRange;", "videoRange", "Lue2;", "format", "<init>", "(Ljava/lang/String;Landroid/net/Uri;Lexpo/modules/video/records/VideoSize;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Lexpo/modules/video/records/VideoRange;Lue2;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getId$annotations", "()V", "Landroid/net/Uri;", "getUrl", "()Landroid/net/Uri;", "getUrl$annotations", "Lexpo/modules/video/records/VideoSize;", "getSize", "()Lexpo/modules/video/records/VideoSize;", "getSize$annotations", "getMimeType", "getMimeType$annotations", "Z", "()Z", "isSupported$annotations", "Ljava/lang/Integer;", "getBitrate", "()Ljava/lang/Integer;", "getBitrate$annotations", "getAverageBitrate", "getAverageBitrate$annotations", "getPeakBitrate", "getPeakBitrate$annotations", "Ljava/lang/Float;", "getFrameRate", "()Ljava/lang/Float;", "getFrameRate$annotations", "Lexpo/modules/video/records/VideoRange;", "getVideoRange", "()Lexpo/modules/video/records/VideoRange;", "getVideoRange$annotations", "Lue2;", "getFormat", "()Lue2;", "setFormat", "(Lue2;)V", "Companion", "rv7", "sv7", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class VideoTrack implements Record, Serializable, az4 {
    public static final rv7 Companion = new rv7();
    public Integer averageBitrate;
    public Integer bitrate;
    public ue2 format;
    public Float frameRate;
    public String id;
    public boolean isSupported;
    public String mimeType;
    public Integer peakBitrate;
    public VideoSize size;
    public Uri url;
    public VideoRange videoRange;

    public /* synthetic */ VideoTrack(String str, Uri uri, VideoSize videoSize, String str2, boolean z, Integer num, Integer num2, Integer num3, Float f, VideoRange videoRange, ue2 ue2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, uri, videoSize, str2, (i & 16) != 0 ? true : z, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : num3, (i & 256) != 0 ? null : f, (i & 512) != 0 ? VideoRange.SDR : videoRange, (i & 1024) != 0 ? null : ue2Var);
    }

    public final Integer getAverageBitrate() {
        return this.averageBitrate;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final ue2 getFormat() {
        return this.format;
    }

    public final Float getFrameRate() {
        return this.frameRate;
    }

    public final String getId() {
        return this.id;
    }

    public zy4 getIntrospectionData() {
        return sv7.a;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Integer getPeakBitrate() {
        return this.peakBitrate;
    }

    public final VideoSize getSize() {
        return this.size;
    }

    public final Uri getUrl() {
        return this.url;
    }

    public final VideoRange getVideoRange() {
        return this.videoRange;
    }

    /* JADX INFO: renamed from: isSupported, reason: from getter */
    public final boolean getIsSupported() {
        return this.isSupported;
    }

    public final void setFormat(ue2 ue2Var) {
        this.format = ue2Var;
    }

    @Field
    public static /* synthetic */ void getAverageBitrate$annotations() {
    }

    @Field
    public static /* synthetic */ void getBitrate$annotations() {
    }

    @Field
    public static /* synthetic */ void getFrameRate$annotations() {
    }

    @Field
    public static /* synthetic */ void getId$annotations() {
    }

    @Field
    public static /* synthetic */ void getMimeType$annotations() {
    }

    @Field
    public static /* synthetic */ void getPeakBitrate$annotations() {
    }

    @Field
    public static /* synthetic */ void getSize$annotations() {
    }

    @Field
    public static /* synthetic */ void getUrl$annotations() {
    }

    @Field
    public static /* synthetic */ void getVideoRange$annotations() {
    }

    @Field
    public static /* synthetic */ void isSupported$annotations() {
    }

    public VideoTrack(String str, Uri uri, VideoSize videoSize, String str2, boolean z, Integer num, Integer num2, Integer num3, Float f, VideoRange videoRange, ue2 ue2Var) {
        str.getClass();
        videoSize.getClass();
        videoRange.getClass();
        this.id = str;
        this.url = uri;
        this.size = videoSize;
        this.mimeType = str2;
        this.isSupported = z;
        this.bitrate = num;
        this.averageBitrate = num2;
        this.peakBitrate = num3;
        this.frameRate = f;
        this.videoRange = videoRange;
        this.format = ue2Var;
    }
}
