package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.cr0;
import defpackage.d68;
import defpackage.to;
import defpackage.z0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AppBarLayout$BaseBehavior<T extends oe> extends ay7 {
    public cr0 c;
    public OverScroller d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public VelocityTracker i;
    public int j;
    public int k;
    public ValueAnimator l;
    public le m;
    public WeakReference n;

    public AppBarLayout$BaseBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.f = -1;
        this.h = -1;
    }

    public static View A(CoordinatorLayout coordinatorLayout) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if ((childAt instanceof bm4) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b */
    public static void H(CoordinatorLayout coordinatorLayout, oe oeVar, int i, int i2, boolean z) {
        View childAt;
        boolean zH;
        int iAbs = Math.abs(i);
        int childCount = oeVar.getChildCount();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                childAt = null;
                break;
            }
            childAt = oeVar.getChildAt(i4);
            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                break;
            } else {
                i4++;
            }
        }
        if (childAt != null) {
            int i5 = ((me) childAt.getLayoutParams()).a;
            if ((i5 & 1) != 0) {
                int minimumHeight = childAt.getMinimumHeight();
                zH = true;
                if (i2 <= 0 || (i5 & 12) == 0 ? (i5 & 2) == 0 || (-i) < (childAt.getBottom() - minimumHeight) - oeVar.getTopInset() : (-i) < (childAt.getBottom() - minimumHeight) - oeVar.getTopInset()) {
                    zH = false;
                }
            } else {
                zH = false;
            }
        } else {
            zH = false;
        }
        if (oeVar.I) {
            zH = oeVar.h(A(coordinatorLayout));
        }
        boolean zG = oeVar.g(zH);
        if (!z) {
            if (!zG) {
                return;
            }
            ArrayList arrayList = (ArrayList) ((np6) coordinatorLayout.y.y).get(oeVar);
            List arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
            if (arrayList2 == null) {
                arrayList2 = Collections.EMPTY_LIST;
            }
            int size = arrayList2.size();
            while (true) {
                if (i3 >= size) {
                    return;
                }
                fu0 fu0Var = ((iu0) ((View) arrayList2.get(i3)).getLayoutParams()).a;
                if (fu0Var instanceof AppBarLayout$ScrollingViewBehavior) {
                    if (((AppBarLayout$ScrollingViewBehavior) fu0Var).f != 0) {
                        break;
                    } else {
                        return;
                    }
                }
                i3++;
            }
        }
        if (oeVar.getBackground() != null) {
            oeVar.getBackground().jumpToCurrentState();
        }
        if (oeVar.getForeground() != null) {
            oeVar.getForeground().jumpToCurrentState();
        }
        if (oeVar.getStateListAnimator() != null) {
            oeVar.getStateListAnimator().jumpToCurrentState();
        }
    }

    public static View y(AppBarLayout$BaseBehavior appBarLayout$BaseBehavior, CoordinatorLayout coordinatorLayout) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (((iu0) childAt.getLayoutParams()).a instanceof AppBarLayout$ScrollingViewBehavior) {
                return childAt;
            }
        }
        return null;
    }

    public final int B() {
        return w() + this.j;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002b */
    @Override // 
    /* JADX INFO: renamed from: C, reason: from bridge method before code generation */
    public void o(CoordinatorLayout coordinatorLayout, oe oeVar, View view, int i, int i2, int[] iArr, int i3) {
        oe oeVar2;
        int i4;
        int downNestedPreScrollRange;
        if (i2 == 0) {
            oeVar2 = oeVar;
        } else {
            if (i2 < 0) {
                i4 = -oeVar.getTotalScrollRange();
                downNestedPreScrollRange = oeVar.getDownNestedPreScrollRange() + i4;
            } else {
                i4 = -oeVar.getUpNestedPreScrollRange();
                downNestedPreScrollRange = 0;
            }
            int i5 = i4;
            int i6 = downNestedPreScrollRange;
            if (i5 != i6) {
                oeVar2 = oeVar;
                iArr[1] = E(coordinatorLayout, oeVar2, B() - i2, i5, i6);
            } else {
                oeVar2 = oeVar;
            }
        }
        if (oeVar2.I) {
            oeVar2.g(oeVar2.h(view));
        }
    }

    public final le D(Parcelable parcelable, oe oeVar) {
        int iW = w();
        int childCount = oeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oeVar.getChildAt(i);
            int bottom = childAt.getBottom() + iW;
            if (childAt.getTop() + iW <= 0 && bottom >= 0) {
                if (parcelable == null) {
                    parcelable = z0.y;
                }
                le leVar = new le(parcelable);
                boolean z = iW == 0;
                leVar.A = z;
                leVar.z = !z && (-iW) >= oeVar.getTotalScrollRange();
                leVar.B = i;
                leVar.D = bottom == oeVar.getTopInset() + childAt.getMinimumHeight();
                leVar.C = bottom / childAt.getHeight();
                return leVar;
            }
        }
        return null;
    }

    public final int E(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        int top;
        boolean zB;
        ArrayList arrayList;
        int topInset;
        oe oeVar = (oe) view;
        int iB = B();
        int i4 = 0;
        if (i2 == 0 || iB < i2 || iB > i3) {
            this.j = 0;
        } else {
            int iC = to.c(i, i2, i3);
            if (iB != iC) {
                if (!oeVar.B) {
                    top = iC;
                    break;
                }
                int iAbs = Math.abs(iC);
                int childCount = oeVar.getChildCount();
                int i5 = 0;
                while (true) {
                    if (i5 < childCount) {
                        View childAt = oeVar.getChildAt(i5);
                        me meVar = (me) childAt.getLayoutParams();
                        Interpolator interpolator = meVar.c;
                        if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                            i5++;
                        } else if (interpolator != null) {
                            int i6 = meVar.a;
                            if ((i6 & 1) != 0) {
                                topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) meVar).topMargin + ((LinearLayout.LayoutParams) meVar).bottomMargin;
                                if ((i6 & 2) != 0) {
                                    topInset -= childAt.getMinimumHeight();
                                }
                            } else {
                                topInset = 0;
                            }
                            if (childAt.getFitsSystemWindows()) {
                                topInset -= oeVar.getTopInset();
                            }
                            if (topInset > 0) {
                                float f = topInset;
                                top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f) * f)) * Integer.signum(iC);
                                break;
                            }
                        }
                    }
                    top = iC;
                    break;
                }
                by7 by7Var = ((ay7) this).a;
                if (by7Var != null) {
                    zB = by7Var.b(top);
                } else {
                    ((ay7) this).b = top;
                    zB = false;
                }
                int i7 = iB - iC;
                this.j = iC - top;
                int i8 = 1;
                if (zB) {
                    int i9 = 0;
                    while (i9 < oeVar.getChildCount()) {
                        me meVar2 = (me) oeVar.getChildAt(i9).getLayoutParams();
                        d68 d68Var = meVar2.b;
                        if (d68Var != null && (meVar2.a & i8) != 0) {
                            View childAt2 = oeVar.getChildAt(i9);
                            float fW = w();
                            Rect rect = (Rect) d68Var.z;
                            Rect rect2 = (Rect) d68Var.y;
                            childAt2.getDrawingRect(rect2);
                            oeVar.offsetDescendantRectToMyCoords(childAt2, rect2);
                            rect2.offset(0, -oeVar.getTopInset());
                            float fAbs = rect2.top - Math.abs(fW);
                            if (fAbs <= 0.0f) {
                                float fAbs2 = Math.abs(fAbs / rect2.height());
                                if (fAbs2 < 0.0f) {
                                    fAbs2 = 0.0f;
                                } else if (fAbs2 > 1.0f) {
                                    fAbs2 = 1.0f;
                                }
                                float f2 = 1.0f - fAbs2;
                                float fHeight = (-fAbs) - ((rect2.height() * 0.3f) * (1.0f - (f2 * f2)));
                                childAt2.setTranslationY(fHeight);
                                childAt2.getDrawingRect(rect);
                                rect.offset(0, (int) (-fHeight));
                                if (fHeight >= rect.height()) {
                                    childAt2.setAlpha(0.0f);
                                } else {
                                    childAt2.setAlpha(1.0f);
                                }
                                childAt2.setClipBounds(rect);
                            } else {
                                childAt2.setClipBounds(null);
                                childAt2.setTranslationY(0.0f);
                                childAt2.setAlpha(1.0f);
                            }
                        }
                        i9++;
                        i8 = 1;
                    }
                }
                if (!zB && oeVar.B && (arrayList = (ArrayList) ((np6) coordinatorLayout.y.y).get(oeVar)) != null && !arrayList.isEmpty()) {
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        View view2 = (View) arrayList.get(i10);
                        fu0 fu0Var = ((iu0) view2.getLayoutParams()).a;
                        if (fu0Var != null) {
                            fu0Var.h(coordinatorLayout, view2, oeVar);
                        }
                    }
                }
                oeVar.e(w());
                H(coordinatorLayout, oeVar, iC, iC < iB ? -1 : 1, false);
                i4 = i7;
            }
        }
        if (nw7.f(coordinatorLayout) != null) {
            return i4;
        }
        nw7.p(coordinatorLayout, new ke(oeVar, coordinatorLayout, this));
        return i4;
    }

    public final void F(CoordinatorLayout coordinatorLayout, View view, int i) {
        E(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public final void G(CoordinatorLayout coordinatorLayout, oe oeVar) {
        int paddingTop = oeVar.getPaddingTop() + oeVar.getTopInset();
        int iB = B() - paddingTop;
        int childCount = oeVar.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                i = -1;
                break;
            }
            View childAt = oeVar.getChildAt(i);
            int top = childAt.getTop();
            int bottom = childAt.getBottom();
            me meVar = (me) childAt.getLayoutParams();
            if ((meVar.a & 32) == 32) {
                top -= ((LinearLayout.LayoutParams) meVar).topMargin;
                bottom += ((LinearLayout.LayoutParams) meVar).bottomMargin;
            }
            int i2 = -iB;
            if (top <= i2 && bottom >= i2) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            View childAt2 = oeVar.getChildAt(i);
            me meVar2 = (me) childAt2.getLayoutParams();
            int i3 = meVar2.a;
            if ((i3 & 17) == 17) {
                int topInset = -childAt2.getTop();
                int minimumHeight = -childAt2.getBottom();
                if (i == 0 && oeVar.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                    topInset -= oeVar.getTopInset();
                }
                if ((i3 & 2) == 2) {
                    minimumHeight += childAt2.getMinimumHeight();
                } else if ((i3 & 5) == 5) {
                    int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                    if (iB < minimumHeight2) {
                        topInset = minimumHeight2;
                    } else {
                        minimumHeight = minimumHeight2;
                    }
                }
                if ((i3 & 32) == 32) {
                    topInset += ((LinearLayout.LayoutParams) meVar2).topMargin;
                    minimumHeight -= ((LinearLayout.LayoutParams) meVar2).bottomMargin;
                }
                if (iB < (minimumHeight + topInset) / 2) {
                    topInset = minimumHeight;
                }
                z(coordinatorLayout, oeVar, to.c(topInset + paddingTop, -oeVar.getTotalScrollRange(), 0));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048 */
    /* JADX WARN: Code duplicated, block: B:35:0x007c */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2 */
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y;
        boolean z;
        OverScroller overScroller;
        View view2;
        int iFindPointerIndex;
        if (this.h < 0) {
            this.h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.e) {
            int i = this.f;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y2 - this.g) > this.h) {
                    this.g = y2;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f = -1;
                    int x = (int) motionEvent.getX();
                    y = (int) motionEvent.getY();
                    WeakReference weakReference = this.n;
                    if (weakReference == null) {
                    }
                    this.e = z;
                    if (z) {
                        this.g = y;
                        this.f = motionEvent.getPointerId(0);
                        if (this.i == null) {
                            this.i = VelocityTracker.obtain();
                        }
                        overScroller = this.d;
                        if (overScroller != null) {
                            this.d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.i;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f = -1;
                int x2 = (int) motionEvent.getX();
                y = (int) motionEvent.getY();
                WeakReference weakReference2 = this.n;
                z = !(weakReference2 == null && ((view2 = (View) weakReference2.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.o(view, x2, y);
                this.e = z;
                if (z) {
                    this.g = y;
                    this.f = motionEvent.getPointerId(0);
                    if (this.i == null) {
                        this.i = VelocityTracker.obtain();
                    }
                    overScroller = this.d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.i;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        int iRound;
        oe oeVar = (oe) view;
        super.l(coordinatorLayout, oeVar, i);
        int pendingAction = oeVar.getPendingAction();
        le leVar = this.m;
        if (leVar == null || (pendingAction & 8) != 0) {
            if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i2 = -oeVar.getUpNestedPreScrollRange();
                    if (z) {
                        z(coordinatorLayout, oeVar, i2);
                    } else {
                        F(coordinatorLayout, oeVar, i2);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        z(coordinatorLayout, oeVar, 0);
                    } else {
                        F(coordinatorLayout, oeVar, 0);
                    }
                }
            }
        } else if (leVar.z) {
            F(coordinatorLayout, oeVar, -oeVar.getTotalScrollRange());
        } else if (leVar.A) {
            F(coordinatorLayout, oeVar, 0);
        } else {
            View childAt = oeVar.getChildAt(leVar.B);
            int i3 = -childAt.getBottom();
            if (this.m.D) {
                iRound = oeVar.getTopInset() + childAt.getMinimumHeight() + i3;
            } else {
                iRound = Math.round(childAt.getHeight() * this.m.C) + i3;
            }
            F(coordinatorLayout, oeVar, iRound);
        }
        oeVar.C = 0;
        this.m = null;
        int iC = to.c(w(), -oeVar.getTotalScrollRange(), 0);
        by7 by7Var = ((ay7) this).a;
        if (by7Var != null) {
            by7Var.b(iC);
        } else {
            ((ay7) this).b = iC;
        }
        H(coordinatorLayout, oeVar, w(), 0, true);
        oeVar.e(w());
        if (nw7.f(coordinatorLayout) != null) {
            return true;
        }
        nw7.p(coordinatorLayout, new ke(oeVar, coordinatorLayout, this));
        return true;
    }

    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        oe oeVar = (oe) view;
        if (((ViewGroup.MarginLayoutParams) ((iu0) oeVar.getLayoutParams())).height != -2) {
            return false;
        }
        coordinatorLayout.r(i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), oeVar);
        return true;
    }

    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        AppBarLayout$BaseBehavior<T> appBarLayout$BaseBehavior;
        CoordinatorLayout coordinatorLayout2;
        oe oeVar = (oe) view;
        if (i3 < 0) {
            appBarLayout$BaseBehavior = this;
            coordinatorLayout2 = coordinatorLayout;
            iArr[1] = appBarLayout$BaseBehavior.E(coordinatorLayout2, oeVar, B() - i3, -oeVar.getDownNestedScrollRange(), 0);
        } else {
            appBarLayout$BaseBehavior = this;
            coordinatorLayout2 = coordinatorLayout;
        }
        if (i3 == 0 && nw7.f(coordinatorLayout2) == null) {
            nw7.p(coordinatorLayout2, new ke(oeVar, coordinatorLayout2, appBarLayout$BaseBehavior));
        }
    }

    public final void r(View view, Parcelable parcelable) {
        if (parcelable instanceof le) {
            this.m = (le) parcelable;
        } else {
            this.m = null;
        }
    }

    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        le leVarD = D(absSavedState, (oe) view);
        return leVarD == null ? absSavedState : leVarD;
    }

    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        ValueAnimator valueAnimator;
        oe oeVar = (oe) view;
        boolean z = (i & 2) != 0 && (oeVar.I || oeVar.H || (oeVar.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= oeVar.getHeight()));
        if (z && (valueAnimator = this.l) != null) {
            valueAnimator.cancel();
        }
        this.n = null;
        this.k = i2;
        return z;
    }

    public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        oe oeVar = (oe) view;
        if (this.k == 0 || i == 1) {
            G(coordinatorLayout, oeVar);
            if (oeVar.I) {
                oeVar.g(oeVar.h(view2));
            }
        }
        this.n = new WeakReference(view2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa */
    /* JADX WARN: Code duplicated, block: B:45:0x0101 */
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        AppBarLayout$BaseBehavior<T> appBarLayout$BaseBehavior = this;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(appBarLayout$BaseBehavior.f);
                if (iFindPointerIndex != -1) {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i = appBarLayout$BaseBehavior.g - y;
                    appBarLayout$BaseBehavior.g = y;
                    oe oeVar = (oe) view;
                    appBarLayout$BaseBehavior.E(coordinatorLayout, view, appBarLayout$BaseBehavior.B() - i, oeVar.getTopInset() + (-oeVar.getDownNestedScrollRange()), 0);
                }
                return false;
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i2 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    appBarLayout$BaseBehavior.f = motionEvent.getPointerId(i2);
                    appBarLayout$BaseBehavior.g = (int) (motionEvent.getY(i2) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = appBarLayout$BaseBehavior.i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (!appBarLayout$BaseBehavior.e || z) {
                return true;
            }
            return false;
        }
        VelocityTracker velocityTracker3 = appBarLayout$BaseBehavior.i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            appBarLayout$BaseBehavior.i.computeCurrentVelocity(1000);
            float yVelocity = appBarLayout$BaseBehavior.i.getYVelocity(appBarLayout$BaseBehavior.f);
            oe oeVar2 = (oe) view;
            int i3 = -oeVar2.getTotalScrollRange();
            Runnable runnable = appBarLayout$BaseBehavior.c;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                appBarLayout$BaseBehavior.c = null;
            }
            if (appBarLayout$BaseBehavior.d == null) {
                appBarLayout$BaseBehavior.d = new OverScroller(view.getContext());
            }
            appBarLayout$BaseBehavior.d.fling(0, appBarLayout$BaseBehavior.w(), 0, Math.round(yVelocity), 0, 0, i3, 0);
            if (appBarLayout$BaseBehavior.d.computeScrollOffset()) {
                cr0 cr0Var = new cr0(1, this, coordinatorLayout, view, false);
                appBarLayout$BaseBehavior = this;
                appBarLayout$BaseBehavior.c = cr0Var;
                view.postOnAnimation(cr0Var);
            } else {
                appBarLayout$BaseBehavior.G(coordinatorLayout, oeVar2);
                if (oeVar2.I) {
                    oeVar2.g(oeVar2.h(A(coordinatorLayout)));
                }
            }
            z = true;
        }
        appBarLayout$BaseBehavior.e = false;
        appBarLayout$BaseBehavior.f = -1;
        velocityTracker = appBarLayout$BaseBehavior.i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            appBarLayout$BaseBehavior.i = null;
        }
        velocityTracker2 = appBarLayout$BaseBehavior.i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (appBarLayout$BaseBehavior.e) {
        }
        return true;
        z = false;
        appBarLayout$BaseBehavior.e = false;
        appBarLayout$BaseBehavior.f = -1;
        velocityTracker = appBarLayout$BaseBehavior.i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            appBarLayout$BaseBehavior.i = null;
        }
        velocityTracker2 = appBarLayout$BaseBehavior.i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (appBarLayout$BaseBehavior.e) {
        }
        return true;
    }

    public final void z(CoordinatorLayout coordinatorLayout, oe oeVar, int i) {
        int iAbs = Math.abs(B() - i);
        float fAbs = Math.abs(0.0f);
        int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / oeVar.getHeight()) + 1.0f) * 150.0f);
        int iB = B();
        ValueAnimator valueAnimator = this.l;
        if (iB == i) {
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.l.cancel();
            return;
        }
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.l = valueAnimator2;
            valueAnimator2.setInterpolator(ic.e);
            this.l.addUpdateListener(new je(oeVar, coordinatorLayout, this));
        } else {
            valueAnimator.cancel();
        }
        this.l.setDuration(Math.min(iRound, 600));
        this.l.setIntValues(iB, i);
        this.l.start();
    }

    public AppBarLayout$BaseBehavior() {
        this.f = -1;
        this.h = -1;
    }
}
