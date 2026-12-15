package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class iz5 {
    public static final jz5 a;

    static {
        jz5 jz5Var = null;
        try {
            jz5Var = (jz5) kz5.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (jz5Var == null) {
            jz5Var = new jz5();
        }
        a = jz5Var;
    }

    public static nh3 a(Class cls) {
        return a.b(cls);
    }

    public static fk3 b(Class cls) {
        jz5 jz5Var = a;
        return jz5Var.j(jz5Var.b(cls), Collections.EMPTY_LIST, true);
    }

    public static fk3 c(Class cls, lk3 lk3Var, lk3 lk3Var2) {
        jz5 jz5Var = a;
        return jz5Var.j(jz5Var.b(cls), Arrays.asList(lk3Var, lk3Var2), true);
    }

    public static fk3 d(Class cls) {
        jz5 jz5Var = a;
        return jz5Var.j(jz5Var.b(cls), Collections.EMPTY_LIST, false);
    }

    public static fk3 e(Class cls, lk3 lk3Var) {
        jz5 jz5Var = a;
        return jz5Var.j(jz5Var.b(cls), Collections.singletonList(lk3Var), false);
    }

    public static fk3 f(Class cls, lk3 lk3Var, lk3 lk3Var2) {
        jz5 jz5Var = a;
        return jz5Var.j(jz5Var.b(cls), Arrays.asList(lk3Var, lk3Var2), false);
    }
}
