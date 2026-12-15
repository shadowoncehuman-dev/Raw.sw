package expo.modules.appmetrics.storage;

import defpackage.d37;
import defpackage.dr0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0002<=B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ \u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJt\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b'\u0010(R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u0016R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b.\u0010,\u001a\u0004\b-\u0010\u0016R \u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b0\u0010,\u001a\u0004\b/\u0010\u0016R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010)\u0012\u0004\b2\u0010,\u001a\u0004\b1\u0010\u0016R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00103\u0012\u0004\b5\u0010,\u001a\u0004\b4\u0010\u001bR&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00103\u0012\u0004\b7\u0010,\u001a\u0004\b6\u0010\u001bR0\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u00108\u0012\u0004\b:\u0010,\u001a\u0004\b9\u0010\u001e¨\u0006>"},
    d2 = {"Lexpo/modules/appmetrics/storage/JsDebugSession;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "id", "type", "startDate", "endDate", "", "Lexpo/modules/appmetrics/storage/JsMetric;", "metrics", "Lexpo/modules/appmetrics/storage/JsLogRecord;", "logs", "", "", "crashReport", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)Lexpo/modules/appmetrics/storage/JsDebugSession;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "getType", "getType$annotations", "getStartDate", "getStartDate$annotations", "getEndDate", "getEndDate$annotations", "Ljava/util/List;", "getMetrics", "getMetrics$annotations", "getLogs", "getLogs$annotations", "Ljava/util/Map;", "getCrashReport", "getCrashReport$annotations", "Companion", "lc3", "mc3", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JsDebugSession implements Record, az4 {
    public static final lc3 Companion = new lc3();
    public Map<String, Object> crashReport;
    public String endDate;
    public String id;
    public List<JsLogRecord> logs;
    public List<JsMetric> metrics;
    public String startDate;
    public String type;

    public JsDebugSession(String str, String str2, String str3, String str4, List<JsMetric> list, List<JsLogRecord> list2, Map<String, ? extends Object> map) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.id = str;
        this.type = str2;
        this.startDate = str3;
        this.endDate = str4;
        this.metrics = list;
        this.logs = list2;
        this.crashReport = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JsDebugSession copy$default(JsDebugSession jsDebugSession, String str, String str2, String str3, String str4, List list, List list2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jsDebugSession.id;
        }
        if ((i & 2) != 0) {
            str2 = jsDebugSession.type;
        }
        if ((i & 4) != 0) {
            str3 = jsDebugSession.startDate;
        }
        if ((i & 8) != 0) {
            str4 = jsDebugSession.endDate;
        }
        if ((i & 16) != 0) {
            list = jsDebugSession.metrics;
        }
        if ((i & 32) != 0) {
            list2 = jsDebugSession.logs;
        }
        if ((i & 64) != 0) {
            map = jsDebugSession.crashReport;
        }
        List list3 = list2;
        Map map2 = map;
        List list4 = list;
        String str5 = str3;
        return jsDebugSession.copy(str, str2, str5, str4, list4, list3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    public final List<JsMetric> component5() {
        return this.metrics;
    }

    public final List<JsLogRecord> component6() {
        return this.logs;
    }

    public final Map<String, Object> component7() {
        return this.crashReport;
    }

    public final JsDebugSession copy(String id, String type, String startDate, String endDate, List<JsMetric> metrics, List<JsLogRecord> logs, Map<String, ? extends Object> crashReport) {
        id.getClass();
        type.getClass();
        startDate.getClass();
        metrics.getClass();
        logs.getClass();
        return new JsDebugSession(id, type, startDate, endDate, metrics, logs, crashReport);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsDebugSession)) {
            return false;
        }
        JsDebugSession jsDebugSession = (JsDebugSession) other;
        return t73.d(this.id, jsDebugSession.id) && t73.d(this.type, jsDebugSession.type) && t73.d(this.startDate, jsDebugSession.startDate) && t73.d(this.endDate, jsDebugSession.endDate) && t73.d(this.metrics, jsDebugSession.metrics) && t73.d(this.logs, jsDebugSession.logs) && t73.d(this.crashReport, jsDebugSession.crashReport);
    }

    public final Map<String, Object> getCrashReport() {
        return this.crashReport;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getId() {
        return this.id;
    }

    public zy4 getIntrospectionData() {
        return mc3.a;
    }

    public final List<JsLogRecord> getLogs() {
        return this.logs;
    }

    public final List<JsMetric> getMetrics() {
        return this.metrics;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iC = dr0.c(dr0.c(this.id.hashCode() * 31, 31, this.type), 31, this.startDate);
        String str = this.endDate;
        int iG = d37.g(d37.g((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.metrics), 31, this.logs);
        Map<String, Object> map = this.crashReport;
        return iG + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.type;
        String str3 = this.startDate;
        String str4 = this.endDate;
        List<JsMetric> list = this.metrics;
        List<JsLogRecord> list2 = this.logs;
        Map<String, Object> map = this.crashReport;
        StringBuilder sbO = dr0.o("JsDebugSession(id=", str, ", type=", str2, ", startDate=");
        dr0.s(sbO, str3, ", endDate=", str4, ", metrics=");
        sbO.append(list);
        sbO.append(", logs=");
        sbO.append(list2);
        sbO.append(", crashReport=");
        sbO.append(map);
        sbO.append(")");
        return sbO.toString();
    }

    @Field
    public static /* synthetic */ void getCrashReport$annotations() {
    }

    @Field
    public static /* synthetic */ void getEndDate$annotations() {
    }

    @Field
    public static /* synthetic */ void getId$annotations() {
    }

    @Field
    public static /* synthetic */ void getLogs$annotations() {
    }

    @Field
    public static /* synthetic */ void getMetrics$annotations() {
    }

    @Field
    public static /* synthetic */ void getStartDate$annotations() {
    }

    @Field
    public static /* synthetic */ void getType$annotations() {
    }

    public /* synthetic */ JsDebugSession(String str, String str2, String str3, String str4, List list, List list2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, list, list2, (i & 64) != 0 ? null : map);
    }
}
