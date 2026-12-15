package expo.modules.image.records;

import defpackage.gz2;
import expo.modules.image.enums.ImageTransitionCacheSkip;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0013J\u001a\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0013R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010$\u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u0015¨\u0006("}, d2 = {"Lexpo/modules/image/records/ImageTransition;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "duration", "Lexpo/modules/image/enums/ImageTransitionCacheSkip;", "skipOnCacheHit", "<init>", "(ILexpo/modules/image/enums/ImageTransitionCacheSkip;)V", "Lgz2;", "cacheType", "", "isInitialDisplay", "shouldPlay", "(Lgz2;Z)Z", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()I", "component2", "()Lexpo/modules/image/enums/ImageTransitionCacheSkip;",
    "copy", "(ILexpo/modules/image/enums/ImageTransitionCacheSkip;)Lexpo/modules/image/records/ImageTransition;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getDuration", "getDuration$annotations", "()V", "Lexpo/modules/image/enums/ImageTransitionCacheSkip;", "getSkipOnCacheHit", "getSkipOnCacheHit$annotations", "o23", "expo-image_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class ImageTransition implements Record, az4 {
    public int duration;
    public ImageTransitionCacheSkip skipOnCacheHit;

    public /* synthetic */ ImageTransition(int i, ImageTransitionCacheSkip imageTransitionCacheSkip, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? ImageTransitionCacheSkip.None : imageTransitionCacheSkip);
    }

    public static /* synthetic */ ImageTransition copy$default(ImageTransition imageTransition, int i, ImageTransitionCacheSkip imageTransitionCacheSkip, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = imageTransition.duration;
        }
        if ((i2 & 2) != 0) {
            imageTransitionCacheSkip = imageTransition.skipOnCacheHit;
        }
        return imageTransition.copy(i, imageTransitionCacheSkip);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageTransitionCacheSkip getSkipOnCacheHit() {
        return this.skipOnCacheHit;
    }

    public final ImageTransition copy(int duration, ImageTransitionCacheSkip skipOnCacheHit) {
        skipOnCacheHit.getClass();
        return new ImageTransition(duration, skipOnCacheHit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageTransition)) {
            return false;
        }
        ImageTransition imageTransition = (ImageTransition) other;
        return this.duration == imageTransition.duration && this.skipOnCacheHit == imageTransition.skipOnCacheHit;
    }

    public final int getDuration() {
        return this.duration;
    }

    public zy4 getIntrospectionData() {
        return o23.a;
    }

    public final ImageTransitionCacheSkip getSkipOnCacheHit() {
        return this.skipOnCacheHit;
    }

    public int hashCode() {
        return this.skipOnCacheHit.hashCode() + (Integer.hashCode(this.duration) * 31);
    }

    public final boolean shouldPlay(gz2 cacheType, boolean isInitialDisplay) {
        cacheType.getClass();
        if (isInitialDisplay) {
            return !this.skipOnCacheHit.skips(cacheType);
        }
        return true;
    }

    public String toString() {
        return "ImageTransition(duration=" + this.duration + ", skipOnCacheHit=" + this.skipOnCacheHit + ")";
    }

    public ImageTransition(int i, ImageTransitionCacheSkip imageTransitionCacheSkip) {
        imageTransitionCacheSkip.getClass();
        this.duration = i;
        this.skipOnCacheHit = imageTransitionCacheSkip;
    }

    public ImageTransition() {
        this(0, null, 3, null);
    }

    @Field
    public static /* synthetic */ void getDuration$annotations() {
    }

    @Field
    public static /* synthetic */ void getSkipOnCacheHit$annotations() {
    }
}
