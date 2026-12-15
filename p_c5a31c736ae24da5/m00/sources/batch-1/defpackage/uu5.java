package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.config.ReactFeatureFlags;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class uu5 extends ViewGroup implements ln5, js5, bs5 {
    private static final int ARRAY_CAPACITY_INCREMENT = 12;
    private static final tu5 Companion = new tu5();
    private static final ViewGroup.LayoutParams defaultLayoutParam = new ViewGroup.LayoutParams(0, 0);
    private uy4 _overflow;
    private boolean _removeClippedSubviews;
    private AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
    private View[] allChildren;
    private int allChildrenCount;
    private List<String> axOrderList;
    private float backfaceOpacity;
    private boolean backfaceVisible;
    private su5 childrenLayoutChangeListener;
    private Set<Integer> childrenRemovedWhileTransitioning;
    private Rect clippingRect;
    private boolean focusOnAttach;
    private Rect hitSlopRect;
    private volatile boolean inSubviewClippingLoop;
    private ReadableMap nativeBackgroundMap;
    private ReadableMap nativeForegroundMap;
    private boolean needsOffscreenAlphaCompositing;
    private cx4 onInterceptTouchEventListener;
    private final Rect overflowInset;
    private z75 pointerEvents;
    private int recycleCount;

    public uu5(Context context) {
        super(context);
        this.overflowInset = new Rect();
        this.pointerEvents = z75.B;
        e();
        this._overflow = uy4.y;
    }

    public static final void access$updateSubviewClipStatus(uu5 uu5Var, View view) {
        if (!uu5Var._removeClippedSubviews || uu5Var.getParent() == null) {
            return;
        }
        Rect rect = uu5Var.clippingRect;
        if (rect == null) {
            a66.m("Required value was null.");
            return;
        }
        View[] viewArr = uu5Var.allChildren;
        if (viewArr == null) {
            a66.m("Required value was null.");
            return;
        }
        if (rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) != (!uu5Var.f(view, null))) {
            uu5Var.inSubviewClippingLoop = true;
            int i = uu5Var.allChildrenCount;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                View view2 = viewArr[i3];
                if (view2 == view) {
                    updateSubviewClipStatus$default(uu5Var, rect, i3, i2, null, 8, null);
                    break;
                } else {
                    if (uu5Var.f(view2, Integer.valueOf(i3))) {
                        i2++;
                    }
                }
            }
            uu5Var.inSubviewClippingLoop = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateClippingToRect$ReactAndroid$default(uu5 uu5Var, Rect rect, Set set, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: updateClippingToRect");
            return;
        }
        if ((i & 2) != 0) {
            set = null;
        }
        uu5Var.updateClippingToRect$ReactAndroid(rect, set);
    }

    public static /* synthetic */ void updateSubviewClipStatus$default(uu5 uu5Var, Rect rect, int i, int i2, Set set, int i3, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: updateSubviewClipStatus");
            return;
        }
        if ((i3 & 8) != 0) {
            set = null;
        }
        uu5Var.h(rect, i, i2, set);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList<View> arrayList) {
        arrayList.getClass();
        Object tag = getTag(R.id.accessibility_order_parent);
        List<String> list = tag instanceof uu5 ? ((uu5) tag).axOrderList : null;
        List<String> list2 = this.axOrderList;
        int i = 0;
        if (list2 == null) {
            if (list == null) {
                g(arrayList);
                return;
            }
            if (!isFocusable()) {
                g(arrayList);
                return;
            }
            if (!isFocusable() || (getContentDescription() != null && !t73.d(getContentDescription(), ""))) {
                if (!isFocusable() || getContentDescription() == null) {
                    return;
                }
                t73.d(getContentDescription(), "");
                return;
            }
            g(arrayList);
            int childCount = getChildCount();
            while (i < childCount) {
                View childAt = getChildAt(i);
                childAt.getClass();
                zj4.o(childAt, list);
                i++;
            }
            return;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (this.accessibilityStateChangeListener == null && accessibilityManager != null) {
            ru5 ru5Var = new ru5(this);
            accessibilityManager.addAccessibilityStateChangeListener(ru5Var);
            this.accessibilityStateChangeListener = ru5Var;
        }
        int size = list2.size();
        View[] viewArr = new View[size];
        int childCount2 = getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = getChildAt(i2);
            childAt2.getClass();
            zj4.g(childAt2, this, list2, viewArr);
        }
        while (i < size) {
            View view = viewArr[i];
            if (view != null) {
                if (view.isFocusable()) {
                    arrayList.add(view);
                } else {
                    view.addChildrenForAccessibility(arrayList);
                }
            }
            i++;
        }
    }

    public final void addViewWithSubviewClippingEnabled$ReactAndroid(View view, int i) {
        view.getClass();
        if (!this._removeClippedSubviews) {
            a66.m("Check failed.");
            return;
        }
        Companion.getClass();
        view.setTag(R.id.view_clipped, Boolean.TRUE);
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            a66.m("Required value was null.");
            return;
        }
        int i2 = this.allChildrenCount;
        int length = viewArr.length;
        if (i == i2) {
            if (length == i2) {
                View[] viewArr2 = new View[length + ARRAY_CAPACITY_INCREMENT];
                System.arraycopy(viewArr, 0, viewArr2, 0, length);
                this.allChildren = viewArr2;
                viewArr = viewArr2;
            }
            int i3 = this.allChildrenCount;
            this.allChildrenCount = i3 + 1;
            viewArr[i3] = view;
        } else {
            if (i >= i2) {
                jf4.k(bv0.f("index=", i, i2, " count="));
                return;
            }
            if (length == i2) {
                View[] viewArr3 = new View[length + ARRAY_CAPACITY_INCREMENT];
                System.arraycopy(viewArr, 0, viewArr3, 0, i);
                System.arraycopy(viewArr, i, viewArr3, i + 1, i2 - i);
                this.allChildren = viewArr3;
                viewArr = viewArr3;
            } else {
                System.arraycopy(viewArr, i, viewArr, i + 1, i2 - i);
            }
            viewArr[i] = view;
            this.allChildrenCount++;
        }
        Rect rect = this.clippingRect;
        if (rect == null) {
            a66.m("Required value was null.");
            return;
        }
        View[] viewArr4 = this.allChildren;
        if (viewArr4 == null) {
            a66.m("Required value was null.");
            return;
        }
        this.inSubviewClippingLoop = true;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            if (f(viewArr4[i5], Integer.valueOf(i5))) {
                i4++;
            }
        }
        updateSubviewClipStatus$default(this, rect, i, i4, null, 8, null);
        this.inSubviewClippingLoop = false;
        view.addOnLayoutChangeListener(this.childrenLayoutChangeListener);
    }

    public final void applyNativeBackground$ReactAndroid(ReadableMap readableMap) {
        Drawable drawableA;
        this.nativeBackgroundMap = readableMap;
        if (readableMap != null) {
            Context context = getContext();
            context.getClass();
            drawableA = xn5.a(context, readableMap);
        } else {
            drawableA = null;
        }
        qx4.R(this, drawableA);
    }

    public final void applyNativeForeground$ReactAndroid(ReadableMap readableMap) {
        Drawable drawableA;
        this.nativeForegroundMap = readableMap;
        if (readableMap != null) {
            Context context = getContext();
            context.getClass();
            drawableA = xn5.a(context, readableMap);
        } else {
            drawableA = null;
        }
        setForeground(drawableA);
    }

    public final void cleanUpAxOrderListener() {
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
        Object systemService = getContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && (accessibilityStateChangeListener = this.accessibilityStateChangeListener) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
        this.accessibilityStateChangeListener = null;
    }

    public final void clearFocusFromJS$ReactAndroid() {
        this.focusOnAttach = false;
        super.clearFocus();
    }

    public final void d(View view, boolean z) {
        if (this.inSubviewClippingLoop) {
            Object tag = view.getTag(R.id.view_clipped);
            if (!Boolean.valueOf(z).equals(tag)) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ON_VIEW_REMOVED, new ReactNoCrashSoftException("View clipping tag mismatch: tag=" + tag + " expected=" + z));
            }
        }
        if (this._removeClippedSubviews) {
            view.setTag(R.id.view_clipped, Boolean.valueOf(z));
        } else {
            view.setTag(R.id.view_clipped, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this._overflow != uy4.y || getTag(R.id.filter) != null) {
            qx4.e(this, canvas, null);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        z75 pointerEvents = getPointerEvents();
        z75.x.getClass();
        if (yk4.g(pointerEvents)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        viewStructure.getClass();
        try {
            super.dispatchProvideStructure(viewStructure);
        } catch (NullPointerException e) {
            g12.h("ReactNative", "NullPointerException when executing dispatchProvideStructure", e);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.getClass();
        if (Build.VERSION.SDK_INT < 29 || !g07.t(this)) {
            super.draw(canvas);
            return;
        }
        Rect overflowInset = getOverflowInset();
        canvas.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), null);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062 */
    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        canvas.getClass();
        view.getClass();
        boolean z = view.getElevation() > 0.0f;
        if (z) {
            q23.p(canvas, true);
        }
        BlendMode blendModeA = null;
        if (Build.VERSION.SDK_INT < 29 || !g07.t(this)) {
            canvas2 = canvas;
        } else {
            Object tag = view.getTag(R.id.mix_blend_mode);
            blendModeA = hh4.t(tag) ? hh4.a(tag) : null;
            if (blendModeA != null) {
                Paint paint = new Paint();
                hh4.l(paint, blendModeA);
                Rect overflowInset = getOverflowInset();
                canvas2 = canvas;
                canvas2.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), paint);
            } else {
                canvas2 = canvas;
            }
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j);
        if (blendModeA != null) {
            canvas2.restore();
        }
        if (z) {
            q23.p(canvas2, false);
        }
        return zDrawChild;
    }

    public final void e() {
        setClipChildren(false);
        this._removeClippedSubviews = false;
        this.inSubviewClippingLoop = false;
        this.allChildren = null;
        this.allChildrenCount = 0;
        this.clippingRect = null;
        setHitSlopRect(null);
        this._overflow = uy4.y;
        setPointerEvents(z75.B);
        this.childrenLayoutChangeListener = null;
        this.onInterceptTouchEventListener = null;
        this.needsOffscreenAlphaCompositing = false;
        this.backfaceOpacity = 1.0f;
        this.backfaceVisible = true;
        this.childrenRemovedWhileTransitioning = null;
        this.nativeBackgroundMap = null;
        this.nativeForegroundMap = null;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        view.getClass();
        super.endViewTransition(view);
        Set<Integer> set = this.childrenRemovedWhileTransitioning;
        if (set != null) {
            set.remove(Integer.valueOf(view.getId()));
        }
    }

    public final boolean f(View view, Integer num) {
        if (view == null) {
            a66.m("Required value was null.");
            return false;
        }
        Object tag = view.getTag(R.id.view_clipped);
        if (tag != null) {
            return ((Boolean) tag).booleanValue();
        }
        ViewParent parent = view.getParent();
        Set<Integer> set = this.childrenRemovedWhileTransitioning;
        boolean z = set != null && set.contains(Integer.valueOf(view.getId()));
        if (num != null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_IS_VIEW_CLIPPED, new ReactNoCrashSoftException("View missing clipping tag: index=" + num + " parentNull=" + (parent == null) + " parentThis=" + (parent == this) + " transitioning=" + z));
        }
        if (parent == null || z) {
            return true;
        }
        if (parent == this) {
            return false;
        }
        a66.m("Check failed.");
        return false;
    }

    public final void g(ArrayList arrayList) {
        try {
            super.addChildrenForAccessibility(arrayList);
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            if (message == null || !m17.j0(message, "descendant of this view", false)) {
                throw e;
            }
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ADD_CHILDREN_FOR_ACCESSIBILITY, e);
        }
    }

    public final int getAllChildrenCount$ReactAndroid() {
        return this.allChildrenCount;
    }

    public final List<String> getAxOrderList() {
        return this.axOrderList;
    }

    public final View getChildAtWithSubviewClippingEnabled$ReactAndroid(int i) {
        if (i >= 0 && i < this.allChildrenCount) {
            View[] viewArr = this.allChildren;
            if (viewArr != null) {
                return viewArr[i];
            }
            a66.m("Required value was null.");
        }
        return null;
    }

    @Override // android.view.View
    public Rect getClipBounds() {
        if (!ak4.c.syncAndroidClipBoundsWithOverflow() || this._overflow == uy4.y) {
            return super.getClipBounds();
        }
        Rect rect = new Rect();
        qx4.C(this, rect);
        return rect;
    }

    @Override // defpackage.ln5
    public void getClippingRect(Rect rect) {
        rect.getClass();
        Rect rect2 = this.clippingRect;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            a66.m("Required value was null.");
        }
    }

    public final Rect getClippingRect$ReactAndroid() {
        return this.clippingRect;
    }

    public Rect getHitSlopRect() {
        return this.hitSlopRect;
    }

    public final ReadableMap getNativeBackgroundMap$ReactAndroid() {
        return this.nativeBackgroundMap;
    }

    public final ReadableMap getNativeForegroundMap$ReactAndroid() {
        return this.nativeForegroundMap;
    }

    @Override // defpackage.bs5
    public String getOverflow() {
        int iOrdinal = this._overflow.ordinal();
        if (iOrdinal == 0) {
            return "visible";
        }
        if (iOrdinal == 1) {
            return "hidden";
        }
        if (iOrdinal == 2) {
            return "scroll";
        }
        c82.b();
        return null;
    }

    @Override // defpackage.bs5
    public Rect getOverflowInset() {
        return this.overflowInset;
    }

    @Override // defpackage.js5
    public z75 getPointerEvents() {
        return this.pointerEvents;
    }

    @Override // defpackage.ln5
    public boolean getRemoveClippedSubviews() {
        if (ak4.c.disableSubviewClippingAndroid()) {
            return false;
        }
        return this._removeClippedSubviews;
    }

    public final boolean get_removeClippedSubviews$ReactAndroid() {
        return this._removeClippedSubviews;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:52:? */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h(Rect rect, int i, int i2, Set set) {
        ln5 ln5Var;
        UiThreadUtil.assertOnUiThread();
        View[] viewArr = this.allChildren;
        View view = viewArr != null ? viewArr[i] : 0;
        if (view == 0) {
            a66.m("Required value was null.");
            return;
        }
        boolean zIntersects = rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        Animation animation = view.getAnimation();
        boolean z = (animation == null || animation.hasEnded()) ? false : true;
        boolean z2 = set != null && set.contains(Integer.valueOf(view.getId()));
        boolean z3 = set != null;
        if (!zIntersects && !f(view, Integer.valueOf(i)) && !z && view != getFocusedChild() && !z2) {
            Companion.getClass();
            view.setTag(R.id.view_clipped, Boolean.TRUE);
            removeViewInLayout(view);
        } else {
            if ((!z2 && !zIntersects) || !f(view, Integer.valueOf(i))) {
                if (zIntersects) {
                }
                if (z3) {
                    ln5Var = view instanceof ln5 ? (ln5) view : null;
                    if (ln5Var == null && ln5Var.getRemoveClippedSubviews()) {
                        ((ln5) view).updateClippingRect(set);
                        return;
                    }
                }
            }
            int i3 = i - i2;
            if (i3 < 0) {
                a66.m("Check failed.");
                return;
            }
            Companion.getClass();
            view.setTag(R.id.view_clipped, Boolean.FALSE);
            addViewInLayout(view, i3, defaultLayoutParam, true);
            invalidate();
        }
        z3 = true;
        if (z3) {
            if (view instanceof ln5) {
            }
            if (ln5Var == null) {
            }
        }
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.needsOffscreenAlphaCompositing;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this._removeClippedSubviews) {
            updateClippingRect();
        }
        if (this.focusOnAttach) {
            requestFocusFromJS$ReactAndroid();
            this.focusOnAttach = false;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ReadableMap readableMap = this.nativeBackgroundMap;
        if (readableMap != null) {
            applyNativeBackground$ReactAndroid(readableMap);
        }
        ReadableMap readableMap2 = this.nativeForegroundMap;
        if (readableMap2 != null) {
            applyNativeForeground$ReactAndroid(readableMap2);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!ReactFeatureFlags.dispatchPointerEvents) {
            return super.onHoverEvent(motionEvent);
        }
        z75 pointerEvents = getPointerEvents();
        z75.x.getClass();
        return yk4.e(pointerEvents);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i;
        motionEvent.getClass();
        cx4 cx4Var = this.onInterceptTouchEventListener;
        if (cx4Var == null || (i = ((u93) cx4Var).a) == -1 || motionEvent.getAction() == 1 || getId() != i) {
            yk4 yk4Var = z75.x;
            z75 pointerEvents = getPointerEvents();
            yk4Var.getClass();
            if (yk4.g(pointerEvents)) {
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        x78.c(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this._removeClippedSubviews) {
            updateClippingRect();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        z75 pointerEvents = getPointerEvents();
        z75.x.getClass();
        return yk4.e(pointerEvents);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        d(view, false);
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        d(view, true);
        if (view.getParent() != null) {
            int id = view.getId();
            if (this.childrenRemovedWhileTransitioning == null) {
                this.childrenRemovedWhileTransitioning = new LinkedHashSet();
            }
            Set<Integer> set = this.childrenRemovedWhileTransitioning;
            if (set != null) {
                set.add(Integer.valueOf(id));
            }
        }
        super.onViewRemoved(view);
    }

    public void recycleView$ReactAndroid() {
        su5 su5Var;
        this.recycleCount++;
        View[] viewArr = this.allChildren;
        if (viewArr != null && (su5Var = this.childrenLayoutChangeListener) != null) {
            if (su5Var != null) {
                su5Var.x = null;
            }
            int i = this.allChildrenCount;
            for (int i2 = 0; i2 < i; i2++) {
                View view = viewArr[i2];
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
                }
            }
        }
        e();
        getOverflowInset().setEmpty();
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(this);
        }
        super.setBackground(null);
        setPointerEvents(z75.B);
        this.focusOnAttach = false;
    }

    public final void removeAllViewsWithSubviewClippingEnabled$ReactAndroid() {
        if (!this._removeClippedSubviews) {
            a66.m("Check failed.");
            return;
        }
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            a66.m("Required value was null.");
            return;
        }
        int i = this.allChildrenCount;
        for (int i2 = 0; i2 < i; i2++) {
            View view = viewArr[i2];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
            }
        }
        removeAllViewsInLayout();
        this.allChildrenCount = 0;
    }

    public final void removeViewWithSubviewClippingEnabled$ReactAndroid(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!this._removeClippedSubviews) {
            a66.m("Check failed.");
            return;
        }
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            a66.m("Required value was null.");
            return;
        }
        view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
        int i = this.allChildrenCount;
        View[] viewArr2 = this.allChildren;
        if (viewArr2 == null) {
            a66.m("Required value was null.");
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                i2 = -1;
                break;
            } else if (viewArr2[i2] == view) {
                break;
            } else {
                i2++;
            }
        }
        if (!f(viewArr[i2], Integer.valueOf(i2))) {
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                if (f(viewArr[i4], Integer.valueOf(i4))) {
                    i3++;
                }
            }
            removeViewsInLayout(i2 - i3, 1);
            invalidate();
        }
        View[] viewArr3 = this.allChildren;
        if (viewArr3 == null) {
            a66.m("Required value was null.");
            return;
        }
        int i5 = this.allChildrenCount;
        if (i2 == i5 - 1) {
            int i6 = i5 - 1;
            this.allChildrenCount = i6;
            viewArr3[i6] = null;
        } else {
            if (i2 < 0 || i2 >= i5) {
                a66.a();
                return;
            }
            System.arraycopy(viewArr3, i2 + 1, viewArr3, i2, (i5 - i2) - 1);
            int i7 = this.allChildrenCount - 1;
            this.allChildrenCount = i7;
            viewArr3[i7] = null;
        }
    }

    public final void requestFocusFromJS$ReactAndroid() {
        if (isAttachedToWindow()) {
            super.requestFocus(130, null);
        } else {
            this.focusOnAttach = true;
        }
    }

    public final void setAxOrderList(List<String> list) {
        this.axOrderList = list;
    }

    public final void setBackfaceVisibility(String str) {
        str.getClass();
        this.backfaceVisible = "visible".equals(str);
        setBackfaceVisibilityDependantOpacity();
    }

    public final void setBackfaceVisibilityDependantOpacity() {
        if (this.backfaceVisible) {
            setAlpha(this.backfaceOpacity);
            return;
        }
        float rotationX = getRotationX();
        float rotationY = getRotationY();
        if (rotationX < -90.0f || rotationX >= 90.0f || rotationY < -90.0f || rotationY >= 90.0f) {
            setAlpha(0.0f);
        } else {
            setAlpha(this.backfaceOpacity);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        qx4.L(this, Integer.valueOf(i));
    }

    public final void setBorderColor(int i, Integer num) {
        qx4.M(this, (zx3) zx3.L.get(i), num);
    }

    public final void setBorderRadius(float f, int i) {
        qx4.N(this, (r30) r30.L.get(i), Float.isNaN(f) ? null : new pq3(f, qq3.x));
    }

    public final void setBorderStyle(String str) {
        t30 t30VarL;
        if (str != null) {
            t30.x.getClass();
            t30VarL = pr2.l(str);
        } else {
            t30VarL = null;
        }
        qx4.O(this, t30VarL);
    }

    public final void setBorderWidth(int i, float f) {
        qx4.P(this, (zx3) zx3.L.get(i), Float.valueOf(ak4.A(f)));
    }

    public final void setClippingRect$ReactAndroid(Rect rect) {
        this.clippingRect = rect;
    }

    public void setHitSlopRect(Rect rect) {
        this.hitSlopRect = rect;
    }

    public final void setNativeBackgroundMap$ReactAndroid(ReadableMap readableMap) {
        this.nativeBackgroundMap = readableMap;
    }

    public final void setNativeForegroundMap$ReactAndroid(ReadableMap readableMap) {
        this.nativeForegroundMap = readableMap;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean z) {
        this.needsOffscreenAlphaCompositing = z;
    }

    public void setOnInterceptTouchEventListener(cx4 cx4Var) {
        cx4Var.getClass();
        this.onInterceptTouchEventListener = cx4Var;
    }

    public final void setOpacityIfPossible(float f) {
        this.backfaceOpacity = f;
        setBackfaceVisibilityDependantOpacity();
    }

    public void setOverflow(String str) {
        this._overflow = kl4.g(uy4.x, str);
        to.E(this, getPointerEvents(), this._overflow);
        invalidate();
    }

    @Override // defpackage.bs5
    public void setOverflowInset(int i, int i2, int i3, int i4) {
        if (g07.t(this) && (getOverflowInset().left != i || getOverflowInset().top != i2 || getOverflowInset().right != i3 || getOverflowInset().bottom != i4)) {
            invalidate();
        }
        getOverflowInset().set(i, i2, i3, i4);
    }

    public void setPointerEvents(z75 z75Var) {
        z75Var.getClass();
        this.pointerEvents = z75Var;
        to.E(this, z75Var, this._overflow);
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (ak4.c.disableSubviewClippingAndroid() || z == this._removeClippedSubviews) {
            return;
        }
        this._removeClippedSubviews = z;
        this.childrenRemovedWhileTransitioning = null;
        if (z) {
            Rect rect = new Rect();
            mn5.a(this, rect);
            this.clippingRect = rect;
            int childCount = getChildCount();
            this.allChildrenCount = childCount;
            View[] viewArr = new View[Math.max(ARRAY_CAPACITY_INCREMENT, childCount)];
            su5 su5Var = new su5();
            su5Var.x = this;
            this.childrenLayoutChangeListener = su5Var;
            int i = this.allChildrenCount;
            for (int i2 = 0; i2 < i; i2++) {
                View childAt = getChildAt(i2);
                viewArr[i2] = childAt;
                childAt.addOnLayoutChangeListener(this.childrenLayoutChangeListener);
                Companion.getClass();
                childAt.setTag(R.id.view_clipped, Boolean.FALSE);
            }
            this.allChildren = viewArr;
            updateClippingRect();
            return;
        }
        View[] viewArr2 = this.allChildren;
        if (viewArr2 == null) {
            a66.m("Required value was null.");
            return;
        }
        if (this.childrenLayoutChangeListener == null) {
            a66.m("Required value was null.");
            return;
        }
        int i3 = this.allChildrenCount;
        for (int i4 = 0; i4 < i3; i4++) {
            View view = viewArr2[i4];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
            }
        }
        Rect rect2 = this.clippingRect;
        if (rect2 == null) {
            a66.m("Required value was null.");
            return;
        }
        getDrawingRect(rect2);
        updateClippingToRect$ReactAndroid$default(this, rect2, null, 2, null);
        this.allChildren = null;
        this.clippingRect = null;
        this.allChildrenCount = 0;
        this.childrenLayoutChangeListener = null;
    }

    public final void setTranslucentBackgroundDrawable(Drawable drawable) {
        qx4.R(this, drawable);
    }

    public final void set_removeClippedSubviews$ReactAndroid(boolean z) {
        this._removeClippedSubviews = z;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // defpackage.ln5
    public void updateClippingRect(Set<Integer> set) {
        if (this._removeClippedSubviews) {
            Rect rect = this.clippingRect;
            if (rect == null) {
                a66.m("Required value was null.");
            } else {
                mn5.a(this, rect);
                updateClippingToRect$ReactAndroid(rect, set);
            }
        }
    }

    public final void updateClippingToRect$ReactAndroid(Rect rect, Set<Integer> set) {
        rect.getClass();
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            a66.m("Required value was null.");
            return;
        }
        this.inSubviewClippingLoop = true;
        int i = this.allChildrenCount;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            try {
                h(rect, i3, i2, set);
                if (f(viewArr[i3], Integer.valueOf(i3))) {
                    i2++;
                }
                if (i3 - i2 > getChildCount()) {
                    int childCount = getChildCount();
                    int i4 = this.allChildrenCount;
                    int i5 = this.recycleCount;
                    int size = set != null ? set.size() : 0;
                    StringBuilder sbN = dr0.n(i3, "Invalid clipping state. i=", i2, " clippedSoFar=", " count=");
                    dr0.r(sbN, childCount, " allChildrenCount=", i4, " recycleCount=");
                    sbN.append(i5);
                    sbN.append("  excludedViews=");
                    sbN.append(size);
                    throw new IllegalStateException(sbN.toString());
                }
            } catch (IndexOutOfBoundsException e) {
                HashSet hashSet = new HashSet();
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    i6 += f(viewArr[i7], Integer.valueOf(i7)) ? 1 : 0;
                    hashSet.add(viewArr[i7]);
                }
                int childCount2 = getChildCount();
                int i8 = this.allChildrenCount;
                int i9 = this.recycleCount;
                int size2 = hashSet.size();
                int size3 = set != null ? set.size() : 0;
                StringBuilder sbN2 = dr0.n(i3, "Invalid clipping state. i=", i2, " clippedSoFar=", " count=");
                dr0.r(sbN2, childCount2, " allChildrenCount=", i8, " recycleCount=");
                dr0.r(sbN2, i9, " realClippedSoFar=", i6, " uniqueViewsCount=");
                sbN2.append(size2);
                sbN2.append(" excludedViews=");
                sbN2.append(size3);
                throw new IllegalStateException(sbN2.toString(), e);
            }
        }
        this.inSubviewClippingLoop = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    public void updateClippingRect() {
        updateClippingRect(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSetPressed(boolean z) {
    }

    @Override // android.view.View
    public boolean getClipBounds(Rect rect) {
        rect.getClass();
        if (ak4.c.syncAndroidClipBoundsWithOverflow() && this._overflow != uy4.y) {
            qx4.C(this, rect);
            return true;
        }
        return super.getClipBounds(rect);
    }

    public final void setBorderRadius(float f) {
        qx4.N(this, r30.x, Float.isNaN(f) ? null : new pq3(f, qq3.x));
    }

    public final void setBorderRadius(r30 r30Var, pq3 pq3Var) {
        r30Var.getClass();
        qx4.N(this, r30Var, pq3Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
