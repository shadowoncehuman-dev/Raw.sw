package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class np3 extends up3 {
    public final wy5 n;
    public final hp3 o;
    public final fw3 p;
    public final t52 q;

    public np3(fk6 fk6Var, wy5 wy5Var, hp3 hp3Var) {
        super(fk6Var, null);
        this.n = wy5Var;
        this.o = hp3Var;
        iw3 iw3Var = ((ua3) fk6Var.x).a;
        t4 t4Var = new t4(fk6Var, this, 18, false);
        iw3Var.getClass();
        this.p = new fw3(iw3Var, t4Var);
        this.q = iw3Var.c(new l4(this, 9, fk6Var));
    }

    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        if (!pe1Var.a(pe1.l | pe1.e)) {
            return dr1.x;
        }
        Iterable iterable = (Iterable) ((rp3) this).d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            f51 f51Var = (f51) obj;
            if (f51Var instanceof if4) {
                vi4 name = ((if4) f51Var).getName();
                name.getClass();
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        return v(vi4Var, null);
    }

    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return dr1.x;
    }

    public final Set h(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        if (!pe1Var.a(pe1.e)) {
            return ir1.x;
        }
        Set set = (Set) this.p.invoke();
        if (set == null) {
            this.n.getClass();
            return new LinkedHashSet();
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(vi4.e((String) it.next()));
        }
        return hashSet;
    }

    public final Set i(pe1 pe1Var, di3 di3Var) {
        pe1Var.getClass();
        return ir1.x;
    }

    public final m51 k() {
        return l51.a;
    }

    public final void m(LinkedHashSet linkedHashSet, vi4 vi4Var) {
        vi4Var.getClass();
    }

    public final Set o(pe1 pe1Var) {
        pe1Var.getClass();
        return ir1.x;
    }

    public final f51 q() {
        return this.o;
    }

    public final if4 v(vi4 vi4Var, my5 my5Var) {
        vi4 vi4Var2 = cu6.a;
        vi4Var.getClass();
        String strB = vi4Var.b();
        strB.getClass();
        if (strB.length() <= 0 || vi4Var.y) {
            return null;
        }
        Set set = (Set) this.p.invoke();
        if (my5Var == null && set != null && !set.contains(vi4Var.b())) {
            return null;
        }
        return (if4) this.q.invoke(new jp3(vi4Var, my5Var));
    }
}
