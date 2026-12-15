package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b53 extends ka4 {
    public final ja4 b;

    public b53(ja4 ja4Var) {
        ja4Var.getClass();
        this.b = ja4Var;
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Set b() {
        return this.b.b();
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        int i = pe1.l & pe1Var.b;
        pe1 pe1Var2 = i == 0 ? null : new pe1(i, pe1Var.a);
        if (pe1Var2 == null) {
            return dr1.x;
        }
        Collection collectionC = this.b.c(pe1Var2, function1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionC) {
            if (obj instanceof mi0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Set d() {
        return this.b.d();
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        li0 li0VarE = this.b.e(vi4Var, qo4Var);
        if (li0VarE != null) {
            if4 if4Var = li0VarE instanceof if4 ? (if4) li0VarE : null;
            if (if4Var != null) {
                return if4Var;
            }
            if (li0VarE instanceof bg1) {
                return (bg1) li0VarE;
            }
        }
        return null;
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Set g() {
        return this.b.g();
    }

    public final String toString() {
        return "Classes from " + this.b;
    }
}
