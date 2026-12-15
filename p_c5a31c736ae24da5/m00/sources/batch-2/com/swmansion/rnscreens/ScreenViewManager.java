package com.swmansion.rnscreens;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.de6;
import defpackage.ek8;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ScreenViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 j2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001kB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b$\u0010%J\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015¢\u0006\u0004\b\u0010\u0010\u001aJ!\u0010'\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u000f2" +
    "\u0006\u0010\f\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b*\u0010(J\u001f\u0010-\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b/\u0010(J!\u00101\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b1\u0010(J!\u00103\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b3\u0010(J!\u00105\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b5\u0010(J\u001f\u00107\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00106\u001a\u00020+H\u0016¢\u0006\u0004\b7\u0010.J\u001f\u00109\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010.J\u001f\u0010;\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010:\u001a\u00020+H\u0016¢\u0006\u0004\b;\u0010.J!\u0010=\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b=\u0010\u001aJ!\u0010?\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010>\u001a\u00020+H\u0016¢\u0006\u0004\b?\u0010.J!\u0010A\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010@\u001a\u00020+H\u0016¢\u0006\u0004\bA\u0010.J!\u0010B\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bD\u0010.J!\u0010E\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bE\u0010CJ\u001f\u0010F\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bF\u0010.J#" +
    "\u0010G\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bG\u0010(J!\u0010H\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bH\u0010.J!\u0010I\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\bI\u0010\u001aJ!\u0010J\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bJ\u0010.J!\u0010K\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bK\u0010.J#\u0010M\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bM\u0010NJ!\u0010O\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bO\u0010.J!\u0010P\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bP\u0010.J#\u0010Q\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bQ\u0010(J#\u0010R\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bR\u0010(J#\u0010S\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bS\u0010(J#\u0010T\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bT\u0010(J#\u0010U\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bU\u0010(J!\u0010V\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bV\u0010.J!\u0010W\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bW\u0010.J!\u0010X\u001a\u00020\u000f2\b" +
    "\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\bX\u0010.J!\u0010Z\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\\\u0010\u001aJ\u001f\u0010]\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\b]\u0010.J\u001f\u0010^\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b^\u0010\u0011J\u001f\u0010_\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\b_\u0010.J\u001f\u0010`\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b`\u0010\u001aJ!\u0010a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\ba\u0010(J\u001b\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0bH\u0016¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00020eH\u0014¢\u0006\u0004\bf\u0010gR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/swmansion/rnscreens/ScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lfe6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lfe6;", "view", "", "activityState", "", "setActivityState", "(Lfe6;F)V", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Lfe6;Landroid/view/View;I)V", "removeViewAt", "(Lfe6;I)V", "removeView", "(Lfe6;Landroid/view/View;)V", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lfe6;Lot5;Lzz6;)Ljava/lang/Object;", "onAfterUpdateTransaction", "(Lfe6;)V", "presentation", "setStackPresentation", "(Lfe6;Ljava/lang/String;)V", "animation", "setStackAnimation",
    "", "gestureEnabled", "setGestureEnabled", "(Lfe6;Z)V", "setReplaceAnimation", "screenOrientation", "setScreenOrientation", "statusBarAnimation", "setStatusBarAnimation", "statusBarStyle", "setStatusBarStyle", "statusBarHidden", "setStatusBarHidden", "navigationBarHidden", "setNavigationBarHidden", "nativeBackButtonDismissalEnabled", "setNativeBackButtonDismissalEnabled", "value", "setSheetElevation", "sheetShouldOverflowTopInset", "setSheetShouldOverflowTopInset", "sheetDefaultResizeAnimationEnabled", "setSheetDefaultResizeAnimationEnabled", "setStatusBarColor", "(Lfe6;Ljava/lang/Integer;)V", "setStatusBarTranslucent", "setNavigationBarColor", "setNavigationBarTranslucent", "setFullScreenSwipeEnabled", "setFullScreenSwipeShadowEnabled", "setTransitionDuration", "setHideKeyboardOnSwipe", "setCustomAnimationOnSwipe", "Lcom/facebook/react/bridge/ReadableMap;", "setGestureResponseDistance", "(Lfe6;Lcom/facebook/react/bridge/ReadableMap;)V", "setHomeIndicatorHidden", "setPreventNativeDismiss", "setSwipeDirection", "setBottomScrollEdgeEffect", "setLeftScrollEdgeEffect", "setRightScrollEdgeEffect", "setTopScrollEdgeEffect", "setSynchronousShadowStateUpdatesEnabled", "setIosOrientationInheritanceFixEnabled", "setAndroidResetScreenShadowStateOnOrientationChangeEnabled", "Lcom/facebook/react/bridge/ReadableArray;", "setSheetAllowedDetents", "(Lfe6;Lcom/facebook/react/bridge/ReadableArray;)V", "setSheetLargestUndimmedDetent", "setSheetGrabberVisible", "setSheetCornerRadius", "setSheetExpandsWhenScrolledToEdge", "setSheetInitialDetent", "setScreenId", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lyw7;", "getDelegate", "()Lyw7;", "delegate", "Lyw7;", "Companion", "wf6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ScreenViewManager extends ViewGroupManager<fe6> implements jx7 {
    public static final wf6 Companion = new wf6();
    public static final String REACT_CLASS = "RNSScreen";
    private final yw7 delegate;

    public ScreenViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 17);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(fe6 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (child instanceof se6) {
            ((se6) child).setDelegate$react_native_screens_release(parent);
        } else if (child instanceof we6) {
            parent.setFooter((we6) child);
        }
        super.addView(parent, child, index);
    }

    public fe6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new fe6(reactContext);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("topDismissed", x14.T(new Pair[]{new Pair("registrationName", "onDismissed")})), new Pair("topWillAppear", x14.T(new Pair[]{new Pair("registrationName", "onWillAppear")})), new Pair("topAppear", x14.T(new Pair[]{new Pair("registrationName", "onAppear")})), new Pair("topWillDisappear", x14.T(new Pair[]{new Pair("registrationName", "onWillDisappear")})), new Pair("topDisappear", x14.T(new Pair[]{new Pair("registrationName", "onDisappear")})), new Pair("topHeaderHeightChange", x14.T(new Pair[]{new Pair("registrationName", "onHeaderHeightChange")})), new Pair("topHeaderBackButtonClicked", x14.T(new Pair[]{new Pair("registrationName", "onHeaderBackButtonClicked")})), new Pair("topTransitionProgress", x14.T(new Pair[]{new Pair("registrationName", "onTransitionProgress")})), new Pair("topSheetDetentChanged", x14.T(new Pair[]{new Pair("registrationName", "onSheetDetentChanged")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onAfterUpdateTransaction(fe6 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        if (view.Q) {
            view.Q = false;
            if (view.I != de6.A || view.getBackground() == null) {
                return;
            }
            Drawable background = view.getBackground();
            m34 m34Var = background instanceof m34 ? (m34) background : null;
            if (m34Var != null) {
                float fMax = Math.max(ak4.A(view.R), 0.0f);
                a76 a76Var = new a76();
                a76 a76Var2 = new a76();
                b1 b1Var = new b1(0.0f);
                b1 b1Var2 = new b1(0.0f);
                lp1 lp1Var = new lp1(0);
                lp1 lp1Var2 = new lp1(0);
                lp1 lp1Var3 = new lp1(0);
                lp1 lp1Var4 = new lp1(0);
                un2 un2VarL = ek8.l(0);
                b1 b1Var3 = new b1(fMax);
                un2 un2VarL2 = ek8.l(0);
                b1 b1Var4 = new b1(fMax);
                am6 am6Var = new am6();
                am6Var.a = un2VarL;
                am6Var.b = un2VarL2;
                am6Var.c = a76Var;
                am6Var.d = a76Var2;
                am6Var.e = b1Var3;
                am6Var.f = b1Var4;
                am6Var.g = b1Var;
                am6Var.h = b1Var2;
                am6Var.i = lp1Var;
                am6Var.j = lp1Var2;
                am6Var.k = lp1Var3;
                am6Var.l = lp1Var4;
                m34Var.setShapeAppearanceModel(am6Var);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(fe6 parent, View view) {
        parent.getClass();
        view.getClass();
        super.removeView(parent, view);
        if (view instanceof we6) {
            parent.setFooter(null);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(fe6 parent, int index) {
        parent.getClass();
        if (parent.getChildAt(index) instanceof we6) {
            parent.setFooter(null);
        }
        super.removeViewAt(parent, index);
    }

    public final void setActivityState(fe6 view, int activityState) {
        view.getClass();
        if (activityState == -1) {
            return;
        }
        if (activityState == 0) {
            view.setActivityState(ae6.x);
        } else if (activityState == 1) {
            view.setActivityState(ae6.y);
        } else {
            if (activityState != 2) {
                return;
            }
            view.setActivityState(ae6.z);
        }
    }

    public /* bridge */ void setAndroidResetScreenShadowStateOnOrientationChangeEnabled(View view, boolean z) {
        setAndroidResetScreenShadowStateOnOrientationChangeEnabled((fe6) view, z);
    }

    public /* bridge */ void setBottomScrollEdgeEffect(View view, String str) {
        setBottomScrollEdgeEffect((fe6) view, str);
    }

    public /* bridge */ void setCustomAnimationOnSwipe(View view, boolean z) {
        setCustomAnimationOnSwipe((fe6) view, z);
    }

    public /* bridge */ void setFullScreenSwipeEnabled(View view, String str) {
        setFullScreenSwipeEnabled((fe6) view, str);
    }

    public /* bridge */ void setFullScreenSwipeShadowEnabled(View view, boolean z) {
        setFullScreenSwipeShadowEnabled((fe6) view, z);
    }

    public void setGestureEnabled(fe6 view, boolean gestureEnabled) {
        view.getClass();
        view.setGestureEnabled(gestureEnabled);
    }

    public /* bridge */ void setGestureResponseDistance(View view, ReadableMap readableMap) {
        setGestureResponseDistance((fe6) view, readableMap);
    }

    public /* bridge */ void setHideKeyboardOnSwipe(View view, boolean z) {
        setHideKeyboardOnSwipe((fe6) view, z);
    }

    public /* bridge */ void setHomeIndicatorHidden(View view, boolean z) {
        setHomeIndicatorHidden((fe6) view, z);
    }

    public /* bridge */ void setIosOrientationInheritanceFixEnabled(View view, boolean z) {
        setIosOrientationInheritanceFixEnabled((fe6) view, z);
    }

    public /* bridge */ void setLeftScrollEdgeEffect(View view, String str) {
        setLeftScrollEdgeEffect((fe6) view, str);
    }

    public void setNativeBackButtonDismissalEnabled(fe6 view, boolean nativeBackButtonDismissalEnabled) {
        view.getClass();
        view.setNativeBackButtonDismissalEnabled(nativeBackButtonDismissalEnabled);
    }

    public /* bridge */ void setNavigationBarColor(View view, Integer num) {
        setNavigationBarColor((fe6) view, num);
    }

    public void setNavigationBarHidden(fe6 view, boolean navigationBarHidden) {
        view.getClass();
        view.setNavigationBarHidden(Boolean.valueOf(navigationBarHidden));
    }

    public /* bridge */ void setNavigationBarTranslucent(View view, boolean z) {
        setNavigationBarTranslucent((fe6) view, z);
    }

    public /* bridge */ void setPreventNativeDismiss(View view, boolean z) {
        setPreventNativeDismiss((fe6) view, z);
    }

    public void setReplaceAnimation(fe6 view, String animation) {
        be6 be6Var;
        view.getClass();
        if (animation == null || animation.equals("pop")) {
            be6Var = be6.y;
        } else {
            if (!animation.equals("push")) {
                jf4.p("Unknown replace animation type ".concat(animation));
                return;
            }
            be6Var = be6.x;
        }
        view.setReplaceAnimation(be6Var);
    }

    public /* bridge */ void setRightScrollEdgeEffect(View view, String str) {
        setRightScrollEdgeEffect((fe6) view, str);
    }

    public void setScreenId(fe6 view, String value) {
        view.getClass();
        if (value == null || value.length() == 0) {
            value = null;
        }
        view.setScreenId(value);
    }

    public void setScreenOrientation(fe6 view, String screenOrientation) {
        view.getClass();
        view.setScreenOrientation(screenOrientation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    public void setSheetAllowedDetents(fe6 view, ReadableArray value) {
        ?? S;
        view.getClass();
        if (value == null || value.size() <= 0) {
            S = hl0.S(Double.valueOf(1.0d));
        } else {
            int size = value.size();
            S = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                S.add(Double.valueOf(value.getDouble(i)));
            }
        }
        view.setSheetDetents(new uo6(S));
    }

    public void setSheetCornerRadius(fe6 view, float value) {
        view.getClass();
        view.setSheetCornerRadius(value);
    }

    public /* bridge */ void setSheetDefaultResizeAnimationEnabled(View view, boolean z) {
        setSheetDefaultResizeAnimationEnabled((fe6) view, z);
    }

    public void setSheetElevation(fe6 view, int value) {
        if (view != null) {
            view.setSheetElevation(value);
        }
    }

    public void setSheetExpandsWhenScrolledToEdge(fe6 view, boolean value) {
        view.getClass();
        view.setSheetExpandsWhenScrolledToEdge(value);
    }

    public void setSheetGrabberVisible(fe6 view, boolean value) {
        view.getClass();
        view.setSheetGrabberVisible(value);
    }

    public void setSheetInitialDetent(fe6 view, int value) {
        view.getClass();
        view.setSheetInitialDetentIndex(value);
    }

    public void setSheetLargestUndimmedDetent(fe6 view, int value) {
        view.getClass();
        if (-1 > value || value >= 3) {
            a66.m("[RNScreens] sheetLargestUndimmedDetent on Android supports values between -1 and 2");
        } else {
            view.setSheetLargestUndimmedDetentIndex(value);
        }
    }

    public /* bridge */ void setSheetShouldOverflowTopInset(View view, boolean z) {
        setSheetShouldOverflowTopInset((fe6) view, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r2.equals("default") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r2.equals("flip") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        if (r2.equals("simple_push") != false) goto L42;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setStackAnimation(fe6 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L8d
            int r0 = r2.hashCode()
            switch(r0) {
                case -1418955385: goto L7a;
                case -1198710326: goto L6f;
                case -427095442: goto L64;
                case -349395819: goto L59;
                case 3135100: goto L4e;
                case 3145837: goto L45;
                case 3387192: goto L3a;
                case 182437661: goto L2f;
                case 1500346553: goto L24;
                case 1544803905: goto L1a;
                case 1601504978: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L83
        Le:
            java.lang.String r0 = "slide_from_bottom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.A
            goto L8f
        L1a:
            java.lang.String r0 = "default"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            goto L8d
        L24:
            java.lang.String r0 = "ios_from_right"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.E
            goto L8f
        L2f:
            java.lang.String r0 = "fade_from_bottom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.D
            goto L8f
        L3a:
            java.lang.String r0 = "none"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.y
            goto L8f
        L45:
            java.lang.String r0 = "flip"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            goto L8d
        L4e:
            java.lang.String r0 = "fade"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.z
            goto L8f
        L59:
            java.lang.String r0 = "slide_from_right"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.B
            goto L8f
        L64:
            java.lang.String r0 = "slide_from_left"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.C
            goto L8f
        L6f:
            java.lang.String r0 = "ios_from_left"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            ce6 r0 = ce6.F
            goto L8f
        L7a:
            java.lang.String r0 = "simple_push"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L83
            goto L8d
        L83:
            java.lang.String r0 = "Unknown animation type "
            java.lang.String r0 = r0.concat(r2)
            jf4.p(r0)
            return
        L8d:
            ce6 r0 = ce6.x
        L8f:
            r1.setStackAnimation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackAnimation(fe6, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r2.equals("fullScreenModal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (r2.equals("containedTransparentModal") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r2.equals("pageSheet") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r2.equals("containedModal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        if (r2.equals("modal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        r0 = defpackage.de6.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r2.equals("transparentModal") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r0 = defpackage.de6.z;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setStackPresentation(fe6 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L60
            int r0 = r2.hashCode()
            switch(r0) {
                case -76271493: goto L52;
                case 3452698: goto L47;
                case 104069805: goto L3c;
                case 438078970: goto L33;
                case 872434704: goto L2a;
                case 955284238: goto L21;
                case 1171936146: goto L18;
                case 1798290171: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L60
        Ld:
            java.lang.String r0 = "formSheet"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            de6 r0 = defpackage.de6.A
            goto L5c
        L18:
            java.lang.String r0 = "fullScreenModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L44
        L21:
            java.lang.String r0 = "containedTransparentModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L5a
        L2a:
            java.lang.String r0 = "pageSheet"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L44
        L33:
            java.lang.String r0 = "containedModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            goto L44
        L3c:
            java.lang.String r0 = "modal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
        L44:
            de6 r0 = defpackage.de6.y
            goto L5c
        L47:
            java.lang.String r0 = "push"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
            de6 r0 = defpackage.de6.x
            goto L5c
        L52:
            java.lang.String r0 = "transparentModal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L60
        L5a:
            de6 r0 = defpackage.de6.z
        L5c:
            r1.setStackPresentation(r0)
            return
        L60:
            java.lang.String r0 = "Unknown presentation type "
            java.lang.String r0 = defpackage.dr0.i(r0, r2)
            jf4.p(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackPresentation(fe6, java.lang.String):void");
    }

    public void setStatusBarAnimation(fe6 view, String statusBarAnimation) {
        view.getClass();
        view.setStatusBarAnimated(Boolean.valueOf((statusBarAnimation == null || "none".equals(statusBarAnimation)) ? false : true));
    }

    public /* bridge */ void setStatusBarColor(View view, Integer num) {
        setStatusBarColor((fe6) view, num);
    }

    public void setStatusBarHidden(fe6 view, boolean statusBarHidden) {
        view.getClass();
        view.setStatusBarHidden(Boolean.valueOf(statusBarHidden));
    }

    public void setStatusBarStyle(fe6 view, String statusBarStyle) {
        view.getClass();
        view.setStatusBarStyle(statusBarStyle);
    }

    public /* bridge */ void setStatusBarTranslucent(View view, boolean z) {
        setStatusBarTranslucent((fe6) view, z);
    }

    public /* bridge */ void setSwipeDirection(View view, String str) {
        setSwipeDirection((fe6) view, str);
    }

    public /* bridge */ void setSynchronousShadowStateUpdatesEnabled(View view, boolean z) {
        setSynchronousShadowStateUpdatesEnabled((fe6) view, z);
    }

    public /* bridge */ void setTopScrollEdgeEffect(View view, String str) {
        setTopScrollEdgeEffect((fe6) view, str);
    }

    public /* bridge */ void setTransitionDuration(View view, int i) {
        setTransitionDuration((fe6) view, i);
    }

    public Object updateState(fe6 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public void setAndroidResetScreenShadowStateOnOrientationChangeEnabled(fe6 view, boolean value) {
    }

    public void setBottomScrollEdgeEffect(fe6 view, String value) {
    }

    public void setCustomAnimationOnSwipe(fe6 view, boolean value) {
    }

    public void setFullScreenSwipeEnabled(fe6 view, String value) {
    }

    public void setFullScreenSwipeShadowEnabled(fe6 view, boolean value) {
    }

    public void setGestureResponseDistance(fe6 view, ReadableMap value) {
    }

    public void setHideKeyboardOnSwipe(fe6 view, boolean value) {
    }

    public void setHomeIndicatorHidden(fe6 view, boolean value) {
    }

    public void setIosOrientationInheritanceFixEnabled(fe6 view, boolean value) {
    }

    public void setLeftScrollEdgeEffect(fe6 view, String value) {
    }

    public void setNavigationBarColor(fe6 view, Integer value) {
        view.getClass();
    }

    public void setNavigationBarTranslucent(fe6 view, boolean value) {
        view.getClass();
    }

    public void setPreventNativeDismiss(fe6 view, boolean value) {
    }

    public void setRightScrollEdgeEffect(fe6 view, String value) {
    }

    public void setSheetDefaultResizeAnimationEnabled(fe6 view, boolean sheetDefaultResizeAnimationEnabled) {
        if (view != null) {
            view.setSheetDefaultResizeAnimationEnabled(sheetDefaultResizeAnimationEnabled);
        }
    }

    public void setSheetShouldOverflowTopInset(fe6 view, boolean sheetShouldOverflowTopInset) {
        if (view != null) {
            view.setSheetShouldOverflowTopInset(sheetShouldOverflowTopInset);
        }
    }

    public void setStatusBarColor(fe6 view, Integer value) {
        view.getClass();
    }

    public void setStatusBarTranslucent(fe6 view, boolean value) {
        view.getClass();
    }

    public void setSwipeDirection(fe6 view, String value) {
    }

    public void setSynchronousShadowStateUpdatesEnabled(fe6 view, boolean value) {
    }

    public void setTopScrollEdgeEffect(fe6 view, String value) {
    }

    public void setTransitionDuration(fe6 view, int value) {
    }

    public /* bridge */ void setGestureEnabled(View view, boolean z) {
        setGestureEnabled((fe6) view, z);
    }

    public /* bridge */ void setNativeBackButtonDismissalEnabled(View view, boolean z) {
        setNativeBackButtonDismissalEnabled((fe6) view, z);
    }

    public /* bridge */ void setScreenOrientation(View view, String str) {
        setScreenOrientation((fe6) view, str);
    }

    public /* bridge */ void setSheetCornerRadius(View view, float f) {
        setSheetCornerRadius((fe6) view, f);
    }

    public /* bridge */ void setSheetElevation(View view, int i) {
        setSheetElevation((fe6) view, i);
    }

    public /* bridge */ void setSheetExpandsWhenScrolledToEdge(View view, boolean z) {
        setSheetExpandsWhenScrolledToEdge((fe6) view, z);
    }

    public /* bridge */ void setSheetGrabberVisible(View view, boolean z) {
        setSheetGrabberVisible((fe6) view, z);
    }

    public /* bridge */ void setSheetInitialDetent(View view, int i) {
        setSheetInitialDetent((fe6) view, i);
    }

    public /* bridge */ void setStatusBarStyle(View view, String str) {
        setStatusBarStyle((fe6) view, str);
    }

    public /* bridge */ void setNavigationBarHidden(View view, boolean z) {
        setNavigationBarHidden((fe6) view, z);
    }

    public /* bridge */ void setStatusBarHidden(View view, boolean z) {
        setStatusBarHidden((fe6) view, z);
    }

    public /* bridge */ void setScreenId(View view, String str) {
        setScreenId((fe6) view, str);
    }

    public /* bridge */ void setSheetLargestUndimmedDetent(View view, int i) {
        setSheetLargestUndimmedDetent((fe6) view, i);
    }

    public /* bridge */ void setStatusBarAnimation(View view, String str) {
        setStatusBarAnimation((fe6) view, str);
    }

    public void setActivityState(fe6 view, float activityState) {
        view.getClass();
        setActivityState(view, (int) activityState);
    }

    public /* bridge */ void setActivityState(View view, float f) {
        setActivityState((fe6) view, f);
    }

    public /* bridge */ void setReplaceAnimation(View view, String str) {
        setReplaceAnimation((fe6) view, str);
    }

    public /* bridge */ void setSheetAllowedDetents(View view, ReadableArray readableArray) {
        setSheetAllowedDetents((fe6) view, readableArray);
    }

    public /* bridge */ void setStackPresentation(View view, String str) {
        setStackPresentation((fe6) view, str);
    }

    public /* bridge */ void setStackAnimation(View view, String str) {
        setStackAnimation((fe6) view, str);
    }
}
