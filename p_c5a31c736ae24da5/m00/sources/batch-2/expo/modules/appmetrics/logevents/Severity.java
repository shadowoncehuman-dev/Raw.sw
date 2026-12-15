package expo.modules.appmetrics.logevents;

import expo.modules.kotlin.types.Enumerable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\tj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lexpo/modules/appmetrics/logevents/Severity;", "Lexpo/modules/kotlin/types/Enumerable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "", "getSeverityNumber", "()I", "severityNumber", "getSeverityText", "severityText", "Companion", "sl6", "TRACE", "DEBUG", "INFO", "WARN", "ERROR", "FATAL", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum Severity implements Enumerable {
    TRACE("trace"),
    DEBUG("debug"),
    INFO("info"),
    WARN("warn"),
    ERROR("error"),
    FATAL("fatal");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    public static final sl6 Companion = new sl6();

    Severity(String str) {
        this.rawValue = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public final int getSeverityNumber() {
        switch (tl6.a[ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 5;
            case 3:
                return 9;
            case 4:
                return 13;
            case 5:
                return 17;
            case 6:
                return 21;
            default:
                c82.b();
                return 0;
        }
    }

    public final String getSeverityText() {
        String upperCase = this.rawValue.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }
}
