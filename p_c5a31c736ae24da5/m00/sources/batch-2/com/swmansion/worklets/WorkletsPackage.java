package com.swmansion.worklets;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.jq5;
import defpackage.oy;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/swmansion/worklets/WorkletsPackage;", "Loy;", "Lcs5;", "<init>", "()V", "", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lcom/facebook/react/bridge/NativeModule;", "getModule", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;", "Ljq5;", "getReactModuleInfoProvider", "()Ljq5;", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WorkletsPackage extends oy {
    @Override // defpackage.oy
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        name.getClass();
        reactContext.getClass();
        if (name.equals("WorkletsModule")) {
            return new WorkletsModule(reactContext);
        }
        return null;
    }

    @Override // defpackage.oy
    public jq5 getReactModuleInfoProvider() {
        HashMap map = new HashMap();
        Class cls = new Class[]{WorkletsModule.class}[0];
        Annotation annotation = cls.getAnnotation(iq5.class);
        if (annotation == null) {
            a66.m("Required value was null.");
            return null;
        }
        iq5 iq5Var = (iq5) annotation;
        String strName = iq5Var.name();
        String strName2 = iq5Var.name();
        String name = cls.getName();
        boolean zCanOverrideExistingModule = iq5Var.canOverrideExistingModule();
        boolean zNeedsEagerInit = iq5Var.needsEagerInit();
        iq5Var.isCxxModule();
        map.put(strName, new ReactModuleInfo(strName2, name, zCanOverrideExistingModule, zNeedsEagerInit, true));
        return new xu0(map, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map getReactModuleInfoProvider$lambda$0(HashMap map) {
        return map;
    }
}
