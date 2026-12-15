package com.google.android.material.sidesheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.testranker.android.R;
import defpackage.du3;
import defpackage.ep6;
import defpackage.k24;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SideSheetBehavior<V extends View> extends fu0 implements k24 {
    public un2 a;
    public final m34 b;
    public final ColorStateList c;
    public final am6 d;
    public final f40 e;
    public final float f;
    public final boolean g;
    public int h;
    public qw7 i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public o34 t;
    public int u;
    public final LinkedHashSet v;
    public final c40 w;

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.e = new f40(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new c40(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.I);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = vj8.j(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = am6.g(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1 && view.isLaidOut()) {
                    view.requestLayout();
                }
            }
        }
        am6 am6Var = this.d;
        if (am6Var != null) {
            m34 m34Var = new m34(am6Var);
            this.b = m34Var;
            m34Var.m(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.q(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        nw7.m(view, 262144);
        nw7.j(view, 0);
        nw7.m(view, 1048576);
        nw7.j(view, 0);
        if (this.h != 5) {
            nw7.n(view, p5.m, null, new nx1(5, 3, this));
        }
        if (this.h != 3) {
            nw7.n(view, p5.k, null, new nx1(3, 3, this));
        }
    }

    @Override // defpackage.k24
    public final void a() {
        int i;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        o34 o34Var = this.t;
        if (o34Var == null) {
            return;
        }
        nv nvVar = ((j24) o34Var).f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        ((j24) o34Var).f = null;
        int i2 = 5;
        if (nvVar == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        un2 un2Var = this.a;
        if (un2Var != null && un2Var.C() != 0) {
            i2 = 3;
        }
        j6 j6Var = new j6(8, this);
        WeakReference weakReference = this.q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iQ = this.a.q(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: dp6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.a.b0(marginLayoutParams, ic.c(valueAnimator.getAnimatedFraction(), iQ, 0));
                    view.requestLayout();
                }
            };
        }
        View view2 = ((j24) o34Var).b;
        boolean z = nvVar.d == 0;
        boolean z2 = (Gravity.getAbsoluteGravity(i2, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i = z2 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i = 0;
        }
        float f = scaleX + i;
        Property property = View.TRANSLATION_X;
        if (z2) {
            f = -f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new h22(1));
        objectAnimatorOfFloat.setDuration(ic.c(nvVar.c, ((j24) o34Var).c, ((j24) o34Var).d));
        objectAnimatorOfFloat.addListener(new n34(o34Var, z, i2));
        objectAnimatorOfFloat.addListener(j6Var);
        objectAnimatorOfFloat.start();
    }

    @Override // defpackage.k24
    public final void b(nv nvVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        o34 o34Var = this.t;
        if (o34Var == null) {
            return;
        }
        un2 un2Var = this.a;
        int i = (un2Var == null || un2Var.C() == 0) ? 5 : 3;
        if (((j24) o34Var).f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        nv nvVar2 = ((j24) o34Var).f;
        ((j24) o34Var).f = nvVar;
        if (nvVar2 != null) {
            o34Var.a(nvVar.c, nvVar.d == 0, i);
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.p.get();
        WeakReference weakReference2 = this.q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.a.b0(marginLayoutParams, (int) ((view.getScaleX() * this.l) + this.o));
        view2.requestLayout();
    }

    @Override // defpackage.k24
    public final void c(nv nvVar) {
        o34 o34Var = this.t;
        if (o34Var == null) {
            return;
        }
        ((j24) o34Var).f = nvVar;
    }

    @Override // defpackage.k24
    public final void d() {
        o34 o34Var = this.t;
        if (o34Var == null) {
            return;
        }
        View view = ((j24) o34Var).b;
        if (((j24) o34Var).f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        nv nvVar = ((j24) o34Var).f;
        ((j24) o34Var).f = null;
        if (nvVar == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(((j24) o34Var).e);
        animatorSet.start();
    }

    public final void g(iu0 iu0Var) {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    public final void j() {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        qw7 qw7Var;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && nw7.g(view) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (qw7Var = this.i) == null || !qw7Var.q(motionEvent)) ? false : true;
    }

    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int iA;
        int i2;
        View viewFindViewById;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.p;
        m34 m34Var = this.b;
        if (weakReference == null) {
            this.p = new WeakReference(view);
            this.t = new o34(view);
            if (m34Var != null) {
                view.setBackground(m34Var);
                float elevation = this.f;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                m34Var.p(elevation);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    WeakHashMap weakHashMap = nw7.a;
                    view.setBackgroundTintList(colorStateList);
                }
            }
            int i3 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i3) {
                view.setVisibility(i3);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (nw7.g(view) == null) {
                nw7.q(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i4 = Gravity.getAbsoluteGravity(((iu0) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        un2 un2Var = this.a;
        if (un2Var == null || un2Var.C() != i4) {
            iu0 iu0Var = null;
            am6 am6Var = this.d;
            if (i4 == 0) {
                this.a = new iq3(this, 1);
                if (am6Var != null) {
                    WeakReference weakReference2 = this.p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof iu0)) {
                        iu0Var = (iu0) view3.getLayoutParams();
                    }
                    if (iu0Var == null || ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin <= 0) {
                        zl6 zl6VarJ = am6Var.j();
                        zl6VarJ.f = new b1(0.0f);
                        zl6VarJ.g = new b1(0.0f);
                        am6 am6VarA = zl6VarJ.a();
                        if (m34Var != null) {
                            m34Var.setShapeAppearanceModel(am6VarA);
                        }
                    }
                }
            } else {
                if (i4 != 1) {
                    p70.s(bv0.g("Invalid sheet edge position value: ", i4, ". Must be 0 or 1."));
                    return false;
                }
                this.a = new iq3(this, 0);
                if (am6Var != null) {
                    WeakReference weakReference3 = this.p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof iu0)) {
                        iu0Var = (iu0) view2.getLayoutParams();
                    }
                    if (iu0Var == null || ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin <= 0) {
                        zl6 zl6VarJ2 = am6Var.j();
                        zl6VarJ2.e = new b1(0.0f);
                        zl6VarJ2.h = new b1(0.0f);
                        am6 am6VarA2 = zl6VarJ2.a();
                        if (m34Var != null) {
                            m34Var.setShapeAppearanceModel(am6VarA2);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new qw7(coordinatorLayout.getContext(), coordinatorLayout, this.w);
        }
        int iA2 = this.a.A(view);
        coordinatorLayout.q(view, i);
        this.m = coordinatorLayout.getWidth();
        this.n = this.a.B(coordinatorLayout);
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.o = marginLayoutParams != null ? this.a.e(marginLayoutParams) : 0;
        int i5 = this.h;
        if (i5 == 1 || i5 == 2) {
            iA = iA2 - this.a.A(view);
        } else if (i5 == 3) {
            iA = 0;
        } else {
            if (i5 != 5) {
                du3.b(this.h, "Unexpected value: ");
                return false;
            }
            iA = this.a.v();
        }
        WeakHashMap weakHashMap2 = nw7.a;
        view.offsetLeftAndRight(iA);
        if (this.q == null && (i2 = this.r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.q = new WeakReference(viewFindViewById);
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                q80.b();
                return false;
            }
        }
        return true;
    }

    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    public final void r(View view, Parcelable parcelable) {
        int i = ((ep6) parcelable).z;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new ep6(this);
    }

    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.j && y()) {
            float fAbs = Math.abs(this.u - motionEvent.getX());
            qw7 qw7Var = this.i;
            if (fAbs > qw7Var.b) {
                qw7Var.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void w(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(bv0.j(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            x(i);
            return;
        }
        View view = (View) this.p.get();
        po poVar = new po(i, 8, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(poVar);
        } else {
            poVar.run();
        }
    }

    public final void x(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.v.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        A();
    }

    public final boolean y() {
        if (this.i != null) {
            return this.g || this.h == 1;
        }
        return false;
    }

    public final void z(int i, View view, boolean z) {
        int iU;
        if (i == 3) {
            iU = this.a.u();
        } else {
            if (i != 5) {
                p70.s(pa3.g(i, "Invalid state to get outer edge offset: "));
                return;
            }
            iU = this.a.v();
        }
        qw7 qw7Var = this.i;
        if (qw7Var == null || (!z ? qw7Var.r(view, iU, view.getTop()) : qw7Var.p(iU, view.getTop()))) {
            x(i);
        } else {
            x(2);
            this.e.b(i);
        }
    }

    public SideSheetBehavior() {
        this.e = new f40(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new c40(this, 1);
    }
}
