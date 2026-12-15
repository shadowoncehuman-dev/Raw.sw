package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uz5 extends sz5 {
    public static final HashMap e;
    public final Constructor b;
    public final Object[] c;
    public final HashMap d;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        e = map;
    }

    public uz5(Class cls, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.d = new HashMap();
        vl8 vl8Var = nz5.a;
        Constructor constructorL = vl8Var.l(cls);
        this.b = constructorL;
        nz5.e(constructorL);
        String[] strArrV = vl8Var.v(cls);
        for (int i = 0; i < strArrV.length; i++) {
            this.d.put(strArrV[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.b.getParameterTypes();
        this.c = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.c[i2] = e.get(parameterTypes[i2]);
        }
    }

    public final Object c() {
        return (Object[]) this.c.clone();
    }

    public final Object d(Object obj) {
        Throwable e2;
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e3) {
            vl8 vl8Var = nz5.a;
            a66.h("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
            return null;
        } catch (IllegalArgumentException e4) {
            e2 = e4;
            throw new RuntimeException("Failed to invoke constructor '" + nz5.b(constructor) + "' with args " + Arrays.toString(objArr), e2);
        } catch (InstantiationException e5) {
            e2 = e5;
            throw new RuntimeException("Failed to invoke constructor '" + nz5.b(constructor) + "' with args " + Arrays.toString(objArr), e2);
        } catch (InvocationTargetException e6) {
            a66.h("Failed to invoke constructor '" + nz5.b(constructor) + "' with args " + Arrays.toString(objArr), e6.getCause());
            return null;
        }
    }

    public final void e(Object obj, re3 re3Var, rz5 rz5Var) {
        Object[] objArr = (Object[]) obj;
        String str = rz5Var.c;
        Integer num = (Integer) this.d.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + nz5.b(this.b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int iIntValue = num.intValue();
        Object objA = rz5Var.h.a(re3Var);
        if (objA != null || !rz5Var.k) {
            objArr[iIntValue] = objA;
        } else {
            StringBuilder sbN = bv0.n("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            sbN.append(re3Var.q(false));
            throw new ke3(sbN.toString());
        }
    }
}
