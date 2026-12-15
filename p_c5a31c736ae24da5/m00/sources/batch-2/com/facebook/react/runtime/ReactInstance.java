package com.facebook.react.runtime;

import android.content.res.AssetManager;
import android.os.Trace;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.queue.MessageQueueThread;
import com.facebook.react.bridge.queue.MessageQueueThreadSpec;
import com.facebook.react.bridge.queue.ReactQueueConfigurationImpl;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.FabricUIManagerBinding;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl;
import com.facebook.react.uimanager.ComponentNameResolverBinding;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.soloader.SoLoader;
import defpackage.d02;
import defpackage.ec1;
import defpackage.fs5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001:\u0002DEJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0011J\\\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0083 ¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0082 ¢\u0006\u0004\b(\u0010)J \u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\bH\u0082 ¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/H\u0082 ¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0005H\u0082 ¢\u0006\u0004\b2\u0010\u0007J\u0010\u00104\u001a\u000203H\u0082 ¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u000206H\u0082 ¢\u0006\u0004\b7\u00108J \u0010<\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\bH\u0082 ¢\u0006\u0004\b<\u0010=J\u0018\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u000209H\u0082 ¢\u0006\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bA\u0010B\u0012\u0004\bC\u0010\u0011¨\u0006F"},
    d2 = {"Lcom/facebook/react/runtime/ReactInstance;", "", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getJSCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getBufferedRuntimeExecutor", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "", "moduleName", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "", "callFunctionOnModule", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)V", "unregisterFromInspector", "()V", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "jsRuntimeFactory", "Lcom/facebook/react/bridge/queue/MessageQueueThread;", "jsMessageQueueThread", "nativeModulesMessageQueueThread", "Lcom/facebook/react/modules/core/JavaTimerManager;", "timerManager", "Lcom/facebook/react/runtime/JSTimerExecutor;", "jsTimerExecutor", "Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;", "jReactExceptionsManager", "Lcom/facebook/react/runtime/BindingsInstaller;", "jBindingsInstaller", "", "isProfiling", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "reactHostInspectorTarget", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;Lcom/facebook/react/runtime/BindingsInstaller;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)Lcom/facebook/jni/HybridData;", "fileName", "sourceURL", "loadJSBundleFromFile", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/res/AssetManager;", "assetManager", "assetURL", "loadJSBundleFromAssets", "(Landroid/content/res/AssetManager;Ljava/lang/String;)V", "Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getNativeMethodCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;",
    "getUnbufferedRuntimeExecutor", "Lcom/facebook/react/bridge/RuntimeScheduler;", "getRuntimeScheduler", "()Lcom/facebook/react/bridge/RuntimeScheduler;", "", "getJavaScriptContext", "()J", "", "segmentId", "segmentPath", "registerSegmentNative", "(ILjava/lang/String;)V", "pressureLevel", "handleMemoryPressureJs", "(I)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "up5", "r57", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactInstance {
    public static final /* synthetic */ int h = 0;
    public final k50 a;
    public final TurboModuleManager b;
    public final JavaTimerManager c;
    public final r57 d;
    public final ReactQueueConfigurationImpl e;
    public final FabricUIManager f;
    public final JavaScriptContextHolder g;
    private final HybridData mHybridData;

    static {
        SoLoader.m("rninstance");
    }

    public ReactInstance(k50 k50Var, d02 d02Var, ComponentFactory componentFactory, rg1 rg1Var, yo5 yo5Var, ReactHostInspectorTarget reactHostInspectorTarget) {
        d02Var.getClass();
        componentFactory.getClass();
        rg1Var.getClass();
        this.a = k50Var;
        Trace.beginSection(xq7.V("ReactInstance.initialize"));
        MessageQueueThreadSpec.Companion companion = MessageQueueThreadSpec.Companion;
        ReactQueueConfigurationImpl reactQueueConfigurationImplCreate = ReactQueueConfigurationImpl.Companion.create(new ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("v_native"), companion.newBackgroundThreadSpec("v_js")), yo5Var);
        this.e = reactQueueConfigurationImplCreate;
        g12.a("ReactInstance", "Calling initializeMessageQueueThreads()");
        k50Var.initializeMessageQueueThreads(reactQueueConfigurationImplCreate);
        MessageQueueThread jSQueueThread = reactQueueConfigurationImplCreate.getJSQueueThread();
        MessageQueueThread nativeModulesQueueThread = reactQueueConfigurationImplCreate.getNativeModulesQueueThread();
        o71 o71Var = o71.z;
        if (jn5.f == null) {
            jn5.f = new jn5(o71Var);
        }
        rg1Var.q();
        JSTimerExecutor jSTimerExecutor = new JSTimerExecutor();
        jn5 jn5Var = jn5.f;
        if (jn5Var == null) {
            a66.m("ReactChoreographer needs to be initialized.");
            throw null;
        }
        JavaTimerManager javaTimerManager = new JavaTimerManager(k50Var, jSTimerExecutor, jn5Var, rg1Var);
        this.c = javaTimerManager;
        this.mHybridData = initHybrid(d02Var.f, jSQueueThread, nativeModulesQueueThread, javaTimerManager, jSTimerExecutor, new up5(this, yo5Var), null, InspectorFlags.getIsProfilingBuild(), reactHostInspectorTarget);
        this.g = new JavaScriptContextHolder(getJavaScriptContext());
        Trace.beginSection(xq7.V("ReactInstance.initialize#initTurboModules"));
        ArrayList arrayList = new ArrayList();
        ReactHostImpl reactHostImpl = k50Var.a;
        arrayList.add(new yu0(reactHostImpl.f, new fp5(reactHostImpl)));
        arrayList.addAll(d02Var.b);
        fs5 fs5Var = d02Var.d;
        fs5Var.getClass();
        List listB1 = gl0.b1(arrayList);
        fs5Var.a = listB1;
        ArrayList arrayList2 = ((ec1) fs5Var).b;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ml0.n0(arrayList3, (Iterable) ((Function1) it.next()).invoke(k50Var));
        }
        DefaultTurboModuleManagerDelegate defaultTurboModuleManagerDelegate = new DefaultTurboModuleManagerDelegate(k50Var, listB1, arrayList3, null);
        RuntimeExecutor unbufferedRuntimeExecutor = getUnbufferedRuntimeExecutor();
        this.b = new TurboModuleManager(unbufferedRuntimeExecutor, defaultTurboModuleManagerDelegate, getJSCallInvokerHolder(), getNativeMethodCallInvokerHolder());
        Trace.endSection();
        Trace.beginSection(xq7.V("ReactInstance.initialize#initFabric"));
        r57 r57Var = new r57(arrayList, this.a);
        this.d = r57Var;
        ComponentNameResolverBinding.install(unbufferedRuntimeExecutor, new no2(this));
        if (ak4.c.useNativeViewConfigsInBridgelessMode()) {
            HashMap map = new HashMap();
            UIConstantsProviderBinding.install(unbufferedRuntimeExecutor, new jf4(20), new tp5(this, map), new tp5(this, map));
        }
        EventBeatManager eventBeatManager = new EventBeatManager();
        FabricUIManager fabricUIManager = new FabricUIManager(this.a, new gx7(r57Var), eventBeatManager);
        this.f = fabricUIManager;
        sn2.t(this.a);
        new FabricUIManagerBinding().register(getBufferedRuntimeExecutor(), getRuntimeScheduler(), fabricUIManager, eventBeatManager, componentFactory);
        fabricUIManager.initialize();
        Trace.endSection();
        Trace.endSection();
    }

    private final native long getJavaScriptContext();

    private final native NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private final native RuntimeScheduler getRuntimeScheduler();

    private final native RuntimeExecutor getUnbufferedRuntimeExecutor();

    private final native void handleMemoryPressureJs(int pressureLevel);

    private final native HybridData initHybrid(JSRuntimeFactory jsRuntimeFactory, MessageQueueThread jsMessageQueueThread, MessageQueueThread nativeModulesMessageQueueThread, JavaTimerManager timerManager, JSTimerExecutor jsTimerExecutor, ReactJsExceptionHandler jReactExceptionsManager, BindingsInstaller jBindingsInstaller, boolean isProfiling, ReactHostInspectorTarget reactHostInspectorTarget);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromAssets(AssetManager assetManager, String assetURL);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromFile(String fileName, String sourceURL);

    private final native void registerSegmentNative(int segmentId, String segmentPath);

    public final void c() {
        g12.a("ReactInstance", "ReactInstance.destroy() is called.");
        this.e.destroy();
        this.b.invalidate();
        this.f.invalidate();
        JavaTimerManager javaTimerManager = this.c;
        javaTimerManager.getClass();
        WeakHashMap weakHashMap = kr2.g;
        ReactApplicationContext reactApplicationContext = javaTimerManager.x;
        q23.t(reactApplicationContext).b.remove(javaTimerManager);
        reactApplicationContext.removeLifecycleEventListener(javaTimerManager);
        javaTimerManager.c();
        if (javaTimerManager.K) {
            javaTimerManager.z.d(in5.B, javaTimerManager.H);
            javaTimerManager.K = false;
        }
        this.mHybridData.resetNative();
        this.g.clear();
    }

    public final native void callFunctionOnModule(String moduleName, String methodName, NativeArray args);

    public final NativeModule d(String str) {
        NativeModule module;
        str.getClass();
        synchronized (this.b) {
            module = this.b.getModule(str);
        }
        return module;
    }

    public final void e(int i) {
        try {
            handleMemoryPressureJs(i);
        } catch (NullPointerException unused) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new ReactNoCrashSoftException("Native method handleMemoryPressureJs is called earlier than librninstance.so got ready."));
        }
    }

    public final void f(int i, String str) {
        registerSegmentNative(i, str);
    }

    public final void g(qt5 qt5Var) {
        qt5Var.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = qt5Var.a;
        g12.a("ReactInstance", "startSurface() is called with surface: " + surfaceHandlerBinding.getSurfaceId());
        Trace.beginSection(xq7.V("ReactInstance.startSurface"));
        rt5 rt5Var = (rt5) qt5Var.c.get();
        if (rt5Var == null) {
            a66.m("Starting surface without a view is not supported, use prerenderSurface instead.");
            return;
        }
        if (rt5Var.getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new bz2("surfaceView's is NOT equal to View.NO_ID before calling startSurface."));
            rt5Var.setId(-1);
        }
        boolean zIsRunning = surfaceHandlerBinding.isRunning();
        FabricUIManager fabricUIManager = this.f;
        if (zIsRunning) {
            fabricUIManager.attachRootView(surfaceHandlerBinding, rt5Var);
        } else {
            fabricUIManager.startSurface(surfaceHandlerBinding, qt5Var.b, rt5Var);
        }
        Trace.endSection();
    }

    public final native RuntimeExecutor getBufferedRuntimeExecutor();

    public final native CallInvokerHolderImpl getJSCallInvokerHolder();

    public final void h(qt5 qt5Var) {
        qt5Var.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = qt5Var.a;
        g12.a("ReactInstance", "stopSurface() is called with surface: " + surfaceHandlerBinding.getSurfaceId());
        this.f.stopSurface(surfaceHandlerBinding);
    }

    public final native void unregisterFromInspector();
}
