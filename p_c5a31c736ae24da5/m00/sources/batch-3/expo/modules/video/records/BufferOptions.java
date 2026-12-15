package expo.modules.video.records;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001)B1\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0010\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0017\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001d\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010#\u0012\u0004\b(\u0010\u0016\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lexpo/modules/video/records/BufferOptions;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "", "preferredForwardBufferDuration", "", "maxBufferBytes", "", "prioritizeTimeOverSizeThreshold", "minBufferForPlayback", "<init>", "(Ljava/lang/Double;JZD)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/Double;", "getPreferredForwardBufferDuration", "()Ljava/lang/Double;", "setPreferredForwardBufferDuration", "(Ljava/lang/Double;)V", "getPreferredForwardBufferDuration$annotations", "()V", "J", "getMaxBufferBytes", "()J", "setMaxBufferBytes", "(J)V", "getMaxBufferBytes$annotations", "Z", "getPrioritizeTimeOverSizeThreshold", "()Z", "setPrioritizeTimeOverSizeThreshold",
    "(Z)V", "getPrioritizeTimeOverSizeThreshold$annotations", "D", "getMinBufferForPlayback", "()D", "setMinBufferForPlayback", "(D)V", "getMinBufferForPlayback$annotations", "b60", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class BufferOptions implements Record, Serializable, az4 {
    public long maxBufferBytes;
    public double minBufferForPlayback;
    public Double preferredForwardBufferDuration;
    public boolean prioritizeTimeOverSizeThreshold;

    public /* synthetic */ BufferOptions(Double d, long j, boolean z, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? false : z, (i & 8) != 0 ? 1.0d : d2);
    }

    public zy4 getIntrospectionData() {
        return b60.a;
    }

    public final long getMaxBufferBytes() {
        return this.maxBufferBytes;
    }

    public final double getMinBufferForPlayback() {
        return this.minBufferForPlayback;
    }

    public final Double getPreferredForwardBufferDuration() {
        return this.preferredForwardBufferDuration;
    }

    public final boolean getPrioritizeTimeOverSizeThreshold() {
        return this.prioritizeTimeOverSizeThreshold;
    }

    public final void setMaxBufferBytes(long j) {
        this.maxBufferBytes = j;
    }

    public final void setMinBufferForPlayback(double d) {
        this.minBufferForPlayback = d;
    }

    public final void setPreferredForwardBufferDuration(Double d) {
        this.preferredForwardBufferDuration = d;
    }

    public final void setPrioritizeTimeOverSizeThreshold(boolean z) {
        this.prioritizeTimeOverSizeThreshold = z;
    }

    @Field
    public static /* synthetic */ void getMaxBufferBytes$annotations() {
    }

    @Field
    public static /* synthetic */ void getMinBufferForPlayback$annotations() {
    }

    @Field
    public static /* synthetic */ void getPreferredForwardBufferDuration$annotations() {
    }

    @Field
    public static /* synthetic */ void getPrioritizeTimeOverSizeThreshold$annotations() {
    }

    public BufferOptions(Double d, long j, boolean z, double d2) {
        this.preferredForwardBufferDuration = d;
        this.maxBufferBytes = j;
        this.prioritizeTimeOverSizeThreshold = z;
        this.minBufferForPlayback = d2;
    }

    public BufferOptions() {
        this(null, 0L, false, 0.0d, 15, null);
    }
}
