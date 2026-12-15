package expo.modules.appmetrics.storage;

import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.dr0;
import defpackage.eb7;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u00019BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J \u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ^\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\u0017J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b'\u0010(R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u0017R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b.\u0010,\u001a\u0004\b-\u0010\u0017R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b1\u0010,\u001a\u0004\b0\u0010\u001aR \u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010)\u0012\u0004\b3\u0010,\u001a\u0004\b2\u0010\u0017R\"\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010)\u0012\u0004\b5\u0010,\u001a\u0004\b4\u0010\u0017R0\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00106\u0012\u0004\b8\u0010,\u001a\u0004\b7\u0010\u001e¨\u0006:"},
    d2 = {"Lexpo/modules/appmetrics/storage/SessionMetricInput;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "category", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "", "value", "timestamp", "routeName", "", "", "params", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "sessionId", "Lzd4;", "toMetric", "(Ljava/lang/String;)Lzd4;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "component4", "component5", "component6", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lexpo/modules/appmetrics/storage/SessionMetricInput;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategory", "getCategory$annotations", "()V", "getName", "getName$annotations", "D", "getValue", "getValue$annotations", "getTimestamp", "getTimestamp$annotations", "getRouteName", "getRouteName$annotations", "Ljava/util/Map;", "getParams", "getParams$annotations", "tk6", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SessionMetricInput implements Record, az4 {
    public String category;
    public String name;
    public Map<String, Object> params;
    public String routeName;
    public String timestamp;
    public double value;

    public /* synthetic */ SessionMetricInput(String str, String str2, double d, String str3, String str4, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, d, (i & 8) != 0 ? eb7.c() : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionMetricInput copy$default(SessionMetricInput sessionMetricInput, String str, String str2, double d, String str3, String str4, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sessionMetricInput.category;
        }
        if ((i & 2) != 0) {
            str2 = sessionMetricInput.name;
        }
        if ((i & 4) != 0) {
            d = sessionMetricInput.value;
        }
        if ((i & 8) != 0) {
            str3 = sessionMetricInput.timestamp;
        }
        if ((i & 16) != 0) {
            str4 = sessionMetricInput.routeName;
        }
        if ((i & 32) != 0) {
            map = sessionMetricInput.params;
        }
        Map map2 = map;
        String str5 = str3;
        double d2 = d;
        return sessionMetricInput.copy(str, str2, d2, str5, str4, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRouteName() {
        return this.routeName;
    }

    public final Map<String, Object> component6() {
        return this.params;
    }

    public final SessionMetricInput copy(String category, String name, double value, String timestamp, String routeName, Map<String, ? extends Object> params) {
        category.getClass();
        name.getClass();
        timestamp.getClass();
        return new SessionMetricInput(category, name, value, timestamp, routeName, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionMetricInput)) {
            return false;
        }
        SessionMetricInput sessionMetricInput = (SessionMetricInput) other;
        return t73.d(this.category, sessionMetricInput.category) && t73.d(this.name, sessionMetricInput.name) && Double.compare(this.value, sessionMetricInput.value) == 0 && t73.d(this.timestamp, sessionMetricInput.timestamp) && t73.d(this.routeName, sessionMetricInput.routeName) && t73.d(this.params, sessionMetricInput.params);
    }

    public final String getCategory() {
        return this.category;
    }

    public zy4 getIntrospectionData() {
        return tk6.a;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final String getRouteName() {
        return this.routeName;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        int iC = dr0.c((Double.hashCode(this.value) + dr0.c(this.category.hashCode() * 31, 31, this.name)) * 31, 31, this.timestamp);
        String str = this.routeName;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.params;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final zd4 toMetric(String sessionId) {
        String strD;
        sessionId.getClass();
        String str = this.timestamp;
        String str2 = this.category;
        String str3 = this.name;
        double d = this.value;
        String str4 = this.routeName;
        Map<String, Object> map = this.params;
        if (map != null) {
            rc3 rc3Var = sc3.d;
            ek3 ek3VarSerializer = ge3.Companion.serializer();
            LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), hm5.j0(entry.getValue()));
            }
            strD = rc3Var.d(ek3VarSerializer, new ge3(linkedHashMap));
        } else {
            strD = null;
        }
        return new zd4(sessionId, str, str2, str3, d, str4, null, strD, 1);
    }

    public String toString() {
        String str = this.category;
        String str2 = this.name;
        double d = this.value;
        String str3 = this.timestamp;
        String str4 = this.routeName;
        Map<String, Object> map = this.params;
        StringBuilder sbO = dr0.o("SessionMetricInput(category=", str, ", name=", str2, ", value=");
        sbO.append(d);
        sbO.append(", timestamp=");
        sbO.append(str3);
        sbO.append(", routeName=");
        sbO.append(str4);
        sbO.append(", params=");
        sbO.append(map);
        sbO.append(")");
        return sbO.toString();
    }

    @Field
    public static /* synthetic */ void getCategory$annotations() {
    }

    @Field
    public static /* synthetic */ void getName$annotations() {
    }

    @Field
    public static /* synthetic */ void getParams$annotations() {
    }

    @Field
    public static /* synthetic */ void getRouteName$annotations() {
    }

    @Field
    public static /* synthetic */ void getTimestamp$annotations() {
    }

    @Field
    public static /* synthetic */ void getValue$annotations() {
    }

    public SessionMetricInput(String str, String str2, double d, String str3, String str4, Map<String, ? extends Object> map) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.category = str;
        this.name = str2;
        this.value = d;
        this.timestamp = str3;
        this.routeName = str4;
        this.params = map;
    }
}
