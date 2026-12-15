package com.facebook.react.views.virtual.view;

import android.view.View;
import com.facebook.react.views.view.ReactClippingViewManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactVirtualViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001d\u0010\u001eR0\u0010!\u001a\u001e\u0012\f\u0012\n  *\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n  *\u0004\u0018\u00010\u00000\u00000\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/facebook/react/views/virtual/view/ReactVirtualViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lxu5;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lxu5;", "view", "", "value", "", "setInitialHidden", "(Lxu5;Z)V", "", "setRenderState",
    "(Lxu5;I)V", "nativeId", "setNativeId", "(Lxu5;Ljava/lang/String;)V", "addEventEmitters", "(Lz97;Lxu5;)V", "prepareToRecycleView", "(Lz97;Lxu5;)Lxu5;", "Lhz7;", "kotlin.jvm.PlatformType", "_delegate", "Lhz7;", "Companion", "yu5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactVirtualViewManager extends ReactClippingViewManager<xu5> implements jx7 {
    public static final yu5 Companion = new yu5();
    public static final String REACT_CLASS = "VirtualView";
    private final hz7 _delegate = new hz7(this);

    public void addEventEmitters(z97 reactContext, xu5 view) {
        reactContext.getClass();
        view.getClass();
        view.setModeChangeEmitter$ReactAndroid(new qv4(view.getId(), t73.r(reactContext), t73.n(reactContext)));
    }

    public xu5 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new xu5(reactContext);
    }

    public yw7 getDelegate() {
        return this._delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public xu5 prepareToRecycleView(z97 reactContext, xu5 view) {
        reactContext.getClass();
        view.getClass();
        view.recycleView$ReactAndroid();
        return (xu5) super.prepareToRecycleView(reactContext, (View) view);
    }

    @ls5(name = "initialHidden")
    public void setInitialHidden(xu5 view, boolean value) {
        view.getClass();
        if (view.getMode$ReactAndroid() == null) {
            view.setMode$ReactAndroid(value ? iz7.A : iz7.y);
        }
    }

    public void setNativeId(xu5 view, String nativeId) {
        view.getClass();
        super.setNativeId((View) view, nativeId);
    }

    public /* bridge */ void setRemoveClippedSubviews(View view, boolean z) {
        setRemoveClippedSubviews((uu5) view, z);
    }

    @ls5(name = "renderState")
    public void setRenderState(xu5 view, int value) {
        lz7 lz7Var;
        view.getClass();
        if (value != 1) {
            lz7Var = value != 2 ? lz7.x : lz7.z;
        } else {
            lz7Var = lz7.y;
        }
        view.setRenderState$ReactAndroid(lz7Var);
    }

    public /* bridge */ void setInitialHidden(View view, boolean z) {
        setInitialHidden((xu5) view, z);
    }

    public /* bridge */ void setRenderState(View view, int i) {
        setRenderState((xu5) view, i);
    }
}
