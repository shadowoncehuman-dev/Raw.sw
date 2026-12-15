package defpackage;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class p33 extends y23 implements Collection {
    public static final /* synthetic */ int A = 0;
    public transient g06 y;
    public transient s33 z;

    public final e33 a() {
        g06 g06Var = this.y;
        if (g06Var != null) {
            return g06Var;
        }
        e33 e33VarA = super.a();
        this.y = (g06) e33VarA;
        return e33VarA;
    }

    public final int b(int i, Object[] objArr) {
        em7 em7VarH = j().h();
        while (em7VarH.hasNext()) {
            pu4 pu4Var = (pu4) em7VarH.next();
            Arrays.fill(objArr, i, pu4Var.a() + i, pu4Var.a);
            i += pu4Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((m06) this).B.b(obj) > 0;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p33)) {
            return false;
        }
        p33 p33Var = (p33) obj;
        m06 m06Var = (m06) this;
        if (m06Var.C != ((m06) p33Var).C || j().size() != p33Var.j().size()) {
            return false;
        }
        for (pu4 pu4Var : p33Var.j()) {
            if (m06Var.B.b(pu4Var.a) != pu4Var.a()) {
                return false;
            }
        }
        return true;
    }

    public final em7 h() {
        return new m33(j().h());
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return ej2.s(j());
    }

    public abstract s33 i();

    public final s33 j() {
        s33 o33Var = this.z;
        if (o33Var == null) {
            o33Var = isEmpty() ? n06.G : new o33(this, 0);
            this.z = o33Var;
        }
        return o33Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return j().toString();
    }
}
