package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class hi3 implements fh0 {
    public static final wz5 x = new wz5("<v#(\\d+)>");

    public static void g(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        boolean zD = t73.d(gl0.K0(arrayList2), DefaultConstructorMarker.class);
        List listSubList = arrayList2;
        if (zD) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(listSubList);
        int size = (listSubList.size() + 31) / 32;
        for (int i = 0; i < size; i++) {
            Class cls = Integer.TYPE;
            cls.getClass();
            arrayList.add(cls);
        }
        arrayList.add(z ? DefaultConstructorMarker.class : Object.class);
    }

    public static Method v(Class cls, String str, Class[] clsArr, Class cls2, boolean z) {
        Method methodV;
        if (z) {
            clsArr[0] = cls;
        }
        Method methodY = y(cls, str, clsArr, cls2);
        if (methodY != null) {
            return methodY;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodV = v(superclass, str, clsArr, cls2, z)) != null) {
            return methodV;
        }
        a3 a3VarP = ua1.p(cls.getInterfaces());
        while (true) {
            Class<?> cls3 = null;
            if (!a3VarP.hasNext()) {
                return null;
            }
            Class cls4 = (Class) a3VarP.next();
            cls4.getClass();
            Method methodV2 = v(cls4, str, clsArr, cls2, z);
            if (methodV2 != null) {
                return methodV2;
            }
            if (z) {
                try {
                    cls3 = Class.forName(cls4.getName().concat("$DefaultImpls"), false, by5.d(cls4));
                } catch (ClassNotFoundException unused) {
                }
                if (cls3 != null) {
                    clsArr[0] = cls4;
                    Method methodY2 = y(cls3, str, clsArr, cls2);
                    if (methodY2 != null) {
                        return methodY2;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static Method y(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (t73.d(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            declaredMethods.getClass();
            for (Method method : declaredMethods) {
                if (t73.d(method.getName(), str) && t73.d(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final Method n(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(a());
        }
        d68 d68VarW = w(str2, true);
        g(arrayList, (ArrayList) d68VarW.y, false);
        Class clsT = t();
        String strConcat = str.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) d68VarW.z;
        cls.getClass();
        return v(clsT, strConcat, clsArr, cls, z);
    }

    public final Method o(String str, String str2) {
        Method methodV;
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        d68 d68VarW = w(str2, true);
        Class[] clsArr = (Class[]) ((ArrayList) d68VarW.y).toArray(new Class[0]);
        Class cls = (Class) d68VarW.z;
        cls.getClass();
        Method methodV2 = v(t(), str, clsArr, cls, false);
        if (methodV2 != null) {
            return methodV2;
        }
        if (!t().isInterface() || (methodV = v(Object.class, str, clsArr, cls, false)) == null) {
            return null;
        }
        return methodV;
    }

    public abstract Collection p();

    public abstract Collection q(vi4 vi4Var);

    public abstract rd5 r(int i);

    /* JADX WARN: Code duplicated, block: B:19:0x0053 */
    public final List s(ja4 ja4Var, fi3 fi3Var) {
        mh3 mh3Var;
        ja4Var.getClass();
        gi3 gi3Var = new gi3(this);
        Collection<f51> collectionN = l70.n(ja4Var, null, 3);
        ArrayList arrayList = new ArrayList();
        for (f51 f51Var : collectionN) {
            if (f51Var instanceof fb0) {
                fb0 fb0Var = (fb0) f51Var;
                if (t73.d(fb0Var.getVisibility(), cf1.h)) {
                    mh3Var = null;
                } else if ((fb0Var.k() != 2) == (fi3Var == fi3.x)) {
                    mh3Var = (mh3) f51Var.H(gi3Var, Unit.INSTANCE);
                } else {
                    mh3Var = null;
                }
            } else {
                mh3Var = null;
            }
            if (mh3Var != null) {
                arrayList.add(mh3Var);
            }
        }
        return gl0.b1(arrayList);
    }

    public Class t() {
        Class clsA = a();
        List list = by5.a;
        clsA.getClass();
        Class cls = (Class) by5.c.get(clsA);
        return cls == null ? a() : cls;
    }

    public abstract Collection u(vi4 vi4Var);

    public final d68 w(String str, boolean z) {
        int iP0;
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (str.charAt(i) != ')') {
            int i2 = i;
            while (str.charAt(i2) == '[') {
                i2++;
            }
            char cCharAt = str.charAt(i2);
            if (m17.k0("VZCBSIFJD", cCharAt)) {
                iP0 = i2 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new rn3("Unknown type prefix in the method signature: ".concat(str));
                }
                iP0 = m17.p0(str, ';', i, 4) + 1;
            }
            arrayList.add(x(i, iP0, str));
            i = iP0;
        }
        return new d68(arrayList, 18, z ? x(i + 1, str.length(), str) : null);
    }

    public final Class x(int i, int i2, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = by5.d(a());
            String strReplace = str.substring(i + 1, i2 - 1).replace('/', '.');
            strReplace.getClass();
            Class<?> clsLoadClass = classLoaderD.loadClass(strReplace);
            clsLoadClass.getClass();
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class cls = Void.TYPE;
            cls.getClass();
            return cls;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            Class clsX = x(i + 1, i2, str);
            nf2 nf2Var = uq7.a;
            clsX.getClass();
            return Array.newInstance((Class<?>) clsX, 0).getClass();
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new rn3("Unknown type prefix in the method signature: ".concat(str));
        }
    }
}
