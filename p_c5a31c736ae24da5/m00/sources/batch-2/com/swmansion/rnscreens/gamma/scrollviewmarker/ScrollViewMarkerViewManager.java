package com.swmansion.rnscreens.gamma.scrollviewmarker;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ScrollViewMarkerViewManager.REACT_CLASS)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u0017\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/swmansion/rnscreens/gamma/scrollviewmarker/ScrollViewMarkerViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ljg6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lyw7;", "getDelegate", "()Lyw7;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Ljg6;", "view", "", "onDropViewInstance", "(Ljg6;)V", "value", "setLeftScrollEdgeEffect", "(Ljg6;Ljava/lang/String;)V", "setTopScrollEdgeEffect", "setRightScrollEdgeEffect", "setBottomScrollEdgeEffect", "delegate",
    "Lyw7;", "Companion", "kg6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScrollViewMarkerViewManager extends ViewGroupManager<jg6> implements jx7 {
    public static final kg6 Companion = new kg6();
    public static final String REACT_CLASS = "RNSScrollViewMarker";
    private final yw7 delegate;

    public ScrollViewMarkerViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 21);
    }

    public jg6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new jg6(reactContext);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onDropViewInstance(jg6 view) {
        view.getClass();
        super.onDropViewInstance((View) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setBottomScrollEdgeEffect(View view, String str) {
        setBottomScrollEdgeEffect((jg6) view, str);
    }

    public /* bridge */ void setLeftScrollEdgeEffect(View view, String str) {
        setLeftScrollEdgeEffect((jg6) view, str);
    }

    public /* bridge */ void setRightScrollEdgeEffect(View view, String str) {
        setRightScrollEdgeEffect((jg6) view, str);
    }

    public /* bridge */ void setTopScrollEdgeEffect(View view, String str) {
        setTopScrollEdgeEffect((jg6) view, str);
    }

    public void setBottomScrollEdgeEffect(jg6 view, String value) {
    }

    public void setLeftScrollEdgeEffect(jg6 view, String value) {
    }

    public void setRightScrollEdgeEffect(jg6 view, String value) {
    }

    public void setTopScrollEdgeEffect(jg6 view, String value) {
    }
}
