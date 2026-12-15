package defpackage;

import android.content.Context;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vo5 implements pt0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ zo5 c;
    public final /* synthetic */ String d;

    public /* synthetic */ vo5(zo5 zo5Var, ReactHostImpl reactHostImpl, String str) {
        this.a = 2;
        this.c = zo5Var;
        this.b = reactHostImpl;
        this.d = str;
    }

    public final Object a(o77 o77Var) {
        switch (this.a) {
            case 0:
                ReactHostImpl reactHostImpl = this.b;
                zo5 zo5Var = this.c;
                String str = this.d;
                AtomicInteger atomicInteger = ReactHostImpl.y;
                fa2 fa2Var = reactHostImpl.n;
                fa2Var.i("getOrCreateReloadTask()", "Starting React Native reload");
                ReactInstance reactInstance = (ReactInstance) zo5Var.invoke(o77Var, "1: Starting reload");
                reactHostImpl.l(reactInstance);
                k50 k50Var = (k50) reactHostImpl.k.b();
                if (k50Var == null) {
                    reactHostImpl.i("getOrCreateReloadTask()", "ReactContext is null. Reload reason: ".concat(str), null);
                }
                if (k50Var != null && ((LifecycleState) reactHostImpl.o.z) == LifecycleState.z) {
                    fa2Var.i("getOrCreateReloadTask()", "Calling ReactContext.onHostPause()");
                    k50Var.onHostPause();
                }
                o77 o77Var2 = o77.g;
                return ra4.x(reactInstance);
            case 1:
                ReactHostImpl reactHostImpl2 = this.b;
                zo5 zo5Var2 = this.c;
                String str2 = this.d;
                AtomicInteger atomicInteger2 = ReactHostImpl.y;
                fa2 fa2Var2 = reactHostImpl2.n;
                fa2Var2.i("getOrCreateDestroyTask()", "Starting React Native destruction");
                ReactInstance reactInstance2 = (ReactInstance) zo5Var2.invoke(o77Var, "1: Starting destroy");
                reactHostImpl2.l(reactInstance2);
                k50 k50Var2 = (k50) reactHostImpl2.k.b();
                if (k50Var2 == null) {
                    reactHostImpl2.i("getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: ".concat(str2), null);
                }
                fa2Var2.i("getOrCreateDestroyTask()", "Move ReactHost to onHostDestroy()");
                reactHostImpl2.o.A(k50Var2);
                o77 o77Var3 = o77.g;
                return ra4.x(reactInstance2);
            default:
                zo5 zo5Var3 = this.c;
                ReactHostImpl reactHostImpl3 = this.b;
                String str3 = this.d;
                AtomicInteger atomicInteger3 = ReactHostImpl.y;
                zo5Var3.invoke(o77Var, "3: Destroying ReactContext");
                Iterator it = reactHostImpl3.s.iterator();
                while (it.hasNext()) {
                    ((pj2) it.next()).invoke();
                }
                k50 k50Var3 = (k50) reactHostImpl3.k.b();
                if (k50Var3 == null) {
                    reactHostImpl3.i("getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: ".concat(str3), null);
                }
                reactHostImpl3.n.i("getOrCreateDestroyTask()", "Destroying MemoryPressureRouter");
                za4 za4Var = reactHostImpl3.g;
                Context context = reactHostImpl3.a;
                za4Var.getClass();
                context.getClass();
                context.getApplicationContext().unregisterComponentCallbacks(za4Var);
                if (k50Var3 != null) {
                    reactHostImpl3.n.i("getOrCreateDestroyTask()", "Resetting ReactContext ref");
                    reactHostImpl3.k.d();
                    reactHostImpl3.n.i("getOrCreateDestroyTask()", "Destroying ReactContext");
                }
                reactHostImpl3.j(null);
                w36 w36Var = w36.a;
                synchronized (w36.class) {
                    w36.b.clear();
                }
                return o77Var;
        }
    }

    public /* synthetic */ vo5(ReactHostImpl reactHostImpl, zo5 zo5Var, String str, int i) {
        this.a = i;
        this.b = reactHostImpl;
        this.c = zo5Var;
        this.d = str;
    }
}
