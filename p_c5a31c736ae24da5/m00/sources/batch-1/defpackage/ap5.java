package defpackage;

import android.os.Trace;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.runtime.ReactInstance;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ap5 implements pt0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ ap5(ReactHostImpl reactHostImpl, int i) {
        this.a = i;
        this.b = reactHostImpl;
    }

    @Override // defpackage.pt0
    public final Object a(o77 o77Var) {
        int i = this.a;
        hp5 hp5Var = null;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                Object objD = o77Var.d();
                if (objD != null) {
                    JSBundleLoader jSBundleLoader = (JSBundleLoader) objD;
                    g50 g50Var = reactHostImpl.k;
                    rg1 rg1Var = reactHostImpl.f;
                    fa2 fa2Var = reactHostImpl.n;
                    k50 k50Var = (k50) g50Var.c(new yo5(reactHostImpl, 1));
                    k50Var.setJSExceptionHandler(rg1Var);
                    fa2Var.i("getOrCreateReactInstanceTask()", "Creating ReactInstance");
                    d02 d02Var = reactHostImpl.b;
                    ComponentFactory componentFactory = reactHostImpl.c;
                    rg1 rg1Var2 = reactHostImpl.f;
                    yo5 yo5Var = new yo5(reactHostImpl, 2);
                    if (reactHostImpl.t == null && InspectorFlags.getFuseboxEnabled()) {
                        ReactHostInspectorTarget reactHostInspectorTarget = new ReactHostInspectorTarget(reactHostImpl);
                        reactHostInspectorTarget.registerTracingStateListener(new m60(reactHostImpl, 17, reactHostInspectorTarget));
                        reactHostImpl.t = reactHostInspectorTarget;
                    }
                    ReactInstance reactInstance = new ReactInstance(k50Var, d02Var, componentFactory, rg1Var2, yo5Var, reactHostImpl.t);
                    reactHostImpl.j = reactInstance;
                    dp5 dp5Var = new dp5(reactHostImpl, new WeakReference(reactInstance));
                    reactHostImpl.p = dp5Var;
                    CopyOnWriteArrayList copyOnWriteArrayList = reactHostImpl.g.x;
                    if (!copyOnWriteArrayList.contains(dp5Var)) {
                        copyOnWriteArrayList.add(dp5Var);
                    }
                    reactInstance.e.getNativeModulesQueueThread().runOnQueue(new h35(10, reactInstance));
                    fa2Var.i("getOrCreateReactInstanceTask()", "Loading JS Bundle");
                    Trace.beginSection(xq7.V("ReactInstance.loadJSBundle"));
                    jSBundleLoader.loadScript(new jm4(27, reactInstance));
                    Trace.endSection();
                    fa2Var.i("getOrCreateReactInstanceTask()", "DevSupportManager.onNewReactContextCreated()");
                    rg1Var.getClass();
                    k50Var.runOnJSQueueThread(new e9(9));
                    hp5Var = new hp5(reactInstance, k50Var, reactHostImpl.w != null);
                } else {
                    a66.m("Required value was null.");
                }
                return hp5Var;
            case 1:
                af8 af8Var = xq7.b;
                AtomicInteger atomicInteger2 = ReactHostImpl.y;
                if (!o77Var.f()) {
                    return o77Var.b(new bp5(1), af8Var);
                }
                Exception excC = o77Var.c();
                if (excC == null) {
                    a66.m("Required value was null.");
                    return null;
                }
                reactHostImpl.b.b(excC);
                return reactHostImpl.e("getOrCreateStartTask() failure: " + excC.getMessage()).b(new k77(2, excC), af8Var);
            default:
                AtomicInteger atomicInteger3 = ReactHostImpl.y;
                if (!o77Var.f()) {
                    return o77Var;
                }
                Exception excC2 = o77Var.c();
                if (excC2 != null) {
                    reactHostImpl.b.b(excC2);
                    return reactHostImpl.e("Reload failed");
                }
                a66.m("Required value was null.");
                return null;
        }
    }
}
