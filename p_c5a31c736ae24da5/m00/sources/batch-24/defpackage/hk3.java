package defpackage;

import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hk3 implements fk3 {
    public static final /* synthetic */ wj3[] B;
    public final gz5 A;
    public final vn3 x;
    public final gz5 y;
    public final gz5 z;

    static {
        vd5 vd5Var = new vd5(hk3.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        jz5 jz5Var = iz5.a;
        B = new wj3[]{jz5Var.f(vd5Var), dr0.d(hk3.class, "arguments", "getArguments()Ljava/util/List;", 0, jz5Var)};
    }

    public hk3(vn3 vn3Var, pj2 pj2Var) {
        vn3Var.getClass();
        this.x = vn3Var;
        gz5 gz5Var = pj2Var instanceof gz5 ? (gz5) pj2Var : null;
        this.y = gz5Var == null ? pj2Var != null ? vj8.t(null, pj2Var) : null : gz5Var;
        this.z = vj8.t(null, new gk3(this, 0));
        this.A = vj8.t(null, new t4(this, pj2Var, 16, false));
    }

    public final zh3 a(vn3 vn3Var) {
        vn3 vn3VarB;
        li0 li0VarA = vn3Var.L().a();
        if (li0VarA instanceof if4) {
            Class clsJ = uq7.j((if4) li0VarA);
            if (clsJ != null) {
                if (!clsJ.isArray()) {
                    if (oi7.e(vn3Var)) {
                        return new uh3(clsJ);
                    }
                    Class cls = (Class) by5.b.get(clsJ);
                    if (cls != null) {
                        clsJ = cls;
                    }
                    return new uh3(clsJ);
                }
                ei7 ei7Var = (ei7) gl0.T0(vn3Var.z());
                if (ei7Var == null || (vn3VarB = ei7Var.b()) == null) {
                    return new uh3(clsJ);
                }
                zh3 zh3VarA = a(vn3VarB);
                if (zh3VarA != null) {
                    return new uh3(Array.newInstance((Class<?>) yh7.q(vl8.o(zh3VarA)), 0).getClass());
                }
                c82.t(this, "Cannot determine classifier for array element type: ");
                return null;
            }
        } else {
            if (li0VarA instanceof ai7) {
                return new ik3(null, (ai7) li0VarA);
            }
            if (li0VarA instanceof bg1) {
                throw new qp4("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk3)) {
            return false;
        }
        hk3 hk3Var = (hk3) obj;
        return t73.d(this.x, hk3Var.x) && t73.d(l(), hk3Var.l()) && k().equals(hk3Var.k());
    }

    @Override // defpackage.ih3
    public final List getAnnotations() {
        throw null;
    }

    public final boolean h() {
        return this.x.N();
    }

    public final int hashCode() {
        int iHashCode = this.x.hashCode() * 31;
        zh3 zh3VarL = l();
        return k().hashCode() + ((iHashCode + (zh3VarL != null ? zh3VarL.hashCode() : 0)) * 31);
    }

    public final List k() {
        wj3 wj3Var = B[1];
        Object objInvoke = this.A.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    public final zh3 l() {
        wj3 wj3Var = B[0];
        return (zh3) this.z.invoke();
    }

    public final String toString() {
        se1 se1Var = oz5.a;
        vn3 vn3Var = this.x;
        vn3Var.getClass();
        return oz5.a.W(vn3Var);
    }
}
