package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Trace;
import android.view.ViewGroup;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.soloader.SoLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xp5 {
    public static final String r = xp5.class.getSimpleName();
    public volatile LifecycleState b;
    public volatile Thread c;
    public final JavaScriptExecutorFactory d;
    public final String e;
    public final s06 f;
    public final boolean g;
    public final boolean h;
    public u81 j;
    public Activity k;
    private final JSBundleLoader mBundleLoader;
    public final JSExceptionHandler p;
    public final UIManagerProvider q;
    public final Set a = Collections.synchronizedSet(new HashSet());
    public final Object i = new Object();
    public final List l = Collections.synchronizedList(new ArrayList());
    public volatile boolean m = false;
    public volatile Boolean n = Boolean.FALSE;
    public final Object o = new Object();

    public xp5(Application application, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader, String str, List list, boolean z, sg1 sg1Var, boolean z2, LifecycleState lifecycleState, JSExceptionHandler jSExceptionHandler, UIManagerProvider uIManagerProvider, mg0 mg0Var) {
        g12.a(r, "ReactInstanceManager.ctor()");
        try {
            SoLoader.e(application, 0);
            sn2.t(application);
            this.k = null;
            this.j = null;
            this.d = javaScriptExecutorFactory;
            this.mBundleLoader = jSBundleLoader;
            this.e = str;
            ArrayList arrayList = new ArrayList();
            this.g = z;
            this.h = z2;
            Trace.beginSection(xq7.V("ReactInstanceManager.initDevSupportManager"));
            s06 s06Var = !z ? new s06() : new l25(application);
            this.f = s06Var;
            Trace.endSection();
            this.b = lifecycleState;
            new za4(application);
            this.p = jSExceptionHandler;
            synchronized (arrayList) {
                try {
                    sn5.a.getClass();
                    if (z) {
                        arrayList.add(new w41());
                    }
                    arrayList.addAll(list);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.q = uIManagerProvider;
            mg0Var = mg0Var == null ? o71.z : mg0Var;
            if (jn5.f == null) {
                jn5.f = new jn5(mg0Var);
            }
            if (z) {
                s06Var.q();
            }
            throw new UnsupportedOperationException("ReactInstanceManager.createReactContext is unsupported.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final void a(ps5 ps5Var) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.a) {
            if (this.a.add(ps5Var)) {
                UiThreadUtil.assertOnUiThread();
                ps5Var.getState().compareAndSet(1, 0);
                ViewGroup rootViewGroup = ps5Var.getRootViewGroup();
                rootViewGroup.removeAllViews();
                rootViewGroup.setId(-1);
            } else {
                g12.g("ReactNative", "ReactRoot was attached multiple times");
            }
            b();
        }
    }

    public final ReactContext b() {
        synchronized (this.i) {
        }
        return null;
    }

    public final void c() {
        g12.a(r, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
        sn5.a.getClass();
        JavaScriptExecutorFactory javaScriptExecutorFactory = this.d;
        JSBundleLoader jSBundleLoader = this.mBundleLoader;
        g12.a("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        rr5 rr5Var = new rr5(javaScriptExecutorFactory, jSBundleLoader);
        if (this.c == null) {
            g12.a("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
            UiThreadUtil.assertOnUiThread();
            ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
            synchronized (this.a) {
                synchronized (this.i) {
                }
            }
            this.c = new Thread(null, new wp5(this, 0, rr5Var), "create_react_context");
            ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
            this.c.start();
        }
    }

    public final void d() {
        g12.a(r, "ReactInstanceManager.recreateReactContextInBackgroundInner()");
        sn5.a.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!this.g || this.e == null) {
            c();
            return;
        }
        JSBundleLoader jSBundleLoader = this.mBundleLoader;
        s06 s06Var = this.f;
        if (jSBundleLoader == null) {
            s06Var.getClass();
            return;
        }
        pm4 pm4Var = new pm4(26, this);
        s06Var.getClass();
        UiThreadUtil.runOnUiThread(new ir(pm4Var, false, 2));
    }
}
