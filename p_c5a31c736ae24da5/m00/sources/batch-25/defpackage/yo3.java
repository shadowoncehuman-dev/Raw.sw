package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yo3 implements f95 {
    public static final /* synthetic */ wj3[] h;
    public final fk6 a;
    public final cy5 b;
    public final fw3 c;
    public final gw3 d;
    public final s76 e;
    public final gw3 f;
    public final boolean g;

    static {
        vd5 vd5Var = new vd5(yo3.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        jz5 jz5Var = iz5.a;
        h = new wj3[]{jz5Var.f(vd5Var), dr0.d(yo3.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, jz5Var), dr0.d(yo3.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, jz5Var)};
    }

    public yo3(cy5 cy5Var, fk6 fk6Var, boolean z) {
        fk6Var.getClass();
        cy5Var.getClass();
        this.a = fk6Var;
        this.b = cy5Var;
        ua3 ua3Var = (ua3) fk6Var.x;
        iw3 iw3Var = ua3Var.a;
        xo3 xo3Var = new xo3(this, 0);
        iw3Var.getClass();
        this.c = new fw3(iw3Var, xo3Var);
        xo3 xo3Var2 = new xo3(this, 1);
        iw3Var.getClass();
        this.d = new gw3(iw3Var, xo3Var2);
        ua3Var.j.getClass();
        this.e = v60.r(cy5Var);
        xo3 xo3Var3 = new xo3(this, 2);
        iw3Var.getClass();
        this.f = new gw3(iw3Var, xo3Var3);
        this.g = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final pq0 a(dy5 dy5Var) {
        zy5 gy5Var;
        vn3 vn3VarH;
        if (dy5Var instanceof ty5) {
            return to4.o(null, ((ty5) dy5Var).b);
        }
        if (dy5Var instanceof ry5) {
            Enum r6 = ((ry5) dy5Var).b;
            Class<?> enclosingClass = r6.getClass();
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            enclosingClass.getClass();
            return new zs1(by5.a(enclosingClass), vi4.e(r6.name()));
        }
        boolean z = dy5Var instanceof fy5;
        fk6 fk6Var = this.a;
        if (z) {
            fy5 fy5Var = (fy5) dy5Var;
            vi4 vi4Var = ((dy5) fy5Var).a;
            if (vi4Var == null) {
                vi4Var = gf3.b;
            }
            vi4Var.getClass();
            ArrayList arrayListA = fy5Var.a();
            if (!a51.n((bq6) qj8.n(this.d, h[1]))) {
                if4 if4VarD = af1.d(this);
                if4VarD.getClass();
                bs7 bs7VarK = to.k(vi4Var, if4VarD);
                if (bs7VarK == null || (vn3VarH = bs7VarK.getType()) == null) {
                    vn3VarH = ((ua3) fk6Var.x).o.g().h(au1.c(zt1.a0, new String[0]));
                }
                ArrayList arrayList = new ArrayList(il0.j0(arrayListA, 10));
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    pq0 pq0VarA = a((dy5) it.next());
                    if (pq0VarA == null) {
                        pq0VarA = new vq4(null);
                    }
                    arrayList.add(pq0VarA);
                }
                return new vi7(arrayList, vn3VarH);
            }
        } else {
            if (dy5Var instanceof ey5) {
                return new ad(new yo3(new cy5(((ey5) dy5Var).b), fk6Var, false));
            }
            if (dy5Var instanceof ny5) {
                Class cls = ((ny5) dy5Var).b;
                if (cls.isPrimitive()) {
                    gy5Var = new xy5(cls);
                } else if ((cls instanceof GenericArrayType) || cls.isArray()) {
                    gy5Var = new gy5(cls);
                } else {
                    gy5Var = cls instanceof WildcardType ? new cz5((WildcardType) cls) : new oy5(cls);
                }
                vn3 vn3VarU = ((t58) fk6Var.A).U(gy5Var, ak4.x(mi7.y, false, null, 7));
                if (!a51.n(vn3VarU)) {
                    vn3 vn3VarB = vn3VarU;
                    int i = 0;
                    while (gn3.z(vn3VarB)) {
                        vn3VarB = ((ei7) gl0.R0(vn3VarB.z())).b();
                        vn3VarB.getClass();
                        i++;
                    }
                    li0 li0VarA = vn3VarB.L().a();
                    if (li0VarA instanceof if4) {
                        uh0 uh0VarF = af1.f(li0VarA);
                        return uh0VarF == null ? new yh3(new vh3(vn3VarU)) : new yh3(uh0VarF, i);
                    }
                    if (li0VarA instanceof ai7) {
                        nf2 nf2VarG = uy6.a.g();
                        return new yh3(new uh0(nf2VarG.b(), nf2VarG.a.f()), 0);
                    }
                }
            }
        }
        return null;
    }

    public final dt6 e() {
        return this.e;
    }

    public final nf2 f() {
        wj3 wj3Var = h[0];
        fw3 fw3Var = this.c;
        fw3Var.getClass();
        wj3Var.getClass();
        return (nf2) fw3Var.invoke();
    }

    public final Map g() {
        return (Map) qj8.n(this.f, h[2]);
    }

    public final vn3 getType() {
        return (bq6) qj8.n(this.d, h[1]);
    }

    public final String toString() {
        return se1.c.x(this, null);
    }
}
