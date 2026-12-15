package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class wo5 implements pt0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zo5 b;
    public final /* synthetic */ ReactHostImpl c;

    public /* synthetic */ wo5(zo5 zo5Var, ReactHostImpl reactHostImpl, int i) {
        this.a = i;
        this.b = zo5Var;
        this.c = reactHostImpl;
    }

    public final Object a(o77 o77Var) {
        switch (this.a) {
            case 0:
                zo5 zo5Var = this.b;
                ReactHostImpl reactHostImpl = this.c;
                AtomicInteger atomicInteger = ReactHostImpl.y;
                ReactInstance reactInstance = (ReactInstance) zo5Var.invoke(o77Var, "2: Surface shutdown");
                if (reactInstance == null) {
                    reactHostImpl.i("getOrCreateReloadTask()", "Skipping surface shutdown: ReactInstance null", null);
                } else {
                    reactHostImpl.k("getOrCreateReloadTask()", reactInstance);
                }
                return o77Var;
            case 1:
                zo5 zo5Var2 = this.b;
                ReactHostImpl reactHostImpl2 = this.c;
                AtomicInteger atomicInteger2 = ReactHostImpl.y;
                zo5Var2.invoke(o77Var, "3: Destroying ReactContext");
                CopyOnWriteArrayList copyOnWriteArrayList = reactHostImpl2.s;
                g50 g50Var = reactHostImpl2.k;
                fa2 fa2Var = reactHostImpl2.n;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((pj2) it.next()).invoke();
                }
                dp5 dp5Var = reactHostImpl2.p;
                if (dp5Var != null) {
                    fa2Var.i("getOrCreateReloadTask()", "Removing memory pressure listener");
                    za4 za4Var = reactHostImpl2.g;
                    za4Var.getClass();
                    za4Var.x.remove(dp5Var);
                }
                if (((k50) g50Var.b()) != null) {
                    fa2Var.i("getOrCreateReloadTask()", "Resetting ReactContext ref");
                    g50Var.d();
                    fa2Var.i("getOrCreateReloadTask()", "Destroying ReactContext");
                }
                return o77Var;
            case 2:
                zo5 zo5Var3 = this.b;
                ReactHostImpl reactHostImpl3 = this.c;
                fa2 fa2Var2 = reactHostImpl3.n;
                AtomicInteger atomicInteger3 = ReactHostImpl.y;
                ReactInstance reactInstance2 = (ReactInstance) zo5Var3.invoke(o77Var, "4: Destroying ReactInstance");
                if (reactInstance2 == null) {
                    reactHostImpl3.i("getOrCreateReloadTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                } else {
                    fa2Var2.i("getOrCreateReloadTask()", "Resetting ReactInstance ptr");
                    reactHostImpl3.j = null;
                    fa2Var2.i("getOrCreateReloadTask()", "Destroying ReactInstance");
                    reactInstance2.c();
                }
                fa2Var2.i("getOrCreateReloadTask()", "Resetting start task ref");
                reactHostImpl3.v = null;
                fa2Var2.i("getOrCreateReactInstanceTask()", null);
                return (o77) reactHostImpl3.i.c(new yo5(reactHostImpl3, 0));
            case 3:
                zo5 zo5Var4 = this.b;
                ReactHostImpl reactHostImpl4 = this.c;
                AtomicInteger atomicInteger4 = ReactHostImpl.y;
                ReactInstance reactInstance3 = (ReactInstance) zo5Var4.invoke(o77Var, "5: Restarting surfaces");
                if (reactInstance3 == null) {
                    reactHostImpl4.i("getOrCreateReloadTask()", "Skipping surface restart: ReactInstance null", null);
                } else {
                    reactHostImpl4.n.i("getOrCreateReloadTask()", "Restarting previously running React Native Surfaces");
                    synchronized (reactHostImpl4.h) {
                        Iterator it2 = reactHostImpl4.h.iterator();
                        while (it2.hasNext()) {
                            reactInstance3.g((qt5) it2.next());
                        }
                    }
                }
                return o77Var;
            case 4:
                zo5 zo5Var5 = this.b;
                ReactHostImpl reactHostImpl5 = this.c;
                AtomicInteger atomicInteger5 = ReactHostImpl.y;
                ReactInstance reactInstance4 = (ReactInstance) zo5Var5.invoke(o77Var, "2: Stopping surfaces");
                if (reactInstance4 == null) {
                    reactHostImpl5.i("getOrCreateDestroyTask()", "Skipping surface shutdown: ReactInstance null", null);
                } else {
                    reactHostImpl5.k("getOrCreateDestroyTask()", reactInstance4);
                    synchronized (reactHostImpl5.h) {
                        reactHostImpl5.h.clear();
                    }
                }
                return o77Var;
            default:
                zo5 zo5Var6 = this.b;
                ReactHostImpl reactHostImpl6 = this.c;
                fa2 fa2Var3 = reactHostImpl6.n;
                AtomicInteger atomicInteger6 = ReactHostImpl.y;
                ReactInstance reactInstance5 = (ReactInstance) zo5Var6.invoke(o77Var, "4: Destroying ReactInstance");
                if (reactInstance5 == null) {
                    reactHostImpl6.i("getOrCreateDestroyTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                } else {
                    fa2Var3.i("getOrCreateDestroyTask()", "Resetting ReactInstance ptr");
                    reactHostImpl6.j = null;
                    fa2Var3.i("getOrCreateDestroyTask()", "Destroying ReactInstance");
                    reactInstance5.c();
                }
                fa2Var3.i("getOrCreateDestroyTask()", "Resetting start/destroy task ref");
                reactHostImpl6.v = null;
                reactHostImpl6.x = null;
                return o77Var;
        }
    }
}
