package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sz5 extends rg7 {
    public final LinkedHashMap a;

    public sz5(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public final Object a(re3 re3Var) throws IOException {
        if (re3Var.o0() == 9) {
            re3Var.K();
            return null;
        }
        Object objC = c();
        try {
            re3Var.l();
            while (re3Var.hasNext()) {
                rz5 rz5Var = (rz5) this.a.get(re3Var.S());
                if (rz5Var == null || !rz5Var.e) {
                    re3Var.x();
                } else {
                    e(objC, re3Var, rz5Var);
                }
            }
            re3Var.j();
            return d(objC);
        } catch (IllegalAccessException e) {
            vl8 vl8Var = nz5.a;
            a66.h("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            return null;
        } catch (IllegalStateException e2) {
            throw new te3(e2);
        }
    }

    public final void b(df3 df3Var, Object obj) {
        if (obj == null) {
            df3Var.w();
            return;
        }
        df3Var.l();
        try {
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((rz5) it.next()).a(df3Var, obj);
            }
            df3Var.j();
        } catch (IllegalAccessException e) {
            vl8 vl8Var = nz5.a;
            a66.h("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }

    public abstract Object c();

    public abstract Object d(Object obj);

    public abstract void e(Object obj, re3 re3Var, rz5 rz5Var);
}
