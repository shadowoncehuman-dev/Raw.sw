package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.search.SearchBar$ScrollingViewBehavior;
import defpackage.to;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AppBarLayout$ScrollingViewBehavior extends ay7 {
    public final Rect c;
    public final Rect d;
    public int e;
    public final int f;

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.G);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static oe y(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = (View) list.get(i);
            if (view instanceof oe) {
                return (oe) view;
            }
        }
        return null;
    }

    public final boolean f(View view, View view2) {
        return view2 instanceof oe;
    }

    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        fu0 fu0Var = ((iu0) view2.getLayoutParams()).a;
        if (fu0Var instanceof AppBarLayout$BaseBehavior) {
            int bottom = (((view2.getBottom() - view.getTop()) + ((AppBarLayout$BaseBehavior) fu0Var).j) + this.e) - z(view2);
            WeakHashMap weakHashMap = nw7.a;
            view.offsetTopAndBottom(bottom);
        }
        if (!(view2 instanceof oe)) {
            return false;
        }
        oe oeVar = (oe) view2;
        if (!oeVar.I) {
            return false;
        }
        oeVar.g(oeVar.h(view));
        return false;
    }

    public final void i(CoordinatorLayout coordinatorLayout, View view) {
        if (view instanceof oe) {
            nw7.p(coordinatorLayout, null);
        }
    }

    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        oe oeVarY;
        h48 lastWindowInsets;
        int i4 = view.getLayoutParams().height;
        if ((i4 != -1 && i4 != -2) || (oeVarY = y(coordinatorLayout.j(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (oeVarY.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.a() + lastWindowInsets.d();
        }
        int totalScrollRange = oeVarY.getTotalScrollRange() + size;
        int measuredHeight = oeVarY.getMeasuredHeight();
        if (this instanceof SearchBar$ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.r(i, i2, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i4 == -1 ? 1073741824 : Integer.MIN_VALUE), view);
        return true;
    }

    public final boolean q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
        oe oeVarY = y(coordinatorLayout.j(view));
        if (oeVarY != null) {
            Rect rect2 = new Rect(rect);
            rect2.offset(view.getLeft(), view.getTop());
            int width = coordinatorLayout.getWidth();
            int height = coordinatorLayout.getHeight();
            Rect rect3 = this.c;
            rect3.set(0, 0, width, height);
            if (!rect3.contains(rect2)) {
                oeVarY.f(false, !z, true);
                return true;
            }
        }
        return false;
    }

    public final void x(CoordinatorLayout coordinatorLayout, View view, int i) {
        oe oeVarY = y(coordinatorLayout.j(view));
        if (oeVarY == null) {
            coordinatorLayout.q(view, i);
            this.e = 0;
            return;
        }
        iu0 iu0Var = (iu0) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin;
        int bottom = oeVarY.getBottom() + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin;
        int bottom2 = ((oeVarY.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin;
        Rect rect = this.c;
        rect.set(paddingLeft, bottom, width, bottom2);
        h48 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left = lastWindowInsets.b() + rect.left;
            rect.right -= lastWindowInsets.c();
        }
        int i2 = iu0Var.c;
        if (i2 == 0) {
            i2 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.d;
        Gravity.apply(i2, measuredWidth, measuredHeight, rect, rect2, i);
        int iZ = z(oeVarY);
        view.layout(rect2.left, rect2.top - iZ, rect2.right, rect2.bottom - iZ);
        this.e = rect2.top - oeVarY.getBottom();
    }

    public final int z(View view) {
        int i;
        int i2 = this.f;
        if (i2 == 0) {
            return 0;
        }
        float f = 0.0f;
        if (view instanceof oe) {
            oe oeVar = (oe) view;
            int totalScrollRange = oeVar.getTotalScrollRange();
            int downNestedPreScrollRange = oeVar.getDownNestedPreScrollRange();
            fu0 fu0Var = ((iu0) oeVar.getLayoutParams()).a;
            int iB = fu0Var instanceof AppBarLayout$BaseBehavior ? ((AppBarLayout$BaseBehavior) fu0Var).B() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iB > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = (iB / i) + 1.0f;
            }
        }
        return to.c((int) (f * i2), 0, i2);
    }

    public AppBarLayout$ScrollingViewBehavior() {
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
    }
}
