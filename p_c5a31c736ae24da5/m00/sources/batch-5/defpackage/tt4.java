package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class tt4 {
    public static final st4 Companion = new st4();
    public static final Lazy[] c = {null, ej2.A(fq3.y, new uk3(20))};
    public final kt4 a;
    public final List b;

    public /* synthetic */ tt4(int i, kt4 kt4Var, List list) {
        if (3 != (i & 3)) {
            f66.C(i, 3, rt4.a.d());
            throw null;
        }
        this.a = kt4Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt4)) {
            return false;
        }
        tt4 tt4Var = (tt4) obj;
        return t73.d(this.a, tt4Var.a) && t73.d(this.b, tt4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OTScopeSpans(scope=" + this.a + ", spans=" + this.b + ")";
    }

    public tt4(kt4 kt4Var, ArrayList arrayList) {
        this.a = kt4Var;
        this.b = arrayList;
    }
}
