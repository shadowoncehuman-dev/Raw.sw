package expo.modules.appmetrics.memory;

import defpackage.d37;
import defpackage.db4;
import defpackage.eb4;
import defpackage.eb7;
import defpackage.f66;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 72\u00020\u00012\u00020\u0002:\u000389:B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b#\u0010!J.\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b0\u0010!R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b4\u00102\u001a\u0004\b3\u0010!R \u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010/\u0012\u0004\b6\u00102\u001a\u0004\b5\u0010!¨\u0006;"},
    d2 = {"Lexpo/modules/appmetrics/memory/MemoryUsageSnapshot;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "physical", "available", "javaHeap", "<init>", "(JJJ)V", "", "seen0", "Lyj6;", "serializationConstructorMarker", "(IJJJLyj6;)V", "self", "Lio0;", "output", "Lpj6;", "serialDesc", "", "write$Self$expo_app_metrics_release", "(Lexpo/modules/appmetrics/memory/MemoryUsageSnapshot;Lio0;Lpj6;)V", "write$Self", "", "sessionId", "", "Lzd4;", "toMetrics", "(Ljava/lang/String;)Ljava/util/List;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()J", "component2", "component3", "copy", "(JJJ)Lexpo/modules/appmetrics/memory/MemoryUsageSnapshot;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getPhysical", "getPhysical$annotations", "()V", "getAvailable", "getAvailable$annotations", "getJavaHeap", "getJavaHeap$annotations", "Companion", "db4", "eb4", "fb4", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MemoryUsageSnapshot implements Record, az4 {
    public static final eb4 Companion = new eb4();
    public long available;
    public long javaHeap;
    public long physical;

    public /* synthetic */ MemoryUsageSnapshot(int i, long j, long j2, long j3, yj6 yj6Var) {
        if (7 != (i & 7)) {
            f66.C(i, 7, db4.a.d());
            throw null;
        }
        this.physical = j;
        this.available = j2;
        this.javaHeap = j3;
    }

    public static /* synthetic */ MemoryUsageSnapshot copy$default(MemoryUsageSnapshot memoryUsageSnapshot, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = memoryUsageSnapshot.physical;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = memoryUsageSnapshot.available;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = memoryUsageSnapshot.javaHeap;
        }
        return memoryUsageSnapshot.copy(j4, j5, j3);
    }

    public static final /* synthetic */ void write$Self$expo_app_metrics_release(MemoryUsageSnapshot self, io0 output, pj6 serialDesc) {
        output.i(serialDesc, 0, self.physical);
        output.i(serialDesc, 1, self.available);
        output.i(serialDesc, 2, self.javaHeap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPhysical() {
        return this.physical;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getJavaHeap() {
        return this.javaHeap;
    }

    public final MemoryUsageSnapshot copy(long physical, long available, long javaHeap) {
        return new MemoryUsageSnapshot(physical, available, javaHeap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryUsageSnapshot)) {
            return false;
        }
        MemoryUsageSnapshot memoryUsageSnapshot = (MemoryUsageSnapshot) other;
        return this.physical == memoryUsageSnapshot.physical && this.available == memoryUsageSnapshot.available && this.javaHeap == memoryUsageSnapshot.javaHeap;
    }

    public final long getAvailable() {
        return this.available;
    }

    public zy4 getIntrospectionData() {
        return fb4.a;
    }

    public final long getJavaHeap() {
        return this.javaHeap;
    }

    public final long getPhysical() {
        return this.physical;
    }

    public int hashCode() {
        return Long.hashCode(this.javaHeap) + d37.f(Long.hashCode(this.physical) * 31, 31, this.available);
    }

    public final List<zd4> toMetrics(String sessionId) {
        sessionId.getClass();
        String strC = eb7.c();
        List<Pair> listT = hl0.T(new Pair[]{new Pair(ua4.A, Long.valueOf(this.physical)), new Pair(ua4.B, Long.valueOf(this.available)), new Pair(ua4.C, Long.valueOf(this.javaHeap))});
        ArrayList arrayList = new ArrayList(il0.j0(listT, 10));
        for (Pair pair : listT) {
            ua4.y.getClass();
            arrayList.add(new zd4(sessionId, strC, ua4.z.x, ((ua4) pair.x).x, ((Number) pair.y).longValue(), null, null, null, 449));
        }
        return arrayList;
    }

    public String toString() {
        long j = this.physical;
        long j2 = this.available;
        long j3 = this.javaHeap;
        StringBuilder sbL = bv0.l(j, "MemoryUsageSnapshot(physical=", ", available=");
        sbL.append(j2);
        sbL.append(", javaHeap=");
        sbL.append(j3);
        sbL.append(")");
        return sbL.toString();
    }

    @Field
    public static /* synthetic */ void getAvailable$annotations() {
    }

    @Field
    public static /* synthetic */ void getJavaHeap$annotations() {
    }

    @Field
    public static /* synthetic */ void getPhysical$annotations() {
    }

    public MemoryUsageSnapshot(long j, long j2, long j3) {
        this.physical = j;
        this.available = j2;
        this.javaHeap = j3;
    }
}
