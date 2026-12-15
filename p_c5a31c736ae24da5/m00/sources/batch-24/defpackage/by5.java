package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class by5 {
    public static final List a;
    public static final Map b;
    public static final Map c;
    public static final Map d;

    static {
        jz5 jz5Var = iz5.a;
        int i = 0;
        List<nh3> listT = hl0.T(new nh3[]{jz5Var.b(Boolean.TYPE), jz5Var.b(Byte.TYPE), jz5Var.b(Character.TYPE), jz5Var.b(Double.TYPE), jz5Var.b(Float.TYPE), jz5Var.b(Integer.TYPE), jz5Var.b(Long.TYPE), jz5Var.b(Short.TYPE)});
        a = listT;
        ArrayList arrayList = new ArrayList(il0.j0(listT, 10));
        for (nh3 nh3Var : listT) {
            arrayList.add(new Pair(yh7.r(nh3Var), yh7.s(nh3Var)));
        }
        b = x14.a0(arrayList);
        List<nh3> list = a;
        ArrayList arrayList2 = new ArrayList(il0.j0(list, 10));
        for (nh3 nh3Var2 : list) {
            arrayList2.add(new Pair(yh7.s(nh3Var2), yh7.r(nh3Var2)));
        }
        c = x14.a0(arrayList2);
        List listT2 = hl0.T(new Class[]{pj2.class, Function1.class, Function2.class, dk2.class, ek2.class, fk2.class, gk2.class, hk2.class, ik2.class, jk2.class, qj2.class, rj2.class, sj2.class, tj2.class, uj2.class, vj2.class, wj2.class, xj2.class, yj2.class, zj2.class, ak2.class, bk2.class, ck2.class});
        ArrayList arrayList3 = new ArrayList(il0.j0(listT2, 10));
        for (Object obj : listT2) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        d = x14.a0(arrayList3);
    }

    public static final uh0 a(Class cls) {
        cls.getClass();
        if (cls.isPrimitive()) {
            p70.s(pa3.i("Can't compute ClassId for primitive type: ", cls));
            return null;
        }
        if (cls.isArray()) {
            p70.s(pa3.i("Can't compute ClassId for array type: ", cls));
            return null;
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            nf2 nf2Var = new nf2(cls.getName());
            return new uh0(nf2Var.b(), oc8.E(nf2Var.a.f()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return a(declaringClass).d(vi4.e(cls.getSimpleName()));
        }
        nf2 nf2Var2 = new nf2(cls.getName());
        return new uh0(nf2Var2.b(), nf2Var2.a.f());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String b(Class cls) {
        cls.getClass();
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String strReplace = cls.getName().replace('.', '/');
                strReplace.getClass();
                return strReplace;
            }
            StringBuilder sb = new StringBuilder("L");
            String strReplace2 = cls.getName().replace('.', '/');
            strReplace2.getClass();
            sb.append(strReplace2);
            sb.append(';');
            return sb.toString();
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        p70.s(pa3.i("Unsupported primitive type: ", cls));
        return null;
    }

    public static final List c(Type type) {
        type.getClass();
        if (!(type instanceof ParameterizedType)) {
            return dr1.x;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return ij6.W(new b82(ij6.T(type, di3.M), di3.N, nj6.x));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        return zk.x0(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        cls.getClass();
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        systemClassLoader.getClass();
        return systemClassLoader;
    }
}
