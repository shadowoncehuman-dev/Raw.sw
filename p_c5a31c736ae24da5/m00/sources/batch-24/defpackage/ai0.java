package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ai0 implements nh3, fh0 {
    public static final Map y;
    public final Class x;

    static {
        List listT = hl0.T(new Class[]{pj2.class, Function1.class, Function2.class, dk2.class, ek2.class, fk2.class, gk2.class, hk2.class, ik2.class, jk2.class, qj2.class, rj2.class, sj2.class, tj2.class, uj2.class, vj2.class, wj2.class, xj2.class, yj2.class, zj2.class, ak2.class, bk2.class, ck2.class});
        ArrayList arrayList = new ArrayList(il0.j0(listT, 10));
        int i = 0;
        for (Object obj : listT) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        y = x14.a0(arrayList);
    }

    public ai0(Class cls) {
        cls.getClass();
        this.x = cls;
    }

    @Override // defpackage.fh0
    public final Class a() {
        return this.x;
    }

    @Override // defpackage.nh3
    public final String e() {
        String strI;
        Class cls = this.x;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strI2 = hj7.i(cls.getName());
            return strI2 == null ? cls.getCanonicalName() : strI2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strI = hj7.i(componentType.getName())) != null) {
            strConcat = strI.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ai0) && yh7.r(this).equals(yh7.r((nh3) obj));
    }

    @Override // defpackage.nh3
    public final Collection f() {
        throw new sn3();
    }

    @Override // defpackage.ih3
    public final List getAnnotations() {
        throw null;
    }

    @Override // defpackage.nh3
    public final int hashCode() {
        return yh7.r(this).hashCode();
    }

    @Override // defpackage.nh3
    public final boolean i() {
        throw new sn3();
    }

    @Override // defpackage.nh3
    public final String j() {
        String strN;
        Class cls = this.x;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strN2 = hj7.N(cls.getName());
                return strN2 == null ? cls.getSimpleName() : strN2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strN = hj7.N(componentType.getName())) != null) {
                strConcat = strN.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return m17.G0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int iP0 = m17.p0(simpleName, '$', 0, 6);
            return iP0 == -1 ? simpleName : simpleName.substring(iP0 + 1, simpleName.length());
        }
        return m17.G0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    @Override // defpackage.nh3
    public final boolean m(Object obj) {
        Class clsR = this.x;
        clsR.getClass();
        Map map = y;
        map.getClass();
        Integer num = (Integer) map.get(clsR);
        if (num != null) {
            return yh7.z(num.intValue(), obj);
        }
        if (clsR.isPrimitive()) {
            clsR = yh7.r(iz5.a.b(clsR));
        }
        return clsR.isInstance(obj);
    }

    public final String toString() {
        return this.x.toString() + " (Kotlin reflection is not available)";
    }
}
