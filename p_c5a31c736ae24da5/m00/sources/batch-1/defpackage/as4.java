package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class as4 {
    public static final zr4 Companion = new zr4();
    public static final Lazy[] d = {null, null, ej2.A(fq3.y, new uk3(9))};
    public final long a;
    public final double b;
    public final List c;

    public /* synthetic */ as4(int i, long j, double d2, List list) {
        if (7 != (i & 7)) {
            f66.C(i, 7, yr4.a.d());
            throw null;
        }
        this.a = j;
        this.b = d2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as4)) {
            return false;
        }
        as4 as4Var = (as4) obj;
        return this.a == as4Var.a && Double.compare(this.b, as4Var.b) == 0 && t73.d(this.c, as4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((Double.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbL = bv0.l(this.a, "OTDataPoint(timeUnixNano=", ", asDouble=");
        sbL.append(this.b);
        sbL.append(", attributes=");
        sbL.append(this.c);
        sbL.append(")");
        return sbL.toString();
    }

    public as4(long j, double d2, ArrayList arrayList) {
        this.a = j;
        this.b = d2;
        this.c = arrayList;
    }
}
