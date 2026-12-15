package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class ju1 {
    public static final eu1 Companion = new eu1();
    public static final Lazy[] d;
    public final id4 a;
    public final List b;
    public final List c;

    static {
        u7 u7Var = new u7(12);
        fq3 fq3Var = fq3.y;
        d = new Lazy[]{null, ej2.A(fq3Var, u7Var), ej2.A(fq3Var, new u7(13))};
    }

    public /* synthetic */ ju1(int i, id4 id4Var, List list, List list2) {
        if (3 != (i & 3)) {
            f66.C(i, 3, du1.a.d());
            throw null;
        }
        this.a = id4Var;
        this.b = list;
        if ((i & 4) == 0) {
            this.c = dr1.x;
        } else {
            this.c = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju1)) {
            return false;
        }
        ju1 ju1Var = (ju1) obj;
        return t73.d(this.a, ju1Var.a) && t73.d(this.b, ju1Var.b) && t73.d(this.c, ju1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d37.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Event(metadata=" + this.a + ", metrics=" + this.b + ", logs=" + this.c + ")";
    }

    public ju1(id4 id4Var, List list, List list2) {
        this.a = id4Var;
        this.b = list;
        this.c = list2;
    }
}
