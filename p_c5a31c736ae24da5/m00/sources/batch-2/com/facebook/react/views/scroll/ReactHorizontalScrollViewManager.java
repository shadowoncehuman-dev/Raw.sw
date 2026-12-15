package com.facebook.react.views.scroll;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.ws5;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactHorizontalScrollViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 m2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001nB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u001aH\u0007¢\u0006\u0004\b%\u0010\u001eJ\u001f\u0010'\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001aH\u0007¢\u0006\u0004\b'\u0010\u001eJ" +
    "\u001f\u0010)\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010(\u001a\u00020 H\u0007¢\u0006\u0004\b)\u0010#J!\u0010+\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u001aH\u0007¢\u0006\u0004\b2\u0010\u001eJ\u001f\u00104\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u001aH\u0007¢\u0006\u0004\b4\u0010\u001eJ\u001f\u00106\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u001aH\u0007¢\u0006\u0004\b6\u0010\u001eJ\u001f\u00108\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u001aH\u0007¢\u0006\u0004\b8\u0010\u001eJ!\u0010:\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b:\u0010,J\u001f\u0010<\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u001aH\u0007¢\u0006\u0004\b<\u0010\u001eJ!\u0010=\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b=\u0010,J!\u0010>\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b>\u0010\u001eJ)\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bC\u0010DJ)\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bC\u0010EJ\u0017\u0010F\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u0002H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\u001c2\u0006\u0010?\u001a" +
    "\u00020\u00022\u0006\u0010I\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010O\u001a\u00020@H\u0007¢\u0006\u0004\bP\u0010QJ)\u0010T\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010R\u001a\u00020@2\u0006\u0010S\u001a\u00020 H\u0007¢\u0006\u0004\bT\u0010UJ#\u0010W\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bW\u0010,J)\u0010Y\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010R\u001a\u00020@2\u0006\u0010X\u001a\u00020 H\u0007¢\u0006\u0004\bY\u0010UJ)\u0010Z\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010R\u001a\u00020@2\b\u0010O\u001a\u0004\u0018\u00010@H\u0007¢\u0006\u0004\bZ\u0010[J!\u0010]\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b]\u0010,J\u001f\u0010^\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b^\u0010\u001eJ\u001f\u0010`\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020_H\u0007¢\u0006\u0004\b`\u0010aJ!\u0010c\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010bH\u0007¢\u0006\u0004\bc\u0010dJ!\u0010e\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010bH\u0007¢\u0006\u0004\be\u0010dJ!\u0010g\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bg\u0010,J\u001f\u0010i\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010h\u001a\u00020@H\u0007¢\u0006\u0004\bi\u0010QJ!\u0010k\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010j\u001a\u00020\u001aH\u0007¢\u0006\u0004\bk\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010l¨\u0006o"}, d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;",
    "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lpo5;", "Lws5;", "Lmf2;", "fpsListener", "<init>", "(Lmf2;)V", "Lz97;", "reactContext", "view", "prepareToRecycleView", "(Lz97;Lpo5;)Lpo5;", "", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lz97;)Lpo5;", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lpo5;Lot5;Lzz6;)Ljava/lang/Object;", "", "value", "", "setScrollEnabled", "(Lpo5;Z)V", "setShowsHorizontalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Lpo5;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "scrollsChildToFocus", "setScrollsChildToFocus", "snapToInterval", "setSnapToInterval", "alignment", "setSnapToAlignment", "(Lpo5;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Lpo5;Lcom/facebook/react/bridge/ReadableArray;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "setOverScrollMode", "setNestedScrollEnabled", "scrollView", "", "commandId", "args", "receiveCommand", "(Lpo5;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lpo5;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Lpo5;)V", "Lxs5;", "data", "scrollTo", "(Lpo5;Lxs5;)V", "Lys5;", "scrollToEnd", "(Lpo5;Lys5;)V", "color", "setBottomFillColor", "(Lpo5;I)V", "index", "borderRadius", "setBorderRadius", "(Lpo5;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lpo5;ILjava/lang/Integer;)V", "overflow", "setOverflow", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Lpo5;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Lpo5;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle",
    "setScrollEventThrottle", "horizontal", "setHorizontal", "Lmf2;", "Companion", "qo5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactHorizontalScrollViewManager extends ViewGroupManager<po5> implements ws5 {
    public static final qo5 Companion = new qo5();
    public static final String REACT_CLASS = "AndroidHorizontalScrollView";
    private final mf2 fpsListener;

    public ReactHorizontalScrollViewManager(mf2 mf2Var) {
        super(null, 1, null);
        if (ak4.c.enableViewRecyclingForScrollView()) {
            setupViewRecycling();
        }
    }

    public po5 createViewInstance(z97 context) {
        context.getClass();
        return new po5(context);
    }

    @Override // defpackage.ws5
    public void flashScrollIndicators(po5 scrollView) {
        scrollView.getClass();
        scrollView.d();
    }

    public String getName() {
        return REACT_CLASS;
    }

    public po5 prepareToRecycleView(z97 reactContext, po5 view) {
        reactContext.getClass();
        view.getClass();
        po5 po5Var = (po5) super.prepareToRecycleView(reactContext, (View) view);
        if (po5Var != null) {
            po5Var.i();
            if (po5Var.getParent() != null) {
                ViewParent parent = po5Var.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeView(po5Var);
            }
        }
        return po5Var;
    }

    public void receiveCommand(po5 scrollView, String commandId, ReadableArray args) {
        scrollView.getClass();
        commandId.getClass();
        pb6.O(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.ws5
    public void scrollTo(po5 scrollView, xs5 data) {
        scrollView.getClass();
        data.getClass();
        int i = data.b;
        OverScroller overScroller = scrollView.z;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        boolean z = data.c;
        int i2 = data.a;
        if (z) {
            scrollView.c(i2, i);
        } else {
            scrollView.scrollTo(i2, i);
        }
    }

    @Override // defpackage.ws5
    public void scrollToEnd(po5 scrollView, ys5 data) {
        scrollView.getClass();
        data.getClass();
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on HorizontalScrollView without child");
        }
        int paddingRight = scrollView.getPaddingRight() + childAt.getWidth();
        OverScroller overScroller = scrollView.z;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.a) {
            scrollView.c(paddingRight, scrollView.getScrollY());
        } else {
            scrollView.scrollTo(paddingRight, scrollView.getScrollY());
        }
    }

    @ms5(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(po5 view, int index, Integer color) {
        view.getClass();
        qx4.M(view, zx3.y, color);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(po5 view, int index, float borderRadius) {
        if (view != null) {
            qx4.N(view, (r30) r30.L.get(index), Float.isNaN(borderRadius) ? null : new pq3(borderRadius, qq3.x));
        }
    }

    @ls5(name = "borderStyle")
    public final void setBorderStyle(po5 view, String borderStyle) {
        t30 t30VarL;
        if (view != null) {
            if (borderStyle == null) {
                t30VarL = null;
            } else {
                t30.x.getClass();
                t30VarL = pr2.l(borderStyle);
            }
            qx4.O(view, t30VarL);
        }
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(po5 view, int index, float width) {
        if (view != null) {
            qx4.P(view, (zx3) zx3.L.get(index), Float.valueOf(width));
        }
    }

    @ls5(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(po5 view, int color) {
        view.getClass();
        view.setEndFillColor(color);
    }

    @ls5(name = "contentOffset")
    public final void setContentOffset(po5 view, ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.scrollTo((int) ak4.E((float) (value.hasKey("x") ? value.getDouble("x") : 0.0d)), (int) ak4.E((float) (value.hasKey("y") ? value.getDouble("y") : 0.0d)));
        } else {
            view.scrollTo(0, 0);
        }
    }

    @ls5(name = "decelerationRate")
    public final void setDecelerationRate(po5 view, float decelerationRate) {
        view.getClass();
        view.setDecelerationRate(decelerationRate);
    }

    @ls5(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(po5 view, boolean disableIntervalMomentum) {
        view.getClass();
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @ls5(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(po5 view, Dynamic value) {
        ReadableMap readableMapAsMap;
        view.getClass();
        value.getClass();
        int i = ro5.a[value.getType().ordinal()];
        if (i == 1) {
            view.setFadingEdgeLengthStart(value.asInt());
            view.setFadingEdgeLengthEnd(value.asInt());
        } else if (i == 2 && (readableMapAsMap = value.asMap()) != null) {
            int i2 = (!readableMapAsMap.hasKey("start") || readableMapAsMap.getInt("start") <= 0) ? 0 : readableMapAsMap.getInt("start");
            int i3 = (!readableMapAsMap.hasKey("end") || readableMapAsMap.getInt("end") <= 0) ? 0 : readableMapAsMap.getInt("end");
            view.setFadingEdgeLengthStart(i2);
            view.setFadingEdgeLengthEnd(i3);
        }
        if (view.getFadingEdgeLengthStart() > 0 || view.getFadingEdgeLengthEnd() > 0) {
            view.setHorizontalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(ak4.E(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setHorizontalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @ls5(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(po5 view, ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.setMaintainVisibleContentPosition$ReactAndroid(new s04(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null));
        } else {
            view.setMaintainVisibleContentPosition$ReactAndroid(null);
        }
    }

    @ls5(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(po5 view, boolean value) {
        if (view != null) {
            WeakHashMap weakHashMap = nw7.a;
            view.setNestedScrollingEnabled(value);
        }
    }

    @ls5(name = "overScrollMode")
    public void setOverScrollMode(po5 view, String value) {
        view.getClass();
        view.setOverScrollMode(ht5.j(value));
    }

    @ls5(name = "overflow")
    public final void setOverflow(po5 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @ls5(name = "pagingEnabled")
    public final void setPagingEnabled(po5 view, boolean pagingEnabled) {
        view.getClass();
        view.setPagingEnabled(pagingEnabled);
    }

    @ls5(name = "persistentScrollbar")
    public final void setPersistentScrollbar(po5 view, boolean value) {
        view.getClass();
        view.setScrollbarFadingEnabled(!value);
    }

    @ls5(name = "pointerEvents")
    public final void setPointerEvents(po5 view, String pointerEventsStr) {
        view.getClass();
        z75.x.getClass();
        view.setPointerEvents(yk4.h(pointerEventsStr));
    }

    @ls5(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(po5 view, boolean removeClippedSubviews) {
        view.getClass();
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @ls5(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(po5 view, boolean value) {
        view.getClass();
        view.setScrollEnabled(value);
    }

    @ls5(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(po5 view, int scrollEventThrottle) {
        view.getClass();
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @ls5(name = "scrollPerfTag")
    public final void setScrollPerfTag(po5 view, String scrollPerfTag) {
        view.getClass();
        view.setScrollPerfTag(scrollPerfTag);
    }

    @ls5(defaultBoolean = true, name = "scrollsChildToFocus")
    public final void setScrollsChildToFocus(po5 view, boolean scrollsChildToFocus) {
        view.getClass();
        view.setScrollsChildToFocus(scrollsChildToFocus);
    }

    @ls5(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(po5 view, boolean sendMomentumEvents) {
        view.getClass();
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @ls5(defaultBoolean = true, name = "showsHorizontalScrollIndicator")
    public final void setShowsHorizontalScrollIndicator(po5 view, boolean value) {
        view.getClass();
        view.setHorizontalScrollBarEnabled(value);
    }

    @ls5(name = "snapToAlignment")
    public final void setSnapToAlignment(po5 view, String alignment) {
        view.getClass();
        view.setSnapToAlignment(ht5.k(alignment));
    }

    @ls5(name = "snapToEnd")
    public final void setSnapToEnd(po5 view, boolean snapToEnd) {
        view.getClass();
        view.setSnapToEnd(snapToEnd);
    }

    @ls5(name = "snapToInterval")
    public final void setSnapToInterval(po5 view, float snapToInterval) {
        view.getClass();
        view.setSnapInterval((int) (snapToInterval * sn2.n().density));
    }

    @ls5(name = "snapToOffsets")
    public final void setSnapToOffsets(po5 view, ReadableArray snapToOffsets) {
        view.getClass();
        if (snapToOffsets == null || snapToOffsets.size() == 0) {
            view.setSnapOffsets(null);
            return;
        }
        float f = sn2.n().density;
        ArrayList arrayList = new ArrayList();
        int size = snapToOffsets.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf((int) (snapToOffsets.getDouble(i) * ((double) f))));
        }
        view.setSnapOffsets(arrayList);
    }

    @ls5(name = "snapToStart")
    public final void setSnapToStart(po5 view, boolean snapToStart) {
        view.getClass();
        view.setSnapToStart(snapToStart);
    }

    public Object updateState(po5 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper(stateWrapper);
        gr5 gr5Var = ak4.c;
        if (!gr5Var.enableViewCulling() && !gr5Var.useTraitHiddenOnAndroid()) {
            return null;
        }
        ht5.h(view, stateWrapper);
        return null;
    }

    public void receiveCommand(po5 scrollView, int commandId, ReadableArray args) {
        scrollView.getClass();
        pb6.N(this, scrollView, commandId, args);
    }

    public /* synthetic */ ReactHorizontalScrollViewManager(mf2 mf2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mf2Var);
    }

    public ReactHorizontalScrollViewManager() {
        this(null, 1, null);
    }

    @ls5(name = "horizontal")
    public final void setHorizontal(po5 view, boolean horizontal) {
    }
}
