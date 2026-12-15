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
import defpackage.eg6;
import defpackage.ws5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "RCTScrollView")
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0011\u0018\u0000 s2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001tB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010 \u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b \u0010\u0017J\u001f\u0010\"\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\"" +
    "\u0010\u001cJ!\u0010%\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0013H\u0007¢\u0006\u0004\b+\u0010\u0017J\u001f\u0010-\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0013H\u0007¢\u0006\u0004\b-\u0010\u0017J\u001f\u0010/\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0013H\u0007¢\u0006\u0004\b/\u0010\u0017J\u001f\u00101\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0007¢\u0006\u0004\b1\u0010\u0017J!\u00103\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b3\u0010)J\u001f\u00105\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0013H\u0007¢\u0006\u0004\b5\u0010\u0017J\u001f\u00108\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b:\u0010)J!\u0010;\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b;\u0010\u0017J\u001d\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000206\u0018\u00010<H\u0016¢\u0006\u0004\b=\u0010>J)\u0010B\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u0002062\b\u0010A\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\bB\u0010CJ)\u0010B\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\r2\b\u0010A\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bB\u0010DJ\u0017\u0010E\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0002H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\u00152\u0006" +
    "\u0010?\u001a\u00020\u00022\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ)\u0010M\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\u0006\u0010L\u001a\u00020\u0019H\u0007¢\u0006\u0004\bM\u0010NJ#\u0010P\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bP\u0010)J)\u0010R\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\u0006\u0010Q\u001a\u00020\u0019H\u0007¢\u0006\u0004\bR\u0010NJ+\u0010S\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\bS\u0010TJ!\u0010V\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010U\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bV\u0010)J\u001f\u0010X\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010H\u001a\u00020WH\u0016¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bZ\u0010\u0017J\u001f\u0010\\\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020[H\u0007¢\u0006\u0004\b\\\u0010]J!\u0010_\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010^H\u0007¢\u0006\u0004\b_\u0010`J!\u0010a\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010^H\u0007¢\u0006\u0004\ba\u0010`J)\u0010g\u001a\u0004\u0018\u00010f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010c\u001a\u00020b2\u0006\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\bg\u0010hJ\u001d\u0010i\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020f\u0018\u00010<H\u0016¢\u0006\u0004\bi\u0010>J!\u0010k\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010j\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bk\u0010)J\u001f\u0010m\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010l\u001a\u000206H\u0007¢\u0006\u0004\bm\u00109J!\u0010o\u001a" +
    "\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010n\u001a\u00020\u0013H\u0007¢\u0006\u0004\bo\u0010\u0017J\u001f\u0010q\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010p\u001a\u00020\u0013H\u0007¢\u0006\u0004\bq\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010r¨\u0006u"}, d2 = {"Lcom/facebook/react/views/scroll/ReactNestedScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lvr5;", "Lws5;", "Lmf2;", "fpsListener", "<init>", "(Lmf2;)V", "Lz97;", "reactContext", "view", "prepareToRecycleView", "(Lz97;Lvr5;)Lvr5;", "", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lz97;)Lvr5;", "", "value", "", "setScrollEnabled", "(Lvr5;Z)V", "setShowsVerticalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Lvr5;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "scrollsChildToFocus", "setScrollsChildToFocus", "snapToInterval", "setSnapToInterval", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Lvr5;Lcom/facebook/react/bridge/ReadableArray;)V", "alignment", "setSnapToAlignment", "(Lvr5;Ljava/lang/String;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "", "color", "setBottomFillColor", "(Lvr5;I)V", "setOverScrollMode", "setNestedScrollEnabled", "", "getCommandsMap", "()Ljava/util/Map;", "scrollView", "commandId", "args", "receiveCommand", "(Lvr5;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lvr5;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Lvr5;)V", "Lxs5;", "data", "scrollTo", "(Lvr5;Lxs5;)V", "index", "borderRadius", "setBorderRadius", "(Lvr5;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lvr5;ILjava/lang/Integer;)V", "overflow", "setOverflow",
    "Lys5;", "scrollToEnd", "(Lvr5;Lys5;)V", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Lvr5;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Lvr5;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lvr5;Lot5;Lzz6;)Ljava/lang/Object;", "getExportedCustomDirectEventTypeConstants", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "applyFix", "setIsInvertedVirtualizedList", "Lmf2;", "Companion", "wr5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactNestedScrollViewManager extends ViewGroupManager<vr5> implements ws5 {
    public static final wr5 Companion = new wr5();
    public static final String REACT_CLASS = "RCTScrollView";
    private final mf2 fpsListener;

    public ReactNestedScrollViewManager(mf2 mf2Var) {
        super(null, 1, null);
        if (ak4.c.enableViewRecyclingForScrollView()) {
            setupViewRecycling();
        }
    }

    public vr5 createViewInstance(z97 context) {
        context.getClass();
        return new vr5(context);
    }

    @Override // defpackage.ws5
    public void flashScrollIndicators(vr5 scrollView) {
        scrollView.getClass();
        scrollView.n();
    }

    public Map<String, Integer> getCommandsMap() {
        return x14.T(new Pair[]{new Pair("scrollTo", 1), new Pair("scrollToEnd", 2), new Pair("flashScrollIndicators", 3)});
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        Companion.getClass();
        eg6.x.getClass();
        exportedCustomDirectEventTypeConstants.putAll(x14.U(new Pair[]{new Pair(ck4.h(eg6.A), bv0.p("registrationName", "onScroll")), new Pair(ck4.h(eg6.y), bv0.p("registrationName", "onScrollBeginDrag")), new Pair(ck4.h(eg6.z), bv0.p("registrationName", "onScrollEndDrag")), new Pair(ck4.h(eg6.B), bv0.p("registrationName", "onMomentumScrollBegin")), new Pair(ck4.h(eg6.C), bv0.p("registrationName", "onMomentumScrollEnd"))}));
        return exportedCustomDirectEventTypeConstants;
    }

    public String getName() {
        return "RCTScrollView";
    }

    public vr5 prepareToRecycleView(z97 reactContext, vr5 view) {
        reactContext.getClass();
        view.getClass();
        vr5 vr5Var = (vr5) super.prepareToRecycleView(reactContext, (View) view);
        if (vr5Var != null) {
            vr5Var.G();
            if (vr5Var.getParent() != null) {
                ViewParent parent = vr5Var.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeView(vr5Var);
            }
        }
        return vr5Var;
    }

    public void receiveCommand(vr5 scrollView, String commandId, ReadableArray args) {
        scrollView.getClass();
        commandId.getClass();
        pb6.O(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.ws5
    public void scrollTo(vr5 scrollView, xs5 data) {
        scrollView.getClass();
        data.getClass();
        int i = data.b;
        OverScroller overScroller = scrollView.o0;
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
    public void scrollToEnd(vr5 scrollView, ys5 data) {
        scrollView.getClass();
        data.getClass();
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on ScrollView without child");
        }
        int paddingBottom = scrollView.getPaddingBottom() + childAt.getHeight();
        OverScroller overScroller = scrollView.o0;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.a) {
            scrollView.c(scrollView.getScrollX(), paddingBottom);
        } else {
            scrollView.scrollTo(scrollView.getScrollX(), paddingBottom);
        }
    }

    @ms5(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(vr5 view, int index, Integer color) {
        if (view != null) {
            qx4.M(view, zx3.y, color);
        }
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(vr5 view, int index, float borderRadius) {
        if (view != null) {
            qx4.N(view, (r30) r30.L.get(index), Float.isNaN(borderRadius) ? null : new pq3(borderRadius, qq3.x));
        }
    }

    @ls5(name = "borderStyle")
    public final void setBorderStyle(vr5 view, String borderStyle) {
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
    public final void setBorderWidth(vr5 view, int index, float width) {
        if (view != null) {
            qx4.P(view, (zx3) zx3.L.get(index), Float.valueOf(width));
        }
    }

    @ls5(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(vr5 view, int color) {
        view.getClass();
        view.setEndFillColor(color);
    }

    @ls5(customType = "Point", name = "contentOffset")
    public final void setContentOffset(vr5 view, ReadableMap value) {
        view.getClass();
        view.setContentOffset(value);
    }

    @ls5(name = "decelerationRate")
    public final void setDecelerationRate(vr5 view, float decelerationRate) {
        view.getClass();
        view.setDecelerationRate(decelerationRate);
    }

    @ls5(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(vr5 view, boolean disableIntervalMomentum) {
        view.getClass();
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @ls5(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(vr5 view, Dynamic value) {
        ReadableMap readableMapAsMap;
        view.getClass();
        value.getClass();
        int i = xr5.a[value.getType().ordinal()];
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
            view.setVerticalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(ak4.E(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setVerticalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @ls5(name = "isInvertedVirtualizedList")
    public final void setIsInvertedVirtualizedList(vr5 view, boolean applyFix) {
        view.getClass();
        if (applyFix) {
            view.setVerticalScrollbarPosition(1);
        } else {
            view.setVerticalScrollbarPosition(0);
        }
    }

    @ls5(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(vr5 view, ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.setMaintainVisibleContentPosition$ReactAndroid(new s04(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null));
        } else {
            view.setMaintainVisibleContentPosition$ReactAndroid(null);
        }
    }

    @ls5(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(vr5 view, boolean value) {
        if (view != null) {
            WeakHashMap weakHashMap = nw7.a;
            view.setNestedScrollingEnabled(value);
        }
    }

    @ls5(name = "overScrollMode")
    public void setOverScrollMode(vr5 view, String value) {
        view.getClass();
        view.setOverScrollMode(ht5.j(value));
    }

    @ls5(name = "overflow")
    public final void setOverflow(vr5 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @ls5(name = "pagingEnabled")
    public final void setPagingEnabled(vr5 view, boolean pagingEnabled) {
        view.getClass();
        view.setPagingEnabled(pagingEnabled);
    }

    @ls5(name = "persistentScrollbar")
    public final void setPersistentScrollbar(vr5 view, boolean value) {
        view.getClass();
        view.setScrollbarFadingEnabled(!value);
    }

    @ls5(name = "pointerEvents")
    public final void setPointerEvents(vr5 view, String pointerEventsStr) {
        view.getClass();
        z75.x.getClass();
        view.setPointerEvents(yk4.h(pointerEventsStr));
    }

    @ls5(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(vr5 view, boolean removeClippedSubviews) {
        view.getClass();
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @ls5(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(vr5 view, boolean value) {
        view.getClass();
        view.setScrollEnabled(value);
        view.setFocusable(value);
    }

    @ls5(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(vr5 view, int scrollEventThrottle) {
        view.getClass();
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @ls5(name = "scrollPerfTag")
    public final void setScrollPerfTag(vr5 view, String scrollPerfTag) {
        view.getClass();
        view.setScrollPerfTag(scrollPerfTag);
    }

    @ls5(defaultBoolean = true, name = "scrollsChildToFocus")
    public final void setScrollsChildToFocus(vr5 view, boolean scrollsChildToFocus) {
        view.getClass();
        view.setScrollsChildToFocus(scrollsChildToFocus);
    }

    @ls5(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(vr5 view, boolean sendMomentumEvents) {
        view.getClass();
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @ls5(defaultBoolean = true, name = "showsVerticalScrollIndicator")
    public final void setShowsVerticalScrollIndicator(vr5 view, boolean value) {
        view.getClass();
        view.setVerticalScrollBarEnabled(value);
    }

    @ls5(name = "snapToAlignment")
    public final void setSnapToAlignment(vr5 view, String alignment) {
        view.getClass();
        view.setSnapToAlignment(ht5.k(alignment));
    }

    @ls5(name = "snapToEnd")
    public final void setSnapToEnd(vr5 view, boolean snapToEnd) {
        view.getClass();
        view.setSnapToEnd(snapToEnd);
    }

    @ls5(name = "snapToInterval")
    public final void setSnapToInterval(vr5 view, float snapToInterval) {
        view.getClass();
        view.setSnapInterval((int) (snapToInterval * sn2.n().density));
    }

    @ls5(name = "snapToOffsets")
    public final void setSnapToOffsets(vr5 view, ReadableArray snapToOffsets) {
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
    public final void setSnapToStart(vr5 view, boolean snapToStart) {
        view.getClass();
        view.setSnapToStart(snapToStart);
    }

    public Object updateState(vr5 view, ot5 props, zz6 stateWrapper) {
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

    public void receiveCommand(vr5 scrollView, int commandId, ReadableArray args) {
        scrollView.getClass();
        pb6.N(this, scrollView, commandId, args);
    }

    public /* synthetic */ ReactNestedScrollViewManager(mf2 mf2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mf2Var);
    }

    public ReactNestedScrollViewManager() {
        this(null, 1, null);
    }

    @ls5(name = "horizontal")
    public final void setHorizontal(vr5 view, boolean horizontal) {
    }
}
