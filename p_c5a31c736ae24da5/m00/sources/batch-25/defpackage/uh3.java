package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uh3 extends hi3 implements nh3, ai3, jk3 {
    public static final HashSet A;
    public final Class y;
    public final Lazy z;

    static {
        LinkedHashSet linkedHashSet = bu6.a;
        HashSet hashSet = new HashSet();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            hashSet.add(((uh0) it.next()).a().a.toString());
        }
        A = hashSet;
    }

    public uh3(Class cls) {
        cls.getClass();
        this.y = cls;
        this.z = ej2.A(fq3.y, new oh3(this, 0));
    }

    public static qh0 z(uh0 uh0Var, r76 r76Var) {
        df1 df1Var = r76Var.a;
        fr1 fr1Var = new fr1((nf4) df1Var.b, uh0Var.a, 0);
        vi4 vi4VarF = uh0Var.f();
        List listS = hl0.S(((nf4) df1Var.b).g().k("Any").Z());
        iw3 iw3Var = (iw3) df1Var.a;
        qh0 qh0Var = new qh0(fr1Var, vi4VarF, ze4.y, wh0.x, listS, iw3Var);
        qh0Var.w0(new th3(iw3Var, qh0Var), ir1.x, null);
        return qh0Var;
    }

    public final uh0 A() {
        db5 db5VarC;
        uh0 uh0Var = t76.a;
        Class cls = this.y;
        cls.getClass();
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            componentType.getClass();
            db5VarC = componentType.isPrimitive() ? jg3.b(componentType.getSimpleName()).c() : null;
            if (db5VarC != null) {
                return new uh0(vy6.l, db5VarC.y);
            }
            nf2 nf2VarG = uy6.g.g();
            return new uh0(nf2VarG.b(), nf2VarG.a.f());
        }
        if (cls.equals(Void.TYPE)) {
            return t76.a;
        }
        db5VarC = cls.isPrimitive() ? jg3.b(cls.getSimpleName()).c() : null;
        if (db5VarC != null) {
            return new uh0(vy6.l, db5VarC.x);
        }
        uh0 uh0VarA = by5.a(cls);
        if (!uh0VarA.c) {
            String str = gb3.a;
            uh0 uh0VarF = gb3.f(uh0VarA.a());
            if (uh0VarF != null) {
                return uh0VarF;
            }
        }
        return uh0VarA;
    }

    /* JADX INFO: renamed from: B, reason: from bridge method before code generation */
    public final if4 d() {
        return ((rh3) this.z.getValue()).b();
    }

    public final Class a() {
        return this.y;
    }

    public final String e() {
        gz5 gz5Var = ((rh3) this.z.getValue()).f;
        wj3 wj3Var = rh3.o[3];
        return (String) gz5Var.invoke();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof uh3) && yh7.r(this).equals(yh7.r((nh3) obj));
    }

    public final Collection f() {
        gz5 gz5Var = ((rh3) this.z.getValue()).g;
        wj3 wj3Var = rh3.o[4];
        Object objInvoke = gz5Var.invoke();
        objInvoke.getClass();
        return (Collection) objInvoke;
    }

    public final List getAnnotations() {
        throw null;
    }

    public final int hashCode() {
        return yh7.r(this).hashCode();
    }

    public final boolean i() {
        jm3 jm3Var = (jm3) ((rh3) this.z.getValue()).c.getValue();
        if (jm3Var != null) {
            s58 s58Var = xn.c;
            wj3 wj3Var = xn.a[14];
            s58Var.getClass();
            wj3Var.getClass();
            a5 a5Var = (a5) s58Var.z;
            if (((((Number) ((ji4) s58Var.y).get(jm3Var)).intValue() >>> a5Var.a) & ((1 << a5Var.b) - 1)) == a5Var.c) {
                return true;
            }
        }
        return false;
    }

    public final String j() {
        gz5 gz5Var = ((rh3) this.z.getValue()).e;
        wj3 wj3Var = rh3.o[2];
        return (String) gz5Var.invoke();
    }

    public final boolean m(Object obj) {
        List list = by5.a;
        Class cls = this.y;
        cls.getClass();
        Integer num = (Integer) by5.d.get(cls);
        if (num != null) {
            return yh7.z(num.intValue(), obj);
        }
        Class cls2 = (Class) by5.c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    public final Collection p() {
        if4 if4VarD = d();
        if (if4VarD.q() == wh0.y || if4VarD.q() == wh0.C) {
            return dr1.x;
        }
        Collection collectionJ = if4VarD.j();
        collectionJ.getClass();
        return collectionJ;
    }

    public final Collection q(vi4 vi4Var) {
        ja4 ja4VarI = d().Z().I();
        qo4 qo4Var = qo4.y;
        Collection collectionA = ja4VarI.a(vi4Var, qo4Var);
        ja4 ja4VarL = d().L();
        ja4VarL.getClass();
        return gl0.N0(collectionA, ja4VarL.a(vi4Var, qo4Var));
    }

    public final rd5 r(int i) {
        Class<?> declaringClass;
        Class cls = this.y;
        if (cls.getSimpleName().equals("DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((uh3) iz5.a.b(declaringClass)).r(i);
        }
        if4 if4VarD = d();
        nf1 nf1Var = if4VarD instanceof nf1 ? (nf1) if4VarD : null;
        if (nf1Var != null) {
            ke5 ke5Var = nf1Var.B;
            wl2 wl2Var = ah3.j;
            wl2Var.getClass();
            if5 if5Var = (if5) x78.p(ke5Var, wl2Var, i);
            if (if5Var != null) {
                yh yhVar = nf1Var.I;
                return (rd5) uq7.f(this.y, if5Var, (wi4) yhVar.b, (ki7) yhVar.d, nf1Var.C, zy1.F);
            }
        }
        return null;
    }

    public final String toString() {
        uh0 uh0VarA = A();
        nf2 nf2Var = uh0VarA.a;
        return "class ".concat((nf2Var.a.c() ? "" : d37.k(new StringBuilder(), nf2Var.a.a, '.')).concat(u17.e0(uh0VarA.b.a.a, '.', '$')));
    }

    public final Collection u(vi4 vi4Var) {
        ja4 ja4VarI = d().Z().I();
        qo4 qo4Var = qo4.y;
        Collection collectionF = ja4VarI.f(vi4Var, qo4Var);
        ja4 ja4VarL = d().L();
        ja4VarL.getClass();
        return gl0.N0(collectionF, ja4VarL.f(vi4Var, qo4Var));
    }
}
