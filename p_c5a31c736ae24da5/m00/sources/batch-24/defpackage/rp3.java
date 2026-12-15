package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class rp3 extends ka4 {
    public static final /* synthetic */ wj3[] m;
    public final fk6 b;
    public final rp3 c;
    public final bw3 d;
    public final gw3 e;
    public final dw3 f;
    public final t52 g;
    public final dw3 h;
    public final gw3 i;
    public final gw3 j;
    public final gw3 k;
    public final dw3 l;

    static {
        vd5 vd5Var = new vd5(rp3.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        jz5 jz5Var = iz5.a;
        m = new wj3[]{jz5Var.f(vd5Var), dr0.d(rp3.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, jz5Var), dr0.d(rp3.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, jz5Var)};
    }

    public rp3(fk6 fk6Var, fp3 fp3Var) {
        fk6Var.getClass();
        this.b = fk6Var;
        this.c = fp3Var;
        iw3 iw3Var = ((ua3) fk6Var.x).a;
        op3 op3Var = new op3(this, 0);
        iw3Var.getClass();
        this.d = new bw3(iw3Var, op3Var);
        op3 op3Var2 = new op3(this, 1);
        iw3Var.getClass();
        this.e = new gw3(iw3Var, op3Var2);
        this.f = iw3Var.b(new pp3(this, 0));
        this.g = iw3Var.c(new pp3(this, 1));
        this.h = iw3Var.b(new pp3(this, 2));
        op3 op3Var3 = new op3(this, 2);
        iw3Var.getClass();
        this.i = new gw3(iw3Var, op3Var3);
        op3 op3Var4 = new op3(this, 3);
        iw3Var.getClass();
        this.j = new gw3(iw3Var, op3Var4);
        op3 op3Var5 = new op3(this, 4);
        iw3Var.getClass();
        this.k = new gw3(iw3Var, op3Var5);
        this.l = iw3Var.b(new pp3(this, 3));
    }

    public static vn3 l(vy5 vy5Var, fk6 fk6Var) {
        vy5Var.getClass();
        Class<?> declaringClass = ((Method) vy5Var.b()).getDeclaringClass();
        declaringClass.getClass();
        return ((t58) fk6Var.A).U(vy5Var.f(), ak4.x(mi7.y, declaringClass.isAnnotation(), null, 6));
    }

    public static b40 u(fk6 fk6Var, vk2 vk2Var, List list) {
        Pair pair;
        vi4 vi4Var;
        vi4 vi4VarE;
        t58 t58Var = (t58) fk6Var.A;
        ua3 ua3Var = (ua3) fk6Var.x;
        nf4 nf4Var = ua3Var.o;
        bl blVarG1 = gl0.g1(list);
        ArrayList arrayList = new ArrayList(il0.j0(blVarG1, 10));
        Iterator it = blVarG1.iterator();
        boolean z = false;
        while (true) {
            hn1 hn1Var = (hn1) it;
            if (!hn1Var.y.hasNext()) {
                return new b40(gl0.b1(arrayList), z, 5);
            }
            o43 o43Var = (o43) hn1Var.next();
            int i = o43Var.a;
            bz5 bz5Var = (bz5) o43Var.b;
            zo3 zo3VarY = ve2.y(fk6Var, bz5Var);
            ib3 ib3VarX = ak4.x(mi7.y, false, null, 7);
            boolean z2 = bz5Var.d;
            zy5 zy5Var = bz5Var.a;
            if (z2) {
                gy5 gy5Var = zy5Var instanceof gy5 ? (gy5) zy5Var : null;
                if (gy5Var == null) {
                    q80.h(bz5Var, "Vararg parameter should be an array: ");
                    return null;
                }
                ln7 ln7VarT = t58Var.T(gy5Var, ib3VarX, true);
                pair = new Pair(ln7VarT, nf4Var.g().f(ln7VarT));
            } else {
                pair = new Pair(t58Var.U(zy5Var, ib3VarX), null);
            }
            vn3 vn3Var = (vn3) pair.x;
            vn3 vn3Var2 = (vn3) pair.y;
            if (t73.d(vk2Var.getName().b(), "equals") && list.size() == 1 && nf4Var.g().p().equals(vn3Var)) {
                vi4VarE = vi4.e("other");
            } else {
                String str = bz5Var.c;
                vi4 vi4VarD = str != null ? vi4.d(str) : null;
                if (vi4VarD == null) {
                    z = true;
                }
                if (vi4VarD == null) {
                    vi4VarE = vi4.e("p" + i);
                } else {
                    vi4Var = vi4VarD;
                }
                ua3Var.j.getClass();
                arrayList.add(new bs7(vk2Var, null, i, zo3VarY, vi4Var, vn3Var, false, false, false, vn3Var2, v60.r(bz5Var)));
            }
            vi4Var = vi4VarE;
            ua3Var.j.getClass();
            arrayList.add(new bs7(vk2Var, null, i, zo3VarY, vi4Var, vn3Var, false, false, false, vn3Var2, v60.r(bz5Var)));
        }
    }

    @Override // defpackage.ka4, defpackage.ja4
    public Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        return !b().contains(vi4Var) ? dr1.x : (Collection) this.h.invoke(vi4Var);
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Set b() {
        return (Set) qj8.n(this.i, m[0]);
    }

    @Override // defpackage.ka4, defpackage.ja4
    public Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return (Collection) this.d.invoke();
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Set d() {
        return (Set) qj8.n(this.k, m[2]);
    }

    @Override // defpackage.ka4, defpackage.ja4
    public Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return !g().contains(vi4Var) ? dr1.x : (Collection) this.l.invoke(vi4Var);
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Set g() {
        return (Set) qj8.n(this.j, m[1]);
    }

    public abstract Set h(pe1 pe1Var, Function1 function1);

    public abstract Set i(pe1 pe1Var, di3 di3Var);

    public void j(vi4 vi4Var, ArrayList arrayList) {
        vi4Var.getClass();
    }

    public abstract m51 k();

    public abstract void m(LinkedHashSet linkedHashSet, vi4 vi4Var);

    public abstract void n(vi4 vi4Var, ArrayList arrayList);

    public abstract Set o(pe1 pe1Var);

    public abstract so3 p();

    public abstract f51 q();

    public boolean r(qa3 qa3Var) {
        return true;
    }

    public abstract qp3 s(vy5 vy5Var, ArrayList arrayList, vn3 vn3Var, List list);

    public final qa3 t(vy5 vy5Var) {
        ze4 ze4Var;
        vy5Var.getClass();
        fk6 fk6Var = this.b;
        zo3 zo3VarY = ve2.y(fk6Var, vy5Var);
        f51 f51VarQ = q();
        vi4 vi4VarC = vy5Var.c();
        ((ua3) fk6Var.x).j.getClass();
        qa3 qa3VarY1 = qa3.y1(f51VarQ, zo3VarY, vi4VarC, v60.r(vy5Var), ((m51) this.e.invoke()).b(vy5Var.c()) != null && ((ArrayList) vy5Var.g()).isEmpty());
        fk6Var.getClass();
        fk6 fk6Var2 = new fk6((ua3) fk6Var.x, new wd7(fk6Var, qa3VarY1, vy5Var, 0), (Lazy) fk6Var.z);
        ArrayList typeParameters = vy5Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(il0.j0(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            ai7 ai7VarE = ((ci7) fk6Var2.y).e((az5) it.next());
            ai7VarE.getClass();
            arrayList.add(ai7VarE);
        }
        b40 b40VarU = u(fk6Var2, qa3VarY1, vy5Var.g());
        qp3 qp3VarS = s(vy5Var, arrayList, l(vy5Var, fk6Var2), (List) b40VarU.z);
        List list = qp3VarS.d;
        so3 so3VarP = p();
        ArrayList arrayList2 = qp3VarS.c;
        List list2 = qp3VarS.b;
        vn3 vn3Var = qp3VarS.a;
        boolean zIsAbstract = Modifier.isAbstract(((Method) vy5Var.b()).getModifiers());
        boolean zIsFinal = Modifier.isFinal(((Method) vy5Var.b()).getModifiers());
        ze4.x.getClass();
        if (zIsAbstract) {
            ze4Var = ze4.B;
        } else {
            ze4Var = !zIsFinal ? ze4.A : ze4.y;
        }
        qa3VarY1.x1(null, so3VarP, dr1.x, arrayList2, list2, vn3Var, ze4Var, ek8.L(vy5Var.e()), er1.x);
        qa3VarY1.z1(false, b40VarU.y);
        if (list.isEmpty()) {
            return qa3VarY1;
        }
        ((ua3) fk6Var2.x).e.getClass();
        c82.r("Should not be called");
        return null;
    }

    public String toString() {
        return "Lazy scope for " + q();
    }
}
