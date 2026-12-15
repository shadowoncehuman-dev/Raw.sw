package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bg1 extends i51 implements sf1, mi0 {
    public final iw3 C;
    public final bf1 D;
    public List E;
    public final p4 F;
    public final uf5 G;
    public final wi4 H;
    public final ki7 I;
    public final et7 J;
    public final pf1 K;
    public bq6 L;
    public bq6 M;
    public List N;
    public bq6 O;

    static {
        iz5.a.f(new vd5(bg1.class, "constructors", "getConstructors()Ljava/util/Collection;", 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg1(iw3 iw3Var, f51 f51Var, cd cdVar, vi4 vi4Var, bf1 bf1Var, uf5 uf5Var, wi4 wi4Var, ki7 ki7Var, et7 et7Var, pf1 pf1Var) {
        super(f51Var, cdVar, vi4Var, dt6.l);
        iw3Var.getClass();
        f51Var.getClass();
        bf1Var.getClass();
        uf5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        et7Var.getClass();
        iw3Var.getClass();
        f51Var.getClass();
        bf1Var.getClass();
        this.C = iw3Var;
        this.D = bf1Var;
        iw3Var.a(new o4(0, this));
        this.F = new p4(this);
        this.G = uf5Var;
        this.H = wi4Var;
        this.I = ki7Var;
        this.J = et7Var;
        this.K = pf1Var;
    }

    @Override // defpackage.z94
    public final boolean A() {
        return false;
    }

    @Override // defpackage.mi0
    public final boolean B() {
        return oi7.c(l1(), new c1(4, this), null);
    }

    @Override // defpackage.sf1
    public final ki7 F() {
        return this.I;
    }

    @Override // defpackage.f51
    public final Object H(j51 j51Var, Object obj) {
        return j51Var.t(this, obj);
    }

    @Override // defpackage.sf1
    public final wi4 M() {
        return this.H;
    }

    @Override // defpackage.sf1
    public final pf1 O() {
        return this.K;
    }

    public final bq6 Z() {
        bq6 bq6Var = this.O;
        if (bq6Var != null) {
            return bq6Var;
        }
        t73.J("defaultTypeImpl");
        throw null;
    }

    @Override // defpackage.j27
    public final h51 d(ji7 ji7Var) {
        ji7Var.getClass();
        if (ji7Var.a.e()) {
            return this;
        }
        f51 f51VarH = h();
        f51VarH.getClass();
        cd annotations = getAnnotations();
        annotations.getClass();
        vi4 name = getName();
        name.getClass();
        bg1 bg1Var = new bg1(this.C, f51VarH, annotations, name, this.D, this.G, this.H, this.I, this.J, this.K);
        List listP0 = p0();
        bq6 bq6VarL1 = l1();
        fs7 fs7Var = fs7.z;
        bg1Var.m1(listP0, bj2.b(ji7Var.f(bq6VarL1, fs7Var)), bj2.b(ji7Var.f(k1(), fs7Var)));
        return bg1Var;
    }

    @Override // defpackage.z94, defpackage.k51
    public final bf1 getVisibility() {
        return this.D;
    }

    @Override // defpackage.z94
    public final boolean isExternal() {
        return false;
    }

    public final if4 j1() {
        if (a51.n(k1())) {
            return null;
        }
        li0 li0VarA = k1().L().a();
        if (li0VarA instanceof if4) {
            return (if4) li0VarA;
        }
        return null;
    }

    public final bq6 k1() {
        bq6 bq6Var = this.M;
        if (bq6Var != null) {
            return bq6Var;
        }
        t73.J("expandedType");
        throw null;
    }

    public final bq6 l1() {
        bq6 bq6Var = this.L;
        if (bq6Var != null) {
            return bq6Var;
        }
        t73.J("underlyingType");
        throw null;
    }

    @Override // defpackage.z94
    public final boolean m0() {
        return false;
    }

    public final void m1(List list, bq6 bq6Var, bq6 bq6Var2) {
        ja4 ja4VarD0;
        bq6 bq6VarI;
        bq6Var.getClass();
        bq6Var2.getClass();
        this.E = list;
        this.L = bq6Var;
        this.M = bq6Var2;
        this.N = ua1.g(this);
        if4 if4VarJ1 = j1();
        if (if4VarJ1 == null || (ja4VarD0 = if4VarJ1.d0()) == null) {
            ja4VarD0 = ia4.b;
        }
        ja4 ja4Var = ja4VarD0;
        st6 st6Var = new st6(11, this);
        xt1 xt1Var = oi7.a;
        if (au1.f(this)) {
            bq6VarI = au1.c(zt1.H, toString());
        } else {
            eh7 eh7VarO = o();
            if (eh7VarO == null) {
                oi7.a(12);
                throw null;
            }
            List listD = oi7.d(((p4) eh7VarO).getParameters());
            zg7.y.getClass();
            bq6VarI = l70.I(zg7.z, eh7VarO, listD, false, ja4Var, st6Var);
        }
        this.O = bq6VarI;
    }

    public final eh7 o() {
        return this.F;
    }

    @Override // defpackage.mi0
    public final List p0() {
        List list = this.E;
        if (list != null) {
            return list;
        }
        t73.J("declaredTypeParametersImpl");
        throw null;
    }

    @Override // defpackage.g51
    public final String toString() {
        return "typealias " + getName().b();
    }

    @Override // defpackage.sf1
    public final s3 u() {
        return this.G;
    }

    @Override // defpackage.i51, defpackage.g51, defpackage.f51
    public final f51 a() {
        return this;
    }

    @Override // defpackage.i51, defpackage.g51, defpackage.f51
    public final li0 a() {
        return this;
    }

    @Override // defpackage.i51
    /* JADX INFO: renamed from: i1 */
    public final h51 a() {
        return this;
    }
}
