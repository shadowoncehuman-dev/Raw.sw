package expo.modules.filesystem;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B#\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\u000eR(\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010!\u0012\u0004\b#\u0010 \u001a\u0004\b\"\u0010\u0010¨\u0006%"}, d2 = {"Lexpo/modules/filesystem/WatchOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "debounce", "", "", "events", "<init>", "(JLjava/util/List;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()J", "component2", "()Ljava/util/List;", "copy", "(JLjava/util/List;)Lexpo/modules/filesystem/WatchOptions;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z",
    "J", "getDebounce", "getDebounce$annotations", "()V", "Ljava/util/List;", "getEvents", "getEvents$annotations", "p08", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WatchOptions implements Record, az4 {
    public long debounce;
    public List<String> events;

    public /* synthetic */ WatchOptions(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? yn1.d(t72.a) : j, (i & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchOptions copy$default(WatchOptions watchOptions, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = watchOptions.debounce;
        }
        if ((i & 2) != 0) {
            list = watchOptions.events;
        }
        return watchOptions.copy(j, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDebounce() {
        return this.debounce;
    }

    public final List<String> component2() {
        return this.events;
    }

    public final WatchOptions copy(long debounce, List<String> events) {
        return new WatchOptions(debounce, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchOptions)) {
            return false;
        }
        WatchOptions watchOptions = (WatchOptions) other;
        return this.debounce == watchOptions.debounce && t73.d(this.events, watchOptions.events);
    }

    public final long getDebounce() {
        return this.debounce;
    }

    public final List<String> getEvents() {
        return this.events;
    }

    public zy4 getIntrospectionData() {
        return p08.a;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.debounce) * 31;
        List<String> list = this.events;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "WatchOptions(debounce=" + this.debounce + ", events=" + this.events + ")";
    }

    public WatchOptions() {
        this(0L, null, 3, null);
    }

    public WatchOptions(long j, List<String> list) {
        this.debounce = j;
        this.events = list;
    }

    @Field
    public static /* synthetic */ void getDebounce$annotations() {
    }

    @Field
    public static /* synthetic */ void getEvents$annotations() {
    }
}
