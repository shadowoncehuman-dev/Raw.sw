package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gd6 implements wx7 {
    public final Application a;
    public final vx7 b;
    public final Bundle c;
    public final ir3 d;
    public final d74 e;

    public gd6(Application application, fd6 fd6Var, Bundle bundle) {
        vx7 vx7Var;
        this.e = fd6Var.h();
        this.d = fd6Var.j();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (vx7.c == null) {
                vx7.c = new vx7(application);
            }
            vx7Var = vx7.c;
            vx7Var.getClass();
        } else {
            vx7Var = new vx7(null);
        }
        this.b = vx7Var;
    }

    public final tx7 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, cls);
        }
        p70.s("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public final tx7 b(Class cls, ei4 ei4Var) {
        ph4 ph4Var = hl0.g;
        LinkedHashMap linkedHashMap = ((cx0) ei4Var).a;
        String str = (String) linkedHashMap.get(ph4Var);
        if (str == null) {
            a66.m("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(hm5.b) == null || linkedHashMap.get(hm5.c) == null) {
            if (this.d != null) {
                return d(str, cls);
            }
            a66.m("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(vx7.d);
        boolean zIsAssignableFrom = ua.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? hd6.a(cls, hd6.b) : hd6.a(cls, hd6.a);
        if (constructorA == null) {
            return this.b.b(cls, ei4Var);
        }
        return (!zIsAssignableFrom || application == null) ? hd6.b(cls, constructorA, hm5.H(ei4Var)) : hd6.b(cls, constructorA, application, hm5.H(ei4Var));
    }

    public final tx7 c(nh3 nh3Var, ei4 ei4Var) {
        return b(yh7.q(nh3Var), ei4Var);
    }

    public final tx7 d(String str, Class cls) {
        AutoCloseable autoCloseable;
        Application application;
        ir3 ir3Var = this.d;
        if (ir3Var == null) {
            c82.r("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = ua.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.a == null) ? hd6.a(cls, hd6.b) : hd6.a(cls, hd6.a);
        if (constructorA == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            if (xx7.a == null) {
                xx7.a = new xx7();
            }
            xx7.a.getClass();
            return q58.E(cls);
        }
        d74 d74Var = this.e;
        d74Var.getClass();
        yc6 yc6VarR = lq7.r(d74Var.x(str), this.c);
        zc6 zc6Var = new zc6(str, yc6VarR);
        zc6Var.i(ir3Var, d74Var);
        vq3 vq3Var = ir3Var.d;
        if (vq3Var == vq3.y || vq3Var.compareTo(vq3.A) >= 0) {
            d74Var.b0();
        } else {
            ir3Var.a(new v91(ir3Var, d74Var));
        }
        tx7 tx7VarB = (!zIsAssignableFrom || (application = this.a) == null) ? hd6.b(cls, constructorA, yc6VarR) : hd6.b(cls, constructorA, application, yc6VarR);
        tx7VarB.getClass();
        ux7 ux7Var = tx7VarB.a;
        if (ux7Var == null) {
            return tx7VarB;
        }
        if (ux7Var.d) {
            ux7.a(zc6Var);
            return tx7VarB;
        }
        synchronized (ux7Var.a) {
            autoCloseable = (AutoCloseable) ux7Var.b.put("androidx.lifecycle.savedstate.vm.tag", zc6Var);
        }
        ux7.a(autoCloseable);
        return tx7VarB;
    }
}
