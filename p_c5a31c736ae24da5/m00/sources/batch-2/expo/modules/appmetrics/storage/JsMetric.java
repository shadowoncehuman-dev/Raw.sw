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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0002ABBc\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J \u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b \u0010!Jt\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b$\u0010\u0018J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b*\u0010+R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010,\u0012\u0004\b.\u0010/\u001a\u0004\b-\u0010\u0018R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010,\u0012\u0004\b1\u0010/\u001a\u0004\b0\u0010\u0018R \u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010,\u0012\u0004\b3\u0010/\u001a\u0004\b2\u0010\u0018R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00104\u0012\u0004\b6\u0010/\u001a\u0004\b5\u0010\u001cR \u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010,\u0012\u0004\b8\u0010/\u001a\u0004\b7\u0010\u0018R\"\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010,\u0012\u0004\b:\u0010/\u001a\u0004\b9\u0010\u0018R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010,\u0012\u0004\b<\u0010/\u001a\u0004\b;\u0010\u0018R0\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010=\u0012\u0004\b?\u0010/\u001a\u0004\b>\u0010!¨\u0006C"},
    d2 = {"Lexpo/modules/appmetrics/storage/JsMetric;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "sessionId", "category", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "", "value", "timestamp", "routeName", "updateId", "", "", "params", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lzd4;", "toMetric", "()Lzd4;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()D", "component5", "component6", "component7", "component8", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lexpo/modules/appmetrics/storage/JsMetric;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSessionId", "getSessionId$annotations", "()V", "getCategory", "getCategory$annotations", "getName", "getName$annotations", "D", "getValue", "getValue$annotations", "getTimestamp", "getTimestamp$annotations", "getRouteName", "getRouteName$annotations", "getUpdateId", "getUpdateId$annotations", "Ljava/util/Map;", "getParams", "getParams$annotations", "Companion", "pc3", "qc3", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JsMetric implements Record, az4 {
    public static final pc3 Companion = new pc3();
    public String category;
    public String name;
    public Map<String, Object> params;
    public String routeName;
    public String sessionId;
    public String timestamp;
    public String updateId;
    public double value;

    public /* synthetic */ JsMetric(String str, String str2, String str3, double d, String str4, String str5, String str6, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, d, (i & 16) != 0 ? eb7.c() : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JsMetric copy$default(JsMetric jsMetric, String str, String str2, String str3, double d, String str4, String str5, String str6, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jsMetric.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = jsMetric.category;
        }
        if ((i & 4) != 0) {
            str3 = jsMetric.name;
        }
        if ((i & 8) != 0) {
            d = jsMetric.value;
        }
        if ((i & 16) != 0) {
            str4 = jsMetric.timestamp;
        }
        if ((i & 32) != 0) {
            str5 = jsMetric.routeName;
        }
        if ((i & 64) != 0) {
            str6 = jsMetric.updateId;
        }
        if ((i & 128) != 0) {
            map = jsMetric.params;
        }
        double d2 = d;
        String str7 = str3;
        return jsMetric.copy(str, str2, str7, d2, str4, str5, str6, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRouteName() {
        return this.routeName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUpdateId() {
        return this.updateId;
    }

    public final Map<String, Object> component8() {
        return this.params;
    }

    public final JsMetric copy(String sessionId, String category, String name, double value, String timestamp, String routeName, String updateId, Map<String, ? extends Object> params) {
        sessionId.getClass();
        category.getClass();
        name.getClass();
        timestamp.getClass();
        return new JsMetric(sessionId, category, name, value, timestamp, routeName, updateId, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsMetric)) {
            return false;
        }
        JsMetric jsMetric = (JsMetric) other;
        return t73.d(this.sessionId, jsMetric.sessionId) && t73.d(this.category, jsMetric.category) && t73.d(this.name, jsMetric.name) && Double.compare(this.value, jsMetric.value) == 0 && t73.d(this.timestamp, jsMetric.timestamp) && t73.d(this.routeName, jsMetric.routeName) && t73.d(this.updateId, jsMetric.updateId) && t73.d(this.params, jsMetric.params);
    }

    public final String getCategory() {
        return this.category;
    }

    public zy4 getIntrospectionData() {
        return qc3.a;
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

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getUpdateId() {
        return this.updateId;
    }

    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        int iC = dr0.c((Double.hashCode(this.value) + dr0.c(dr0.c(this.sessionId.hashCode() * 31, 31, this.category), 31, this.name)) * 31, 31, this.timestamp);
        String str = this.routeName;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.updateId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.params;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final zd4 toMetric() {
        String strD;
        String str = this.sessionId;
        String str2 = this.timestamp;
        String str3 = this.category;
        String str4 = this.name;
        double d = this.value;
        String str5 = this.routeName;
        String str6 = this.updateId;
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
        return new zd4(str, str2, str3, str4, d, str5, str6, strD, 1);
    }

    public String toString() {
        String str = this.sessionId;
        String str2 = this.category;
        String str3 = this.name;
        double d = this.value;
        String str4 = this.timestamp;
        String str5 = this.routeName;
        String str6 = this.updateId;
        Map<String, Object> map = this.params;
        StringBuilder sbO = dr0.o("JsMetric(sessionId=", str, ", category=", str2, ", name=");
        sbO.append(str3);
        sbO.append(", value=");
        sbO.append(d);
        dr0.s(sbO, ", timestamp=", str4, ", routeName=", str5);
        sbO.append(", updateId=");
        sbO.append(str6);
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
    public static /* synthetic */ void getSessionId$annotations() {
    }

    @Field
    public static /* synthetic */ void getTimestamp$annotations() {
    }

    @Field
    public static /* synthetic */ void getUpdateId$annotations() {
    }

    @Field
    public static /* synthetic */ void getValue$annotations() {
    }

    public JsMetric(String str, String str2, String str3, double d, String str4, String str5, String str6, Map<String, ? extends Object> map) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.sessionId = str;
        this.category = str2;
        this.name = str3;
        this.value = d;
        this.timestamp = str4;
        this.routeName = str5;
        this.updateId = str6;
        this.params = map;
    }
}
