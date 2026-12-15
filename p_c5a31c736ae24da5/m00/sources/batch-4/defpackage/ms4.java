package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class ms4 {
    public static final ls4 Companion = new ls4();
    public static final Lazy[] h = {null, null, null, null, null, ej2.A(fq3.y, new uk3(12)), null};
    public final long a;
    public final long b;
    public final int c;
    public final String d;
    public final iu4 e;
    public final List f;
    public final Integer g;

    public /* synthetic */ ms4(int i, long j, long j2, int i2, String str, iu4 iu4Var, List list, Integer num) {
        if (63 != (i & 63)) {
            f66.C(i, 63, ks4.a.d());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = i2;
        this.d = str;
        this.e = iu4Var;
        this.f = list;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms4)) {
            return false;
        }
        ms4 ms4Var = (ms4) obj;
        return this.a == ms4Var.a && this.b == ms4Var.b && this.c == ms4Var.c && t73.d(this.d, ms4Var.d) && t73.d(this.e, ms4Var.e) && t73.d(this.f, ms4Var.f) && t73.d(this.g, ms4Var.g);
    }

    public final int hashCode() {
        int iG = d37.g(dr0.c(dr0.c(d37.d(this.c, d37.f(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e.a), 31, this.f);
        Integer num = this.g;
        return iG + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbL = bv0.l(this.a, "OTLogRecord(timeUnixNano=", ", observedTimeUnixNano=");
        sbL.append(this.b);
        sbL.append(", severityNumber=");
        sbL.append(this.c);
        sbL.append(", severityText=");
        sbL.append(this.d);
        sbL.append(", body=");
        sbL.append(this.e);
        sbL.append(", attributes=");
        sbL.append(this.f);
        sbL.append(", droppedAttributesCount=");
        sbL.append(this.g);
        sbL.append(")");
        return sbL.toString();
    }

    public ms4(long j, long j2, int i, String str, iu4 iu4Var, ArrayList arrayList, Integer num) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = str;
        this.e = iu4Var;
        this.f = arrayList;
        this.g = num;
    }
}
