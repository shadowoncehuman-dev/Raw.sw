package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bp3 extends oh0 {
    public final fk6 D;
    public final my5 E;
    public final if4 F;
    public final fk6 G;
    public final z47 H;
    public final wh0 I;
    public final ze4 J;
    public final lr7 K;
    public final boolean L;
    public final mf1 M;
    public final fp3 N;
    public final zd6 O;
    public final b53 P;
    public final tp3 Q;
    public final zo3 R;
    public final gw3 S;

    static {
        zk.z0(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bp3(fk6 fk6Var, f51 f51Var, my5 my5Var, if4 if4Var) throws IllegalAccessException, InvocationTargetException {
        Boolean bool;
        Boolean bool2;
        fk6Var.getClass();
        f51Var.getClass();
        my5Var.getClass();
        ua3 ua3Var = (ua3) fk6Var.x;
        iw3 iw3Var = ua3Var.a;
        vi4 vi4VarE = my5Var.e();
        ua3Var.j.getClass();
        super(iw3Var, f51Var, vi4VarE, v60.r(my5Var));
        this.D = fk6Var;
        this.E = my5Var;
        this.F = if4Var;
        fk6 fk6VarD = ml6.d(fk6Var, this, my5Var, 4);
        this.G = fk6VarD;
        ua3 ua3Var2 = (ua3) fk6VarD.x;
        iw3 iw3Var2 = ua3Var2.a;
        ua3Var2.g.getClass();
        this.H = new z47(new ap3(this, 0));
        Class cls = my5Var.a;
        this.I = cls.isAnnotation() ? wh0.B : cls.isInterface() ? wh0.y : cls.isEnum() ? wh0.z : wh0.x;
        boolean zIsAnnotation = cls.isAnnotation();
        ze4 ze4Var = ze4.y;
        if (!zIsAnnotation && !cls.isEnum()) {
            cls.getClass();
            Method method = (Method) u53.s().y;
            if (method == null) {
                bool = null;
            } else {
                Object objInvoke = method.invoke(cls, null);
                objInvoke.getClass();
                bool = (Boolean) objInvoke;
            }
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            cls.getClass();
            Method method2 = (Method) u53.s().y;
            if (method2 == null) {
                bool2 = null;
            } else {
                Object objInvoke2 = method2.invoke(cls, null);
                objInvoke2.getClass();
                bool2 = (Boolean) objInvoke2;
            }
            boolean z = (bool2 != null ? bool2.booleanValue() : false) || Modifier.isAbstract(cls.getModifiers()) || cls.isInterface();
            boolean zIsFinal = Modifier.isFinal(cls.getModifiers());
            ze4.x.getClass();
            if (zBooleanValue) {
                ze4Var = ze4.z;
            } else if (z) {
                ze4Var = ze4.B;
            } else if (!zIsFinal) {
                ze4Var = ze4.A;
            }
        }
        this.J = ze4Var;
        int modifiers = cls.getModifiers();
        this.K = Modifier.isPublic(modifiers) ? tz7.A : Modifier.isPrivate(modifiers) ? qz7.A : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? sb3.A : rb3.A : qb3.A;
        Class<?> declaringClass = cls.getDeclaringClass();
        this.L = ((declaringClass != null ? new my5(declaringClass) : null) == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
        this.M = new mf1(this);
        fp3 fp3Var = new fp3(fk6VarD, this, my5Var, if4Var != null, null);
        this.N = fp3Var;
        ph4 ph4Var = zd6.d;
        ((ko4) ua3Var2.u).getClass();
        c1 c1Var = new c1(23, this);
        ph4Var.getClass();
        iw3Var2.getClass();
        this.O = new zd6(this, iw3Var2, c1Var);
        this.P = new b53(fp3Var);
        this.Q = new tp3(fk6VarD, my5Var, this);
        this.R = ve2.y(fk6VarD, my5Var);
        ap3 ap3Var = new ap3(this, 1);
        iw3Var2.getClass();
        this.S = new gw3(iw3Var2, ap3Var);
    }

    @Override // defpackage.z94
    public final boolean A() {
        return false;
    }

    @Override // defpackage.mi0
    public final boolean B() {
        return this.L;
    }

    @Override // defpackage.if4
    public final ja4 L() {
        return this.Q;
    }

    @Override // defpackage.g1, defpackage.if4
    public final ja4 S() {
        return this.P;
    }

    @Override // defpackage.g1, defpackage.if4
    public final ja4 d0() {
        return (fp3) super.d0();
    }

    @Override // defpackage.jc
    public final cd getAnnotations() {
        return this.R;
    }

    @Override // defpackage.if4, defpackage.z94, defpackage.k51
    public final bf1 getVisibility() {
        bf1 bf1Var = cf1.a;
        lr7 lr7Var = this.K;
        if (t73.d(lr7Var, bf1Var)) {
            Class<?> declaringClass = this.E.a.getDeclaringClass();
            if ((declaringClass != null ? new my5(declaringClass) : null) == null) {
                bf1 bf1Var2 = ka3.a;
                bf1Var2.getClass();
                return bf1Var2;
            }
        }
        return ek8.L(lr7Var);
    }

    @Override // defpackage.if4
    public final ja4 h0(bo3 bo3Var) {
        zd6 zd6Var = this.O;
        g1 g1Var = zd6Var.a;
        int i = af1.a;
        ye1.d(g1Var).getClass();
        return (fp3) ((ja4) qj8.n(zd6Var.c, zd6.e[0]));
    }

    @Override // defpackage.if4
    public final jh0 i0() {
        return null;
    }

    @Override // defpackage.if4
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.if4
    public final Collection j() {
        return (List) this.N.q.invoke();
    }

    @Override // defpackage.if4
    public final qr7 k0() {
        return null;
    }

    @Override // defpackage.z94
    public final boolean m0() {
        return false;
    }

    public final eh7 o() {
        return this.M;
    }

    @Override // defpackage.if4
    public final boolean o0() {
        return false;
    }

    @Override // defpackage.if4, defpackage.z94
    public final ze4 p() {
        return this.J;
    }

    @Override // defpackage.if4, defpackage.mi0
    public final List p0() {
        return (List) this.S.invoke();
    }

    @Override // defpackage.if4
    public final wh0 q() {
        return this.I;
    }

    @Override // defpackage.if4
    public final boolean q0() {
        return false;
    }

    @Override // defpackage.if4
    public final boolean r0() {
        return false;
    }

    @Override // defpackage.if4
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lazy Java class ");
        int i = af1.a;
        of2 of2VarG = ye1.g(this);
        of2VarG.getClass();
        sb.append(of2VarG);
        return sb.toString();
    }

    public final fp3 w0() {
        return (fp3) super.d0();
    }
}
