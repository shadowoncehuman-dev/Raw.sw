package com.swmansion.gesturehandler.react;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.turbomodule.core.interfaces.BindingsInstallerHolder;
import com.facebook.react.turbomodule.core.interfaces.TurboModuleWithJSIBindings;
import com.facebook.soloader.SoLoader;
import com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec;
import defpackage.l70;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "RNGestureHandlerModule")
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0001PB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0082 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u0082 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bH\u0082 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000fH\u0082 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"H\u0017¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b,\u0010+J\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010-\u001a\u00020\rH\u0017¢\u0006\u0004\b.\u0010+J\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000fH\u0017¢\u0006\u0004\b1\u0010\u001fJ\u000f\u00102\u001a\u00020\u001bH\u0017¢\u0006\u0004\b2\u0010\u001dJ\u001f\u00103\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0007¢\u0006\u0004\b3\u0010\u0014J\u000f\u00104\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u0010\u001aJ\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u0010\u001fJ\u0015\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00107\u001a\u000206¢\u0006\u0004\b:\u00109R\u0014\u0010;\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u0002060C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010F\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bF\u0010G\u0012\u0004\bH\u0010\u001fR\u0016\u0010I\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q"},
    d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;", "Lcom/swmansion/gesturehandler/NativeRNGestureHandlerModuleSpec;", "Lcom/facebook/react/turbomodule/core/interfaces/TurboModuleWithJSIBindings;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lmm2;", "T", "", "handlerName", "", "handlerTag", "Lcom/facebook/react/bridge/ReadableMap;", "config", "", "createGestureHandlerHelper", "(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;)V", "newState", "setGestureStateSync", "(II)V", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/react/turbomodule/core/interfaces/BindingsInstallerHolder;", "getBindingsInstallerCxx", "()Lcom/facebook/react/turbomodule/core/interfaces/BindingsInstallerHolder;", "", "installUIRuntimeBindingsNative", "()Z", "invalidateNative", "()V", "getName", "()Ljava/lang/String;", "", "handlerTagDouble", "createGestureHandler", "(Ljava/lang/String;DLcom/facebook/react/bridge/ReadableMap;)V", "viewTagDouble", "actionTypeDouble", "attachGestureHandler", "(DDD)V", "setGestureHandlerConfig", "(DLcom/facebook/react/bridge/ReadableMap;)V", "updateGestureHandlerConfig", "relations", "configureRelations", "dropGestureHandler", "(D)V", "flushOperations", "installUIRuntimeBindings", "setGestureHandlerState", "getBindingsInstaller", "invalidate", "Lvj5;", "root", "registerRootHelper", "(Lvj5;)V", "unregisterRootHelper", "moduleId", "I", "Loj5;", "eventDispatcher", "Loj5;", "Lqj5;", "interactionManager", "Lqj5;", "", "roots", "Ljava/util/List;", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "uiRuntimeDecorated", "Z", "Ltj5;", "getRegistry", "()Ltj5;", "registry", "Companion", "rj5", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RNGestureHandlerModule extends NativeRNGestureHandlerModuleSpec implements TurboModuleWithJSIBindings {
    public static final String NAME = "RNGestureHandlerModule";
    private static int nextModuleId;
    private final oj5 eventDispatcher;
    private final qj5 interactionManager;
    private HybridData mHybridData;
    private final int moduleId;
    private final List<vj5> roots;
    private boolean uiRuntimeDecorated;
    public static final rj5 Companion = new rj5();
    private static final Map<Integer, tj5> registries = new LinkedHashMap();
    private static final Map<Integer, WeakReference<RNGestureHandlerModule>> modules = new ConcurrentHashMap();

    static {
        SoLoader.m("gesturehandler");
    }

    public RNGestureHandlerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        int i = nextModuleId;
        nextModuleId = i + 1;
        this.moduleId = i;
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        reactApplicationContext2.getClass();
        this.eventDispatcher = new oj5(reactApplicationContext2);
        this.interactionManager = new qj5();
        this.roots = new ArrayList();
        this.mHybridData = initHybrid();
        registries.put(Integer.valueOf(i), new tj5());
        modules.put(Integer.valueOf(i), new WeakReference<>(this));
    }

    private final <T extends mm2> void createGestureHandlerHelper(String handlerName, int handlerTag, ReadableMap config) {
        l70 l70Var;
        if (getRegistry().f(handlerTag) != null) {
            a66.m(bv0.g("Handler with tag ", handlerTag, " already exists. Please ensure that no Gesture instance is used across multiple GestureDetectors."));
            return;
        }
        handlerName.getClass();
        int i = 0;
        while (true) {
            if (i >= 9) {
                l70Var = null;
                break;
            }
            l70Var = pj5.a[i];
            if (l70Var.p().equals(handlerName)) {
                break;
            } else {
                i++;
            }
        }
        if (l70Var == null) {
            jf4.p("Invalid handler name ".concat(handlerName));
            return;
        }
        mm2 mm2VarE = l70Var.e(getReactApplicationContext());
        mm2VarE.d = handlerTag;
        mm2VarE.G = this.eventDispatcher;
        getRegistry().h(mm2VarE);
        this.interactionManager.a(mm2VarE, config);
        mm2VarE.B();
        l70Var.Q(mm2VarE, config);
    }

    private final native BindingsInstallerHolder getBindingsInstallerCxx();

    private final tj5 getRegistry() {
        tj5 tj5Var = registries.get(Integer.valueOf(this.moduleId));
        tj5Var.getClass();
        return tj5Var;
    }

    private final native HybridData initHybrid();

    private final native boolean installUIRuntimeBindingsNative();

    private final native void invalidateNative();

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGestureStateSync(int handlerTag, int newState) {
        UiThreadUtil.assertOnUiThread();
        mm2 mm2VarF = getRegistry().f(handlerTag);
        if (mm2VarF != null) {
            if (newState == 4) {
                if (mm2VarF.h != 2) {
                    return;
                }
                lj5 lj5Var = mm2VarF.g;
                if (lj5Var != null) {
                    lj5Var.n(mm2VarF);
                }
            }
            if (newState == 1) {
                mm2VarF.m();
                return;
            }
            if (newState == 2) {
                mm2VarF.d();
                return;
            }
            if (newState == 3) {
                mm2VarF.e();
            } else if (newState == 4) {
                mm2VarF.a(true);
            } else {
                if (newState != 5) {
                    return;
                }
                mm2VarF.k();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void attachGestureHandler(double handlerTagDouble, double viewTagDouble, double actionTypeDouble) {
        int i = (int) handlerTagDouble;
        if (getRegistry().a(i, (int) viewTagDouble, (int) actionTypeDouble, null)) {
            return;
        }
        jf4.p(bv0.g("Handler with tag ", i, " does not exists"));
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void configureRelations(double handlerTagDouble, ReadableMap relations) {
        relations.getClass();
        int i = (int) handlerTagDouble;
        mm2 mm2VarF = getRegistry().f(i);
        if (mm2VarF == null) {
            return;
        }
        qj5 qj5Var = this.interactionManager;
        qj5Var.a.remove(i);
        qj5Var.b.remove(i);
        qj5Var.c.remove(i);
        this.interactionManager.a(mm2VarF, relations);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void createGestureHandler(String handlerName, double handlerTagDouble, ReadableMap config) {
        handlerName.getClass();
        config.getClass();
        createGestureHandlerHelper(handlerName, (int) handlerTagDouble, config);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void dropGestureHandler(double handlerTagDouble) {
        int i = (int) handlerTagDouble;
        qj5 qj5Var = this.interactionManager;
        qj5Var.a.remove(i);
        qj5Var.b.remove(i);
        qj5Var.c.remove(i);
        getRegistry().e(i);
    }

    public BindingsInstallerHolder getBindingsInstaller() {
        return getBindingsInstallerCxx();
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    public String getName() {
        return "RNGestureHandlerModule";
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public boolean installUIRuntimeBindings() {
        if (!this.uiRuntimeDecorated) {
            this.uiRuntimeDecorated = installUIRuntimeBindingsNative();
        }
        return this.uiRuntimeDecorated;
    }

    public void invalidate() {
        tj5 registry = getRegistry();
        synchronized (registry) {
            registry.a.clear();
            registry.b.clear();
            registry.c.clear();
        }
        qj5 qj5Var = this.interactionManager;
        qj5Var.a.clear();
        qj5Var.b.clear();
        qj5Var.c.clear();
        synchronized (this.roots) {
            while (!this.roots.isEmpty()) {
                this.roots.size();
                this.roots.get(0).b();
                this.roots.size();
            }
        }
        registries.remove(Integer.valueOf(this.moduleId));
        modules.remove(Integer.valueOf(this.moduleId));
        invalidateNative();
        super.invalidate();
    }

    public final void registerRootHelper(vj5 root) {
        root.getClass();
        synchronized (this.roots) {
            this.roots.contains(root);
            this.roots.add(root);
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void setGestureHandlerConfig(double handlerTagDouble, ReadableMap config) {
        l70 l70Var;
        config.getClass();
        mm2 mm2VarF = getRegistry().f((int) handlerTagDouble);
        if (mm2VarF == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 9) {
                l70Var = null;
                break;
            }
            l70Var = pj5.a[i];
            if (l70Var.r().equals(mm2VarF.getClass())) {
                break;
            } else {
                i++;
            }
        }
        if (l70Var == null) {
            return;
        }
        mm2VarF.B();
        l70Var.Q(mm2VarF, config);
    }

    public final void setGestureHandlerState(int handlerTag, int newState) {
        if (UiThreadUtil.isOnUiThread()) {
            setGestureStateSync(handlerTag, newState);
        } else {
            UiThreadUtil.runOnUiThread(new x50(this, handlerTag, newState, 2));
        }
    }

    public final void unregisterRootHelper(vj5 root) {
        root.getClass();
        synchronized (this.roots) {
            this.roots.remove(root);
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void updateGestureHandlerConfig(double handlerTagDouble, ReadableMap config) {
        l70 l70Var;
        config.getClass();
        mm2 mm2VarF = getRegistry().f((int) handlerTagDouble);
        if (mm2VarF == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 9) {
                l70Var = null;
                break;
            }
            l70Var = pj5.a[i];
            if (l70Var.r().equals(mm2VarF.getClass())) {
                break;
            } else {
                i++;
            }
        }
        if (l70Var == null) {
            return;
        }
        l70Var.Q(mm2VarF, config);
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void flushOperations() {
    }
}
