package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ig3 implements ja4 {
    public static final /* synthetic */ wj3[] f = {iz5.a.f(new vd5(ig3.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};
    public final fk6 b;
    public final hp3 c;
    public final np3 d;
    public final gw3 e;

    public ig3(fk6 fk6Var, wy5 wy5Var, hp3 hp3Var) {
        this.b = fk6Var;
        this.c = hp3Var;
        this.d = new np3(fk6Var, wy5Var, hp3Var);
        iw3 iw3Var = ((ua3) fk6Var.x).a;
        o4 o4Var = new o4(20, this);
        iw3Var.getClass();
        this.e = new gw3(iw3Var, o4Var);
    }

    @Override // defpackage.ja4
    public final Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        i(vi4Var, qo4Var);
        ja4[] ja4VarArrH = h();
        Collection collectionA = this.d.a(vi4Var, qo4Var);
        for (ja4 ja4Var : ja4VarArrH) {
            collectionA = vj8.f(collectionA, ja4Var.a(vi4Var, qo4Var));
        }
        return collectionA == null ? ir1.x : collectionA;
    }

    @Override // defpackage.ja4
    public final Set b() {
        ja4[] ja4VarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ja4 ja4Var : ja4VarArrH) {
            ml0.n0(linkedHashSet, ja4Var.b());
        }
        linkedHashSet.addAll(this.d.b());
        return linkedHashSet;
    }

    @Override // defpackage.ja4
    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        ja4[] ja4VarArrH = h();
        Collection collectionC = this.d.c(pe1Var, function1);
        for (ja4 ja4Var : ja4VarArrH) {
            collectionC = vj8.f(collectionC, ja4Var.c(pe1Var, function1));
        }
        return collectionC == null ? ir1.x : collectionC;
    }

    @Override // defpackage.ja4
    public final Set d() {
        ja4[] ja4VarArrH = h();
        ja4VarArrH.getClass();
        HashSet hashSetJ = sn2.j(ja4VarArrH.length == 0 ? dr1.x : new bl(0, ja4VarArrH));
        if (hashSetJ == null) {
            return null;
        }
        hashSetJ.addAll(this.d.d());
        return hashSetJ;
    }

    @Override // defpackage.ja4
    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        i(vi4Var, qo4Var);
        np3 np3Var = this.d;
        np3Var.getClass();
        li0 li0Var = null;
        if4 if4VarV = np3Var.v(vi4Var, null);
        if (if4VarV != null) {
            return if4VarV;
        }
        for (ja4 ja4Var : h()) {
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

    @Override // defpackage.ja4
    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        i(vi4Var, qo4Var);
        ja4[] ja4VarArrH = h();
        this.d.getClass();
        Collection collectionF = dr1.x;
        for (ja4 ja4Var : ja4VarArrH) {
            collectionF = vj8.f(collectionF, ja4Var.f(vi4Var, qo4Var));
        }
        return collectionF == null ? ir1.x : collectionF;
    }

    @Override // defpackage.ja4
    public final Set g() {
        ja4[] ja4VarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ja4 ja4Var : ja4VarArrH) {
            ml0.n0(linkedHashSet, ja4Var.g());
        }
        linkedHashSet.addAll(this.d.g());
        return linkedHashSet;
    }

    public final ja4[] h() {
        return (ja4[]) qj8.n(this.e, f[0]);
    }

    public final void i(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        hl0.Y(((ua3) this.b.x).n, qo4Var, this.c, vi4Var);
    }

    public final String toString() {
        return "scope for " + this.c;
    }
}
