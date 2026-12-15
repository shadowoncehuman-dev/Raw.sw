package com.swmansion.rnscreens;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "RNSModule")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0016\u0010%\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/swmansion/rnscreens/ScreensModule;", "Lcom/swmansion/rnscreens/NativeScreensModuleSpec;",
    "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "jsiPtr", "", "nativeInstall", "(J)V", "nativeUninstall", "()V", "setupFabric", "", "reactTag", "", "startTransition", "(Ljava/lang/Integer;)[I", "", ReactProgressBarViewManager.PROP_PROGRESS, "updateTransition", "(D)V", "", "canceled", "finishTransition", "(Ljava/lang/Integer;Z)V", "invalidate", "initialize", "", "getName", "()Ljava/lang/String;", "onHostResume", "onHostPause", "onHostDestroy", "Lcom/facebook/react/bridge/ReactApplicationContext;", "topScreenId", "I", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isActiveTransition", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/swmansion/rnscreens/NativeProxy;", "proxy", "Lcom/swmansion/rnscreens/NativeProxy;", "Companion", "zf6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreensModule extends NativeScreensModuleSpec implements LifecycleEventListener {
    public static final zf6 Companion = new zf6();
    public static final String NAME = "RNSModule";
    private final AtomicBoolean isActiveTransition;
    private NativeProxy proxy;
    private final ReactApplicationContext reactContext;
    private int topScreenId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreensModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.reactContext = reactApplicationContext;
        this.topScreenId = -1;
        this.isActiveTransition = new AtomicBoolean(false);
        try {
            System.loadLibrary("rnscreens");
            JavaScriptContextHolder javaScriptContextHolder = getReactApplicationContext().getJavaScriptContextHolder();
            if (javaScriptContextHolder != null) {
                nativeInstall(javaScriptContextHolder.get());
            } else {
                Log.e("[RNScreens]", "Could not install JSI bindings.");
            }
        } catch (UnsatisfiedLinkError unused) {
            Log.w("[RNScreens]", "Could not load RNScreens module.");
        }
    }

    private final void finishTransition(Integer reactTag, boolean canceled) {
        UiThreadUtil.assertOnUiThread();
        if (!this.isActiveTransition.get() || reactTag == null) {
            Log.e("[RNScreens]", "Unable to call `finishTransition` method before transition start.");
            return;
        }
        ReactApplicationContext reactApplicationContext = this.reactContext;
        reactApplicationContext.getClass();
        UIManager uIManagerT = t73.t(reactApplicationContext);
        View viewResolveView = uIManagerT != null ? uIManagerT.resolveView(reactTag.intValue()) : null;
        if (viewResolveView instanceof jf6) {
            if (canceled) {
                jf6 jf6Var = (jf6) viewResolveView;
                ArrayList arrayList = ((pe6) jf6Var).x;
                if (arrayList.size() < 2) {
                    of7.n("[RNScreens] Unable to run transition for less than 2 screens.");
                    return;
                }
                ov ovVarB = jf6Var.b();
                ScreenFragment screenFragment = (ScreenFragment) ((af6) bv0.d(2, arrayList));
                screenFragment.getClass();
                ovVarB.j(screenFragment);
                ovVarB.f();
            } else {
                jf6 jf6Var2 = (jf6) viewResolveView;
                fe6 topScreen = jf6Var2.getTopScreen();
                topScreen.getClass();
                if (jf6Var2.getContext() instanceof ReactContext) {
                    int iR = t73.r(jf6Var2.getContext());
                    Context context = jf6Var2.getContext();
                    context.getClass();
                    topScreen.getId();
                    t73.n((ReactContext) context).e(new r20(iR, topScreen.getId(), 18));
                }
            }
            this.isActiveTransition.set(false);
        }
        this.topScreenId = -1;
    }

    private final native void nativeInstall(long jsiPtr);

    private final native void nativeUninstall();

    private final void setupFabric() {
        NativeProxy nativeProxy;
        UIManager uIManagerT = t73.t(this.reactContext);
        if (uIManagerT == null || (nativeProxy = this.proxy) == null) {
            return;
        }
        nativeProxy.nativeAddMutationsListener((FabricUIManager) uIManagerT);
    }

    private final int[] startTransition(Integer reactTag) {
        jf6 jf6Var;
        ArrayList fragments;
        int size;
        UiThreadUtil.assertOnUiThread();
        if (this.isActiveTransition.get() || reactTag == null) {
            return new int[]{-1, -1};
        }
        this.topScreenId = -1;
        int[] iArr = {-1, -1};
        ReactApplicationContext reactApplicationContext = this.reactContext;
        reactApplicationContext.getClass();
        UIManager uIManagerT = t73.t(reactApplicationContext);
        View viewResolveView = uIManagerT != null ? uIManagerT.resolveView(reactTag.intValue()) : null;
        if (!(viewResolveView instanceof jf6) || (size = (fragments = (jf6Var = (jf6) viewResolveView).getFragments()).size()) <= 1) {
            return iArr;
        }
        this.isActiveTransition.set(true);
        ArrayList arrayList = ((pe6) jf6Var).x;
        if (arrayList.size() < 2) {
            of7.n("[RNScreens] Unable to run transition for less than 2 screens.");
            return null;
        }
        ov ovVarB = jf6Var.b();
        fe6 topScreen = jf6Var.getTopScreen();
        topScreen.getClass();
        uf2 fragment = topScreen.getFragment();
        fragment.getClass();
        ovVarB.j(fragment);
        ScreenFragment screenFragment = (ScreenFragment) ((af6) arrayList.get(arrayList.size() - 2));
        screenFragment.getClass();
        ovVarB.h(jf6Var.getId(), screenFragment, null, 1);
        uf2 fragment2 = topScreen.getFragment();
        fragment2.getClass();
        ovVarB.h(jf6Var.getId(), fragment2, null, 1);
        ovVarB.f();
        int id = ((ScreenStackFragment) fragments.get(size - 1)).e0().getId();
        this.topScreenId = id;
        iArr[0] = id;
        iArr[1] = ((ScreenStackFragment) fragments.get(size - 2)).e0().getId();
        return iArr;
    }

    private final void updateTransition(double progress) {
        int i;
        UiThreadUtil.assertOnUiThread();
        if (this.topScreenId == -1) {
            return;
        }
        float f = (float) progress;
        if (f == 0.0f) {
            i = 1;
        } else {
            i = f == 1.0f ? 2 : 3;
        }
        t73.o(this.reactContext).e(new vf6(t73.r(this.reactContext), this.topScreenId, f, true, true, (short) i));
    }

    @Override // com.swmansion.rnscreens.NativeScreensModuleSpec
    public String getName() {
        return "RNSModule";
    }

    public void initialize() {
        super.initialize();
        this.proxy = new NativeProxy();
        this.reactContext.addLifecycleEventListener(this);
        setupFabric();
    }

    public void invalidate() {
        super.invalidate();
        NativeProxy nativeProxy = this.proxy;
        if (nativeProxy != null) {
            nativeProxy.invalidateNative();
        }
        this.proxy = null;
        this.reactContext.removeLifecycleEventListener(this);
        nativeUninstall();
    }

    public void onHostDestroy() {
        NativeProxy nativeProxy = this.proxy;
        if (nativeProxy != null) {
            nativeProxy.cleanupExpiredMountingCoordinators();
        }
    }

    public void onHostResume() {
        setupFabric();
    }

    public void onHostPause() {
    }
}
