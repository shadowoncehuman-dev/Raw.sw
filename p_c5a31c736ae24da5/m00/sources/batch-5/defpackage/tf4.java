package defpackage;

import android.os.Trace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tf4 implements Iterable, ni3 {
    public boolean A;
    public final WeakReference x;
    public final LinkedHashMap y = new LinkedHashMap();
    public final ArrayList z = new ArrayList();

    public tf4(WeakReference weakReference) {
        this.x = weakReference;
    }

    public static xw7 c(qf4 qf4Var, Class cls) {
        Object next;
        qf4Var.getClass();
        Iterator it = qf4Var.c.c.values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((xw7) next).b.equals(cls)) {
                return (xw7) next;
            }
        }
        next = null;
        return (xw7) next;
    }

    public final boolean a(fv1 fv1Var, Object obj, jw4 jw4Var) {
        synchronized (this) {
            if (this.A) {
                return false;
            }
            this.z.add(new sf4(fv1Var, obj, jw4Var));
            return true;
        }
    }

    public final qf4 b(String str) {
        str.getClass();
        return (qf4) this.y.get(str);
    }

    public final void d(fv1 fv1Var) {
        if (a(fv1Var, null, null)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((qf4) it.next()).d(fv1Var);
        }
    }

    public final void f() {
        Object obj;
        Iterator it = iterator();
        while (it.hasNext()) {
            ((qf4) it.next()).d(fv1.x);
        }
        i();
        synchronized (this) {
            this.A = true;
        }
        synchronized (this) {
            try {
                for (sf4 sf4Var : this.z) {
                    Iterator it2 = iterator();
                    while (it2.hasNext()) {
                        qf4 qf4Var = (qf4) it2.next();
                        fv1 fv1Var = sf4Var.a;
                        qf4Var.getClass();
                        Object obj2 = sf4Var.b;
                        if (obj2 != null && (obj = sf4Var.c) != null) {
                            qf4Var.e(fv1Var, obj2, obj);
                        } else if (obj2 != null) {
                        } else {
                            qf4Var.d(fv1Var);
                        }
                    }
                }
                this.z.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(hf4 hf4Var, String str) {
        WeakReference weakReference = this.x;
        Trace.beginSection(xq7.V("[ExpoModulesCore] ".concat("ModuleRegistry.register(" + hf4Var.getClass() + ")")));
        try {
            if (weakReference.get() == null) {
                throw new IllegalArgumentException("Cannot register a module to an invalid app context.");
            }
            hf4Var.set_appContextHolder$expo_modules_core_release(weakReference);
            qf4 qf4Var = new qf4(hf4Var, str);
            hf4Var.setCoroutineScopeDelegate(new z47(new o4(26, qf4Var)));
            this.y.put(qf4Var.c(), qf4Var);
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void h(yf4 yf4Var) {
        for (Map.Entry entry : yf4Var.getModulesMap().entrySet()) {
            Class cls = (Class) entry.getKey();
            String str = (String) entry.getValue();
            hf4 hf4Var = (hf4) cls.getDeclaredConstructor(null).newInstance(null);
            hf4Var.getClass();
            g(hf4Var, str);
        }
    }

    public final void i() {
        Iterator it = iterator();
        while (it.hasNext()) {
            qf4 qf4Var = (qf4) it.next();
            Function2 function2 = qf4Var.c.e;
            if (function2 != null) {
                qj8.q(qf4Var.a.getAppContext().h, null, null, new ii(function2, qf4Var, null, 23), 3);
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.y.values().iterator();
    }
}
