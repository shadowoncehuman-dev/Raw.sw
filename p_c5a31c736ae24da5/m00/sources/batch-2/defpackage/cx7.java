package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class cx7 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static final void a() {
        sx7.a.clear();
        sx7.b.clear();
        a.clear();
        b.clear();
    }

    public static Object b(Class cls) {
        String name = cls.getName();
        try {
            return Class.forName(name.concat("$$PropsSetter")).newInstance();
        } catch (ClassNotFoundException unused) {
            g12.s("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e) {
            a66.h("Unable to instantiate methods getter for ".concat(name), e);
            return null;
        } catch (InstantiationException e2) {
            a66.h("Unable to instantiate methods getter for ".concat(name), e2);
            return null;
        }
    }

    public static bx7 c(Class cls) {
        HashMap map = a;
        bx7 bx7Var = (bx7) map.get(cls);
        if (bx7Var == null) {
            bx7Var = (bx7) b(cls);
            if (bx7Var == null) {
                bx7Var = new bx7(cls);
            }
            map.put(cls, bx7Var);
        }
        return bx7Var;
    }
}
