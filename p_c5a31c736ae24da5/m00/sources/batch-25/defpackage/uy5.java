package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class uy5 extends qy5 implements aa3, la3 {
    public final cy5 a(nf2 nf2Var) {
        nf2Var.getClass();
        Member memberB = b();
        memberB.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberB).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return t78.w(declaredAnnotations, nf2Var);
        }
        return null;
    }

    public abstract Member b();

    public final vi4 c() {
        String name = b().getName();
        return name != null ? vi4.e(name) : cu6.a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:62:0x011f */
    public final ArrayList d(Type[] typeArr, Annotation[][] annotationArr, boolean z) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        zy5 gy5Var;
        zy5 xy5Var;
        String str;
        boolean z2;
        be1 be1Var;
        ArrayList arrayList2 = new ArrayList(typeArr.length);
        vo4 vo4Var = vo4.F;
        Member memberB = b();
        memberB.getClass();
        be1 be1Var2 = vo4.G;
        if (be1Var2 == null) {
            synchronized (vo4Var) {
                be1Var2 = vo4.G;
                if (be1Var2 == null) {
                    Class<?> cls = memberB.getClass();
                    try {
                        be1Var = new be1(cls.getMethod("getParameters", null), 18, by5.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
                    } catch (NoSuchMethodException unused) {
                        be1Var = new be1(null, 18, null);
                    }
                    vo4.G = be1Var;
                    be1Var2 = be1Var;
                }
            }
        }
        Method method2 = (Method) be1Var2.y;
        if (method2 == null || (method = (Method) be1Var2.z) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(memberB, null);
            objInvoke.getClass();
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, null);
                objInvoke2.getClass();
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i = 0; i < length; i++) {
            Type type = typeArr[i];
            type.getClass();
            boolean z3 = type instanceof Class;
            if (z3) {
                Class cls2 = (Class) type;
                if (cls2.isPrimitive()) {
                    xy5Var = new xy5(cls2);
                } else {
                    if (!(type instanceof GenericArrayType) || (z3 && ((Class) type).isArray())) {
                        gy5Var = new gy5(type);
                    } else {
                        gy5Var = type instanceof WildcardType ? new cz5((WildcardType) type) : new oy5(type);
                    }
                    xy5Var = gy5Var;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    gy5Var = new gy5(type);
                } else {
                    gy5Var = new gy5(type);
                }
                xy5Var = gy5Var;
            }
            if (arrayList != null) {
                str = (String) gl0.E0(i + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i + '+' + size + " (name=" + c() + " type=" + xy5Var + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (z) {
                z2 = true;
                if (i != typeArr.length - 1) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            arrayList2.add(new bz5(xy5Var, annotationArr[i], str, z2));
        }
        return arrayList2;
    }

    public final lr7 e() {
        int modifiers = b().getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return tz7.A;
        }
        if (Modifier.isPrivate(modifiers)) {
            return qz7.A;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? sb3.A : rb3.A;
        }
        return qb3.A;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof uy5) && t73.d(b(), ((uy5) obj).b());
    }

    public final Collection getAnnotations() {
        Member memberB = b();
        memberB.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberB).getDeclaredAnnotations();
        return declaredAnnotations != null ? t78.x(declaredAnnotations) : dr1.x;
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
