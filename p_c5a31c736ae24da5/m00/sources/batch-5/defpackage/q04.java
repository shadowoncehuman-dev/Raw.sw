package defpackage;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.FileReaderModule;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.clipboard.ClipboardModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.facebook.react.modules.devtoolsruntimesettings.ReactDevToolsRuntimeSettingsModule;
import com.facebook.react.modules.dialog.DialogModule;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nManagerModule;
import com.facebook.react.modules.image.ImageLoaderModule;
import com.facebook.react.modules.intent.IntentModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.modules.reactdevtoolssettings.ReactDevToolsSettingsManagerModule;
import com.facebook.react.modules.share.ShareModule;
import com.facebook.react.modules.sound.SoundManagerModule;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.facebook.react.modules.toast.ToastModule;
import com.facebook.react.modules.vibration.VibrationModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactNestedScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.SelectableTextViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.react.views.virtual.view.ReactVirtualViewManager;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q04 extends oy implements zw7 {
    public final Map a;

    public q04() {
        ModuleSpec.Companion companion = ModuleSpec.Companion;
        this.a = x14.U(new Pair[]{new Pair("AndroidDrawerLayout", companion.viewManagerSpec(new du3(9))), new Pair("AndroidHorizontalScrollView", companion.viewManagerSpec(new du3(16))), new Pair("AndroidHorizontalScrollContentView", companion.viewManagerSpec(new du3(17))), new Pair("AndroidProgressBar", companion.viewManagerSpec(new du3(2))), new Pair("RCTSafeAreaView", companion.viewManagerSpec(new du3(3))), new Pair("RCTScrollView", companion.viewManagerSpec(new du3(4))), new Pair("AndroidSwitch", companion.viewManagerSpec(new du3(5))), new Pair("AndroidSwipeRefreshLayout", companion.viewManagerSpec(new du3(6))), new Pair("RCTImageView", companion.viewManagerSpec(new du3(7))), new Pair("RCTModalHostView", companion.viewManagerSpec(new du3(8))), new Pair("AndroidTextInput", companion.viewManagerSpec(new du3(10))), new Pair("RCTText", companion.viewManagerSpec(new du3(11))), new Pair("RCTSelectableText", companion.viewManagerSpec(new du3(12))), new Pair("RCTView", companion.viewManagerSpec(new du3(13))), new Pair("VirtualView", companion.viewManagerSpec(new du3(14))), new Pair("UnimplementedNativeView", companion.viewManagerSpec(new du3(15)))});
    }

    public final ViewManager createViewManager(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        str.getClass();
        ModuleSpec moduleSpec = (ModuleSpec) this.a.get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        ReactDrawerLayoutManager reactDrawerLayoutManager = new ReactDrawerLayoutManager();
        ReactHorizontalScrollViewManager reactHorizontalScrollViewManager = new ReactHorizontalScrollViewManager(null, 1, null);
        ReactHorizontalScrollContainerViewManager reactHorizontalScrollContainerViewManager = new ReactHorizontalScrollContainerViewManager();
        ReactProgressBarViewManager reactProgressBarViewManager = new ReactProgressBarViewManager();
        gr5 gr5Var = ak4.c;
        return hl0.T(new BaseViewManager[]{reactDrawerLayoutManager, reactHorizontalScrollViewManager, reactHorizontalScrollContainerViewManager, reactProgressBarViewManager, gr5Var.useNestedScrollViewAndroid() ? new ReactNestedScrollViewManager(null, 1, null) : new ReactScrollViewManager(null, 1, null), new ReactSwitchManager(), new ReactSafeAreaViewManager(), new SwipeRefreshLayoutManager(), new ReactImageManager(null, null, null, 7, null), new ReactModalHostManager(), new ReactTextInputManager(), gr5Var.enablePreparedTextLayout() ? new PreparedLayoutTextViewManager(null, 1, null) : new ReactTextViewManager(null, 1, null), new SelectableTextViewManager(null, 1, null), new ReactViewManager(), new ReactVirtualViewManager(), new ReactUnimplementedViewManager()});
    }

    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        reactApplicationContext.getClass();
        if (str.equals("AccessibilityInfo")) {
            return new AccessibilityInfoModule(reactApplicationContext);
        }
        if (str.equals("Appearance")) {
            return new AppearanceModule(reactApplicationContext, null, 2, null);
        }
        if (str.equals("AppState")) {
            return new AppStateModule(reactApplicationContext);
        }
        if (str.equals("BlobModule")) {
            return new BlobModule(reactApplicationContext);
        }
        if (str.equals("DevLoadingView")) {
            return new DevLoadingModule(reactApplicationContext);
        }
        FileReaderModule.Companion.getClass();
        if (str.equals(FileReaderModule.access$getNAME$cp())) {
            return new FileReaderModule(reactApplicationContext);
        }
        if (str.equals("Clipboard")) {
            return new ClipboardModule(reactApplicationContext);
        }
        if (str.equals("DialogManagerAndroid")) {
            return new DialogModule(reactApplicationContext);
        }
        if (str.equals("FrescoModule")) {
            return new FrescoModule(reactApplicationContext, true, null);
        }
        if (str.equals("I18nManager")) {
            return new I18nManagerModule(reactApplicationContext);
        }
        if (str.equals("ImageLoader")) {
            return new ImageLoaderModule(reactApplicationContext);
        }
        if (str.equals("ImageStoreManager")) {
            return new ImageStoreManager(reactApplicationContext);
        }
        if (str.equals("IntentAndroid")) {
            return new IntentModule(reactApplicationContext);
        }
        if (str.equals("NativeAnimatedModule")) {
            if (!ak4.c.cxxNativeAnimatedEnabled()) {
                return new NativeAnimatedModule(reactApplicationContext);
            }
        } else {
            if (str.equals("Networking")) {
                return new NetworkingModule(reactApplicationContext);
            }
            if (str.equals("PermissionsAndroid")) {
                return new PermissionsModule(reactApplicationContext);
            }
            if (str.equals("ShareModule")) {
                return new ShareModule(reactApplicationContext);
            }
            if (str.equals("StatusBarManager")) {
                return new StatusBarModule(reactApplicationContext);
            }
            if (str.equals("SoundManager")) {
                return new SoundManagerModule(reactApplicationContext);
            }
            if (str.equals("ToastAndroid")) {
                return new ToastModule(reactApplicationContext);
            }
            if (str.equals("Vibration")) {
                return new VibrationModule(reactApplicationContext);
            }
            if (str.equals("WebSocketModule")) {
                return new WebSocketModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsSettingsManager")) {
                return new ReactDevToolsSettingsManagerModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsRuntimeSettingsModule")) {
                return new ReactDevToolsRuntimeSettingsModule(reactApplicationContext);
            }
        }
        return null;
    }

    public final jq5 getReactModuleInfoProvider() {
        Class[] clsArr = (Class[]) zk.c0(new Class[]{AccessibilityInfoModule.class, AppearanceModule.class, AppStateModule.class, BlobModule.class, DevLoadingModule.class, FileReaderModule.class, ClipboardModule.class, DialogModule.class, FrescoModule.class, I18nManagerModule.class, ImageLoaderModule.class, ImageStoreManager.class, IntentModule.class, ak4.c.cxxNativeAnimatedEnabled() ? null : NativeAnimatedModule.class, NetworkingModule.class, PermissionsModule.class, ReactDevToolsSettingsManagerModule.class, ReactDevToolsRuntimeSettingsModule.class, ShareModule.class, StatusBarModule.class, SoundManagerModule.class, ToastModule.class, VibrationModule.class, WebSocketModule.class}).toArray(new Class[0]);
        ArrayList<Class> arrayList = new ArrayList();
        for (Class cls : clsArr) {
            if (cls.isAnnotationPresent(iq5.class)) {
                arrayList.add(cls);
            }
        }
        int iQ = y14.Q(il0.j0(arrayList, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Class cls2 : arrayList) {
            Annotation annotation = cls2.getAnnotation(iq5.class);
            if (annotation == null) {
                a66.m("Required value was null.");
                return null;
            }
            iq5 iq5Var = (iq5) annotation;
            String strName = iq5Var.name();
            String strName2 = iq5Var.name();
            String name = cls2.getName();
            boolean zCanOverrideExistingModule = iq5Var.canOverrideExistingModule();
            boolean zNeedsEagerInit = iq5Var.needsEagerInit();
            iq5Var.isCxxModule();
            linkedHashMap.put(strName, new ReactModuleInfo(strName2, name, zCanOverrideExistingModule, zNeedsEagerInit, TurboModule.class.isAssignableFrom(cls2)));
        }
        return new xu0(linkedHashMap, 3);
    }

    public final Collection getViewManagerNames(ReactApplicationContext reactApplicationContext) {
        return this.a.keySet();
    }

    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return gl0.b1(this.a.values());
    }
}
