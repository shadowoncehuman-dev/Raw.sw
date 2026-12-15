package expo.modules.observe;

import defpackage.gp0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%BQ\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u0012\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\u0019R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u0012\u0004\b \u0010\u0016\u001a\u0004\b\u001e\u0010\u001fR0\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010!\u0012\u0004\b$\u0010\u0016\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lexpo/modules/observe/Config;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "environment", "", "dispatchingEnabled", "dispatchInDebug", "", "sampleRate", "", "", "integrations", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/util/Map;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/String;",
    "getEnvironment", "()Ljava/lang/String;", "getEnvironment$annotations", "()V", "Ljava/lang/Boolean;", "getDispatchingEnabled", "()Ljava/lang/Boolean;", "getDispatchingEnabled$annotations", "getDispatchInDebug", "getDispatchInDebug$annotations", "Ljava/lang/Double;", "getSampleRate", "()Ljava/lang/Double;", "getSampleRate$annotations", "Ljava/util/Map;", "getIntegrations", "()Ljava/util/Map;", "getIntegrations$annotations", "gp0", "expo-observe_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class Config implements Record, az4 {
    public Boolean dispatchInDebug;
    public Boolean dispatchingEnabled;
    public String environment;
    public Map<String, Object> integrations;
    public Double sampleRate;

    public /* synthetic */ Config(String str, Boolean bool, Boolean bool2, Double d, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : d, (i & 16) != 0 ? null : map);
    }

    public final Boolean getDispatchInDebug() {
        return this.dispatchInDebug;
    }

    public final Boolean getDispatchingEnabled() {
        return this.dispatchingEnabled;
    }

    public final String getEnvironment() {
        return this.environment;
    }

    public final Map<String, Object> getIntegrations() {
        return this.integrations;
    }

    public zy4 getIntrospectionData() {
        return gp0.a;
    }

    public final Double getSampleRate() {
        return this.sampleRate;
    }

    @Field
    public static /* synthetic */ void getDispatchInDebug$annotations() {
    }

    @Field
    public static /* synthetic */ void getDispatchingEnabled$annotations() {
    }

    @Field
    public static /* synthetic */ void getEnvironment$annotations() {
    }

    @Field
    public static /* synthetic */ void getIntegrations$annotations() {
    }

    @Field
    public static /* synthetic */ void getSampleRate$annotations() {
    }

    public Config(String str, Boolean bool, Boolean bool2, Double d, Map<String, ? extends Object> map) {
        this.environment = str;
        this.dispatchingEnabled = bool;
        this.dispatchInDebug = bool2;
        this.sampleRate = d;
        this.integrations = map;
    }

    public Config() {
        this(null, null, null, null, null, 31, null);
    }
}
