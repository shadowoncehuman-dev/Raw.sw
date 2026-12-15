package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class ds4 {
    public static final cs4 Companion = new cs4();
    public static final Lazy[] d = {null, ej2.A(fq3.y, new uk3(10)), null};
    public final ss4 a;
    public final List b;
    public final String c;

    public /* synthetic */ ds4(int i, ss4 ss4Var, List list, String str) {
        if (7 != (i & 7)) {
            f66.C(i, 7, bs4.a.d());
            throw null;
        }
        this.a = ss4Var;
        this.b = list;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ds4)) {
            return false;
        }
        ds4 ds4Var = (ds4) obj;
        return t73.d(this.a, ds4Var.a) && t73.d(this.b, ds4Var.b) && t73.d(this.c, ds4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d37.g(this.a.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTEvent(resource=");
        sb.append(this.a);
        sb.append(", scopeMetrics=");
        sb.append(this.b);
        sb.append(", schemaUrl=");
        return bv0.j(sb, this.c, ")");
    }

    public ds4(ss4 ss4Var, List list) {
        this.a = ss4Var;
        this.b = list;
        this.c = "https://opentelemetry.io/schemas/1.27.0";
    }
}
