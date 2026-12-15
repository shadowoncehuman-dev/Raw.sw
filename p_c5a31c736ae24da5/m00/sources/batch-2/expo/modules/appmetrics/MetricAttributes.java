package expo.modules.appmetrics;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\"B+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u000eR.\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u0012\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u0010¨\u0006#"}, d2 = {"Lexpo/modules/appmetrics/MetricAttributes;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "routeName", "", "", "params", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;",
    "component2", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/Map;)Lexpo/modules/appmetrics/MetricAttributes;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRouteName", "getRouteName$annotations", "()V", "Ljava/util/Map;", "getParams", "getParams$annotations", "ae4", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MetricAttributes implements Record, az4 {
    public Map<String, Object> params;
    public String routeName;

    public /* synthetic */ MetricAttributes(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetricAttributes copy$default(MetricAttributes metricAttributes, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metricAttributes.routeName;
        }
        if ((i & 2) != 0) {
            map = metricAttributes.params;
        }
        return metricAttributes.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteName() {
        return this.routeName;
    }

    public final Map<String, Object> component2() {
        return this.params;
    }

    public final MetricAttributes copy(String routeName, Map<String, ? extends Object> params) {
        return new MetricAttributes(routeName, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricAttributes)) {
            return false;
        }
        MetricAttributes metricAttributes = (MetricAttributes) other;
        return t73.d(this.routeName, metricAttributes.routeName) && t73.d(this.params, metricAttributes.params);
    }

    public zy4 getIntrospectionData() {
        return ae4.a;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final String getRouteName() {
        return this.routeName;
    }

    public int hashCode() {
        String str = this.routeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.params;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "MetricAttributes(routeName=" + this.routeName + ", params=" + this.params + ")";
    }

    public MetricAttributes(String str, Map<String, ? extends Object> map) {
        this.routeName = str;
        this.params = map;
    }

    public MetricAttributes() {
        this(null, null, 3, null);
    }

    @Field
    public static /* synthetic */ void getParams$annotations() {
    }

    @Field
    public static /* synthetic */ void getRouteName$annotations() {
    }
}
