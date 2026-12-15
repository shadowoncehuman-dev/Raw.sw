package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ii0 {
    public static final ii0 c = new ii0();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, hi0 hi0Var, uq3 uq3Var, Class cls) {
        uq3 uq3Var2 = (uq3) map.get(hi0Var);
        if (uq3Var2 == null || uq3Var == uq3Var2) {
            if (uq3Var2 == null) {
                map.put(hi0Var, uq3Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + hi0Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + uq3Var2 + ", new value " + uq3Var);
    }

    public final gi0 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            gi0 gi0VarA = (gi0) map2.get(superclass);
            if (gi0VarA == null) {
                gi0VarA = a(superclass, null);
            }
            map.putAll(gi0VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            gi0 gi0VarA2 = (gi0) map2.get(cls2);
            if (gi0VarA2 == null) {
                gi0VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : gi0VarA2.b.entrySet()) {
                b(map, (hi0) entry.getKey(), (uq3) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            dx4 dx4Var = (dx4) method.getAnnotation(dx4.class);
            if (dx4Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!gr3.class.isAssignableFrom(parameterTypes[0])) {
                        p70.s("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                uq3 uq3VarValue = dx4Var.value();
                if (parameterTypes.length > 1) {
                    if (!uq3.class.isAssignableFrom(parameterTypes[1])) {
                        p70.s("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (uq3VarValue != uq3.ON_ANY) {
                        p70.s("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    p70.s("cannot have more than 2 params");
                    return null;
                }
                b(map, new hi0(method, i), uq3VarValue, cls);
                z = true;
            }
        }
        gi0 gi0Var = new gi0(map);
        map2.put(cls, gi0Var);
        this.b.put(cls, Boolean.valueOf(z));
        return gi0Var;
    }
}
