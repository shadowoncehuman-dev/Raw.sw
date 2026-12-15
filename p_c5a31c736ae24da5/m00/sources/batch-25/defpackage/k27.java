package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k27 implements ja4 {
    public final ja4 b;
    public final ji7 c;
    public HashMap d;
    public final z47 e;

    public k27(ja4 ja4Var, ji7 ji7Var) {
        ja4Var.getClass();
        ji7Var.getClass();
        this.b = ja4Var;
        new z47(new th6(3, ji7Var));
        this.c = new ji7(j93.a0(ji7Var.a));
        this.e = new z47(new th6(4, this));
    }

    public final Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return i(this.b.a(vi4Var, qo4Var));
    }

    public final Set b() {
        return this.b.b();
    }

    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return (Collection) this.e.getValue();
    }

    public final Set d() {
        return this.b.d();
    }

    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        li0 li0VarE = this.b.e(vi4Var, qo4Var);
        if (li0VarE != null) {
            return (li0) h(li0VarE);
        }
        return null;
    }

    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return i(this.b.f(vi4Var, qo4Var));
    }

    public final Set g() {
        return this.b.g();
    }

    public final f51 h(f51 f51Var) {
        ji7 ji7Var = this.c;
        if (ji7Var.a.e()) {
            return f51Var;
        }
        if (this.d == null) {
            this.d = new HashMap();
        }
        HashMap map = this.d;
        map.getClass();
        Object objD = map.get(f51Var);
        if (objD == null) {
            if (!(f51Var instanceof j27)) {
                c82.q(f51Var, "Unknown descriptor in scope: ");
                return null;
            }
            objD = ((j27) f51Var).d(ji7Var);
            if (objD == null) {
                c82.p(f51Var, " substitution fails", "We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but ");
                return null;
            }
            map.put(f51Var, objD);
        }
        return (f51) objD;
    }

    public final Collection i(Collection collection) {
        if (this.c.a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((f51) it.next()));
        }
        return linkedHashSet;
    }
}
