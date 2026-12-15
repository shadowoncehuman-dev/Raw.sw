package expo.modules.video.enums;

import expo.modules.kotlin.types.Enumerable;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lexpo/modules/video/enums/ContentType;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AUTO", "PROGRESSIVE", "HLS", "DASH", "SMOOTH_STREAMING", "toMimeTypeString", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public enum ContentType implements Enumerable {
    AUTO("auto"),
    PROGRESSIVE("progressive"),
    HLS("hls"),
    DASH("dash"),
    SMOOTH_STREAMING("smoothStreaming");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String value;

    ContentType(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final String toMimeTypeString() {
        int i = it0.a[ordinal()];
        if (i == 1 || i == 2) {
            return null;
        }
        if (i == 3) {
            return "application/x-mpegURL";
        }
        if (i == 4) {
            return "application/dash+xml";
        }
        if (i == 5) {
            return "application/vnd.ms-sstr+xml";
        }
        c82.b();
        return null;
    }
}
