package com.google.android.material.bottomsheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.testranker.android.R;
import defpackage.d40;
import defpackage.e40;
import defpackage.f5;
import defpackage.k24;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class BottomSheetBehavior<V extends View> extends fu0 implements k24 {
    public boolean A;
    public final f40 B;
    public final ValueAnimator C;
    public int D;
    public int E;
    public int F;
    public float G;
    public int H;
    public final float I;
    public boolean J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public int O;
    public qw7 P;
    public boolean Q;
    public int R;
    public boolean S;
    public final float T;
    public int U;
    public int V;
    public int W;
    public WeakReference X;
    public WeakReference Y;
    public WeakReference Z;
    public final int a;
    public final ArrayList a0;
    public boolean b;
    public final ArrayList b0;
    public final float c;
    public VelocityTracker c0;
    public final int d;
    public p24 d0;
    public final boolean e;
    public int e0;
    public int f;
    public int f0;
    public boolean g;
    public WeakReference g0;
    public int h;
    public boolean h0;
    public final int i;
    public HashMap i0;
    public final m34 j;
    public final SparseIntArray j0;
    public final ColorStateList k;
    public final SparseIntArray k0;
    public final int l;
    public final SparseIntArray l0;
    public int m;
    public final c40 m0;
    public int n;
    public boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public int w;
    public int x;
    public final boolean y;
    public final am6 z;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        this.a = 0;
        this.b = true;
        this.l = -1;
        this.m = -1;
        this.B = new f40(this);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = true;
        this.O = 4;
        this.T = 0.1f;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.f0 = -1;
        this.j0 = new SparseIntArray();
        this.k0 = new SparseIntArray();
        this.l0 = new SparseIntArray();
        this.m0 = new c40(this, 0);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.e);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.k = vj8.j(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            this.z = am6.g(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        am6 am6Var = this.z;
        if (am6Var != null) {
            m34 m34Var = new m34(am6Var);
            this.j = m34Var;
            m34Var.m(context);
            ColorStateList colorStateList = this.k;
            if (colorStateList != null) {
                this.j.q(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.j.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z(), 1.0f);
        this.C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.C.addUpdateListener(new a40(0, this));
        this.I = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(11);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            R(typedArrayObtainStyledAttributes.getDimensionPixelSize(11, -1));
        } else {
            R(i);
        }
        Q(typedArrayObtainStyledAttributes.getBoolean(9, false));
        this.o = typedArrayObtainStyledAttributes.getBoolean(15, false);
        O(typedArrayObtainStyledAttributes.getBoolean(7, true));
        this.K = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.L = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.M = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.a = typedArrayObtainStyledAttributes.getInt(12, 0);
        P(typedArrayObtainStyledAttributes.getFloat(8, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(6);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            N(typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0));
        } else {
            N(typedValuePeekValue2.data);
        }
        this.d = typedArrayObtainStyledAttributes.getInt(13, 500);
        this.e = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(20, false);
        this.r = typedArrayObtainStyledAttributes.getBoolean(21, false);
        this.s = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.t = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.u = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.v = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.y = typedArrayObtainStyledAttributes.getBoolean(25, true);
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View D(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewD = D(viewGroup.getChildAt(i));
            if (viewD != null) {
                return viewD;
            }
        }
        return null;
    }

    public static BottomSheetBehavior E(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof iu0)) {
            p70.s("The view is not a child of CoordinatorLayout");
            return null;
        }
        fu0 fu0Var = ((iu0) layoutParams).a;
        if (fu0Var instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) fu0Var;
        }
        p70.s("The view is not associated with BottomSheetBehavior");
        return null;
    }

    public static int F(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final int A() {
        int iMin;
        int i;
        int i2;
        if (this.g) {
            iMin = Math.min(Math.max(this.h, this.W - ((this.V * 9) / 16)), this.U);
            i = this.w;
        } else {
            if (!this.o && !this.p && (i2 = this.n) > 0) {
                return Math.max(this.f, i2 + this.i);
            }
            iMin = this.f;
            i = this.w;
        }
        return iMin + i;
    }

    public final void B(View view, int i) {
        if (view == null) {
            return;
        }
        nw7.m(view, 1048576);
        nw7.j(view, 0);
        nw7.m(view, 524288);
        nw7.j(view, 0);
        nw7.m(view, 262144);
        nw7.j(view, 0);
        SparseIntArray sparseIntArray = this.k0;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 != -1) {
            nw7.m(view, i2);
            nw7.j(view, 0);
            sparseIntArray.delete(i);
        }
        SparseIntArray sparseIntArray2 = this.j0;
        int i3 = sparseIntArray2.get(i, -1);
        if (i3 != -1) {
            nw7.m(view, i3);
            nw7.j(view, 0);
            sparseIntArray2.delete(i);
        }
        SparseIntArray sparseIntArray3 = this.l0;
        int i4 = sparseIntArray3.get(i, -1);
        if (i4 != -1) {
            nw7.m(view, i4);
            nw7.j(view, 0);
            sparseIntArray3.delete(i);
        }
    }

    public final void C(int i) {
        float f;
        float fG;
        View view = (View) this.X.get();
        if (view != null) {
            ArrayList arrayList = this.b0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.H;
            if (i > i2 || i2 == G()) {
                int i3 = this.H;
                f = i3 - i;
                fG = this.W - i3;
            } else {
                int i4 = this.H;
                f = i4 - i;
                fG = i4 - G();
            }
            float f2 = f / fG;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((d40) arrayList.get(i5)).b(view, f2);
            }
        }
    }

    public final int G() {
        if (this.b) {
            return this.E;
        }
        return Math.max(this.D, this.s ? 0 : this.x);
    }

    public final int H(int i) {
        if (i == 3) {
            return G();
        }
        if (i == 4) {
            return this.H;
        }
        if (i == 5) {
            return this.W;
        }
        if (i == 6) {
            return this.F;
        }
        p70.s(pa3.g(i, "Invalid state to get top offset: "));
        return 0;
    }

    public final boolean I() {
        WeakReference weakReference = this.X;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.X.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J(View view) {
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == view) {
                return true;
            }
        }
        return false;
    }

    public final void K(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view.isNestedScrollingEnabled()) {
            this.a0.add(new WeakReference(view));
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                K(viewGroup.getChildAt(i));
            }
        }
    }

    public final void L(d40 d40Var) {
        this.b0.remove(d40Var);
    }

    public final void M(j40 j40Var) {
        WeakReference weakReference;
        if (j40Var != null || (weakReference = this.Y) == null) {
            this.Y = new WeakReference(j40Var);
            X(j40Var, 1);
        } else {
            B((View) weakReference.get(), 1);
            this.Y = null;
        }
    }

    public final void N(int i) {
        if (i < 0) {
            p70.s("offset must be greater than or equal to 0");
        } else {
            this.D = i;
            Y(this.O, true);
        }
    }

    public final void O(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.X != null) {
            y();
        }
        T((this.b && this.O == 6) ? 3 : this.O);
        Y(this.O, true);
        W();
    }

    public final void P(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            p70.s("ratio must be a float value between 0 and 1");
            return;
        }
        this.G = f;
        if (this.X != null) {
            this.F = (int) ((1.0f - f) * this.W);
        }
    }

    public final void Q(boolean z) {
        if (this.J != z) {
            this.J = z;
            if (!z && this.O == 5) {
                S(4);
            }
            W();
        }
    }

    public final void R(int i) {
        boolean z = this.g;
        if (i == -1) {
            if (z) {
                return;
            } else {
                this.g = true;
            }
        } else {
            if (!z && this.f == i) {
                return;
            }
            this.g = false;
            this.f = Math.max(0, i);
        }
        a0();
    }

    public final void S(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(bv0.j(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.J && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.b && H(i) <= this.E) ? 3 : i;
        WeakReference weakReference = this.X;
        if (weakReference == null || weakReference.get() == null) {
            T(i);
            return;
        }
        View view = (View) this.X.get();
        tg tgVar = new tg(this, view, i2);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(tgVar);
        } else {
            tgVar.run();
        }
    }

    public final void T(int i) {
        View view;
        if (this.O == i) {
            return;
        }
        this.O = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.J;
        }
        WeakReference weakReference = this.X;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            Z(true);
        } else if (i == 6 || i == 5 || i == 4) {
            Z(false);
        }
        Y(i, true);
        while (true) {
            ArrayList arrayList = this.b0;
            if (i2 >= arrayList.size()) {
                W();
                return;
            } else {
                ((d40) arrayList.get(i2)).c(view, i);
                i2++;
            }
        }
    }

    public final boolean U(View view, float f) {
        if (this.K) {
            return true;
        }
        if (view.getTop() < this.H) {
            return false;
        }
        return Math.abs(((f * this.T) + ((float) view.getTop())) - ((float) this.H)) / ((float) A()) > 0.5f;
    }

    public final void V(int i, View view, boolean z) {
        int iH = H(i);
        qw7 qw7Var = this.P;
        if (qw7Var == null || (!z ? qw7Var.r(view, view.getLeft(), iH) : qw7Var.p(view.getLeft(), iH))) {
            T(i);
            return;
        }
        T(2);
        Y(i, true);
        this.B.b(i);
    }

    public final void W() {
        WeakReference weakReference = this.X;
        if (weakReference != null) {
            X((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.Y;
        if (weakReference2 != null) {
            X((View) weakReference2.get(), 1);
        }
    }

    public final void X(View view, int i) {
        if (view == null) {
            return;
        }
        B(view, i);
        if (!this.b && this.O != 6) {
            this.j0.put(i, w(view, R.string.bottomsheet_action_expand_halfway, 6));
        }
        if (this.J && this.O != 5) {
            nw7.n(view, p5.m, null, new sw(5, 3, this));
        }
        int i2 = this.O;
        SparseIntArray sparseIntArray = this.l0;
        if (i2 == 3) {
            sparseIntArray.put(i, w(view, R.string.bottomsheet_action_collapse, 4));
            return;
        }
        SparseIntArray sparseIntArray2 = this.k0;
        if (i2 == 4) {
            sparseIntArray2.put(i, w(view, R.string.bottomsheet_action_expand, 3));
        } else {
            if (i2 != 6) {
                return;
            }
            sparseIntArray.put(i, w(view, R.string.bottomsheet_action_collapse, 4));
            sparseIntArray2.put(i, w(view, R.string.bottomsheet_action_expand, 3));
        }
    }

    public final void Y(int i, boolean z) {
        m34 m34Var;
        if (i == 2) {
            return;
        }
        boolean z2 = this.O == 3 && (this.y || I());
        if (this.A == z2 || (m34Var = this.j) == null) {
            return;
        }
        this.A = z2;
        ValueAnimator valueAnimator = this.C;
        if (z && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(m34Var.y.i, z2 ? z() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float fZ = this.A ? z() : 1.0f;
        k34 k34Var = m34Var.y;
        if (k34Var.i != fZ) {
            k34Var.i = fZ;
            m34Var.C = true;
            m34Var.D = true;
            m34Var.invalidateSelf();
        }
    }

    public final void Z(boolean z) {
        WeakReference weakReference = this.X;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.i0 != null) {
                    return;
                } else {
                    this.i0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.X.get() && z) {
                    this.i0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.i0 = null;
        }
    }

    @Override // defpackage.k24
    public final void a() {
        p24 p24Var = this.d0;
        if (p24Var == null) {
            return;
        }
        int i = ((j24) p24Var).d;
        int i2 = ((j24) p24Var).c;
        nv nvVar = ((j24) p24Var).f;
        ((j24) p24Var).f = null;
        if (nvVar != null) {
            float f = nvVar.c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.J) {
                    AnimatorSet animatorSetA = p24Var.a();
                    animatorSetA.setDuration(ic.c(f, i2, i));
                    animatorSetA.start();
                    S(4);
                    return;
                }
                j6 j6Var = new j6(2, this);
                View view = ((j24) p24Var).b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                objectAnimatorOfFloat.setInterpolator(new h22(1));
                objectAnimatorOfFloat.setDuration(ic.c(f, i2, i));
                objectAnimatorOfFloat.addListener(new j6(6, p24Var));
                objectAnimatorOfFloat.addListener(j6Var);
                objectAnimatorOfFloat.start();
                return;
            }
        }
        S(this.J ? 5 : 4);
    }

    public final void a0() {
        View view;
        if (this.X != null) {
            y();
            if (this.O != 4 || (view = (View) this.X.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // defpackage.k24
    public final void b(nv nvVar) {
        p24 p24Var = this.d0;
        if (p24Var == null) {
            return;
        }
        if (((j24) p24Var).f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        nv nvVar2 = ((j24) p24Var).f;
        ((j24) p24Var).f = nvVar;
        if (nvVar2 == null) {
            return;
        }
        p24Var.b(nvVar.c);
    }

    @Override // defpackage.k24
    public final void c(nv nvVar) {
        p24 p24Var = this.d0;
        if (p24Var == null) {
            return;
        }
        ((j24) p24Var).f = nvVar;
    }

    @Override // defpackage.k24
    public final void d() {
        p24 p24Var = this.d0;
        if (p24Var == null) {
            return;
        }
        if (((j24) p24Var).f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        nv nvVar = ((j24) p24Var).f;
        ((j24) p24Var).f = null;
        if (nvVar == null) {
            return;
        }
        AnimatorSet animatorSetA = p24Var.a();
        animatorSetA.setDuration(((j24) p24Var).e);
        animatorSetA.start();
    }

    public final void g(iu0 iu0Var) {
        this.X = null;
        this.P = null;
        this.d0 = null;
    }

    public final void j() {
        this.X = null;
        this.P = null;
        this.d0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x013b */
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        View view2;
        int i;
        qw7 qw7Var;
        if (!view.isShown() || !this.L) {
            this.Q = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = null;
            VelocityTracker velocityTracker = this.c0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.c0 = null;
            }
        }
        if (this.c0 == null) {
            this.c0 = VelocityTracker.obtain();
        }
        this.c0.addMovement(motionEvent);
        ArrayList arrayList = this.a0;
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f0 = (int) motionEvent.getY();
            int x2 = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        view2 = null;
                        break;
                    }
                    view2 = (View) ((WeakReference) it.next()).get();
                    if (view2 != null && coordinatorLayout.o(view2, x2, y)) {
                        break;
                    }
                }
            } else {
                view2 = null;
                break;
            }
            WeakReference weakReference = new WeakReference(view2);
            this.g0 = weakReference;
            if (this.O != 2 && weakReference.get() != null) {
                this.e0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                int i2 = this.f0;
                WeakReference weakReference2 = this.Z;
                View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
                if (view3 == null || !coordinatorLayout.o(view3, x, i2)) {
                    this.h0 = true;
                }
            }
            this.Q = this.e0 == -1 && !coordinatorLayout.o(view, x, this.f0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.h0 = false;
            this.g0 = null;
            this.e0 = -1;
            if (this.Q) {
                this.Q = false;
                return false;
            }
        }
        if (this.Q || (qw7Var = this.P) == null || !qw7Var.q(motionEvent)) {
            if (actionMasked == 2) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((WeakReference) it2.next()).get() != null) {
                        if (!this.Q && this.O != 1) {
                            if (!this.e) {
                                View view4 = arrayList.isEmpty() ? null : (View) ((WeakReference) arrayList.get(0)).get();
                                if (view4 != null && coordinatorLayout.o(view4, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                                    break;
                                }
                                if (this.P == null) {
                                    break;
                                }
                            } else {
                                WeakReference weakReference3 = this.g0;
                                if (weakReference3 != null && weakReference3.get() != null) {
                                    break;
                                }
                                if (this.P == null || (i = this.f0) == -1 || Math.abs(i - motionEvent.getY()) <= this.P.b) {
                                    break;
                                }
                            }
                        } else {
                            break;
                            break;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i2 = 0;
        if (this.X == null) {
            this.h = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.o || this.g) ? false : true;
            if (this.p || this.q || this.r || this.t || this.u || this.v || z) {
                ml6.k(view, new b40(this, z, 0));
            }
            nw7.r(view, new o53(view));
            this.X = new WeakReference(view);
            this.d0 = new p24(view);
            m34 m34Var = this.j;
            if (m34Var != null) {
                view.setBackground(m34Var);
                float elevation = this.I;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                m34Var.p(elevation);
            } else {
                ColorStateList colorStateList = this.k;
                if (colorStateList != null) {
                    view.setBackgroundTintList(colorStateList);
                }
            }
            W();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.P == null) {
            this.P = new qw7(coordinatorLayout.getContext(), coordinatorLayout, this.m0);
        }
        int top = view.getTop();
        coordinatorLayout.q(view, i);
        this.V = coordinatorLayout.getWidth();
        this.W = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.U = height;
        int iMin = this.W;
        int i3 = iMin - height;
        int i4 = this.x;
        if (i3 < i4) {
            int i5 = this.m;
            if (this.s) {
                if (i5 != -1) {
                    iMin = Math.min(iMin, i5);
                }
                this.U = iMin;
            } else {
                int iMin2 = iMin - i4;
                if (i5 != -1) {
                    iMin2 = Math.min(iMin2, i5);
                }
                this.U = iMin2;
            }
        }
        this.E = Math.max(0, this.W - this.U);
        this.F = (int) ((1.0f - this.G) * this.W);
        y();
        int i6 = this.O;
        if (i6 == 3) {
            int iG = G();
            WeakHashMap weakHashMap = nw7.a;
            view.offsetTopAndBottom(iG);
        } else if (i6 == 6) {
            int i7 = this.F;
            WeakHashMap weakHashMap2 = nw7.a;
            view.offsetTopAndBottom(i7);
        } else if (this.J && i6 == 5) {
            int i8 = this.W;
            WeakHashMap weakHashMap3 = nw7.a;
            view.offsetTopAndBottom(i8);
        } else if (i6 == 4) {
            int i9 = this.H;
            WeakHashMap weakHashMap4 = nw7.a;
            view.offsetTopAndBottom(i9);
        } else if (i6 == 1 || i6 == 2) {
            int top2 = top - view.getTop();
            WeakHashMap weakHashMap5 = nw7.a;
            view.offsetTopAndBottom(top2);
        }
        Y(this.O, false);
        ArrayList arrayList = this.a0;
        arrayList.clear();
        if (this.e) {
            K(view);
        } else {
            arrayList.add(new WeakReference(D(view)));
        }
        while (true) {
            ArrayList arrayList2 = this.b0;
            if (i2 >= arrayList2.size()) {
                return true;
            }
            ((d40) arrayList2.get(i2)).a(view);
            i2++;
        }
    }

    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(F(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.l, marginLayoutParams.width), F(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.m, marginLayoutParams.height));
        return true;
    }

    public final boolean n(View view) {
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                if (!J(view) || this.O == 3 || this.N) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        boolean zJ;
        if (i3 != 1 && (zJ = J(view2))) {
            int top = view.getTop();
            int i4 = top - i2;
            boolean z = this.M;
            if (i2 > 0) {
                if (!this.S && !z && zJ && view2.canScrollVertically(1)) {
                    this.N = true;
                    return;
                }
                if (i4 < G()) {
                    int iG = top - G();
                    iArr[1] = iG;
                    WeakHashMap weakHashMap = nw7.a;
                    view.offsetTopAndBottom(-iG);
                    T(3);
                } else {
                    if (!this.L) {
                        return;
                    }
                    iArr[1] = i2;
                    WeakHashMap weakHashMap2 = nw7.a;
                    view.offsetTopAndBottom(-i2);
                    T(1);
                }
            } else if (i2 < 0) {
                boolean zCanScrollVertically = view2.canScrollVertically(-1);
                if (!this.S && !z && zJ && zCanScrollVertically) {
                    this.N = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    int i5 = this.H;
                    if (i4 > i5 && !this.J) {
                        int i6 = top - i5;
                        iArr[1] = i6;
                        WeakHashMap weakHashMap3 = nw7.a;
                        view.offsetTopAndBottom(-i6);
                        T(4);
                    } else {
                        if (!this.L) {
                            return;
                        }
                        iArr[1] = i2;
                        WeakHashMap weakHashMap4 = nw7.a;
                        view.offsetTopAndBottom(-i2);
                        T(1);
                    }
                }
            }
            C(view.getTop());
            this.R = i2;
            this.S = true;
            this.N = false;
        }
    }

    public final void r(View view, Parcelable parcelable) {
        e40 e40Var = (e40) parcelable;
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f = e40Var.A;
            }
            if (i == -1 || (i & 2) == 2) {
                this.b = e40Var.B;
            }
            if (i == -1 || (i & 4) == 4) {
                this.J = e40Var.C;
            }
            if (i == -1 || (i & 8) == 8) {
                this.K = e40Var.D;
            }
        }
        int i2 = e40Var.z;
        if (i2 == 1 || i2 == 2) {
            this.O = 4;
        } else {
            this.O = i2;
        }
    }

    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new e40(this);
    }

    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        this.R = 0;
        this.S = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0051 */
    /* JADX WARN: Code duplicated, block: B:30:0x0056 */
    /* JADX WARN: Code duplicated, block: B:32:0x005e */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 */
    /* JADX WARN: Code duplicated, block: B:37:0x0074 */
    /* JADX WARN: Code duplicated, block: B:40:0x007f */
    /* JADX WARN: Code duplicated, block: B:43:0x008f */
    /* JADX WARN: Code duplicated, block: B:45:0x0093 */
    /* JADX WARN: Code duplicated, block: B:46:0x0095 */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa */
    public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        int top;
        int top2;
        int i2;
        float yVelocity;
        int i3 = 3;
        if (view.getTop() == G()) {
            T(3);
            return;
        }
        if (J(view2) && this.S) {
            if (this.R > 0) {
                if (!this.b && view.getTop() > this.F) {
                    i3 = 6;
                }
            } else if (this.J) {
                VelocityTracker velocityTracker = this.c0;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.c0.getYVelocity(this.e0);
                }
                if (U(view, yVelocity)) {
                    i3 = 5;
                } else if (this.R == 0) {
                    top2 = view.getTop();
                    if (this.b) {
                        i2 = this.F;
                        if (top2 < i2) {
                            if (top2 >= Math.abs(top2 - this.H)) {
                            }
                        } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.H)) {
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top2 - this.E) >= Math.abs(top2 - this.H)) {
                        i3 = 4;
                    }
                } else {
                    if (!this.b) {
                        top = view.getTop();
                        if (Math.abs(top - this.F) < Math.abs(top - this.H)) {
                            i3 = 6;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.R == 0) {
                top2 = view.getTop();
                if (this.b) {
                    i2 = this.F;
                    if (top2 < i2) {
                        if (top2 >= Math.abs(top2 - this.H)) {
                        }
                    } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.H)) {
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.E) >= Math.abs(top2 - this.H)) {
                    i3 = 4;
                }
            } else {
                if (!this.b) {
                    top = view.getTop();
                    if (Math.abs(top - this.F) < Math.abs(top - this.H)) {
                        i3 = 6;
                    }
                }
                i3 = 4;
            }
            V(i3, view, false);
            this.S = false;
        }
    }

    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.O;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        qw7 qw7Var = this.P;
        if (qw7Var != null && (this.L || i == 1)) {
            qw7Var.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = null;
            VelocityTracker velocityTracker = this.c0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.c0 = null;
            }
        }
        if (this.c0 == null) {
            this.c0 = VelocityTracker.obtain();
        }
        this.c0.addMovement(motionEvent);
        if (this.P != null && ((this.L || this.O == 1) && actionMasked == 2 && !this.Q)) {
            float fAbs = Math.abs(this.f0 - motionEvent.getY());
            qw7 qw7Var2 = this.P;
            if (fAbs > qw7Var2.b) {
                qw7Var2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.Q;
    }

    public final int w(View view, int i, int i2) {
        int iA;
        String string = view.getResources().getString(i);
        sw swVar = new sw(i2, 3, this);
        ArrayList arrayListH = nw7.h(view);
        int i3 = 0;
        while (true) {
            if (i3 >= arrayListH.size()) {
                int i4 = 0;
                int i5 = -1;
                while (true) {
                    int[] iArr = nw7.d;
                    if (i4 >= 32 || i5 != -1) {
                        break;
                    }
                    int i6 = iArr[i4];
                    boolean z = true;
                    for (int i7 = 0; i7 < arrayListH.size(); i7++) {
                        z &= ((p5) arrayListH.get(i7)).a() != i6;
                    }
                    if (z) {
                        i5 = i6;
                    }
                    i4++;
                }
                iA = i5;
                break;
            }
            if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((p5) arrayListH.get(i3)).a).getLabel())) {
                iA = ((p5) arrayListH.get(i3)).a();
                break;
            }
            i3++;
        }
        if (iA != -1) {
            p5 p5Var = new p5(null, iA, string, swVar, null);
            f5 f5VarE = nw7.e(view);
            if (f5VarE == null) {
                f5VarE = new f5();
            }
            nw7.p(view, f5VarE);
            nw7.m(view, p5Var.a());
            nw7.h(view).add(p5Var);
            nw7.j(view, 0);
        }
        return iA;
    }

    public final void x(d40 d40Var) {
        ArrayList arrayList = this.b0;
        if (arrayList.contains(d40Var)) {
            return;
        }
        arrayList.add(d40Var);
    }

    public final void y() {
        int iA = A();
        boolean z = this.b;
        int i = this.W;
        if (z) {
            this.H = Math.max(i - iA, this.E);
        } else {
            this.H = i - iA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 */
    public final float z() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        float f;
        float f2 = 0.0f;
        m34 m34Var = this.j;
        if (m34Var != null && (weakReference = this.X) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            View view = (View) this.X.get();
            if (I() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                float[] fArr = m34Var.Z;
                float fA = fArr != null ? fArr[3] : m34Var.y.a.c().e.a(m34Var.g());
                RoundedCorner roundedCornerO = ym.o(rootWindowInsets);
                if (roundedCornerO != null) {
                    float fD = ym.d(roundedCornerO);
                    if (fD <= 0.0f || fA <= 0.0f) {
                        f = 0.0f;
                    } else {
                        f = fD / fA;
                    }
                } else {
                    f = 0.0f;
                }
                float[] fArr2 = m34Var.Z;
                float fA2 = fArr2 != null ? fArr2[0] : m34Var.y.a.c().f.a(m34Var.g());
                RoundedCorner roundedCornerC = ym.C(rootWindowInsets);
                if (roundedCornerC != null) {
                    float fD2 = ym.d(roundedCornerC);
                    if (fD2 > 0.0f && fA2 > 0.0f) {
                        f2 = fD2 / fA2;
                    }
                }
                return Math.max(f, f2);
            }
        }
        return 0.0f;
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.l = -1;
        this.m = -1;
        this.B = new f40(this);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = true;
        this.O = 4;
        this.T = 0.1f;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.f0 = -1;
        this.j0 = new SparseIntArray();
        this.k0 = new SparseIntArray();
        this.l0 = new SparseIntArray();
        this.m0 = new c40(this, 0);
    }

    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }
}
