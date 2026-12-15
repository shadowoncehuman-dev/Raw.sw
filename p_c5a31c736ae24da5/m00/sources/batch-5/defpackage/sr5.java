package defpackage;

import android.app.Application;
import android.content.Context;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.soloader.SoLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sr5 {
    public static final /* synthetic */ int c = 0;
    public final Application a;
    public xp5 b;

    public sr5(Application application) {
        application.getClass();
        this.a = application;
    }

    public final synchronized xp5 a() {
        xp5 xp5Var;
        try {
            if (this.b == null) {
                ReactMarker.logMarker(ReactMarkerConstants.INIT_REACT_RUNTIME_START);
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_START);
                this.b = createReactInstanceManager();
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_END);
            }
            xp5Var = this.b;
            xp5Var.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return xp5Var;
    }

    public abstract boolean b();

    public final synchronized boolean c() {
        return this.b != null;
    }

    public xp5 createReactInstanceManager() {
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_START);
        yp5 baseReactInstanceManagerBuilder = getBaseReactInstanceManagerBuilder();
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_END);
        Application application = baseReactInstanceManagerBuilder.e;
        if (application == null) {
            throw new IllegalStateException("Application property has not been set with this builder");
        }
        if (baseReactInstanceManagerBuilder.i == LifecycleState.z) {
            throw new IllegalStateException("Activity needs to be set if initial lifecycle state is resumed");
        }
        if (!baseReactInstanceManagerBuilder.f && baseReactInstanceManagerBuilder.b == null && baseReactInstanceManagerBuilder.c == null) {
            throw new IllegalStateException("JS Bundle File or Asset URL has to be provided when dev support is disabled");
        }
        if (baseReactInstanceManagerBuilder.d == null && baseReactInstanceManagerBuilder.b == null && baseReactInstanceManagerBuilder.c == null) {
            throw new IllegalStateException("Either MainModulePath or JS Bundle File needs to be provided");
        }
        String packageName = application.getPackageName();
        lp1.p();
        String str = baseReactInstanceManagerBuilder.b;
        JavaScriptExecutorFactory vo4Var = baseReactInstanceManagerBuilder.k;
        if (vo4Var == null) {
            packageName.getClass();
            Context applicationContext = application.getApplicationContext();
            applicationContext.getClass();
            String str2 = xp5.r;
            try {
                SoLoader.e(applicationContext, 0);
                try {
                    as2 as2Var = HermesExecutor.a;
                    if (HermesExecutor.b == null) {
                        SoLoader.m("hermesvm");
                        SoLoader.m("hermes_executor");
                        HermesExecutor.b = "Release";
                    }
                    vo4Var = new vo4(26);
                } catch (UnsatisfiedLinkError unused) {
                    g12.g("yp5", "Unable to load Hermes. Your application is not built correctly and will fail to execute");
                    vo4Var = null;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        JSBundleLoader jSBundleLoaderCreateAssetLoader = baseReactInstanceManagerBuilder.c;
        if (jSBundleLoaderCreateAssetLoader == null && str != null) {
            jSBundleLoaderCreateAssetLoader = JSBundleLoader.Companion.createAssetLoader(application, str, false);
        }
        JSBundleLoader jSBundleLoader = jSBundleLoaderCreateAssetLoader;
        String str3 = baseReactInstanceManagerBuilder.d;
        ArrayList arrayList = baseReactInstanceManagerBuilder.a;
        boolean z = baseReactInstanceManagerBuilder.f;
        sg1 pr2Var = baseReactInstanceManagerBuilder.g;
        if (pr2Var == null) {
            pr2Var = new pr2(20);
        }
        sg1 sg1Var = pr2Var;
        boolean z2 = baseReactInstanceManagerBuilder.h;
        LifecycleState lifecycleState = baseReactInstanceManagerBuilder.i;
        if (lifecycleState == null) {
            throw new IllegalStateException("Initial lifecycle state was not set");
        }
        new xp5(application, vo4Var, jSBundleLoader, str3, arrayList, z, sg1Var, z2, lifecycleState, baseReactInstanceManagerBuilder.j, baseReactInstanceManagerBuilder.l, baseReactInstanceManagerBuilder.m);
        throw null;
    }

    public final Application getApplication() {
        return this.a;
    }

    public yp5 getBaseReactInstanceManagerBuilder() {
        String str = xp5.r;
        yp5 yp5Var = new yp5();
        yp5Var.e = this.a;
        String jSMainModuleName = getJSMainModuleName();
        jSMainModuleName.getClass();
        yp5Var.d = jSMainModuleName;
        yp5Var.f = b();
        yp5Var.g = getDevSupportManagerFactory();
        getDevLoadingViewManager();
        yp5Var.h = true;
        yp5Var.j = getJSExceptionHandler();
        getRedBoxHandler();
        yp5Var.k = getJavaScriptExecutorFactory();
        yp5Var.l = getUIManagerProvider();
        yp5Var.i = LifecycleState.x;
        getReactPackageTurboModuleManagerDelegateBuilder();
        yp5Var.m = getChoreographerProvider();
        getPausedInDebuggerOverlayManager();
        for (cs5 cs5Var : getPackages()) {
            cs5Var.getClass();
            yp5Var.a.add(cs5Var);
        }
        String jSBundleFile = getJSBundleFile();
        if (jSBundleFile == null) {
            String bundleAssetName = getBundleAssetName();
            sn2.c(bundleAssetName);
            yp5Var.b = "assets://".concat(bundleAssetName);
            yp5Var.c = null;
            return yp5Var;
        }
        if (u17.h0(jSBundleFile, "assets://", false)) {
            yp5Var.b = jSBundleFile;
            yp5Var.c = null;
            return yp5Var;
        }
        JSBundleLoader jSBundleLoaderCreateFileLoader = JSBundleLoader.Companion.createFileLoader(jSBundleFile);
        jSBundleLoaderCreateFileLoader.getClass();
        yp5Var.c = jSBundleLoaderCreateFileLoader;
        yp5Var.b = null;
        return yp5Var;
    }

    public String getBundleAssetName() {
        return "index.android.bundle";
    }

    public mg0 getChoreographerProvider() {
        return null;
    }

    public mg1 getDevLoadingViewManager() {
        return null;
    }

    public sg1 getDevSupportManagerFactory() {
        return null;
    }

    public String getJSBundleFile() {
        return null;
    }

    public JSExceptionHandler getJSExceptionHandler() {
        return null;
    }

    public String getJSMainModuleName() {
        return "index.android";
    }

    public JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        return null;
    }

    public abstract List<cs5> getPackages();

    public x15 getPausedInDebuggerOverlayManager() {
        return null;
    }

    public fs5 getReactPackageTurboModuleManagerDelegateBuilder() {
        return null;
    }

    public ux5 getRedBoxHandler() {
        return null;
    }

    public UIManagerProvider getUIManagerProvider() {
        return new jf4(21);
    }
}
