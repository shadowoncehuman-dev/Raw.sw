package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.facebook.react.bridge.ReadableMap;
import com.testranker.android.R;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vr5 extends NestedScrollView implements ln5, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, pm5, bs5, bt5, dt5, zs5, at5, ct5, cz7, zq2 {
    public static Field S0;
    public static boolean T0;
    public boolean A0;
    public Runnable B0;
    public boolean C0;
    public ColorDrawable D0;
    public int E0;
    public boolean F0;
    public int G0;
    public List H0;
    public boolean I0;
    public boolean J0;
    public int K0;
    public View L0;
    public ReadableMap M0;
    public int N0;
    public int O0;
    public t04 P0;
    public boolean Q0;
    public boolean R0;
    public boolean f0;
    public zz6 g0;
    public int h0;
    public long i0;
    public Boolean j0;
    public z75 k0;
    public int l0;
    public int m0;
    public final hx4 n0;
    public final OverScroller o0;
    public final ma6 p0;
    public final Rect q0;
    public final ObjectAnimator r0;
    public Rect s0;
    public dz7 t0;
    public boolean u0;
    public ft5 v0;
    public boolean w0;
    public Rect x0;
    public uy4 y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr5(z97 z97Var) {
        super(z97Var);
        z97Var.getClass();
        this.f0 = true;
        this.k0 = z75.B;
        this.n0 = new hx4();
        this.o0 = getOverScrollerFromParent();
        this.p0 = new ma6();
        this.q0 = new Rect();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        objectAnimatorOfInt.getClass();
        this.r0 = objectAnimatorOfInt;
        this.s0 = new Rect();
        this.v0 = new ft5();
        this.y0 = ak4.c.enablePropsUpdateReconciliationAndroid() ? uy4.y : uy4.A;
        this.I0 = true;
        this.J0 = true;
        this.N0 = -1;
        this.O0 = -1;
        this.R0 = true;
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        nw7.p(this, new vs5());
        G();
    }

    public static int E(int i, int i2, int i3, int i4) {
        int i5;
        if (i == 1) {
            return i2;
        }
        if (i == 2) {
            i5 = (i4 - i3) / 2;
        } else {
            if (i != 3) {
                a66.m(pa3.g(i, "Invalid SnapToAlignment value: "));
                return 0;
            }
            i5 = i4 - i3;
        }
        return i2 - i5;
    }

    private final View getContentView() {
        return getChildAt(0);
    }

    private final int getMaxScrollY() {
        View view = this.L0;
        return Math.max(0, (view != null ? view.getHeight() : 0) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private final int getSnapInterval() {
        int i = this.G0;
        return i != 0 ? i : getHeight();
    }

    public final void D(int i) {
        int iFloor;
        int iMin;
        int iIntValue;
        int iIntValue2;
        int top;
        int top2;
        int height;
        OverScroller overScroller;
        int scrollY = i;
        if (getChildCount() <= 0) {
            return;
        }
        if (this.G0 == 0 && this.H0 == null && this.K0 == 0) {
            double snapInterval = getSnapInterval();
            double dG = ht5.g(this, getScrollY(), getReactScrollViewScrollState().a.y, scrollY);
            double dI = I(i);
            double d = dG / snapInterval;
            int iFloor2 = (int) Math.floor(d);
            int iCeil = (int) Math.ceil(d);
            int iRint = (int) Math.rint(d);
            int iRint2 = (int) Math.rint(dI / snapInterval);
            if (scrollY > 0 && iCeil == iFloor2) {
                iCeil++;
            } else if (scrollY < 0 && iFloor2 == iCeil) {
                iFloor2--;
            }
            if (scrollY > 0 && iRint < iCeil && iRint2 > iFloor2) {
                iRint = iCeil;
            } else if (scrollY < 0 && iRint > iFloor2 && iRint2 < iCeil) {
                iRint = iFloor2;
            }
            double d2 = ((double) iRint) * snapInterval;
            if (d2 == dG) {
                return;
            }
            this.w0 = true;
            c(getScrollX(), (int) d2);
            return;
        }
        boolean z = getFlingAnimator() != this.r0;
        int maxScrollY = getMaxScrollY();
        int I = I(i);
        if (this.F0) {
            I = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.H0;
        if (list != null) {
            iIntValue2 = ((Number) list.get(0)).intValue();
            iIntValue = ((Number) list.get(list.size() - 1)).intValue();
            int size = list.size();
            iMin = maxScrollY;
            iFloor = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int iIntValue3 = ((Number) list.get(i2)).intValue();
                if (iIntValue3 <= I && I - iIntValue3 < I - iFloor) {
                    iFloor = iIntValue3;
                }
                if (iIntValue3 >= I && iIntValue3 - I < iMin - I) {
                    iMin = iIntValue3;
                }
            }
        } else {
            int i3 = this.K0;
            if (i3 != 0) {
                int i4 = this.G0;
                if (i4 > 0) {
                    double d3 = ((double) I) / ((double) i4);
                    double dFloor = Math.floor(d3);
                    int i5 = this.G0;
                    iFloor = Math.max(E(i3, (int) (dFloor * ((double) i5)), i5, height2), 0);
                    int i6 = this.K0;
                    double dCeil = Math.ceil(d3);
                    int i7 = this.G0;
                    iMin = Math.min(E(i6, (int) (dCeil * ((double) i7)), i7, height2), maxScrollY);
                } else {
                    View contentView = getContentView();
                    contentView.getClass();
                    ViewGroup viewGroup = (ViewGroup) contentView;
                    int childCount = viewGroup.getChildCount();
                    int iMin2 = maxScrollY;
                    int i8 = iMin2;
                    int i9 = 0;
                    int iMax = 0;
                    for (int i10 = 0; i10 < childCount; i10++) {
                        View childAt = viewGroup.getChildAt(i10);
                        int i11 = this.K0;
                        if (i11 != 1) {
                            if (i11 == 2) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else if (i11 != 3) {
                                a66.m(pa3.g(i11, "Invalid SnapToAlignment value: "));
                                return;
                            } else {
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            top = childAt.getTop();
                        }
                        if (top <= I && I - top < I - i9) {
                            i9 = top;
                        }
                        if (top >= I && top - I < i8 - I) {
                            i8 = top;
                        }
                        iMin2 = Math.min(iMin2, top);
                        iMax = Math.max(iMax, top);
                    }
                    iFloor = Math.max(i9, iMin2);
                    iMin = Math.min(i8, iMax);
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = ((double) I) / snapInterval2;
                iFloor = (int) (Math.floor(d4) * snapInterval2);
                iMin = Math.min((int) (Math.ceil(d4) * snapInterval2), maxScrollY);
            }
            iIntValue = maxScrollY;
            iIntValue2 = 0;
        }
        int i12 = I - iFloor;
        int i13 = iMin - I;
        int i14 = Math.abs(i12) < Math.abs(i13) ? iFloor : iMin;
        if (this.J0 || I < iIntValue) {
            if (this.I0 || I > iIntValue2) {
                if (scrollY > 0) {
                    if (!z) {
                        scrollY += (int) (((double) i13) * 10.0d);
                    }
                    I = iMin;
                } else if (scrollY < 0) {
                    if (!z) {
                        scrollY -= (int) (((double) i12) * 10.0d);
                    }
                    I = iFloor;
                } else {
                    I = i14;
                }
            } else if (getScrollY() > iIntValue2) {
                I = iIntValue2;
            }
        } else if (getScrollY() < iIntValue) {
            I = iIntValue;
        }
        int iMin3 = Math.min(Math.max(0, I), maxScrollY);
        if (z || (overScroller = this.o0) == null) {
            c(getScrollX(), iMin3);
            return;
        }
        this.w0 = true;
        int scrollX = getScrollX();
        int scrollY2 = getScrollY();
        if (scrollY == 0) {
            scrollY = iMin3 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY2, 0, scrollY, 0, 0, iMin3, iMin3, 0, (iMin3 == 0 || iMin3 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    public final void F(int i, int i2) {
        if (this.B0 != null) {
            return;
        }
        if (this.C0) {
            ht5.d(this, i, i2);
        }
        this.w0 = false;
        fi2 fi2Var = new fi2(this, 2);
        this.B0 = fi2Var;
        postOnAnimationDelayed(fi2Var, 20L);
    }

    public final void G() {
        this.s0 = new Rect();
        this.t0 = null;
        this.w0 = false;
        this.x0 = null;
        this.y0 = ak4.c.enablePropsUpdateReconciliationAndroid() ? uy4.y : uy4.A;
        this.z0 = false;
        this.A0 = false;
        this.B0 = null;
        this.u0 = false;
        setScrollEnabled(true);
        this.C0 = false;
        this.D0 = null;
        this.E0 = 0;
        this.F0 = false;
        this.G0 = 0;
        this.H0 = null;
        this.I0 = true;
        this.J0 = true;
        this.K0 = 0;
        this.L0 = null;
        this.M0 = null;
        this.N0 = -1;
        this.O0 = -1;
        setStateWrapper(null);
        this.v0 = new ft5();
        setPointerEvents(z75.B);
        setLastScrollDispatchTime(0L);
        setScrollEventThrottle(0);
        this.P0 = null;
        setFadingEdgeLengthStart(0);
        setFadingEdgeLengthEnd(0);
        this.Q0 = false;
        this.R0 = true;
    }

    public final boolean H() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    public final int I(int i) {
        return getFlingAnimator() == this.r0 ? ht5.l(this, 0, i, 0, getMaxScrollY()).y : ht5.g(this, getScrollY(), getReactScrollViewScrollState().a.y, i) + ht5.l(this, 0, i, 0, getMaxScrollY()).y;
    }

    public final void a(int i, int i2) {
        ObjectAnimator objectAnimator = this.r0;
        objectAnimator.cancel();
        int iF = ht5.f(getContext());
        objectAnimator.setDuration(iF).setIntValues(i, i2);
        objectAnimator.start();
        if (this.C0) {
            ht5.d(this, 0, iF > 0 ? (i2 - i) / iF : 0);
            getFlingAnimator().addListener(new gt5(this, 0));
        }
    }

    public final void b(int i, int i2) {
        scrollTo(i, i2);
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.o0;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = overScroller.getCurrY();
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo(getScrollX(), (overScroller.getCurrY() - currY) + i2);
            return;
        }
        this.o0.fling(getScrollX(), i2, 0, (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalY() - overScroller.getStartY())), 0, 0, 0, Integer.MAX_VALUE);
    }

    public final void c(int i, int i2) {
        ht5.m(this, i, i2);
        if (H()) {
            this.N0 = -1;
            this.O0 = -1;
        } else {
            this.N0 = i;
            this.O0 = i2;
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (getScrollEnabled()) {
            z75 pointerEvents = getPointerEvents();
            z75.x.getClass();
            if (yk4.g(pointerEvents)) {
                if (motionEvent.getActionMasked() == 8) {
                    float axisValue = motionEvent.getAxisValue(9);
                    if (axisValue != 0.0f) {
                        boolean zDispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
                        if (!zDispatchGenericMotionEvent || (!this.A0 && this.G0 == 0 && this.H0 == null && this.K0 == 0)) {
                            F(0, 0);
                            return zDispatchGenericMotionEvent;
                        }
                        Runnable runnable = this.B0;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                            this.B0 = null;
                        }
                        oo5 oo5Var = new oo5(this, axisValue, 1);
                        this.B0 = oo5Var;
                        postOnAnimationDelayed(oo5Var, 20L);
                        return zDispatchGenericMotionEvent;
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.E0 != 0) {
            View contentView = getContentView();
            ColorDrawable colorDrawable = this.D0;
            if (colorDrawable != null && contentView != null && contentView.getBottom() < getHeight()) {
                colorDrawable.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                colorDrawable.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View viewE;
        view.getClass();
        View viewFocusSearch = super.focusSearch(view, i);
        return (!ak4.c.enableCustomFocusSearchOnClippedElementsAndroid() || !(viewFocusSearch == null || findViewById(viewFocusSearch.getId()) == null) || (viewE = ht5.e(this, view, i)) == null) ? viewFocusSearch : viewE;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return getFadingEdgeLengthEnd() / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean getChildVisibleRect(View view, Rect rect, Point point) {
        view.getClass();
        rect.getClass();
        return super.getChildVisibleRect(view, rect, point);
    }

    public final void getClippingRect(Rect rect) {
        rect.getClass();
        Rect rect2 = this.x0;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            a66.m("Required value was null.");
        }
    }

    public int getFadingEdgeLengthEnd() {
        return this.m0;
    }

    public int getFadingEdgeLengthStart() {
        return this.l0;
    }

    public ValueAnimator getFlingAnimator() {
        return this.r0;
    }

    public Boolean getHasChildPressedStateDelay() {
        return this.j0;
    }

    public long getLastScrollDispatchTime() {
        return this.i0;
    }

    public OverScroller getOverScrollerFromParent() {
        if (!T0) {
            T0 = true;
            try {
                Field declaredField = NestedScrollView.class.getDeclaredField("A");
                S0 = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            } catch (NoSuchFieldException unused) {
                g12.s("ReactNative", "Failed to get mScroller field for NestedScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = S0;
        if (field == null) {
            return null;
        }
        try {
            Object obj = field.get(this);
            if (obj instanceof OverScroller) {
                return (OverScroller) obj;
            }
            g12.s("ReactNative", "Failed to cast mScroller field in NestedScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
            return null;
        } catch (IllegalAccessException e) {
            a66.h("Failed to get mScroller from NestedScrollView!", e);
            return null;
        }
    }

    public String getOverflow() {
        int iOrdinal = this.y0.ordinal();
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

    public Rect getOverflowInset() {
        return this.s0;
    }

    public z75 getPointerEvents() {
        return this.k0;
    }

    public ft5 getReactScrollViewScrollState() {
        return this.v0;
    }

    public boolean getRemoveClippedSubviews() {
        return this.u0;
    }

    public boolean getScrollEnabled() {
        return this.f0;
    }

    public int getScrollEventThrottle() {
        return this.h0;
    }

    public zz6 getStateWrapper() {
        return this.g0;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return getFadingEdgeLengthStart() / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    public dz7 getVirtualViewContainerState() {
        dz7 fz7Var = this.t0;
        if (fz7Var == null) {
            fz7Var = ak4.c.enableVirtualViewContainerStateExperimental() ? new fz7(this) : new ez7(this);
            this.t0 = fz7Var;
        }
        return fz7Var;
    }

    public final boolean j(View view) {
        Rect rect = this.q0;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iL = l(rect);
        view.getDrawingRect(rect);
        return iL != 0 && Math.abs(iL) < rect.width();
    }

    public final boolean m(KeyEvent keyEvent) {
        keyEvent.getClass();
        int keyCode = keyEvent.getKeyCode();
        if (getScrollEnabled() || !(keyCode == 19 || keyCode == 20)) {
            return super.m(keyEvent);
        }
        return false;
    }

    public final void o(int i) {
        if (Build.VERSION.SDK_INT == 28) {
            float fSignum = Math.signum(this.n0.d);
            if (fSignum == 0.0f) {
                fSignum = Math.signum(i);
            }
            i = (int) (Math.abs(i) * fSignum);
        }
        int i2 = i;
        if (this.A0) {
            D(i2);
        } else if (this.o0 != null) {
            this.o0.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, 0, Integer.MAX_VALUE, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            postInvalidateOnAnimation();
        } else {
            super.o(i2);
        }
        F(0, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.u0) {
            updateClippingRect(null);
        }
        t04 t04Var = this.P0;
        if (t04Var != null) {
            t04Var.c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.L0 = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        view.getClass();
        view2.getClass();
        View view3 = this.L0;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.L0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t04 t04Var = this.P0;
        if (t04Var != null) {
            t04Var.d();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.y0 != uy4.y) {
            qx4.e(this, canvas, null);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Object tag = getTag(R.id.react_test_id);
        String str = tag instanceof String ? (String) tag : null;
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (getScrollEnabled()) {
            z75 pointerEvents = getPointerEvents();
            z75.x.getClass();
            if (!yk4.g(pointerEvents)) {
                return true;
            }
            try {
                if (super.onInterceptTouchEvent(motionEvent)) {
                    if (!ak4.c.shouldTriggerResponderTransferOnScrollAndroid()) {
                        hj7.C(this, motionEvent);
                    }
                    ht5.c(this, eg6.y, 0.0f, 0.0f, false);
                    this.z0 = true;
                    this.Q0 = false;
                    getFlingAnimator().cancel();
                    return true;
                }
            } catch (IllegalArgumentException e) {
                g12.t("ReactNative", "Error intercepting touch event.", e);
                return false;
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (H()) {
            int scrollX = this.N0;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.O0;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        ht5.b(this);
        dz7 dz7Var = this.t0;
        if (dz7Var != null) {
            dz7Var.d(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.getClass();
        if (this.L0 == null) {
            return;
        }
        if (isShown() && H()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        ht5.a(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        x78.c(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int maxScrollY;
        OverScroller overScroller = this.o0;
        if (overScroller != null && this.L0 != null && !overScroller.isFinished() && overScroller.getCurrY() != overScroller.getFinalY() && i2 >= (maxScrollY = getMaxScrollY())) {
            overScroller.abortAnimation();
            i2 = maxScrollY;
        }
        if (ak4.c.shouldTriggerResponderTransferOnScrollAndroid() && z2 && !this.Q0) {
            ht5.c(this, eg6.A, 0.0f, 0.0f, false);
            this.Q0 = true;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        hx4 hx4Var = this.n0;
        Trace.beginSection(xq7.V("ReactNestedScrollView.onScrollChanged"));
        try {
            super.onScrollChanged(i, i2, i3, i4);
            this.w0 = true;
            if (hx4Var.a(i, i2)) {
                if (this.u0) {
                    updateClippingRect(null);
                }
                float f = hx4Var.c;
                float f2 = hx4Var.d;
                CopyOnWriteArrayList copyOnWriteArrayList = ht5.a;
                ht5.o(this, getScrollX(), getScrollY());
                ht5.c(this, eg6.A, f, f2, false);
                dz7 dz7Var = this.t0;
                if (dz7Var != null) {
                    dz7Var.d(null);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.u0) {
            updateClippingRect(null);
        }
        dz7 dz7Var = this.t0;
        if (dz7Var != null) {
            dz7Var.d(null);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        motionEvent.getClass();
        if (getScrollEnabled()) {
            z75 pointerEvents = getPointerEvents();
            z75.x.getClass();
            if (yk4.e(pointerEvents)) {
                ma6 ma6Var = this.p0;
                ma6Var.f(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 && this.z0) {
                    ht5.n(this);
                    float f = ma6Var.a;
                    float f2 = ma6Var.b;
                    ht5.c(this, eg6.z, f, f2, false);
                    if (!ak4.c.shouldTriggerResponderTransferOnScrollAndroid()) {
                        hj7.B(this, motionEvent);
                    }
                    this.z0 = false;
                    F(Math.round(f), Math.round(f2));
                }
                if (actionMasked == 0 && (runnable = this.B0) != null) {
                    removeCallbacks(runnable);
                    this.B0 = null;
                    getFlingAnimator().cancel();
                }
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (IllegalArgumentException e) {
                    g12.t("ReactNative", "Error handling touch event.", e);
                    return false;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        view.getClass();
        if (view2 != null && this.R0) {
            View view3 = view2;
            View view4 = null;
            while (view3 != null && view3 != this) {
                if (view3 instanceof vr5) {
                    view4 = view3;
                }
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
            if (view4 == null) {
                view4 = view2;
            }
            Rect rect = new Rect();
            view4.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view4, rect);
            int iL = l(rect);
            if (iL != 0) {
                scrollBy(0, iL);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        view.getClass();
        rect.getClass();
        if (this.R0) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return false;
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        ht5.n(this);
        if (H()) {
            this.N0 = -1;
            this.O0 = -1;
        } else {
            this.N0 = i;
            this.O0 = i2;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        qx4.L(this, Integer.valueOf(i));
    }

    public void setBorderRadius(float f) {
        qx4.N(this, (r30) r30.L.get(0), Float.isNaN(f) ? null : new pq3(ak4.A(f), qq3.x));
    }

    public void setBorderStyle(String str) {
        t30 t30VarL;
        if (str == null) {
            t30VarL = null;
        } else {
            t30.x.getClass();
            t30VarL = pr2.l(str);
        }
        qx4.O(this, t30VarL);
    }

    public void setContentOffset(ReadableMap readableMap) {
        ReadableMap readableMap2 = this.M0;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.M0 = readableMap;
            if (readableMap != null) {
                scrollTo((int) ak4.E((float) (readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d)), (int) ak4.E((float) (readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d)));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().g = f;
        OverScroller overScroller = this.o0;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.F0 = z;
    }

    public void setEndFillColor(int i) {
        if (i != this.E0) {
            this.E0 = i;
            this.D0 = new ColorDrawable(this.E0);
        }
    }

    public void setFadingEdgeLengthEnd(int i) {
        this.m0 = i;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i) {
        this.l0 = i;
        invalidate();
    }

    public void setHasChildPressedStateDelay(Boolean bool) {
        this.j0 = bool;
    }

    public void setLastScrollDispatchTime(long j) {
        this.i0 = j;
    }

    public void setMaintainVisibleContentPosition$ReactAndroid(s04 s04Var) {
        t04 t04Var;
        if (s04Var != null && this.P0 == null) {
            t04 t04Var2 = new t04(this, false);
            t04Var2.c();
            this.P0 = t04Var2;
        } else if (s04Var == null && (t04Var = this.P0) != null) {
            t04Var.d();
            this.P0 = null;
        }
        t04 t04Var3 = this.P0;
        if (t04Var3 != null) {
            t04Var3.z = s04Var;
        }
    }

    public void setOverflow(String str) {
        uy4 uy4VarE = uy4.A;
        if (str != null) {
            if (ak4.c.enablePropsUpdateReconciliationAndroid()) {
                uy4VarE = uy4.y;
            }
            uy4.x.getClass();
            uy4VarE = kl4.e(str, uy4VarE);
        }
        this.y0 = uy4VarE;
        to.E(this, getPointerEvents(), this.y0);
        invalidate();
    }

    public final void setOverflowInset(int i, int i2, int i3, int i4) {
        this.s0.set(i, i2, i3, i4);
    }

    public void setPagingEnabled(boolean z) {
        this.A0 = z;
    }

    public void setPointerEvents(z75 z75Var) {
        z75Var.getClass();
        this.k0 = z75Var;
        to.E(this, z75Var, this.y0);
    }

    public void setReactScrollViewScrollState(ft5 ft5Var) {
        ft5Var.getClass();
        this.v0 = ft5Var;
        gr5 gr5Var = ak4.c;
        if (gr5Var.enableViewCulling() || gr5Var.useTraitHiddenOnAndroid()) {
            int i = ft5Var.b;
            int i2 = ft5Var.c;
            int childCount = getChildCount();
            if (childCount > 1) {
                a66.m("React Native NestedScrollView should not have more than one child, it should have exactly 1 child; a content View");
                return;
            }
            if (childCount > 0) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    getChildAt(i3).setTranslationY(i);
                }
                setPadding(0, 0, 0, i + i2);
            }
            setRemoveClippedSubviews(this.u0);
            Point point = ft5Var.d;
            scrollTo(point.x, point.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (ak4.c.disableSubviewClippingAndroid()) {
            return;
        }
        if (z && this.x0 == null) {
            this.x0 = new Rect();
        }
        this.u0 = z;
        updateClippingRect(null);
    }

    public void setScrollEnabled(boolean z) {
        this.f0 = z;
    }

    public void setScrollEventThrottle(int i) {
        this.h0 = i;
    }

    public void setScrollsChildToFocus(boolean z) {
        this.R0 = z;
    }

    public void setSendMomentumEvents(boolean z) {
        this.C0 = z;
    }

    public void setSnapInterval(int i) {
        this.G0 = i;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.H0 = list;
    }

    public void setSnapToAlignment(int i) {
        this.K0 = i;
    }

    public void setSnapToEnd(boolean z) {
        this.J0 = z;
    }

    public void setSnapToStart(boolean z) {
        this.I0 = z;
    }

    public void setStateWrapper(zz6 zz6Var) {
        this.g0 = zz6Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        if (hasChildPressedStateDelay != null) {
            return hasChildPressedStateDelay.booleanValue();
        }
        return true;
    }

    public final void updateClippingRect(Set set) {
        if (this.u0) {
            Trace.beginSection(xq7.V("ReactNestedScrollView.updateClippingRect"));
            try {
                Rect rect = this.x0;
                if (rect == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                mn5.a(this, rect);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof ln5) {
                    ((ln5) contentView).updateClippingRect(set);
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public void setScrollPerfTag(String str) {
    }
}
