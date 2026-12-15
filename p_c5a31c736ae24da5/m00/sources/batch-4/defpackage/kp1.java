package defpackage;

import android.util.Log;
import com.ReactNativeBlobUtil.ReactNativeBlobUtil;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import com.margelo.nitro.NitroModules;
import com.swmansion.rnscreens.ModalScreenViewManager;
import com.swmansion.rnscreens.ScreenContainerViewManager;
import com.swmansion.rnscreens.ScreenContentWrapperManager;
import com.swmansion.rnscreens.ScreenFooterManager;
import com.swmansion.rnscreens.ScreenStackHeaderConfigViewManager;
import com.swmansion.rnscreens.ScreenStackHeaderSubviewManager;
import com.swmansion.rnscreens.ScreenStackViewManager;
import com.swmansion.rnscreens.ScreenViewManager;
import com.swmansion.rnscreens.ScreensModule;
import com.swmansion.rnscreens.SearchBarManager;
import com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetContentWrapperViewManager;
import com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetHostViewManager;
import com.swmansion.rnscreens.gamma.scrollviewmarker.ScrollViewMarkerViewManager;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigViewManager;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewViewManager;
import com.swmansion.rnscreens.gamma.stack.host.StackHostViewManager;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenViewManager;
import com.swmansion.rnscreens.gamma.tabs.host.TabsHostViewManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenViewManager;
import com.swmansion.rnscreens.safearea.SafeAreaViewManager;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import com.th3rdwave.safeareacontext.SafeAreaContextModule;
import com.th3rdwave.safeareacontext.SafeAreaProviderManager;
import com.zoontek.rnedgetoedge.EdgeToEdgeModule;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kp1 extends oy {
    public final /* synthetic */ int a;

    public /* synthetic */ kp1(int i) {
        this.a = i;
    }

    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                reactApplicationContext.getClass();
                ScreenDummyLayoutHelper screenDummyLayoutHelper = new ScreenDummyLayoutHelper();
                screenDummyLayoutHelper.C = ea0.z;
                screenDummyLayoutHelper.D = new WeakReference(reactApplicationContext);
                try {
                    System.loadLibrary("react_codegen_rnscreens");
                    break;
                } catch (UnsatisfiedLinkError unused) {
                    Log.w("ScreenDummyLayoutHelper", "[RNScreens] Failed to load react_codegen_rnscreens library.");
                }
                ScreenDummyLayoutHelper.H = new WeakReference(screenDummyLayoutHelper);
                screenDummyLayoutHelper.b(reactApplicationContext);
                reactApplicationContext.addLifecycleEventListener(screenDummyLayoutHelper);
                LifecycleEventListener lifecycleEventListener = q53.x;
                if (q53.B) {
                    Log.w("[RNScreens]", "InsetObserverProxy registers on new context while it has not been invalidated on the old one. Please report this as issue at https://github.com/software-mansion/react-native-screens/issues");
                }
                q53.B = true;
                reactApplicationContext.addLifecycleEventListener(lifecycleEventListener);
                return hl0.T(new ViewManager[]{new ScreenContainerViewManager(), new ScreenViewManager(), new ModalScreenViewManager(), new ScreenStackViewManager(), new ScreenStackHeaderConfigViewManager(), new ScreenStackHeaderSubviewManager(), new SearchBarManager(), new ScreenFooterManager(), new ScreenContentWrapperManager(), new TabsHostViewManager(), new TabsScreenViewManager(), new SafeAreaViewManager(), new StackHostViewManager(), new StackScreenViewManager(), new ScrollViewMarkerViewManager(), new StackHeaderConfigViewManager(), new StackHeaderSubviewViewManager(), new FormSheetHostViewManager(), new FormSheetContentWrapperViewManager()});
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
            default:
                return super.createViewManagers(reactApplicationContext);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                reactApplicationContext.getClass();
                return hl0.T(new ViewManager[]{new SafeAreaProviderManager(), new com.th3rdwave.safeareacontext.SafeAreaViewManager()});
        }
    }

    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case 0:
                str.getClass();
                reactApplicationContext.getClass();
                if (str.equals("RNEdgeToEdge")) {
                    return new EdgeToEdgeModule(reactApplicationContext);
                }
                return null;
            case 1:
                str.getClass();
                reactApplicationContext.getClass();
                if (str.equals("NitroModules")) {
                    return new NitroModules(reactApplicationContext);
                }
                return null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                str.getClass();
                reactApplicationContext.getClass();
                if (str.equals("RNSModule")) {
                    return new ScreensModule(reactApplicationContext);
                }
                return null;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (str.equals("ReactNativeBlobUtil")) {
                    return new ReactNativeBlobUtil(reactApplicationContext);
                }
                return null;
            default:
                str.getClass();
                reactApplicationContext.getClass();
                if (str.equals("RNCSafeAreaContext")) {
                    return new SafeAreaContextModule(reactApplicationContext);
                }
                return null;
        }
    }

    public final jq5 getReactModuleInfoProvider() {
        switch (this.a) {
            case 0:
                return new v41(1);
            case 1:
                return new v41(4);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new v41(7);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new v41(9);
            default:
                HashMap map = new HashMap();
                Class cls = new Class[]{SafeAreaContextModule.class}[0];
                iq5 iq5Var = (iq5) cls.getAnnotation(iq5.class);
                if (iq5Var != null) {
                    String strName = iq5Var.name();
                    String strName2 = iq5Var.name();
                    String name = cls.getName();
                    boolean zNeedsEagerInit = iq5Var.needsEagerInit();
                    iq5Var.isCxxModule();
                    map.put(strName, new ReactModuleInfo(strName2, name, true, zNeedsEagerInit, true));
                }
                return new xu0(map, 0);
        }
    }
}
