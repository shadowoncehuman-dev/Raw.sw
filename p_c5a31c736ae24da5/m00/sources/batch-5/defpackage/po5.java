package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Trace;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import com.testranker.android.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class po5 extends HorizontalScrollView implements ln5, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, pm5, bs5, bt5, dt5, zs5, at5, ct5, cz7, zq2 {
    public static Field o0;
    public static boolean p0;
    public final ma6 A;
    public final Rect B;
    public final ObjectAnimator C;
    public Rect D;
    public dz7 E;
    public boolean F;
    public ft5 G;
    public boolean H;
    public Rect I;
    public uy4 J;
    public boolean K;
    public boolean L;
    public Runnable M;
    public boolean N;
    public ColorDrawable O;
    public int P;
    public boolean Q;
    public int R;
    public List S;
    public boolean T;
    public boolean U;
    public int V;
    public boolean W;
    public int a0;
    public int b0;
    public z75 c0;
    public View d0;
    public t04 e0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public zz6 k0;
    public int l0;
    public long m0;
    public Boolean n0;
    public int x;
    public final hx4 y;
    public final OverScroller z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po5(z97 z97Var) {
        super(z97Var);
        z97Var.getClass();
        this.x = Integer.MIN_VALUE;
        this.y = new hx4();
        this.z = getOverScrollerFromParent();
        this.A = new ma6();
        this.B = new Rect();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "scrollX", 0, 0);
        objectAnimatorOfInt.getClass();
        this.C = objectAnimatorOfInt;
        this.D = new Rect();
        this.G = new ft5();
        this.J = ak4.c.enablePropsUpdateReconciliationAndroid() ? uy4.y : uy4.A;
        this.T = true;
        this.U = true;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = z75.B;
        this.i0 = true;
        this.j0 = true;
        nw7.p(this, new vs5());
        setOnHierarchyChangeListener(this);
        setClipChildren(false);
        i();
    }

    private final View getContentView() {
        return getChildAt(0);
    }

    private final OverScroller getOverScrollerFromParent() {
        if (!p0) {
            p0 = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                o0 = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            } catch (NoSuchFieldException unused) {
                g12.s("po5", "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = o0;
        if (field == null) {
            return null;
        }
        try {
            Object obj = field.get(this);
            if (obj instanceof OverScroller) {
                return (OverScroller) obj;
            }
            g12.s("po5", "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
            return null;
        } catch (IllegalAccessException e) {
            a66.h("Failed to get mScroller from HorizontalScrollView!", e);
            return null;
        }
    }

    private final int getSnapInterval() {
        int i = this.R;
        return i != 0 ? i : getWidth();
    }

    @Override // defpackage.zs5
    public final void a(int i, int i2) {
        ObjectAnimator objectAnimator = this.C;
        objectAnimator.cancel();
        int iF = ht5.f(getContext());
        objectAnimator.setDuration(iF).setIntValues(i, i2);
        objectAnimator.start();
        if (this.N) {
            ht5.d(this, iF > 0 ? (i2 - i) / iF : 0, 0);
            getFlingAnimator().addListener(new gt5(this, 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        arrayList.getClass();
        if (!this.L || this.W) {
            super.addFocusables(arrayList, i, i2);
            return;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        super.addFocusables(arrayList2, i, i2);
        Iterator<View> it = arrayList2.iterator();
        it.getClass();
        while (it.hasNext()) {
            View next = it.next();
            next.getClass();
            View view = next;
            if (g(view) == 0 || j(view) || view.isFocused()) {
                arrayList.add(view);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i) {
        if (!this.L) {
            return super.arrowScroll(i);
        }
        boolean z = true;
        this.W = true;
        if (getChildCount() != 0) {
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus(), i);
            View contentView = getContentView();
            if (viewFindNextFocus == null || contentView == null) {
                m(i);
            } else {
                for (ViewParent parent = viewFindNextFocus.getParent(); parent != null && parent.getParent() != null; parent = parent.getParent()) {
                    if (parent == contentView) {
                        if (g(viewFindNextFocus) != 0) {
                            int iG = g(viewFindNextFocus);
                            Rect rect = this.B;
                            viewFindNextFocus.getDrawingRect(rect);
                            if (iG == 0 || Math.abs(iG) >= rect.width() / 2) {
                                m(i);
                            }
                        }
                        viewFindNextFocus.requestFocus();
                    }
                }
                m(i);
            }
        } else {
            z = false;
        }
        this.W = false;
        return z;
    }

    public final void b(int i, int i2) {
        scrollTo(i, i2);
        l(i, Integer.MAX_VALUE);
    }

    public final void c(int i, int i2) {
        ht5.m(this, i, i2);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.a0 = i;
            this.b0 = i2;
        } else {
            this.a0 = -1;
            this.b0 = -1;
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return getScrollEnabled() && super.canScrollHorizontally(i);
    }

    public final void d() {
        awakenScrollBars();
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        final int i = 0;
        if (getScrollEnabled()) {
            z75 pointerEvents = getPointerEvents();
            z75.x.getClass();
            if (yk4.g(pointerEvents)) {
                if (motionEvent.getActionMasked() == 8) {
                    final float axisValue = motionEvent.getAxisValue(10);
                    if (axisValue != 0.0f) {
                        boolean zDispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
                        if (!zDispatchGenericMotionEvent || (!this.L && this.R == 0 && this.S == null && this.V == 0)) {
                            h(0, 0);
                            return zDispatchGenericMotionEvent;
                        }
                        Runnable runnable = this.M;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                            this.M = null;
                        }
                        Runnable runnable2 = new Runnable() { // from class: oo5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = i;
                                float f = axisValue;
                                FrameLayout frameLayout = this;
                                switch (i2) {
                                    case 0:
                                        po5 po5Var = (po5) frameLayout;
                                        po5Var.M = null;
                                        int iSignum = (int) Math.signum(f);
                                        if (po5Var.Q) {
                                            iSignum = 0;
                                        }
                                        po5Var.e(iSignum);
                                        po5Var.h(iSignum, 0);
                                        break;
                                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                        vr5 vr5Var = (vr5) frameLayout;
                                        vr5Var.B0 = null;
                                        int i3 = (int) (-Math.signum(f));
                                        if (vr5Var.F0) {
                                            i3 = 0;
                                        }
                                        vr5Var.D(i3);
                                        vr5Var.F(0, i3);
                                        break;
                                    default:
                                        us5 us5Var = (us5) frameLayout;
                                        us5Var.T = null;
                                        int i4 = (int) (-Math.signum(f));
                                        if (us5Var.a0) {
                                            i4 = 0;
                                        }
                                        us5Var.e(i4);
                                        us5Var.g(0, i4);
                                        break;
                                }
                            }
                        };
                        this.M = runnable2;
                        postOnAnimationDelayed(runnable2, 20L);
                        return zDispatchGenericMotionEvent;
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.P != 0) {
            View contentView = getContentView();
            ColorDrawable colorDrawable = this.O;
            if (colorDrawable != null && contentView != null && contentView.getRight() < getWidth()) {
                colorDrawable.setBounds(contentView.getRight(), 0, getWidth(), getHeight());
                colorDrawable.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    public final void e(int i) {
        int iFloor;
        int iMin;
        int iIntValue;
        int iIntValue2;
        OverScroller overScroller;
        int scrollX = i;
        if (getChildCount() == 0) {
            return;
        }
        if (this.R == 0 && this.S == null && this.V == 0) {
            double snapInterval = getSnapInterval();
            double dG = ht5.g(this, getScrollX(), getReactScrollViewScrollState().a.x, scrollX);
            double dK = k(i);
            double d = dG / snapInterval;
            int iFloor2 = (int) Math.floor(d);
            int iCeil = (int) Math.ceil(d);
            int iRint = (int) Math.rint(d);
            int iRint2 = (int) Math.rint(dK / snapInterval);
            if (scrollX > 0 && iCeil == iFloor2) {
                iCeil++;
            } else if (scrollX < 0 && iFloor2 == iCeil) {
                iFloor2--;
            }
            if (scrollX > 0 && iRint < iCeil && iRint2 > iFloor2) {
                iRint = iCeil;
            } else if (scrollX < 0 && iRint > iFloor2 && iRint2 < iCeil) {
                iRint = iFloor2;
            }
            double d2 = ((double) iRint) * snapInterval;
            if (d2 == dG) {
                return;
            }
            this.H = true;
            c((int) d2, getScrollY());
            return;
        }
        boolean z = getFlingAnimator() != this.C;
        int iMax = Math.max(0, computeHorizontalScrollRange() - getWidth());
        int iK = k(i);
        if (this.Q) {
            iK = getScrollX();
        }
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        if (getLayoutDirection() == 1) {
            iK = iMax - iK;
            scrollX = -scrollX;
        }
        List list = this.S;
        if (list == null || list.isEmpty()) {
            int i2 = this.V;
            if (i2 != 0) {
                int i3 = this.R;
                if (i3 > 0) {
                    double d3 = ((double) iK) / ((double) i3);
                    double dFloor = Math.floor(d3);
                    int i4 = this.R;
                    iFloor = Math.max(f(i2, (int) (dFloor * ((double) i4)), i4, width), 0);
                    int i5 = this.V;
                    double dCeil = Math.ceil(d3);
                    int i6 = this.R;
                    iMin = Math.min(f(i5, (int) (dCeil * ((double) i6)), i6, width), iMax);
                } else {
                    View contentView = getContentView();
                    ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
                    if (viewGroup == null) {
                        return;
                    }
                    int childCount = viewGroup.getChildCount();
                    int iMin2 = iMax;
                    int i7 = iMin2;
                    int i8 = 0;
                    int iMax2 = 0;
                    for (int i9 = 0; i9 < childCount; i9++) {
                        View childAt = viewGroup.getChildAt(i9);
                        int iF = f(this.V, childAt.getLeft(), childAt.getWidth(), width);
                        if (iF <= iK && iK - iF < iK - i8) {
                            i8 = iF;
                        }
                        if (iF >= iK && iF - iK < i7 - iK) {
                            i7 = iF;
                        }
                        iMin2 = Math.min(iMin2, iF);
                        iMax2 = Math.max(iMax2, iF);
                    }
                    iFloor = Math.max(i8, iMin2);
                    iMin = Math.min(i7, iMax2);
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = ((double) iK) / snapInterval2;
                iFloor = (int) (Math.floor(d4) * snapInterval2);
                iMin = Math.min((int) (Math.ceil(d4) * snapInterval2), iMax);
            }
            iIntValue = iMax;
            iIntValue2 = 0;
        } else {
            iIntValue2 = ((Number) list.get(0)).intValue();
            iIntValue = ((Number) list.get(list.size() - 1)).intValue();
            int size = list.size();
            iMin = iMax;
            iFloor = 0;
            for (int i10 = 0; i10 < size; i10++) {
                int iIntValue3 = ((Number) list.get(i10)).intValue();
                if (iIntValue3 <= iK && iK - iIntValue3 < iK - iFloor) {
                    iFloor = iIntValue3;
                }
                if (iIntValue3 >= iK && iIntValue3 - iK < iMin - iK) {
                    iMin = iIntValue3;
                }
            }
        }
        int i11 = iK - iFloor;
        int i12 = iMin - iK;
        int i13 = Math.abs(i11) < Math.abs(i12) ? iFloor : iMin;
        int scrollX2 = getScrollX();
        if (getLayoutDirection() == 1) {
            scrollX2 = iMax - scrollX2;
        }
        if (this.U || iK < iIntValue) {
            if (this.T || iK > iIntValue2) {
                if (scrollX > 0) {
                    if (!z) {
                        scrollX += (int) (((double) i12) * 10.0d);
                    }
                    iK = iMin;
                } else if (scrollX < 0) {
                    if (!z) {
                        scrollX -= (int) (((double) i11) * 10.0d);
                    }
                    iK = iFloor;
                } else {
                    iK = i13;
                }
            } else if (scrollX2 > iIntValue2) {
                iK = iIntValue2;
            }
        } else if (scrollX2 < iIntValue) {
            iK = iIntValue;
        }
        int iMin3 = Math.min(Math.max(0, iK), iMax);
        if (getLayoutDirection() == 1) {
            iMin3 = iMax - iMin3;
            scrollX = -scrollX;
        }
        if (z || (overScroller = this.z) == null) {
            c(iMin3, getScrollY());
            return;
        }
        this.H = true;
        int scrollX3 = getScrollX();
        int scrollY = getScrollY();
        if (scrollX == 0) {
            scrollX = iMin3 - getScrollX();
        }
        overScroller.fling(scrollX3, scrollY, scrollX, 0, iMin3, iMin3, 0, 0, (iMin3 == 0 || iMin3 == iMax) ? width / 2 : 0, 0);
        postInvalidateOnAnimation();
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        int keyCode = keyEvent.getKeyCode();
        if (getScrollEnabled() || !(keyCode == 21 || keyCode == 22)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    public final int f(int i, int i2, int i3, int i4) {
        int i5;
        if (i == 1) {
            return i2;
        }
        if (i == 2) {
            i5 = (i4 - i3) / 2;
        } else {
            if (i != 3) {
                a66.m(pa3.g(this.V, "Invalid SnapToAlignment value: "));
                return 0;
            }
            i5 = i4 - i3;
        }
        return i2 - i5;
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i) {
        if (Build.VERSION.SDK_INT == 28) {
            i = (int) (Math.signum(this.y.c) * Math.abs(i));
        }
        int i2 = i;
        if (this.L) {
            e(i2);
        } else if (this.z != null) {
            this.z.fling(getScrollX(), getScrollY(), i2, 0, 0, Integer.MAX_VALUE, 0, 0, ((getWidth() - getPaddingStart()) - getPaddingEnd()) / 2, 0);
            postInvalidateOnAnimation();
        } else {
            super.fling(i2);
        }
        h(i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View viewE;
        view.getClass();
        View viewFocusSearch = super.focusSearch(view, i);
        return (!ak4.c.enableCustomFocusSearchOnClippedElementsAndroid() || !(viewFocusSearch == null || findViewById(viewFocusSearch.getId()) == null) || (viewE = ht5.e(this, view, i)) == null) ? viewFocusSearch : viewE;
    }

    public final int g(View view) {
        Rect rect = this.B;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return computeScrollDeltaToGetChildRectOnScreen(rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean getChildVisibleRect(View view, Rect rect, Point point) {
        view.getClass();
        rect.getClass();
        return super.getChildVisibleRect(view, rect, point);
    }

    public final void getClippingRect(Rect rect) {
        rect.getClass();
        Rect rect2 = this.I;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            a66.m("Required value was null.");
        }
    }

    public int getFadingEdgeLengthEnd() {
        return this.g0;
    }

    public int getFadingEdgeLengthStart() {
        return this.f0;
    }

    @Override // defpackage.zs5
    public ValueAnimator getFlingAnimator() {
        return this.C;
    }

    public Boolean getHasChildPressedStateDelay() {
        return this.n0;
    }

    public long getLastScrollDispatchTime() {
        return this.m0;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getLeftFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? getFadingEdgeLengthEnd() : getFadingEdgeLengthStart()) / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    public String getOverflow() {
        int iOrdinal = this.J.ordinal();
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
        return this.D;
    }

    public z75 getPointerEvents() {
        return this.c0;
    }

    public ft5 getReactScrollViewScrollState() {
        return this.G;
    }

    public boolean getRemoveClippedSubviews() {
        return this.F;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getRightFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? getFadingEdgeLengthStart() : getFadingEdgeLengthEnd()) / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    @Override // defpackage.pm5
    public boolean getScrollEnabled() {
        return this.j0;
    }

    public int getScrollEventThrottle() {
        return this.l0;
    }

    public zz6 getStateWrapper() {
        return this.k0;
    }

    public dz7 getVirtualViewContainerState() {
        dz7 fz7Var = this.E;
        if (fz7Var == null) {
            fz7Var = ak4.c.enableVirtualViewContainerStateExperimental() ? new fz7(this) : new ez7(this);
            this.E = fz7Var;
        }
        return fz7Var;
    }

    public final void h(int i, int i2) {
        if (this.M != null) {
            return;
        }
        if (this.N) {
            ht5.d(this, i, i2);
        }
        this.H = false;
        fi2 fi2Var = new fi2(this, 1);
        this.M = fi2Var;
        postOnAnimationDelayed(fi2Var, 20L);
    }

    public final void i() {
        this.D = new Rect();
        this.E = null;
        this.H = false;
        this.I = null;
        this.J = ak4.c.enablePropsUpdateReconciliationAndroid() ? uy4.y : uy4.A;
        this.K = false;
        this.L = false;
        this.M = null;
        this.F = false;
        setScrollEnabled(true);
        this.N = false;
        this.O = null;
        this.P = 0;
        this.Q = false;
        this.R = 0;
        this.S = null;
        this.T = true;
        this.U = true;
        this.V = 0;
        this.W = false;
        this.a0 = -1;
        this.b0 = -1;
        setStateWrapper(null);
        this.G = new ft5();
        setPointerEvents(z75.B);
        setLastScrollDispatchTime(0L);
        setScrollEventThrottle(0);
        this.d0 = null;
        this.e0 = null;
        setFadingEdgeLengthStart(0);
        setFadingEdgeLengthEnd(0);
        this.h0 = false;
        this.i0 = true;
    }

    @Override // defpackage.pm5
    public final boolean j(View view) {
        int iG = g(view);
        Rect rect = this.B;
        view.getDrawingRect(rect);
        return iG != 0 && Math.abs(iG) < rect.width();
    }

    public final int k(int i) {
        return getFlingAnimator() == this.C ? ht5.l(this, i, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x : ht5.g(this, getScrollX(), getReactScrollViewScrollState().a.x, i) + ht5.l(this, i, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x;
    }

    public final void l(int i, int i2) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.z;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currX = overScroller.getCurrX();
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo((overScroller.getCurrX() - currX) + i, getScrollY());
            return;
        }
        this.z.fling(i, getScrollY(), (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalX() - overScroller.getStartX())), 0, 0, i2, 0, 0);
    }

    public final void m(int i) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i2 = scrollX / width;
        if (scrollX % width != 0) {
            i2++;
        }
        int i3 = i == 17 ? i2 - 1 : i2 + 1;
        if (i3 < 0) {
            i3 = 0;
        }
        c(i3 * width, getScrollY());
        h(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.F) {
            updateClippingRect(null);
        }
        t04 t04Var = this.e0;
        if (t04Var != null) {
            t04Var.c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.d0 = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        view.getClass();
        view2.getClass();
        View view3 = this.d0;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.d0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t04 t04Var = this.e0;
        if (t04Var != null) {
            t04Var.d();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.J != uy4.y) {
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (getScrollEnabled() && (motionEvent.getAction() != 0 || qx4.u(this, motionEvent, true) == null)) {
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
                    this.K = true;
                    this.h0 = false;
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

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        OverScroller overScroller;
        int i5 = this.x;
        if (i5 != Integer.MIN_VALUE && (overScroller = this.z) != null && i5 != overScroller.getFinalX() && !overScroller.isFinished()) {
            overScroller.startScroll(this.x, overScroller.getFinalY(), 0, 0);
            overScroller.forceFinished(true);
            this.x = Integer.MIN_VALUE;
        }
        View contentView = getContentView();
        if (contentView != null && contentView.getWidth() != 0 && contentView.getHeight() != 0) {
            int scrollX = this.a0;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.b0;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        ht5.b(this);
        dz7 dz7Var = this.E;
        if (dz7Var != null) {
            dz7Var.d(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.getClass();
        if (this.d0 == null) {
            return;
        }
        if (view.getLayoutDirection() == 1) {
            if (getFlingAnimator().isRunning()) {
                getFlingAnimator().end();
            }
            int i9 = i3 - i;
            int scrollX = i9 - (i7 - getScrollX());
            scrollTo(scrollX, getScrollY());
            l(scrollX, i9 - getWidth());
        }
        ht5.a(this);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        OverScroller overScroller;
        x78.c(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = getMeasuredHeight() != size2;
        setMeasuredDimension(size, size2);
        if (!z || (overScroller = this.z) == null) {
            return;
        }
        this.x = overScroller.getCurrX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int iMax;
        OverScroller overScroller = this.z;
        if (overScroller != null && !overScroller.isFinished() && overScroller.getCurrX() != overScroller.getFinalX() && i >= (iMax = Math.max(computeHorizontalScrollRange() - getWidth(), 0))) {
            overScroller.abortAnimation();
            i = iMax;
        }
        if (ak4.c.shouldTriggerResponderTransferOnScrollAndroid() && z && !this.h0) {
            ht5.c(this, eg6.A, 0.0f, 0.0f, false);
            this.h0 = true;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        hx4 hx4Var = this.y;
        Trace.beginSection(xq7.V("ReactHorizontalScrollView.onScrollChanged"));
        try {
            super.onScrollChanged(i, i2, i3, i4);
            this.H = true;
            if (hx4Var.a(i, i2)) {
                if (this.F) {
                    updateClippingRect(null);
                }
                float f = hx4Var.c;
                float f2 = hx4Var.d;
                CopyOnWriteArrayList copyOnWriteArrayList = ht5.a;
                ht5.o(this, getScrollX(), getScrollY());
                ht5.c(this, eg6.A, f, f2, false);
                dz7 dz7Var = this.E;
                if (dz7Var != null) {
                    dz7Var.d(null);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.F) {
            updateClippingRect(null);
        }
        dz7 dz7Var = this.E;
        if (dz7Var != null) {
            dz7Var.d(null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        motionEvent.getClass();
        if (getScrollEnabled()) {
            z75 pointerEvents = getPointerEvents();
            z75.x.getClass();
            if (yk4.e(pointerEvents)) {
                ma6 ma6Var = this.A;
                ma6Var.f(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 && this.K) {
                    ht5.n(this);
                    float f = ma6Var.a;
                    float f2 = ma6Var.b;
                    ht5.c(this, eg6.z, f, f2, false);
                    if (!ak4.c.shouldTriggerResponderTransferOnScrollAndroid()) {
                        hj7.B(this, motionEvent);
                    }
                    this.K = false;
                    h(Math.round(f), Math.round(f2));
                }
                if (actionMasked == 0 && (runnable = this.M) != null) {
                    removeCallbacks(runnable);
                    this.M = null;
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

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i) {
        boolean zPageScroll = super.pageScroll(i);
        if (this.L && zPageScroll) {
            h(0, 0);
        }
        return zPageScroll;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        int iG;
        view.getClass();
        if (view2 != null && !this.L && this.i0 && (iG = g(view2)) != 0) {
            scrollBy(iG, 0);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        view.getClass();
        rect.getClass();
        if (this.i0) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        ht5.n(this);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.a0 = i;
            this.b0 = i2;
        } else {
            this.a0 = -1;
            this.b0 = -1;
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

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().g = f;
        OverScroller overScroller = this.z;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.Q = z;
    }

    public void setEndFillColor(int i) {
        if (i != this.P) {
            this.P = i;
            this.O = new ColorDrawable(i);
        }
    }

    public void setFadingEdgeLengthEnd(int i) {
        this.g0 = i;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i) {
        this.f0 = i;
        invalidate();
    }

    public void setHasChildPressedStateDelay(Boolean bool) {
        this.n0 = bool;
    }

    public void setLastScrollDispatchTime(long j) {
        this.m0 = j;
    }

    public void setMaintainVisibleContentPosition$ReactAndroid(s04 s04Var) {
        if (s04Var != null && this.e0 == null) {
            t04 t04Var = new t04(this, true);
            this.e0 = t04Var;
            t04Var.c();
        } else if (s04Var == null) {
            t04 t04Var2 = this.e0;
            if (t04Var2 != null) {
                t04Var2.d();
            }
            this.e0 = null;
        }
        t04 t04Var3 = this.e0;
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
        this.J = uy4VarE;
        to.E(this, getPointerEvents(), this.J);
        invalidate();
    }

    public final void setOverflowInset(int i, int i2, int i3, int i4) {
        this.D.set(i, i2, i3, i4);
    }

    public void setPagingEnabled(boolean z) {
        this.L = z;
    }

    public void setPointerEvents(z75 z75Var) {
        z75Var.getClass();
        this.c0 = z75Var;
        to.E(this, z75Var, this.J);
    }

    public void setReactScrollViewScrollState(ft5 ft5Var) {
        ft5Var.getClass();
        this.G = ft5Var;
        gr5 gr5Var = ak4.c;
        if (gr5Var.enableViewCulling() || gr5Var.useTraitHiddenOnAndroid()) {
            Point point = ft5Var.d;
            scrollTo(point.x, point.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (ak4.c.disableSubviewClippingAndroid()) {
            return;
        }
        if (z && this.I == null) {
            this.I = new Rect();
        }
        this.F = z;
        updateClippingRect(null);
    }

    public void setScrollEnabled(boolean z) {
        this.j0 = z;
    }

    public void setScrollEventThrottle(int i) {
        this.l0 = i;
    }

    public void setScrollsChildToFocus(boolean z) {
        this.i0 = z;
    }

    public void setSendMomentumEvents(boolean z) {
        this.N = z;
    }

    public void setSnapInterval(int i) {
        this.R = i;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.S = list;
    }

    public void setSnapToAlignment(int i) {
        this.V = i;
    }

    public void setSnapToEnd(boolean z) {
        this.U = z;
    }

    public void setSnapToStart(boolean z) {
        this.T = z;
    }

    public void setStateWrapper(zz6 zz6Var) {
        this.k0 = zz6Var;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        return hasChildPressedStateDelay != null ? hasChildPressedStateDelay.booleanValue() : super.shouldDelayChildPressedState();
    }

    public final void updateClippingRect(Set set) {
        if (this.F) {
            Trace.beginSection(xq7.V("ReactHorizontalScrollView.updateClippingRect"));
            try {
                Rect rect = this.I;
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
