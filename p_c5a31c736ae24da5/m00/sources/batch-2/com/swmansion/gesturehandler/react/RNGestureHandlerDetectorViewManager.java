package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.dr1;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = RNGestureHandlerDetectorViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerDetectorViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Llj5;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Llj5;", "view", "Lcom/facebook/react/bridge/ReadableArray;", "value", "", "setHandlerTags", "(Llj5;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setModuleId", "(Llj5;I)V", "setVirtualChildren", "onDropViewInstance",
    "(Llj5;)V", "pointerEventsStr", "setPointerEvents", "(Llj5;Ljava/lang/String;)V", "mDelegate", "Lyw7;", "Companion", "mj5", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RNGestureHandlerDetectorViewManager extends ViewGroupManager<lj5> implements jx7 {
    public static final mj5 Companion = new mj5();
    public static final String REACT_CLASS = "RNGestureHandlerDetector";
    private final yw7 mDelegate;

    public RNGestureHandlerDetectorViewManager() {
        super(null, 1, null);
        this.mDelegate = new ha(this, 9);
    }

    public lj5 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        lj5 lj5Var = new lj5(reactContext);
        dr1 dr1Var = dr1.x;
        lj5Var.x = dr1Var;
        lj5Var.y = dr1Var;
        lj5Var.z = new LinkedHashSet();
        lj5Var.A = new LinkedHashSet();
        lj5Var.B = new LinkedHashSet();
        lj5Var.C = new LinkedHashMap();
        lj5Var.D = -1;
        return lj5Var;
    }

    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public yw7 getMDelegate() {
        return this.mDelegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onDropViewInstance(lj5 view) {
        view.getClass();
        view.l();
        super.onDropViewInstance((View) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public void setHandlerTags(lj5 view, ReadableArray value) {
        view.getClass();
        view.setHandlerTags(value);
    }

    public void setModuleId(lj5 view, int value) {
        view.getClass();
        view.setModuleId(value);
    }

    public void setPointerEvents(lj5 view, String pointerEventsStr) {
        view.getClass();
        z75.x.getClass();
        view.setPointerEvents(yk4.h(pointerEventsStr));
    }

    public void setVirtualChildren(lj5 view, ReadableArray value) {
        view.getClass();
        view.setVirtualChildren(value);
    }

    public /* bridge */ void setHandlerTags(View view, ReadableArray readableArray) {
        setHandlerTags((lj5) view, readableArray);
    }

    public /* bridge */ void setModuleId(View view, int i) {
        setModuleId((lj5) view, i);
    }

    public /* bridge */ void setVirtualChildren(View view, ReadableArray readableArray) {
        setVirtualChildren((lj5) view, readableArray);
    }

    public /* bridge */ void setPointerEvents(View view, String str) {
        setPointerEvents((lj5) view, str);
    }
}
