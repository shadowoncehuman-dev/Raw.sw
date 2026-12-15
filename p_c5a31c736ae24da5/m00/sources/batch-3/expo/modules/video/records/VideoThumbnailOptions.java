package expo.modules.video.records;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0015B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0016"}, d2 = {"Lexpo/modules/video/records/VideoThumbnailOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "maxWidth", "maxHeight", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lkotlin/Pair;", "toNativeSizeLimit", "()Lkotlin/Pair;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/Integer;", "getMaxWidth", "()Ljava/lang/Integer;", "getMaxWidth$annotations", "()V", "getMaxHeight", "getMaxHeight$annotations", "qv7", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class VideoThumbnailOptions implements Record, az4 {
    public Integer maxHeight;
    public Integer maxWidth;

    public /* synthetic */ VideoThumbnailOptions(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }

    public zy4 getIntrospectionData() {
        return qv7.a;
    }

    public final Integer getMaxHeight() {
        return this.maxHeight;
    }

    public final Integer getMaxWidth() {
        return this.maxWidth;
    }

    public final Pair<Integer, Integer> toNativeSizeLimit() {
        Integer num = this.maxWidth;
        if (num == null && this.maxHeight == null) {
            return null;
        }
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        Integer num2 = this.maxHeight;
        int iIntValue2 = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
        if (iIntValue >= 1 && iIntValue2 >= 1) {
            return new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        p70.s("Failed to generate a thumbnail: The maxWidth and maxHeight parameters must be greater than zero");
        return null;
    }

    public VideoThumbnailOptions(Integer num, Integer num2) {
        this.maxWidth = num;
        this.maxHeight = num2;
    }

    public VideoThumbnailOptions() {
        this(null, null, 3, null);
    }

    @Field
    public static /* synthetic */ void getMaxHeight$annotations() {
    }

    @Field
    public static /* synthetic */ void getMaxWidth$annotations() {
    }
}
