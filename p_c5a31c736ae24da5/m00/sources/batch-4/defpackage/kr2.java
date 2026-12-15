package defpackage;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.appregistry.AppRegistry;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kr2 {
    public static final WeakHashMap g = new WeakHashMap();
    public final WeakReference a;
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public final AtomicInteger c = new AtomicInteger(0);
    public final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final SparseArray f = new SparseArray();

    public kr2(ReactContext reactContext) {
        this.a = new WeakReference(reactContext);
    }

    public final synchronized void a(lr2 lr2Var) {
        this.b.add(lr2Var);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Number) it.next()).intValue();
            lr2Var.a();
        }
    }

    public final synchronized void b(int i) {
        boolean zRemove = this.d.remove(Integer.valueOf(i));
        this.e.remove(Integer.valueOf(i));
        SparseArray sparseArray = this.f;
        Runnable runnable = (Runnable) sparseArray.get(i);
        if (runnable != null) {
            UiThreadUtil.removeOnUiThread(runnable);
            sparseArray.remove(i);
        }
        if (zRemove) {
            UiThreadUtil.runOnUiThread(new jr2(this, i, 0));
        }
    }

    public final synchronized void c(ir2 ir2Var, int i) {
        try {
            UiThreadUtil.assertOnUiThread();
            Object obj = this.a.get();
            sn2.d(obj, "Tried to start a task on a react context that has already been destroyed");
            ReactContext reactContext = (ReactContext) obj;
            reactContext.getLifecycleState();
            this.d.add(Integer.valueOf(i));
            ConcurrentHashMap concurrentHashMap = this.e;
            Integer numValueOf = Integer.valueOf(i);
            WritableMap writableMapCopy = ir2Var.a.copy();
            long j = ir2Var.b;
            s9 s9Var = ir2Var.c;
            if (s9Var == null) {
                s9Var = null;
            }
            concurrentHashMap.put(numValueOf, new ir2(writableMapCopy, j, s9Var));
            if (reactContext.hasActiveReactInstance()) {
                ((AppRegistry) reactContext.getJSModule(AppRegistry.class)).startHeadlessTask(i, "ReactNativeFirebaseMessagingHeadlessTask", ir2Var.a);
            } else {
                ReactSoftExceptionLogger.logSoftException("HeadlessJsTaskContext", new RuntimeException("Cannot start headless task, CatalystInstance not available"));
            }
            long j2 = ir2Var.b;
            if (j2 > 0) {
                jr2 jr2Var = new jr2(this, i, 1);
                this.f.append(i, jr2Var);
                UiThreadUtil.runOnUiThread(jr2Var, j2);
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((lr2) it.next()).a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
