package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ik3 implements ai3, zh3 {
    public static final /* synthetic */ wj3[] A = {iz5.a.f(new vd5(ik3.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};
    public final ai7 x;
    public final gz5 y = vj8.t(null, new o4(25, this));
    public final jk3 z;

    public ik3(jk3 jk3Var, ai7 ai7Var) {
        Class cls;
        uh3 uh3VarB;
        Object objH;
        this.x = ai7Var;
        if (jk3Var == null) {
            f51 f51VarH = ai7Var.h();
            f51VarH.getClass();
            if (f51VarH instanceof if4) {
                objH = b((if4) f51VarH);
            } else {
                if (!(f51VarH instanceof fb0)) {
                    c82.t(f51VarH, "Unknown type parameter container: ");
                    throw null;
                }
                f51 f51VarH2 = ((fb0) f51VarH).h();
                f51VarH2.getClass();
                if (f51VarH2 instanceof if4) {
                    uh3VarB = b((if4) f51VarH2);
                } else {
                    sf1 sf1Var = f51VarH instanceof sf1 ? (sf1) f51VarH : null;
                    if (sf1Var == null) {
                        c82.t(f51VarH, "Non-class callable descriptor must be deserialized: ");
                        throw null;
                    }
                    pf1 pf1VarO = sf1Var.O();
                    hg3 hg3Var = pf1VarO instanceof hg3 ? (hg3) pf1VarO : null;
                    dz5 dz5Var = hg3Var != null ? hg3Var.z : null;
                    dz5Var = dz5Var == null ? null : dz5Var;
                    if (dz5Var == null || (cls = dz5Var.a) == null) {
                        c82.t(sf1Var, "Container of deserialized member is not resolved: ");
                        throw null;
                    }
                    uh3VarB = (uh3) iz5.a.b(cls);
                }
                objH = f51VarH.H(new r21(uh3VarB), Unit.INSTANCE);
            }
            jk3Var = (jk3) objH;
        }
        this.z = jk3Var;
    }

    public static uh3 b(if4 if4Var) {
        Class clsJ = uq7.j(if4Var);
        uh3 uh3Var = (uh3) (clsJ != null ? iz5.a.b(clsJ) : null);
        if (uh3Var != null) {
            return uh3Var;
        }
        c82.s(if4Var.h(), "Type parameter container is not resolved: ");
        return null;
    }

    public final String a() {
        String strB = this.x.getName().b();
        strB.getClass();
        return strB;
    }

    public final li0 d() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ik3)) {
            return false;
        }
        ik3 ik3Var = (ik3) obj;
        return t73.d(this.z, ik3Var.z) && a().equals(ik3Var.a());
    }

    public final int hashCode() {
        return a().hashCode() + (this.z.hashCode() * 31);
    }

    public final String toString() {
        mk3 mk3Var;
        StringBuilder sb = new StringBuilder();
        int iOrdinal = this.x.C().ordinal();
        if (iOrdinal == 0) {
            mk3Var = mk3.x;
        } else if (iOrdinal == 1) {
            mk3Var = mk3.y;
        } else {
            if (iOrdinal != 2) {
                c82.b();
                return null;
            }
            mk3Var = mk3.z;
        }
        int iOrdinal2 = mk3Var.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                sb.append("in ");
            } else {
                if (iOrdinal2 != 2) {
                    c82.b();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(a());
        return sb.toString();
    }
}
