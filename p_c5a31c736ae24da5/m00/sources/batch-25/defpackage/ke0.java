package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ke0 implements ja4 {
    public final String b;
    public final ja4[] c;

    public ke0(String str, ja4[] ja4VarArr) {
        this.b = str;
        this.c = ja4VarArr;
    }

    public final Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        ja4[] ja4VarArr = this.c;
        int length = ja4VarArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return ja4VarArr[0].a(vi4Var, qo4Var);
        }
        Collection collectionF = null;
        for (ja4 ja4Var : ja4VarArr) {
            collectionF = vj8.f(collectionF, ja4Var.a(vi4Var, qo4Var));
        }
        return collectionF == null ? ir1.x : collectionF;
    }

    public final Set b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ja4 ja4Var : this.c) {
            ml0.n0(linkedHashSet, ja4Var.b());
        }
        return linkedHashSet;
    }

    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        ja4[] ja4VarArr = this.c;
        int length = ja4VarArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return ja4VarArr[0].c(pe1Var, function1);
        }
        Collection collectionF = null;
        for (ja4 ja4Var : ja4VarArr) {
            collectionF = vj8.f(collectionF, ja4Var.c(pe1Var, function1));
        }
        return collectionF == null ? ir1.x : collectionF;
    }

    public final Set d() {
        ja4[] ja4VarArr = this.c;
        ja4VarArr.getClass();
        return sn2.j(ja4VarArr.length == 0 ? dr1.x : new bl(0, ja4VarArr));
    }

    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        li0 li0Var = null;
        for (ja4 ja4Var : this.c) {
            li0 li0VarE = ja4Var.e(vi4Var, qo4Var);
            if (li0VarE != null) {
                if (!(li0VarE instanceof mi0) || !((z94) li0VarE).A()) {
                    return li0VarE;
                }
                if (li0Var == null) {
                    li0Var = li0VarE;
                }
            }
        }
        return li0Var;
    }

    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        ja4[] ja4VarArr = this.c;
        int length = ja4VarArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return ja4VarArr[0].f(vi4Var, qo4Var);
        }
        Collection collectionF = null;
        for (ja4 ja4Var : ja4VarArr) {
            collectionF = vj8.f(collectionF, ja4Var.f(vi4Var, qo4Var));
        }
        return collectionF == null ? ir1.x : collectionF;
    }

    public final Set g() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ja4 ja4Var : this.c) {
            ml0.n0(linkedHashSet, ja4Var.g());
        }
        return linkedHashSet;
    }

    public final String toString() {
        return this.b;
    }
}
