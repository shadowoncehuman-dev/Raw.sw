package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = RNGestureHandlerRootViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001b0\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerRootViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lwj5;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lwj5;", "view", "", "onDropViewInstance", "(Lwj5;)V", "", "value", "setModuleId", "(Lwj5;I)V", "", "active", "setUnstable_forceActive", "(Lwj5;Z)V", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "mDelegate", "Lyw7;", "Companion", "xj5", "react-native-gesture-handler_release"},
    k = 1, mv = {2, 2, 0}, xi = 48)
public final class RNGestureHandlerRootViewManager extends ViewGroupManager<wj5> implements jx7 {
    public static final xj5 Companion = new xj5();
    public static final String REACT_CLASS = "RNGestureHandlerRootView";
    private final yw7 mDelegate;

    public RNGestureHandlerRootViewManager() {
        super(null, 1, null);
        this.mDelegate = new ha(this, 10);
    }

    public wj5 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        wj5 wj5Var = new wj5(reactContext);
        wj5Var.x = -1;
        return wj5Var;
    }

    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public yw7 getMDelegate() {
        return this.mDelegate;
    }

    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("onGestureHandlerEvent", x14.V(new Pair[]{new Pair("registrationName", "onGestureHandlerEvent")})), new Pair("onGestureHandlerStateChange", x14.V(new Pair[]{new Pair("registrationName", "onGestureHandlerStateChange")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onDropViewInstance(wj5 view) {
        view.getClass();
        vj5 vj5Var = view.A;
        if (vj5Var != null) {
            vj5Var.b();
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public void setModuleId(wj5 view, int value) {
        view.getClass();
        view.setModuleId(value);
    }

    @ls5(name = "unstable_forceActive")
    public void setUnstable_forceActive(wj5 view, boolean active) {
        view.getClass();
        view.setUnstableForceActive(active);
    }

    public /* bridge */ void setModuleId(View view, int i) {
        setModuleId((wj5) view, i);
    }

    public /* bridge */ void setUnstable_forceActive(View view, boolean z) {
        setUnstable_forceActive((wj5) view, z);
    }
}
