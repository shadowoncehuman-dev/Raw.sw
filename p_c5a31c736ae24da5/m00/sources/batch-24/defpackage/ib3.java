package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ib3 {
    public final mi7 a;
    public final jb3 b;
    public final boolean c;
    public final boolean d;
    public final Set e;
    public final bq6 f;

    public /* synthetic */ ib3(mi7 mi7Var, boolean z, boolean z2, Set set, int i) {
        this(mi7Var, jb3.x, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : set, null);
    }

    public static ib3 a(ib3 ib3Var, jb3 jb3Var, boolean z, Set set, bq6 bq6Var, int i) {
        mi7 mi7Var = ib3Var.a;
        if ((i & 2) != 0) {
            jb3Var = ib3Var.b;
        }
        jb3 jb3Var2 = jb3Var;
        if ((i & 4) != 0) {
            z = ib3Var.c;
        }
        boolean z2 = z;
        boolean z3 = ib3Var.d;
        if ((i & 16) != 0) {
            set = ib3Var.e;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            bq6Var = ib3Var.f;
        }
        ib3Var.getClass();
        mi7Var.getClass();
        jb3Var2.getClass();
        return new ib3(mi7Var, jb3Var2, z2, z3, set2, bq6Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ib3)) {
            return false;
        }
        ib3 ib3Var = (ib3) obj;
        return t73.d(ib3Var.f, this.f) && ib3Var.a == this.a && ib3Var.b == this.b && ib3Var.c == this.c && ib3Var.d == this.d;
    }

    public final int hashCode() {
        bq6 bq6Var = this.f;
        int iHashCode = bq6Var != null ? bq6Var.hashCode() : 0;
        int iHashCode2 = this.a.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.b.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i = (iHashCode3 * 31) + (this.c ? 1 : 0) + iHashCode3;
        return (i * 31) + (this.d ? 1 : 0) + i;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.a + ", flexibility=" + this.b + ", isRaw=" + this.c + ", isForAnnotationParameter=" + this.d + ", visitedTypeParameters=" + this.e + ", defaultType=" + this.f + ')';
    }

    public ib3(mi7 mi7Var, jb3 jb3Var, boolean z, boolean z2, Set set, bq6 bq6Var) {
        this.a = mi7Var;
        this.b = jb3Var;
        this.c = z;
        this.d = z2;
        this.e = set;
        this.f = bq6Var;
    }
}
