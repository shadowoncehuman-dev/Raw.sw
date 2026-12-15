package expo.modules.appmetrics.storage;

import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.dr0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0002/0BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J \u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JT\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0011R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010!\u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010!\u0012\u0004\b(\u0010$\u001a\u0004\b'\u0010\u0011R \u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010!\u0012\u0004\b*\u0010$\u001a\u0004\b)\u0010\u0011R0\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010+\u0012\u0004\b-\u0010$\u001a\u0004\b,\u0010\u0016¨\u00061"},
    d2 = {"Lexpo/modules/appmetrics/storage/JsLogRecord;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "timestamp", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "body", "severity", "", "", "attributes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lexpo/modules/appmetrics/storage/JsLogRecord;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTimestamp", "getTimestamp$annotations", "()V", "getName", "getName$annotations", "getBody", "getBody$annotations", "getSeverity", "getSeverity$annotations", "Ljava/util/Map;", "getAttributes", "getAttributes$annotations", "Companion", "nc3", "oc3", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JsLogRecord implements Record, az4 {
    public static final nc3 Companion = new nc3();
    public Map<String, Object> attributes;
    public String body;
    public String name;
    public String severity;
    public String timestamp;

    public JsLogRecord(String str, String str2, String str3, String str4, Map<String, ? extends Object> map) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.timestamp = str;
        this.name = str2;
        this.body = str3;
        this.severity = str4;
        this.attributes = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JsLogRecord copy$default(JsLogRecord jsLogRecord, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jsLogRecord.timestamp;
        }
        if ((i & 2) != 0) {
            str2 = jsLogRecord.name;
        }
        if ((i & 4) != 0) {
            str3 = jsLogRecord.body;
        }
        if ((i & 8) != 0) {
            str4 = jsLogRecord.severity;
        }
        if ((i & 16) != 0) {
            map = jsLogRecord.attributes;
        }
        Map map2 = map;
        String str5 = str3;
        return jsLogRecord.copy(str, str2, str5, str4, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSeverity() {
        return this.severity;
    }

    public final Map<String, Object> component5() {
        return this.attributes;
    }

    public final JsLogRecord copy(String timestamp, String name, String body, String severity, Map<String, ? extends Object> attributes) {
        timestamp.getClass();
        name.getClass();
        severity.getClass();
        return new JsLogRecord(timestamp, name, body, severity, attributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsLogRecord)) {
            return false;
        }
        JsLogRecord jsLogRecord = (JsLogRecord) other;
        return t73.d(this.timestamp, jsLogRecord.timestamp) && t73.d(this.name, jsLogRecord.name) && t73.d(this.body, jsLogRecord.body) && t73.d(this.severity, jsLogRecord.severity) && t73.d(this.attributes, jsLogRecord.attributes);
    }

    public final Map<String, Object> getAttributes() {
        return this.attributes;
    }

    public final String getBody() {
        return this.body;
    }

    public zy4 getIntrospectionData() {
        return oc3.a;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSeverity() {
        return this.severity;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iC = dr0.c(this.timestamp.hashCode() * 31, 31, this.name);
        String str = this.body;
        int iC2 = dr0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.severity);
        Map<String, Object> map = this.attributes;
        return iC2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.timestamp;
        String str2 = this.name;
        String str3 = this.body;
        String str4 = this.severity;
        Map<String, Object> map = this.attributes;
        StringBuilder sbO = dr0.o("JsLogRecord(timestamp=", str, ", name=", str2, ", body=");
        dr0.s(sbO, str3, ", severity=", str4, ", attributes=");
        sbO.append(map);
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
    public static /* synthetic */ void getName$annotations() {
    }

    @Field
    public static /* synthetic */ void getSeverity$annotations() {
    }

    @Field
    public static /* synthetic */ void getTimestamp$annotations() {
    }
}
