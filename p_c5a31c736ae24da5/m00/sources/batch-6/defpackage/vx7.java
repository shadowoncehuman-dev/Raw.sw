package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vx7 extends xx7 {
    public static vx7 c;
    public static final xe4 d = new xe4(11);
    public final Application b;

    public vx7(Application application) {
        this.b = application;
    }

    @Override // defpackage.xx7
    public final tx7 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        c82.r("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // defpackage.xx7
    public final tx7 b(Class cls, ei4 ei4Var) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) ((cx0) ei4Var).a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!ua.class.isAssignableFrom(cls)) {
            return q58.E(cls);
        }
        p70.s("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final tx7 d(Class cls, Application application) {
        if (!ua.class.isAssignableFrom(cls)) {
            return q58.E(cls);
        }
        try {
            tx7 tx7Var = (tx7) cls.getConstructor(Application.class).newInstance(application);
            tx7Var.getClass();
            return tx7Var;
        } catch (IllegalAccessException e) {
            a66.h(pa3.i("Cannot create an instance of ", cls), e);
            return null;
        } catch (InstantiationException e2) {
            a66.h(pa3.i("Cannot create an instance of ", cls), e2);
            return null;
        } catch (NoSuchMethodException e3) {
            a66.h(pa3.i("Cannot create an instance of ", cls), e3);
            return null;
        } catch (InvocationTargetException e4) {
            a66.h(pa3.i("Cannot create an instance of ", cls), e4);
            return null;
        }
    }
}
