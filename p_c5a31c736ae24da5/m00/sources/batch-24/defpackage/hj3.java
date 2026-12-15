package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hj3 implements ih3 {
    public static final /* synthetic */ wj3[] B;
    public final gz5 A;
    public final mh3 x;
    public final int y;
    public final ej3 z;

    static {
        vd5 vd5Var = new vd5(hj3.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        jz5 jz5Var = iz5.a;
        B = new wj3[]{jz5Var.f(vd5Var), dr0.d(hj3.class, "annotations", "getAnnotations()Ljava/util/List;", 0, jz5Var)};
    }

    public hj3(mh3 mh3Var, int i, ej3 ej3Var, pj2 pj2Var) {
        this.x = mh3Var;
        this.y = i;
        this.z = ej3Var;
        this.A = vj8.t(null, pj2Var);
        vj8.t(null, new fj3(this, 0));
    }

    public final f05 a() {
        wj3 wj3Var = B[0];
        Object objInvoke = this.A.invoke();
        objInvoke.getClass();
        return (f05) objInvoke;
    }

    public final hk3 d() {
        vn3 type = a().getType();
        type.getClass();
        return new hk3(type, new fj3(this, 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hj3)) {
            return false;
        }
        hj3 hj3Var = (hj3) obj;
        return this.x.equals(hj3Var.x) && this.y == hj3Var.y;
    }

    public final boolean g() {
        f05 f05VarA = a();
        bs7 bs7Var = f05VarA instanceof bs7 ? (bs7) f05VarA : null;
        if (bs7Var != null) {
            return af1.a(bs7Var);
        }
        return false;
    }

    @Override // defpackage.ih3
    public final List getAnnotations() {
        throw null;
    }

    public final String getName() {
        f05 f05VarA = a();
        bs7 bs7Var = f05VarA instanceof bs7 ? (bs7) f05VarA : null;
        if (bs7Var != null && !bs7Var.h().w()) {
            vi4 name = bs7Var.getName();
            name.getClass();
            if (!name.y) {
                return name.b();
            }
        }
        return null;
    }

    public final int hashCode() {
        return Integer.hashCode(this.y) + (this.x.hashCode() * 31);
    }

    public final boolean n() {
        f05 f05VarA = a();
        return (f05VarA instanceof bs7) && ((bs7) f05VarA).H != null;
    }

    public final String toString() {
        String strB;
        se1 se1Var = oz5.a;
        StringBuilder sb = new StringBuilder();
        int iOrdinal = this.z.ordinal();
        if (iOrdinal == 0) {
            sb.append("instance parameter");
        } else if (iOrdinal == 2) {
            sb.append("extension receiver parameter");
        } else {
            if (iOrdinal != 3) {
                c82.b();
                return null;
            }
            sb.append("parameter #" + this.y + ' ' + getName());
        }
        sb.append(" of ");
        fb0 fb0VarR = this.x.r();
        if (fb0VarR instanceof rd5) {
            strB = oz5.c((rd5) fb0VarR);
        } else {
            if (!(fb0VarR instanceof tk2)) {
                c82.q(fb0VarR, "Illegal callable: ");
                return null;
            }
            strB = oz5.b((tk2) fb0VarR);
        }
        sb.append(strB);
        return sb.toString();
    }
}
