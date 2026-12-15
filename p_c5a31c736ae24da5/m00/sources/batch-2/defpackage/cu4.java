package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class cu4 {
    public static final bu4 Companion = new bu4();
    public static final Lazy[] d = {null, null, ej2.A(fq3.y, new uk3(23))};
    public final long a;
    public final String b;
    public final List c;

    public /* synthetic */ cu4(int i, long j, String str, List list) {
        if (7 != (i & 7)) {
            f66.C(i, 7, au4.a.d());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu4)) {
            return false;
        }
        cu4 cu4Var = (cu4) obj;
        return this.a == cu4Var.a && t73.d(this.b, cu4Var.b) && t73.d(this.c, cu4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + dr0.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "OTSpanEvent(timeUnixNano=" + this.a + ", name=" + this.b + ", attributes=" + this.c + ")";
    }

    public cu4(long j, String str, List list) {
        this.a = j;
        this.b = str;
        this.c = list;
    }
}
