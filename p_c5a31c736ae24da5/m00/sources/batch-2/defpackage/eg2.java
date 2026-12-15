package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eg2 {
    public static final np6 b = new np6(0);
    public final /* synthetic */ kg2 a;

    public eg2(kg2 kg2Var) {
        this.a = kg2Var;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        np6 np6Var = b;
        np6 np6Var2 = (np6) np6Var.get(classLoader);
        if (np6Var2 == null) {
            np6Var2 = new np6(0);
            np6Var.put(classLoader, np6Var2);
        }
        Class cls = (Class) np6Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        np6Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new tf2(dr0.j("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new tf2(dr0.j("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final uf2 a(String str) {
        try {
            return (uf2) c(this.a.w.I.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new tf2(dr0.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new tf2(dr0.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new tf2(dr0.j("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new tf2(dr0.j("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
