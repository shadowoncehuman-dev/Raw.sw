package expo.modules.appmetrics.networkrequests;

import defpackage.en4;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B+\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J4\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R(\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0014R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010!\u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0014¨\u0006("}, d2 = {"Lexpo/modules/appmetrics/networkrequests/NetworkRequestFilter;",
    "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "", "hosts", "methods", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "url", "hostOf", "(Ljava/lang/String;)Ljava/lang/String;", "method", "", "matches", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lexpo/modules/appmetrics/networkrequests/NetworkRequestFilter;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getHosts", "getHosts$annotations", "()V", "getMethods", "getMethods$annotations", "en4", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NetworkRequestFilter implements Record, az4 {
    public List<String> hosts;
    public List<String> methods;

    public /* synthetic */ NetworkRequestFilter(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkRequestFilter copy$default(NetworkRequestFilter networkRequestFilter, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = networkRequestFilter.hosts;
        }
        if ((i & 2) != 0) {
            list2 = networkRequestFilter.methods;
        }
        return networkRequestFilter.copy(list, list2);
    }

    private final String hostOf(String url) {
        jv2 jv2VarB;
        url.getClass();
        try {
            iv2 iv2Var = new iv2(0);
            iv2Var.g(null, url);
            jv2VarB = iv2Var.b();
        } catch (IllegalArgumentException unused) {
            jv2VarB = null;
        }
        if (jv2VarB != null) {
            return jv2VarB.d;
        }
        return null;
    }

    public final List<String> component1() {
        return this.hosts;
    }

    public final List<String> component2() {
        return this.methods;
    }

    public final NetworkRequestFilter copy(List<String> hosts, List<String> methods) {
        return new NetworkRequestFilter(hosts, methods);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkRequestFilter)) {
            return false;
        }
        NetworkRequestFilter networkRequestFilter = (NetworkRequestFilter) other;
        return t73.d(this.hosts, networkRequestFilter.hosts) && t73.d(this.methods, networkRequestFilter.methods);
    }

    public final List<String> getHosts() {
        return this.hosts;
    }

    public zy4 getIntrospectionData() {
        return en4.a;
    }

    public final List<String> getMethods() {
        return this.methods;
    }

    public int hashCode() {
        List<String> list = this.hosts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.methods;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean matches(String url, String method) {
        url.getClass();
        method.getClass();
        List<String> list = this.hosts;
        if (list != null) {
            String strHostOf = hostOf(url);
            if (!list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!u17.b0((String) it.next(), strHostOf, true));
            }
            return false;
        }
        List<String> list2 = this.methods;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (u17.b0((String) it2.next(), method, true)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        return "NetworkRequestFilter(hosts=" + this.hosts + ", methods=" + this.methods + ")";
    }

    public NetworkRequestFilter(List<String> list, List<String> list2) {
        this.hosts = list;
        this.methods = list2;
    }

    public NetworkRequestFilter() {
        this(null, null, 3, null);
    }

    @Field
    public static /* synthetic */ void getHosts$annotations() {
    }

    @Field
    public static /* synthetic */ void getMethods$annotations() {
    }
}
