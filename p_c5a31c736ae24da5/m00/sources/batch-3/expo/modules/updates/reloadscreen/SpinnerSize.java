package expo.modules.updates.reloadscreen;

import expo.modules.kotlin.types.Enumerable;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lexpo/modules/updates/reloadscreen/SpinnerSize;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SMALL", "MEDIUM", "LARGE", "getSize", "", "expo-updates_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public enum SpinnerSize implements Enumerable {
    SMALL("small"),
    MEDIUM("medium"),
    LARGE("large");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String value;

    SpinnerSize(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getSize() {
        int i = ru6.a[ordinal()];
        if (i == 1) {
            return 24;
        }
        if (i == 2) {
            return 48;
        }
        if (i == 3) {
            return 72;
        }
        c82.b();
        return 0;
    }

    public final String getValue() {
        return this.value;
    }
}
