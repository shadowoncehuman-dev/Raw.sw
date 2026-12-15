package expo.modules.appmetrics.logevents;

import defpackage.dr0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001-BE\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J \u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JN\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010!\u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0011R0\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010'\u0012\u0004\b)\u0010$\u001a\u0004\b(\u0010\u0014R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010*\u0012\u0004\b,\u0010$\u001a\u0004\b+\u0010\u0016¨\u0006."},
    d2 = {"Lexpo/modules/appmetrics/logevents/LogEventOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "displayName", "body", "", "", "attributes", "Lexpo/modules/appmetrics/logevents/Severity;", "severity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lexpo/modules/appmetrics/logevents/Severity;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "component4", "()Lexpo/modules/appmetrics/logevents/Severity;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lexpo/modules/appmetrics/logevents/Severity;)Lexpo/modules/appmetrics/logevents/LogEventOptions;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayName", "getDisplayName$annotations", "()V", "getBody", "getBody$annotations", "Ljava/util/Map;", "getAttributes", "getAttributes$annotations", "Lexpo/modules/appmetrics/logevents/Severity;", "getSeverity", "getSeverity$annotations", "bx3", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LogEventOptions implements Record, az4 {
    public Map<String, Object> attributes;
    public String body;
    public String displayName;
    public Severity severity;

    public /* synthetic */ LogEventOptions(String str, String str2, Map map, Severity severity, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : severity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LogEventOptions copy$default(LogEventOptions logEventOptions, String str, String str2, Map map, Severity severity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = logEventOptions.displayName;
        }
        if ((i & 2) != 0) {
            str2 = logEventOptions.body;
        }
        if ((i & 4) != 0) {
            map = logEventOptions.attributes;
        }
        if ((i & 8) != 0) {
            severity = logEventOptions.severity;
        }
        return logEventOptions.copy(str, str2, map, severity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final Map<String, Object> component3() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Severity getSeverity() {
        return this.severity;
    }

    public final LogEventOptions copy(String displayName, String body, Map<String, ? extends Object> attributes, Severity severity) {
        return new LogEventOptions(displayName, body, attributes, severity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogEventOptions)) {
            return false;
        }
        LogEventOptions logEventOptions = (LogEventOptions) other;
        return t73.d(this.displayName, logEventOptions.displayName) && t73.d(this.body, logEventOptions.body) && t73.d(this.attributes, logEventOptions.attributes) && this.severity == logEventOptions.severity;
    }

    public final Map<String, Object> getAttributes() {
        return this.attributes;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public zy4 getIntrospectionData() {
        return bx3.a;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public int hashCode() {
        String str = this.displayName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.body;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.attributes;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Severity severity = this.severity;
        return iHashCode3 + (severity != null ? severity.hashCode() : 0);
    }

    public String toString() {
        String str = this.displayName;
        String str2 = this.body;
        Map<String, Object> map = this.attributes;
        Severity severity = this.severity;
        StringBuilder sbO = dr0.o("LogEventOptions(displayName=", str, ", body=", str2, ", attributes=");
        sbO.append(map);
        sbO.append(", severity=");
        sbO.append(severity);
        sbO.append(")");
        return sbO.toString();
    }

    @Field
    public static /* synthetic */ void getAttributes$annotations() {
    }

    @Field
    public static /* synthetic */ void getBody$annotations() {
    }

    @Field
    public static /* synthetic */ void getDisplayName$annotations() {
    }

    @Field
    public static /* synthetic */ void getSeverity$annotations() {
    }

    public LogEventOptions(String str, String str2, Map<String, ? extends Object> map, Severity severity) {
        this.displayName = str;
        this.body = str2;
        this.attributes = map;
        this.severity = severity;
    }

    public LogEventOptions() {
        this(null, null, null, null, 15, null);
    }
}
