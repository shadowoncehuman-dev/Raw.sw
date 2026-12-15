package defpackage;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.testranker.android.R;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ps5 extends FrameLayout implements m66 {
    public ns5 A;
    public int B;
    public boolean C;
    public boolean D;
    public final en5 E;
    public boolean F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final AtomicInteger M;
    public xp5 x;
    public String y;
    public Bundle z;

    public ps5(Context context) {
        super(context);
        this.B = 0;
        en5 en5Var = new en5();
        en5Var.a = -1;
        this.E = en5Var;
        this.F = false;
        this.G = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.H = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.I = 0;
        this.J = 0;
        this.K = Integer.MIN_VALUE;
        this.L = Integer.MIN_VALUE;
        this.M = new AtomicInteger(0);
        setRootViewTag(qs5.p());
        setClipChildren(false);
        if (ak4.c.enableFontScaleChangesUpdatingLayout()) {
            sn2.s(getContext().getApplicationContext());
        }
    }

    private ns5 getCustomGlobalLayoutListener() {
        if (this.A == null) {
            this.A = new ns5(this);
        }
        return this.A;
    }

    public void a(View view, MotionEvent motionEvent) {
        ReactContext currentReactContext;
        if (j() && (currentReactContext = getCurrentReactContext()) != null) {
            t73.n(currentReactContext);
            throw null;
        }
    }

    public void b(View view, MotionEvent motionEvent) {
        if (j()) {
            t73.n(getCurrentReactContext());
            throw null;
        }
    }

    public final void c() {
        Trace.beginSection(xq7.V("attachToReactInstanceManager"));
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactRootView", new bz2("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (!this.C) {
                this.C = true;
                xp5 xp5Var = this.x;
                sn2.c(xp5Var);
                xp5Var.a(this);
                getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            }
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            Trace.endSection();
        }
    }

    public void d(KeyEvent keyEvent) {
        if (ak4.c.enableKeyEvents()) {
            if (h() && k()) {
                g12.s("ReactRootView", "Unable to dispatch key event to JS before the dispatcher is available");
            } else {
                g12.s("ReactRootView", "Unable to dispatch key event to JS as the catalyst instance has not been attached");
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e) {
            g(e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!h() || !k()) {
            g12.s("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
            return super.dispatchKeyEvent(keyEvent);
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        en5 en5Var = this.E;
        en5Var.getClass();
        keyEvent.getClass();
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        if (action == 1 || action == 0) {
            Map map = en5.b;
            if (map.containsKey(Integer.valueOf(keyCode))) {
                en5.a(currentReactContext, (String) map.get(Integer.valueOf(keyCode)), en5Var.a, action);
            }
        }
        d(keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        BlendMode blendModeA;
        if (Build.VERSION.SDK_INT < 29 || !g07.t(this)) {
            canvas2 = canvas;
            blendModeA = null;
        } else {
            blendModeA = hh4.a(view.getTag(R.id.mix_blend_mode));
            if (blendModeA != null) {
                Paint paint = new Paint();
                hh4.l(paint, blendModeA);
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j);
        if (blendModeA != null) {
            canvas2.restore();
        }
        return zDrawChild;
    }

    public void e(MotionEvent motionEvent, boolean z) {
        if (!h() || !k()) {
            g12.s("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        } else if (ReactFeatureFlags.dispatchPointerEvents) {
            g12.s("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        }
    }

    public void f(MotionEvent motionEvent) {
        if (h() && k()) {
            g12.s("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
        } else {
            g12.s("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        }
    }

    public final void finalize() throws Throwable {
        super.finalize();
        sn2.b(!this.C, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    public void g(StackOverflowError stackOverflowError) {
        if (!h()) {
            c82.o(stackOverflowError);
            return;
        }
        String message = stackOverflowError.getMessage();
        message.getClass();
        bz2 bz2Var = new bz2(message, stackOverflowError);
        bz2Var.x = this;
        getCurrentReactContext().handleException(bz2Var);
    }

    public Bundle getAppProperties() {
        return this.z;
    }

    public ReactContext getCurrentReactContext() {
        xp5 xp5Var = this.x;
        if (xp5Var == null) {
            return null;
        }
        xp5Var.b();
        return null;
    }

    public int getHeightMeasureSpec() {
        return this.H;
    }

    public String getJSModuleName() {
        String str = this.y;
        sn2.c(str);
        return str;
    }

    public xp5 getReactInstanceManager() {
        return this.x;
    }

    public int getRootViewTag() {
        return this.B;
    }

    public AtomicInteger getState() {
        return this.M;
    }

    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    public int getUIManagerType() {
        return 2;
    }

    public int getWidthMeasureSpec() {
        return this.G;
    }

    public boolean h() {
        xp5 xp5Var = this.x;
        if (xp5Var == null) {
            return false;
        }
        xp5Var.b();
        return false;
    }

    public boolean i() {
        return this.x != null;
    }

    public final boolean j() {
        if (h() && k()) {
            g12.s("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        g12.s("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        return false;
    }

    public boolean k() {
        return this.C;
    }

    public final void l(int i, int i2, boolean z) {
        UIManager uIManagerT;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!i()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            g12.s("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        int i3 = this.B;
        if (i3 == 0 || i3 == -1) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            g12.g("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (uIManagerT = t73.t(currentReactContext)) != null) {
            Point pointT = e74.t(this);
            int i4 = pointT.x;
            int i5 = pointT.y;
            if (z || i4 != this.K || i5 != this.L) {
                uIManagerT.updateRootLayoutSpecs(getRootViewTag(), i, i2, i4, i5);
            }
            this.K = i4;
            this.L = i5;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (k()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (k()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (!h() || !k()) {
            g12.s("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z, i, rect);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            en5 en5Var = this.E;
            en5Var.getClass();
            int i2 = en5Var.a;
            if (i2 != -1) {
                en5.a(currentReactContext, "blur", i2, -1);
            }
            en5Var.a = -1;
        }
        super.onFocusChanged(z, i, rect);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        e(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        e(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f(motionEvent);
        e(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.F) {
            l(this.G, this.H, false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        int iMax2;
        Trace.beginSection(xq7.V("ReactRootView.onMeasure"));
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean z = (i == this.G && i2 == this.H) ? false : true;
            this.G = i;
            this.H = i2;
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 0) {
                iMax = 0;
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
                }
            } else {
                iMax = View.MeasureSpec.getSize(i);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
                iMax2 = 0;
                for (int i4 = 0; i4 < getChildCount(); i4++) {
                    View childAt2 = getChildAt(i4);
                    iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
                }
            } else {
                iMax2 = View.MeasureSpec.getSize(i2);
            }
            setMeasuredDimension(iMax, iMax2);
            this.F = true;
            if (i() && !k()) {
                c();
            } else if (z || this.I != iMax || this.J != iMax2) {
                l(this.G, this.H, true);
            }
            this.I = iMax;
            this.J = iMax2;
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f(motionEvent);
        e(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.D) {
            this.D = false;
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.B);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!h() || !k()) {
            g12.s("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            en5 en5Var = this.E;
            en5Var.getClass();
            view2.getClass();
            if (en5Var.a != view2.getId()) {
                int i = en5Var.a;
                if (i != -1) {
                    en5.a(currentReactContext, "blur", i, -1);
                }
                en5Var.a = view2.getId();
                en5.a(currentReactContext, "focus", view2.getId(), -1);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAppProperties(Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.z = bundle;
        int i = this.B;
        if (i == 0 || i == -1) {
            return;
        }
        Trace.beginSection(xq7.V("ReactRootView.runApplication"));
        try {
            if (i() && k()) {
                ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    return;
                }
                CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.F) {
                    l(this.G, this.H, true);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.D = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            Trace.endSection();
        }
    }

    public void setRootViewTag(int i) {
        this.B = i;
    }

    public void setShouldLogContentAppeared(boolean z) {
        this.D = z;
    }

    public ViewGroup getRootViewGroup() {
        return this;
    }

    public void setEventListener(os5 os5Var) {
    }

    @Deprecated
    public void setIsFabric(boolean z) {
    }
}
