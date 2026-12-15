package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class qt4 {
    public static final pt4 Companion = new pt4();
    public static final Lazy[] c = {null, ej2.A(fq3.y, new uk3(19))};
    public final kt4 a;
    public final List b;

    public /* synthetic */ qt4(int i, kt4 kt4Var, List list) {
        if (3 != (i & 3)) {
            f66.C(i, 3, ot4.a.d());
            throw null;
        }
        this.a = kt4Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt4)) {
            return false;
        }
        qt4 qt4Var = (qt4) obj;
        return t73.d(this.a, qt4Var.a) && t73.d(this.b, qt4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OTScopeMetrics(scope=" + this.a + ", metrics=" + this.b + ")";
    }

    public qt4(kt4 kt4Var, ArrayList arrayList) {
        this.a = kt4Var;
        this.b = arrayList;
    }
}
