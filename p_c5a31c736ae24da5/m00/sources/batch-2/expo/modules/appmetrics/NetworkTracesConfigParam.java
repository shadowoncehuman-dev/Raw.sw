package expo.modules.appmetrics;

import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u001d\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\rR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u000f¨\u0006$"}, d2 = {"Lexpo/modules/appmetrics/NetworkTracesConfigParam;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "enabled", "Lexpo/modules/appmetrics/networkrequests/NetworkRequestFilter;", "filter", "<init>", "(ZLexpo/modules/appmetrics/networkrequests/NetworkRequestFilter;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Z", "component2", "()Lexpo/modules/appmetrics/networkrequests/NetworkRequestFilter;", "copy", "(ZLexpo/modules/appmetrics/networkrequests/NetworkRequestFilter;)Lexpo/modules/appmetrics/NetworkTracesConfigParam;",
    "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "getEnabled$annotations", "()V", "Lexpo/modules/appmetrics/networkrequests/NetworkRequestFilter;", "getFilter", "getFilter$annotations", "rn4", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NetworkTracesConfigParam implements Record, az4 {
    public boolean enabled;
    public NetworkRequestFilter filter;

    public /* synthetic */ NetworkTracesConfigParam(boolean z, NetworkRequestFilter networkRequestFilter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : networkRequestFilter);
    }

    public static /* synthetic */ NetworkTracesConfigParam copy$default(NetworkTracesConfigParam networkTracesConfigParam, boolean z, NetworkRequestFilter networkRequestFilter, int i, Object obj) {
        if ((i & 1) != 0) {
            z = networkTracesConfigParam.enabled;
        }
        if ((i & 2) != 0) {
            networkRequestFilter = networkTracesConfigParam.filter;
        }
        return networkTracesConfigParam.copy(z, networkRequestFilter);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NetworkRequestFilter getFilter() {
        return this.filter;
    }

    public final NetworkTracesConfigParam copy(boolean enabled, NetworkRequestFilter filter) {
        return new NetworkTracesConfigParam(enabled, filter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkTracesConfigParam)) {
            return false;
        }
        NetworkTracesConfigParam networkTracesConfigParam = (NetworkTracesConfigParam) other;
        return this.enabled == networkTracesConfigParam.enabled && t73.d(this.filter, networkTracesConfigParam.filter);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final NetworkRequestFilter getFilter() {
        return this.filter;
    }

    public zy4 getIntrospectionData() {
        return rn4.a;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        NetworkRequestFilter networkRequestFilter = this.filter;
        return iHashCode + (networkRequestFilter == null ? 0 : networkRequestFilter.hashCode());
    }

    public String toString() {
        return "NetworkTracesConfigParam(enabled=" + this.enabled + ", filter=" + this.filter + ")";
    }

    public NetworkTracesConfigParam(boolean z, NetworkRequestFilter networkRequestFilter) {
        this.enabled = z;
        this.filter = networkRequestFilter;
    }

    public NetworkTracesConfigParam() {
        this(false, null, 3, null);
    }

    @Field
    public static /* synthetic */ void getEnabled$annotations() {
    }

    @Field
    public static /* synthetic */ void getFilter$annotations() {
    }
}
