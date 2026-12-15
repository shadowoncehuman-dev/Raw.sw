package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.testranker.android.R;
import defpackage.e74;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class HideViewOnScrollBehavior<V extends View> extends fu0 {
    public e74 a;
    public AccessibilityManager b;
    public is2 c;
    public int e;
    public int f;
    public TimeInterpolator g;
    public TimeInterpolator h;
    public ViewPropertyAnimator k;
    public final LinkedHashSet d = new LinkedHashSet();
    public int i = 0;
    public int j = 2;

    public HideViewOnScrollBehavior() {
    }

    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (this.b == null) {
            this.b = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.b;
        if (accessibilityManager != null && this.c == null) {
            is2 is2Var = new is2(this, view, 1);
            this.c = is2Var;
            accessibilityManager.addTouchExplorationStateChangeListener(is2Var);
            view.addOnAttachStateChangeListener(new qd0(4, this));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i2 = ((iu0) view.getLayoutParams()).c;
        if (i2 == 80 || i2 == 81) {
            w(1);
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(i2, i);
            w((absoluteGravity == 3 || absoluteGravity == 19) ? 2 : 0);
        }
        this.i = this.a.o(view, marginLayoutParams);
        this.e = hm5.c0(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f = hm5.c0(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.g = hm5.d0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, ic.d);
        this.h = hm5.d0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, ic.c);
        return false;
    }

    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        if (i <= 0) {
            if (i < 0) {
                x(view);
                return;
            }
            return;
        }
        if (this.j == 1) {
            return;
        }
        AccessibilityManager accessibilityManager = this.b;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            ViewPropertyAnimator viewPropertyAnimator = this.k;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.j = 1;
            Iterator it = this.d.iterator();
            if (it.hasNext()) {
                throw pa3.f(it);
            }
            this.k = this.a.s(view, this.i).setInterpolator(this.h).setDuration(this.f).setListener(new j6(5, this));
        }
    }

    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public final void w(int i) {
        e74 e74Var = this.a;
        if (e74Var == null || e74Var.r() != i) {
            if (i == 0) {
                this.a = new js2(2);
                return;
            }
            if (i == 1) {
                this.a = new js2(0);
            } else if (i == 2) {
                this.a = new js2(1);
            } else {
                p70.s(bv0.g("Invalid view edge position value: ", i, ". Must be 0, 1 or 2."));
            }
        }
    }

    public final void x(View view) {
        if (this.j == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.j = 2;
        Iterator it = this.d.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        this.a.getClass();
        this.k = this.a.s(view, 0).setInterpolator(this.g).setDuration(this.e).setListener(new j6(5, this));
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
