package expo.modules.appmetrics.jserrors;

import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lexpo/modules/appmetrics/jserrors/ErrorSource;", "Lexpo/modules/kotlin/types/Enumerable;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "GLOBAL", "ERROR_BOUNDARY", "REPORTED_BY_USER", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ErrorSource implements Enumerable {
    GLOBAL("global"),
    ERROR_BOUNDARY("errorBoundary"),
    REPORTED_BY_USER("reportedByUser");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String rawValue;

    ErrorSource(String str) {
        this.rawValue = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
