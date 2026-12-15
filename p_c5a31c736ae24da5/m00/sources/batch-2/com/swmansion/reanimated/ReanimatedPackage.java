package com.swmansion.reanimated;

import android.content.Context;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import com.razorpay.rn.RazorpayModuleImpl;
import com.swmansion.reanimated.view.REASharedTransitionBoundaryManager;
import com.testranker.android.MainApplication;
import defpackage.jq5;
import defpackage.oy;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swmansion/reanimated/ReanimatedPackage;", "Loy;", "Lcs5;", "<init>", "()V", "", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lcom/facebook/react/bridge/NativeModule;", "getModule", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;", "", "Lcom/facebook/react/uimanager/ViewManager;", "createViewManagers", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "Ljq5;", "getReactModuleInfoProvider", "()Ljq5;", "Lxp5;", "getReactInstanceManager", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Lxp5;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReanimatedPackage extends oy {
    @Override // defpackage.oy, defpackage.cs5
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactContext) {
        reactContext.getClass();
        return hl0.S(new REASharedTransitionBoundaryManager());
    }

    @Override // defpackage.oy
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        name.getClass();
        reactContext.getClass();
        if (name.equals(NativeReanimatedModuleSpec.NAME)) {
            return new ReanimatedModule(reactContext);
        }
        return null;
    }

    public final xp5 getReactInstanceManager(ReactApplicationContext reactContext) {
        reactContext.getClass();
        Context applicationContext = reactContext.getApplicationContext();
        applicationContext.getClass();
        int i = MainApplication.y;
        throw new RuntimeException("You should not use ReactNativeHost directly in the New Architecture");
    }

    @Override // defpackage.oy
    public jq5 getReactModuleInfoProvider() {
        HashMap map = new HashMap();
        Class cls = new Class[]{ReanimatedModule.class}[0];
        Annotation annotation = cls.getAnnotation(iq5.class);
        Objects.requireNonNull(annotation);
        iq5 iq5Var = (iq5) annotation;
        String strName = iq5Var.name();
        String strName2 = iq5Var.name();
        String name = cls.getName();
        boolean zCanOverrideExistingModule = iq5Var.canOverrideExistingModule();
        boolean zNeedsEagerInit = iq5Var.needsEagerInit();
        iq5Var.isCxxModule();
        map.put(strName, new ReactModuleInfo(strName2, name, zCanOverrideExistingModule, zNeedsEagerInit, true));
        return new xu0(map, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map getReactModuleInfoProvider$lambda$0(HashMap map) {
        return map;
    }
}
