package defpackage;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.yoga.YogaValue;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sx7 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static rx7 a(ls5 ls5Var, Method method, Class cls) {
        if (cls.equals(Dynamic.class)) {
            return new lx7(ls5Var, "mixed", method, 5);
        }
        if (cls.equals(Boolean.TYPE)) {
            return new mx7(ls5Var, method, ls5Var.defaultBoolean());
        }
        if (cls.equals(Integer.TYPE)) {
            return "Color".equals(ls5Var.customType()) ? new nx7(ls5Var, method, ls5Var.defaultInt(), 0) : new nx7(ls5Var, method, ls5Var.defaultInt(), 1);
        }
        if (cls.equals(Float.TYPE)) {
            return new qx7(ls5Var, method, ls5Var.defaultFloat());
        }
        if (cls.equals(Double.TYPE)) {
            return new px7(ls5Var, method, ls5Var.defaultDouble());
        }
        if (cls.equals(String.class)) {
            return new lx7(ls5Var, "String", method, 7);
        }
        if (cls.equals(Boolean.class)) {
            return new lx7(ls5Var, "boolean", method, 1);
        }
        if (cls.equals(Float.class)) {
            return new lx7(ls5Var, "number", method, 3);
        }
        if (cls.equals(Integer.class)) {
            return "Color".equals(ls5Var.customType()) ? new lx7(ls5Var, "mixed", method, 2) : new lx7(ls5Var, "number", method, 4);
        }
        if (cls.equals(ReadableArray.class)) {
            return new lx7(ls5Var, "Array", method, 0);
        }
        if (cls.equals(ReadableMap.class)) {
            return new lx7(ls5Var, "Map", method, 6);
        }
        if (cls.equals(YogaValue.class)) {
            return new ox7(ls5Var, "mixed", method);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    public static void b(ms5 ms5Var, Method method, Class cls, HashMap map) {
        String[] strArrNames = ms5Var.names();
        if (cls.equals(Dynamic.class)) {
            int length = strArrNames.length;
            for (int i = 0; i < length; i++) {
                map.put(strArrNames[i], new lx7(ms5Var, "mixed", method, i, 5));
            }
            return;
        }
        String str = "Color";
        if (cls.equals(Integer.TYPE)) {
            int length2 = strArrNames.length;
            for (int i2 = 0; i2 < length2; i2++) {
                map.put(strArrNames[i2], "Color".equals(ms5Var.customType()) ? new nx7(ms5Var, method, i2, ms5Var.defaultInt(), 0) : new nx7(ms5Var, method, i2, ms5Var.defaultInt(), 1));
            }
            return;
        }
        if (cls.equals(Float.TYPE)) {
            int length3 = strArrNames.length;
            for (int i3 = 0; i3 < length3; i3++) {
                map.put(strArrNames[i3], new qx7(ms5Var, method, i3, ms5Var.defaultFloat()));
            }
            return;
        }
        if (cls.equals(Double.TYPE)) {
            int length4 = strArrNames.length;
            for (int i4 = 0; i4 < length4; i4++) {
                map.put(strArrNames[i4], new px7(ms5Var, method, i4, ms5Var.defaultDouble()));
            }
            return;
        }
        if (cls.equals(Integer.class)) {
            int length5 = strArrNames.length;
            int i5 = 0;
            while (i5 < length5) {
                map.put(strArrNames[i5], str.equals(ms5Var.customType()) ? new lx7(ms5Var, "mixed", method, i5, 2) : new lx7(ms5Var, "number", method, i5, 4));
                i5++;
                str = str;
            }
            return;
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    public static final Map c(Class cls) {
        Map mapC;
        cls.getClass();
        a3 a3VarP = ua1.p(cls.getInterfaces());
        do {
            boolean zHasNext = a3VarP.hasNext();
            mapC = b;
            if (!zHasNext) {
                HashMap map = a;
                Map map2 = (Map) map.get(cls);
                if (map2 != null) {
                    return map2;
                }
                Class superclass = cls.getSuperclass();
                if (superclass == null) {
                    superclass = null;
                }
                if (superclass != null) {
                    mapC = c(superclass);
                }
                HashMap map3 = new HashMap(mapC);
                a3 a3VarP2 = ua1.p(cls.getDeclaredMethods());
                while (a3VarP2.hasNext()) {
                    Method method = (Method) a3VarP2.next();
                    ls5 ls5Var = (ls5) method.getAnnotation(ls5.class);
                    if (ls5Var != null) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length != 1) {
                            of7.n(pa3.l("Wrong number of args for prop setter: ", cls.getName(), "#", method.getName()));
                            return null;
                        }
                        String strName = ls5Var.name();
                        Class<?> cls2 = parameterTypes[0];
                        cls2.getClass();
                        map3.put(strName, a(ls5Var, method, cls2));
                    }
                    ms5 ms5Var = (ms5) method.getAnnotation(ms5.class);
                    if (ms5Var != null) {
                        Class<?>[] parameterTypes2 = method.getParameterTypes();
                        if (parameterTypes2.length != 2) {
                            of7.n(pa3.l("Wrong number of args for group prop setter: ", cls.getName(), "#", method.getName()));
                            return null;
                        }
                        if (!t73.d(parameterTypes2[0], Integer.TYPE)) {
                            of7.n(pa3.l("Second argument should be property index: ", cls.getName(), "#", method.getName()));
                            return null;
                        }
                        Class<?> cls3 = parameterTypes2[1];
                        cls3.getClass();
                        b(ms5Var, method, cls3, map3);
                    }
                }
                map.put(cls, map3);
                return map3;
            }
        } while (!t73.d((Class) a3VarP.next(), kt5.class));
        return mapC;
    }

    public static final Map d(Class cls) {
        if (cls.equals(ViewManager.class)) {
            return b;
        }
        HashMap map = a;
        Map map2 = (Map) map.get(cls);
        if (map2 != null) {
            return map2;
        }
        Class superclass = cls.getSuperclass();
        superclass.getClass();
        HashMap map3 = new HashMap(d(superclass));
        a3 a3VarP = ua1.p(cls.getDeclaredMethods());
        while (a3VarP.hasNext()) {
            Method method = (Method) a3VarP.next();
            ls5 ls5Var = (ls5) method.getAnnotation(ls5.class);
            if (ls5Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    of7.n(pa3.l("Wrong number of args for prop setter: ", cls.getName(), "#", method.getName()));
                    return null;
                }
                if (!View.class.isAssignableFrom(parameterTypes[0])) {
                    of7.n(pa3.l("First param should be a view subclass to be updated: ", cls.getName(), "#", method.getName()));
                    return null;
                }
                String strName = ls5Var.name();
                Class<?> cls2 = parameterTypes[1];
                cls2.getClass();
                map3.put(strName, a(ls5Var, method, cls2));
            }
            ms5 ms5Var = (ms5) method.getAnnotation(ms5.class);
            if (ms5Var != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 3) {
                    of7.n(pa3.l("Wrong number of args for group prop setter: ", cls.getName(), "#", method.getName()));
                    return null;
                }
                if (!View.class.isAssignableFrom(parameterTypes2[0])) {
                    of7.n(pa3.l("First param should be a view subclass to be updated: ", cls.getName(), "#", method.getName()));
                    return null;
                }
                if (!t73.d(parameterTypes2[1], Integer.TYPE)) {
                    of7.n(pa3.l("Second argument should be property index: ", cls.getName(), "#", method.getName()));
                    return null;
                }
                Class<?> cls3 = parameterTypes2[2];
                cls3.getClass();
                b(ms5Var, method, cls3, map3);
            }
        }
        map.put(cls, map3);
        return map3;
    }
}
