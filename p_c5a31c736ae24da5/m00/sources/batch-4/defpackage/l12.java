package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l12 implements EventDispatcher, LifecycleEventListener {
    public final CopyOnWriteArrayList A;
    public final k12 B;
    public final ReactApplicationContext x;
    public final FabricEventEmitter y;
    public final CopyOnWriteArrayList z;

    public l12(ReactApplicationContext reactApplicationContext, FabricEventEmitter fabricEventEmitter) {
        reactApplicationContext.getClass();
        this.x = reactApplicationContext;
        this.y = fabricEventEmitter;
        this.z = new CopyOnWriteArrayList();
        this.A = new CopyOnWriteArrayList();
        this.B = new k12(this);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    public final void a(mu1 mu1Var) {
        this.z.remove(mu1Var);
    }

    public final void b() {
        k12 k12Var = this.B;
        if (k12Var.x) {
            return;
        }
        if (!k12Var.z.x.isOnUiQueueThread()) {
            k12Var.z.x.runOnUiQueueThread(new lt1(5, k12Var));
            return;
        }
        if (k12Var.x) {
            return;
        }
        k12Var.x = true;
        jn5 jn5Var = jn5.f;
        if (jn5Var != null) {
            jn5Var.b(in5.TIMERS_EVENTS, k12Var.z.B);
        } else {
            a66.m("ReactChoreographer needs to be initialized.");
        }
    }

    public final void e(ku1 ku1Var) {
        Iterator it = this.z.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((mu1) it.next()).onEventDispatch(ku1Var);
        }
        if (ku1Var.internal_experimental_isSynchronous$ReactAndroid()) {
            Trace.beginSection(xq7.V("FabricEventDispatcher.dispatchSynchronous('" + ku1Var.getEventName() + "')"));
            try {
                UIManager uIManagerT = t73.t(this.x);
                if (uIManagerT instanceof a57) {
                    ((a57) uIManagerT).receiveEvent(ku1Var.getSurfaceId(), ku1Var.getViewTag(), ku1Var.getEventName(), ku1Var.canCoalesce(), ku1Var.internal_getEventData$ReactAndroid(), ku1Var.internal_getEventCategory$ReactAndroid(), true, ku1Var.getTimestampMs());
                } else {
                    ReactSoftExceptionLogger.logSoftException("FabricEventDispatcher", new IllegalStateException("Fabric UIManager expected to implement SynchronousEventReceiver."));
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            ku1Var.dispatchModern(this.y);
        }
        ku1Var.dispose();
        b();
    }

    public final void h(mu1 mu1Var) {
        this.z.add(mu1Var);
    }

    public final void onHostDestroy() {
        UiThreadUtil.assertOnUiThread();
        this.B.y = true;
    }

    public final void onHostPause() {
        UiThreadUtil.assertOnUiThread();
        this.B.y = true;
    }

    public final void onHostResume() {
        b();
        this.B.y = false;
    }
}
