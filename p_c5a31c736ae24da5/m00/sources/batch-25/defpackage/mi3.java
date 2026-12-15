package defpackage;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mi3 extends mh3 implements mk2, ki3, pj2, Function1, qj2, rj2, sj2, tj2, uj2, vj2, wj2, xj2, yj2, zj2, Function2, ak2, bk2, ck2, dk2, ek2, fk2, gk2, hk2, ik2, jk2 {
    public static final /* synthetic */ wj3[] J = {iz5.a.f(new vd5(mi3.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};
    public final hi3 D;
    public final String E;
    public final Object F;
    public final gz5 G;
    public final Lazy H;
    public final Lazy I;

    public mi3(hi3 hi3Var, String str, String str2, tk2 tk2Var, Object obj) {
        this.D = hi3Var;
        this.E = str2;
        this.F = obj;
        this.G = vj8.t(tk2Var, new t4(this, str, 15, false));
        li3 li3Var = new li3(this, 0);
        fq3 fq3Var = fq3.y;
        this.H = ej2.A(fq3Var, li3Var);
        this.I = ej2.A(fq3Var, new li3(this, 1));
    }

    public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        return call(new Object[]{obj, obj2, obj3, obj4, serializable});
    }

    public final boolean equals(Object obj) {
        mi3 mi3VarB = uq7.b(obj);
        return mi3VarB != null && t73.d(this.D, mi3VarB.D) && getName().equals(mi3VarB.getName()) && t73.d(this.E, mi3VarB.E) && t73.d(this.F, mi3VarB.F);
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        return call(new Object[]{obj, obj2, obj3});
    }

    public final int getArity() {
        sb0 sb0VarO = o();
        sb0VarO.getClass();
        return sb0VarO.a().size();
    }

    public final String getName() {
        String strB = ((g51) r()).getName().b();
        strB.getClass();
        return strB;
    }

    public final int hashCode() {
        return this.E.hashCode() + ((getName().hashCode() + (this.D.hashCode() * 31)) * 31);
    }

    public final Object invoke(Object obj) {
        return call(new Object[]{obj});
    }

    public final boolean isExternal() {
        return r().isExternal();
    }

    public final boolean isInfix() {
        return r().isInfix();
    }

    public final boolean isInline() {
        return r().isInline();
    }

    public final boolean isOperator() {
        return r().isOperator();
    }

    public final boolean isSuspend() {
        return r().isSuspend();
    }

    public final sb0 o() {
        return (sb0) this.H.getValue();
    }

    public final hi3 p() {
        return this.D;
    }

    public final sb0 q() {
        return (sb0) this.I.getValue();
    }

    public final String toString() {
        se1 se1Var = oz5.a;
        return oz5.b(r());
    }

    public final boolean u() {
        return this.F != hb0.NO_RECEIVER;
    }

    public final ic0 v(Constructor constructor, tk2 tk2Var, boolean z) {
        Object obj = this.F;
        if (!z) {
            jh0 jh0Var = tk2Var instanceof jh0 ? (jh0) tk2Var : null;
            if (jh0Var != null && !cf1.e(jh0Var.getVisibility())) {
                if4 if4VarT = jh0Var.t();
                if4VarT.getClass();
                if (!a53.e(if4VarT) && !ye1.p(jh0Var.t())) {
                    List listK = jh0Var.K();
                    listK.getClass();
                    if (!listK.isEmpty()) {
                        Iterator it = listK.iterator();
                        while (it.hasNext()) {
                            vn3 type = ((bs7) it.next()).getType();
                            type.getClass();
                            if (x78.A(type)) {
                                if (u()) {
                                    return new tb0(constructor, x78.g(obj, r()), 0);
                                }
                                Class declaringClass = constructor.getDeclaringClass();
                                declaringClass.getClass();
                                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                genericParameterTypes.getClass();
                                return new ub0(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : zk.Y(genericParameterTypes, 0, genericParameterTypes.length - 1)), 0);
                            }
                        }
                    }
                }
            }
        }
        if (u()) {
            return new tb0(constructor, x78.g(obj, r()), 1);
        }
        Class declaringClass2 = constructor.getDeclaringClass();
        declaringClass2.getClass();
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        Class<?> cls = (declaringClass4 == null || Modifier.isStatic(declaringClass3.getModifiers())) ? null : declaringClass4;
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        genericParameterTypes2.getClass();
        return new ub0(constructor, declaringClass2, cls, genericParameterTypes2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042 */
    public final cc0 w(Method method, boolean z) {
        if (!u()) {
            return new hc0(6, 2, method, false);
        }
        so3 so3VarQ = r().Q();
        Object objG = this.F;
        if (so3VarQ != null) {
            vn3 type = so3VarQ.getType();
            int i = a53.a;
            li0 li0VarA = type.L().a();
            if (li0VarA != null ? a53.b(li0VarA) : false) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                Class cls = (Class) zk.e0(parameterTypes);
                if (cls == null || !cls.isInterface()) {
                    objG = x78.g(objG, r());
                }
            } else {
                objG = x78.g(objG, r());
            }
        } else {
            objG = x78.g(objG, r());
        }
        return new fc0(method, z, objG);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public final tk2 r() {
        wj3 wj3Var = J[0];
        Object objInvoke = this.G.invoke();
        objInvoke.getClass();
        return (tk2) objInvoke;
    }

    public final Object invoke() {
        return call(new Object[0]);
    }

    public final Object invoke(Object obj, Object obj2) {
        return call(new Object[]{obj, obj2});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public mi3(hi3 hi3Var, tk2 tk2Var) {
        tk2Var.getClass();
        String strB = ((g51) tk2Var).getName().b();
        strB.getClass();
        this(hi3Var, strB, t76.c(tk2Var).c(), tk2Var, hb0.NO_RECEIVER);
    }
}
