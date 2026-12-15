package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g33 extends px implements vs3, Serializable {
    public final transient l06 B;
    public final transient int C;

    public g33(l06 l06Var, int i) {
        this.B = l06Var;
        this.C = i;
    }

    @Override // defpackage.v3, defpackage.sh4
    public final Collection a() {
        return (y23) super.a();
    }

    @Override // defpackage.v3
    public final boolean b(Object obj) {
        return obj != null && super.b(obj);
    }

    @Override // defpackage.v3
    public final Map c() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.sh4
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.v3
    public final Collection d() {
        return new l33(this);
    }

    @Override // defpackage.v3
    public final Set e() {
        throw new AssertionError("unreachable");
    }

    @Override // defpackage.v3
    public final Iterator f() {
        return new k33(this);
    }

    @Override // defpackage.v3, defpackage.sh4
    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public i33 asMap() {
        return this.B;
    }

    @Override // defpackage.sh4
    public final Collection get(Object obj) {
        e33 e33Var = (e33) this.B.get(obj);
        if (e33Var != null) {
            return e33Var;
        }
        c33 c33Var = e33.y;
        return g06.B;
    }

    @Override // defpackage.v3, defpackage.sh4
    public final Set keySet() {
        l06 l06Var = this.B;
        s33 s33Var = ((i33) l06Var).y;
        if (s33Var != null) {
            return s33Var;
        }
        j06 j06VarC = l06Var.c();
        ((i33) l06Var).y = j06VarC;
        return j06VarC;
    }

    @Override // defpackage.v3, defpackage.sh4
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.sh4
    public final int size() {
        return this.C;
    }
}
