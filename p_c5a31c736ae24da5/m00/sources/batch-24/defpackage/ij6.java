package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ij6 extends jj6 {
    public static dj6 N(Iterator it) {
        it.getClass();
        return new rq0(new cl(4, it));
    }

    public static int O(dj6 dj6Var) {
        Iterator it = dj6Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i;
    }

    public static dj6 P(dj6 dj6Var, int i) {
        if (i < 0) {
            p70.q(bv0.g("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return dj6Var;
        }
        return dj6Var instanceof nn1 ? ((nn1) dj6Var).a(i) : new in1(dj6Var, i);
    }

    public static Object Q(dj6 dj6Var) {
        Iterator it = dj6Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final b82 R(dj6 dj6Var) {
        kj6 kj6Var = new kj6(0);
        if (!(dj6Var instanceof se7)) {
            return new b82(dj6Var, new kj6(1), kj6Var);
        }
        se7 se7Var = (se7) dj6Var;
        return new b82(se7Var.a, se7Var.b, kj6Var);
    }

    public static dj6 S(pj2 pj2Var) {
        return new rq0(new pn1(pj2Var, new i1(27, pj2Var), 2));
    }

    public static dj6 T(Object obj, Function1 function1) {
        return obj == null ? hr1.a : new pn1(new gf4(10, obj), function1, 2);
    }

    public static String U(dj6 dj6Var, String str) {
        dj6Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : dj6Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            vv.c(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static a92 V(dj6 dj6Var, Function1 function1) {
        return new a92(new se7(dj6Var, function1), false, new kj6(2));
    }

    public static List W(dj6 dj6Var) {
        Iterator it = dj6Var.iterator();
        if (!it.hasNext()) {
            return dr1.x;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return hl0.S(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
