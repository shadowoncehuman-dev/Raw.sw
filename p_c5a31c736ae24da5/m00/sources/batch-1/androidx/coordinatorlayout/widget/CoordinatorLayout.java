package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.R;
import defpackage.a66;
import defpackage.dm4;
import defpackage.em4;
import defpackage.fu0;
import io.sentry.a2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CoordinatorLayout extends ViewGroup implements dm4, em4 {
    public static final String P;
    public static final Class[] Q;
    public static final ThreadLocal R;
    public static final y94 S;
    public static final d95 T;
    public final int[] A;
    public final int[] B;
    public boolean C;
    public boolean D;
    public final int[] E;
    public View F;
    public View G;
    public ju0 H;
    public boolean I;
    public h48 J;
    public boolean K;
    public Drawable L;
    public ViewGroup.OnHierarchyChangeListener M;
    public ie N;
    public final jl O;
    public final ArrayList x;
    public final fk6 y;
    public final ArrayList z;

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        P = r0 != null ? r0.getName() : null;
        S = new y94(4);
        Q = new Class[]{Context.class, AttributeSet.class};
        R = new ThreadLocal();
        T = new d95(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i);
        this.x = new ArrayList();
        this.y = new fk6(11);
        this.z = new ArrayList();
        this.A = new int[2];
        this.B = new int[2];
        this.O = new jl();
        int[] iArr = xh5.a;
        TypedArray typedArrayObtainStyledAttributes = i == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (i == 0) {
            coordinatorLayout = this;
            context2 = context;
            nw7.o(coordinatorLayout, context2, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            nw7.o(coordinatorLayout, context2, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.E = intArray;
            float f = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr2 = coordinatorLayout.E;
                iArr2[i2] = (int) (iArr2[i2] * f);
            }
        }
        coordinatorLayout.L = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        coordinatorLayout.y();
        super.setOnHierarchyChangeListener(new hu0(coordinatorLayout));
        WeakHashMap weakHashMap = nw7.a;
        if (coordinatorLayout.getImportantForAccessibility() == 0) {
            coordinatorLayout.setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) T.f();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i, Rect rect, Rect rect2, iu0 iu0Var, int i2, int i3) {
        int iWidth;
        int iHeight;
        int i4 = iu0Var.c;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = iu0Var.d;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & 112) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        if (i8 != 1) {
            iWidth = i8 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i9 != 16) {
            iHeight = i9 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i6 == 1) {
            iWidth -= i2 / 2;
        } else if (i6 != 5) {
            iWidth -= i2;
        }
        if (i7 == 16) {
            iHeight -= i3 / 2;
        } else if (i7 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    public static iu0 n(View view) {
        iu0 iu0Var = (iu0) view.getLayoutParams();
        if (!iu0Var.b) {
            if (view instanceof oe) {
                fu0 behavior = ((oe) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                iu0Var.b(behavior);
                iu0Var.b = true;
                return iu0Var;
            }
            gu0 gu0Var = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                gu0Var = (gu0) superclass.getAnnotation(gu0.class);
                if (gu0Var != null) {
                    break;
                }
            }
            if (gu0Var != null) {
                try {
                    iu0Var.b((fu0) gu0Var.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e) {
                    Log.e("CoordinatorLayout", "Default behavior class " + gu0Var.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                }
            }
            iu0Var.b = true;
        }
        return iu0Var;
    }

    public static void w(View view, int i) {
        iu0 iu0Var = (iu0) view.getLayoutParams();
        int i2 = iu0Var.i;
        if (i2 != i) {
            WeakHashMap weakHashMap = nw7.a;
            view.offsetLeftAndRight(i - i2);
            iu0Var.i = i;
        }
    }

    public static void x(View view, int i) {
        iu0 iu0Var = (iu0) view.getLayoutParams();
        int i2 = iu0Var.j;
        if (i2 != i) {
            WeakHashMap weakHashMap = nw7.a;
            view.offsetTopAndBottom(i - i2);
            iu0Var.j = i;
        }
    }

    public final void b(iu0 iu0Var, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    public final void c(View view, Rect rect, boolean z) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof iu0) && super.checkLayoutParams(layoutParams);
    }

    @Override // defpackage.em4
    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        fu0 fu0Var;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                iu0 iu0Var = (iu0) childAt.getLayoutParams();
                if (iu0Var.a(i5) && (fu0Var = iu0Var.a) != null) {
                    int[] iArr2 = this.A;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    fu0Var.p(this, childAt, i2, i3, i4, iArr2);
                    iMax = i3 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i4 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fu0 fu0Var = ((iu0) view.getLayoutParams()).a;
        if (fu0Var != null) {
            fu0Var.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.L;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // defpackage.dm4
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        d(view, i, i2, i3, i4, 0, this.B);
    }

    @Override // defpackage.dm4
    public final boolean f(View view, View view2, int i, int i2) {
        CoordinatorLayout coordinatorLayout;
        View view3;
        int i3;
        int i4;
        int childCount = getChildCount();
        int i5 = 0;
        boolean z = false;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view3 = view;
                i3 = i;
                i4 = i2;
            } else {
                iu0 iu0Var = (iu0) childAt.getLayoutParams();
                fu0 fu0Var = iu0Var.a;
                if (fu0Var != null) {
                    coordinatorLayout = this;
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    boolean zT = fu0Var.t(coordinatorLayout, childAt, view3, i3, i4);
                    z |= zT;
                    if (i4 == 0) {
                        iu0Var.m = zT;
                    } else if (i4 == 1) {
                        iu0Var.n = zT;
                    }
                } else {
                    coordinatorLayout = this;
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    if (i4 == 0) {
                        iu0Var.m = false;
                    } else if (i4 == 1) {
                        iu0Var.n = false;
                    }
                }
            }
            i5++;
            this = coordinatorLayout;
            view = view3;
            i = i3;
            i2 = i4;
        }
        return z;
    }

    @Override // defpackage.dm4
    public final void g(View view, View view2, int i, int i2) {
        jl jlVar = this.O;
        if (i2 == 1) {
            jlVar.b = i;
        } else {
            jlVar.a = i;
        }
        this.G = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((iu0) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new iu0(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof iu0) {
            return new iu0((iu0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new iu0((ViewGroup.MarginLayoutParams) layoutParams) : new iu0(layoutParams);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.x);
    }

    public final h48 getLastWindowInsets() {
        return this.J;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        jl jlVar = this.O;
        return jlVar.b | jlVar.a;
    }

    public Drawable getStatusBarBackground() {
        return this.L;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // defpackage.dm4
    public final void h(View view, int i) {
        jl jlVar = this.O;
        if (i == 1) {
            jlVar.b = 0;
        } else {
            jlVar.a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            iu0 iu0Var = (iu0) childAt.getLayoutParams();
            if (iu0Var.a(i)) {
                fu0 fu0Var = iu0Var.a;
                if (fu0Var != null) {
                    fu0Var.u(this, childAt, view, i);
                }
                if (i == 0) {
                    iu0Var.m = false;
                } else if (i == 1) {
                    iu0Var.n = false;
                }
                iu0Var.o = false;
            }
        }
        this.G = null;
    }

    @Override // defpackage.dm4
    public final void i(View view, int i, int i2, int[] iArr, int i3) {
        fu0 fu0Var;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                iu0 iu0Var = (iu0) childAt.getLayoutParams();
                if (iu0Var.a(i3) && (fu0Var = iu0Var.a) != null) {
                    int[] iArr2 = this.A;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    fu0Var.o(this, childAt, view, i, i2, iArr2, i3);
                    iMax = i > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i2 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            p(1);
        }
    }

    public final List j(View view) {
        np6 np6Var = (np6) this.y.y;
        int i = np6Var.z;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) np6Var.j(i2);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(np6Var.f(i2));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    public final void k(View view, Rect rect) {
        ThreadLocal threadLocal = uw7.a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = uw7.a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        uw7.a(this, view, matrix);
        ThreadLocal threadLocal3 = uw7.b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int m(int i) {
        int[] iArr = this.E;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    public final boolean o(View view, int i, int i2) {
        d95 d95Var = T;
        Rect rectA = a();
        k(view, rectA);
        try {
            return rectA.contains(i, i2);
        } finally {
            rectA.setEmpty();
            d95Var.c(rectA);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        if (this.I) {
            if (this.H == null) {
                this.H = new ju0(0, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.H);
        }
        if (this.J == null) {
            WeakHashMap weakHashMap = nw7.a;
            if (getFitsSystemWindows()) {
                requestApplyInsets();
            }
        }
        this.D = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v();
        if (this.I && this.H != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.H);
        }
        View view = this.G;
        if (view != null) {
            h(view, 0);
        }
        this.D = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.K || this.L == null) {
            return;
        }
        h48 h48Var = this.J;
        int iD = h48Var != null ? h48Var.d() : 0;
        if (iD > 0) {
            this.L.setBounds(0, 0, getWidth(), iD);
            this.L.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v();
        }
        boolean zT = t(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zT;
        }
        this.F = null;
        v();
        return zT;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fu0 fu0Var;
        WeakHashMap weakHashMap = nw7.a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) arrayList.get(i5);
            if (view.getVisibility() != 8 && ((fu0Var = ((iu0) view.getLayoutParams()).a) == null || !fu0Var.l(this, view, layoutDirection))) {
                q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x012c */
    /* JADX WARN: Code duplicated, block: B:72:0x015d */
    /* JADX WARN: Code duplicated, block: B:75:0x0167 */
    /* JADX WARN: Code duplicated, block: B:78:0x0186 */
    /* JADX WARN: Code duplicated, block: B:79:0x0189 */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        fu0 fu0Var;
        int i5;
        int i6;
        boolean z2;
        int i7;
        int i8;
        ArrayList arrayList;
        View view;
        int i9;
        boolean zM;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.u();
        int childCount = coordinatorLayout.getChildCount();
        int i10 = 0;
        loop0: while (true) {
            if (i10 >= childCount) {
                z = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i10);
            np6 np6Var = (np6) coordinatorLayout.y.y;
            int i11 = np6Var.z;
            for (int i12 = 0; i12 < i11; i12++) {
                ArrayList arrayList2 = (ArrayList) np6Var.j(i12);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z = true;
                    break loop0;
                }
            }
            i10++;
        }
        if (z != coordinatorLayout.I) {
            boolean z3 = coordinatorLayout.D;
            if (z) {
                if (z3) {
                    if (coordinatorLayout.H == null) {
                        coordinatorLayout.H = new ju0(0, coordinatorLayout);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.H);
                }
                coordinatorLayout.I = true;
            } else {
                if (z3 && coordinatorLayout.H != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.H);
                }
                coordinatorLayout.I = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = nw7.a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z4 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i13 = paddingLeft + paddingRight;
        int i14 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z5 = coordinatorLayout.J != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.x;
        int size3 = arrayList3.size();
        int i15 = 0;
        int iCombineMeasuredStates = 0;
        while (i15 < size3) {
            View view2 = (View) arrayList3.get(i15);
            int i16 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                size3 = size3;
                i9 = i15;
                i5 = paddingLeft;
                suggestedMinimumWidth = i16;
                z2 = false;
                i7 = paddingRight;
            } else {
                iu0 iu0Var = (iu0) view2.getLayoutParams();
                int i17 = iu0Var.e;
                if (i17 < 0 || mode == 0) {
                    i3 = suggestedMinimumHeight;
                } else {
                    int iM = coordinatorLayout.m(i17);
                    int i18 = iu0Var.c;
                    if (i18 == 0) {
                        i18 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i18, layoutDirection) & 7;
                    i3 = suggestedMinimumHeight;
                    if ((absoluteGravity != 3 || z4) && !(absoluteGravity == 5 && z4)) {
                        if ((absoluteGravity == 5 && !z4) || (absoluteGravity == 3 && z4)) {
                            iMax = Math.max(0, iM - paddingLeft);
                        }
                        if (z5 || view2.getFitsSystemWindows()) {
                            iMakeMeasureSpec = i;
                            iMakeMeasureSpec2 = i2;
                        } else {
                            int iC = coordinatorLayout.J.c() + coordinatorLayout.J.b();
                            int iA = coordinatorLayout.J.a() + coordinatorLayout.J.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        fu0Var = iu0Var.a;
                        if (fu0Var != null) {
                            z2 = false;
                            i5 = paddingLeft;
                            i6 = i16;
                            i7 = paddingRight;
                            i8 = i3;
                            arrayList = arrayList3;
                            int i19 = iMakeMeasureSpec;
                            i9 = i15;
                            zM = fu0Var.m(this, view2, i19, i4, iMakeMeasureSpec2);
                            view = view2;
                            iMakeMeasureSpec = i19;
                            if (zM) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i6, view.getMeasuredWidth() + i13 + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin + ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin);
                            int iMax3 = Math.max(i8, view.getMeasuredHeight() + i14 + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin + ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            i5 = paddingLeft;
                            i6 = i16;
                            z2 = false;
                            i7 = paddingRight;
                            i8 = i3;
                            arrayList = arrayList3;
                            view = view2;
                            i9 = i15;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i4, iMakeMeasureSpec2, 0);
                        int iMax4 = Math.max(i6, view.getMeasuredWidth() + i13 + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin + ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin);
                        int iMax5 = Math.max(i8, view.getMeasuredHeight() + i14 + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin + ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM);
                    }
                    i4 = iMax;
                    if (z5) {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    } else {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    }
                    fu0Var = iu0Var.a;
                    if (fu0Var != null) {
                        z2 = false;
                        i5 = paddingLeft;
                        i6 = i16;
                        i7 = paddingRight;
                        i8 = i3;
                        arrayList = arrayList3;
                        int i110 = iMakeMeasureSpec;
                        i9 = i15;
                        zM = fu0Var.m(this, view2, i110, i4, iMakeMeasureSpec2);
                        view = view2;
                        iMakeMeasureSpec = i110;
                        if (zM) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i6, view.getMeasuredWidth() + i13 + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin + ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin);
                        int iMax7 = Math.max(i8, view.getMeasuredHeight() + i14 + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin + ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        i5 = paddingLeft;
                        i6 = i16;
                        z2 = false;
                        i7 = paddingRight;
                        i8 = i3;
                        arrayList = arrayList3;
                        view = view2;
                        i9 = i15;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i4, iMakeMeasureSpec2, 0);
                    int iMax8 = Math.max(i6, view.getMeasuredWidth() + i13 + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin + ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin);
                    int iMax9 = Math.max(i8, view.getMeasuredHeight() + i14 + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin + ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                i4 = 0;
                if (z5) {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                } else {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                }
                fu0Var = iu0Var.a;
                if (fu0Var != null) {
                    z2 = false;
                    i5 = paddingLeft;
                    i6 = i16;
                    i7 = paddingRight;
                    i8 = i3;
                    arrayList = arrayList3;
                    int i111 = iMakeMeasureSpec;
                    i9 = i15;
                    zM = fu0Var.m(this, view2, i111, i4, iMakeMeasureSpec2);
                    view = view2;
                    iMakeMeasureSpec = i111;
                    if (zM) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i6, view.getMeasuredWidth() + i13 + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin + ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin);
                    int iMax11 = Math.max(i8, view.getMeasuredHeight() + i14 + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin + ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    i5 = paddingLeft;
                    i6 = i16;
                    z2 = false;
                    i7 = paddingRight;
                    i8 = i3;
                    arrayList = arrayList3;
                    view = view2;
                    i9 = i15;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i4, iMakeMeasureSpec2, 0);
                int iMax12 = Math.max(i6, view.getMeasuredWidth() + i13 + ((ViewGroup.MarginLayoutParams) iu0Var).leftMargin + ((ViewGroup.MarginLayoutParams) iu0Var).rightMargin);
                int iMax13 = Math.max(i8, view.getMeasuredHeight() + i14 + ((ViewGroup.MarginLayoutParams) iu0Var).topMargin + ((ViewGroup.MarginLayoutParams) iu0Var).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i15 = i9 + 1;
            paddingLeft = i5;
            paddingRight = i7;
            size3 = size3;
            arrayList3 = arrayList;
        }
        int i20 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i, (-16777216) & i20), View.resolveSizeAndState(suggestedMinimumHeight, i2, i20 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                iu0 iu0Var = (iu0) childAt.getLayoutParams();
                if (iu0Var.a(0)) {
                    fu0 fu0Var = iu0Var.a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        fu0 fu0Var;
        int childCount = getChildCount();
        boolean zN = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                iu0 iu0Var = (iu0) childAt.getLayoutParams();
                if (iu0Var.a(0) && (fu0Var = iu0Var.a) != null) {
                    zN |= fu0Var.n(view);
                }
            }
        }
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        i(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        e(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        g(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof ku0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ku0 ku0Var = (ku0) parcelable;
        super.onRestoreInstanceState(((z0) ku0Var).x);
        SparseArray sparseArray = ku0Var.z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            fu0 fu0Var = n(childAt).a;
            if (id != -1 && fu0Var != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                fu0Var.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableS;
        ku0 ku0Var = new ku0(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            fu0 fu0Var = ((iu0) childAt.getLayoutParams()).a;
            if (id != -1 && fu0Var != null && (parcelableS = fu0Var.s(childAt)) != null) {
                sparseArray.append(id, parcelableS);
            }
        }
        ku0Var.z = sparseArray;
        return ku0Var;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return f(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        h(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zT;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.F;
        boolean z = false;
        if (view != null) {
            fu0 fu0Var = ((iu0) view.getLayoutParams()).a;
            zT = fu0Var != null ? fu0Var.v(this, this.F, motionEvent) : false;
        } else {
            zT = t(motionEvent, 1);
            if (actionMasked != 0 && zT) {
                z = true;
            }
        }
        if (this.F == null || actionMasked == 3) {
            zT |= super.onTouchEvent(motionEvent);
        } else if (z) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zT;
        }
        this.F = null;
        v();
        return zT;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00de */
    public final void p(int i) {
        int i2;
        Rect rect;
        int i3;
        ArrayList arrayList;
        boolean zH;
        boolean z;
        boolean z2;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        View view;
        fu0 fu0Var;
        WeakHashMap weakHashMap = nw7.a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.x;
        int size = arrayList2.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i10 = 0;
        while (true) {
            d95 d95Var = T;
            if (i10 >= size) {
                Rect rect2 = rectA3;
                rectA.setEmpty();
                d95Var.c(rectA);
                rectA2.setEmpty();
                d95Var.c(rectA2);
                rect2.setEmpty();
                d95Var.c(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i10);
            iu0 iu0Var = (iu0) view2.getLayoutParams();
            if (i != 0 || view2.getVisibility() != 8) {
                int i11 = 0;
                while (i11 < i10) {
                    if (iu0Var.l == ((View) arrayList2.get(i11))) {
                        iu0 iu0Var2 = (iu0) view2.getLayoutParams();
                        if (iu0Var2.k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            Rect rectA6 = a();
                            k(iu0Var2.k, rectA4);
                            c(view2, rectA5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            layoutDirection = layoutDirection;
                            view = view3;
                            l(layoutDirection, rectA4, rectA6, iu0Var2, measuredWidth, measuredHeight);
                            boolean z3 = (rectA6.left == rectA5.left && rectA6.top == rectA5.top) ? false : true;
                            b(iu0Var2, rectA6, measuredWidth, measuredHeight);
                            int i12 = rectA6.left - rectA5.left;
                            int i13 = rectA6.top - rectA5.top;
                            if (i12 != 0) {
                                WeakHashMap weakHashMap2 = nw7.a;
                                view.offsetLeftAndRight(i12);
                            }
                            if (i13 != 0) {
                                WeakHashMap weakHashMap3 = nw7.a;
                                view.offsetTopAndBottom(i13);
                            }
                            if (z3 && (fu0Var = iu0Var2.a) != null) {
                                fu0Var.h(this, view, iu0Var2.k);
                            }
                            rectA4.setEmpty();
                            d95Var.c(rectA4);
                            rectA5.setEmpty();
                            d95Var.c(rectA5);
                            rectA6.setEmpty();
                            d95Var.c(rectA6);
                        } else {
                            view = view2;
                        }
                    } else {
                        view = view2;
                    }
                    i11++;
                    iu0Var = iu0Var;
                    view2 = view;
                    arrayList2 = arrayList2;
                    size = size;
                    i10 = i10;
                    rectA3 = rectA3;
                }
                ArrayList arrayList3 = arrayList2;
                iu0 iu0Var3 = iu0Var;
                int i14 = size;
                Rect rect3 = rectA3;
                i2 = i10;
                View view4 = view2;
                c(view4, rectA2, true);
                if (iu0Var3.g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(iu0Var3.g, layoutDirection);
                    int i15 = absoluteGravity & 112;
                    if (i15 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i15 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i16 = absoluteGravity & 7;
                    if (i16 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i16 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (iu0Var3.h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = nw7.a;
                    if (view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        iu0 iu0Var4 = (iu0) view4.getLayoutParams();
                        fu0 fu0Var2 = iu0Var4.a;
                        Rect rectA7 = a();
                        Rect rectA8 = a();
                        rectA8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (fu0Var2 == null || !fu0Var2.e(view4)) {
                            rectA7.set(rectA8);
                        } else if (!rectA8.contains(rectA7)) {
                            a2.g(rectA7.toShortString(), " | Bounds:", rectA8.toShortString(), "Rect should be within the child's bounds. Rect:");
                            return;
                        }
                        rectA8.setEmpty();
                        d95Var.c(rectA8);
                        if (rectA7.isEmpty()) {
                            rectA7.setEmpty();
                            d95Var.c(rectA7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(iu0Var4.h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i8 = (rectA7.top - ((ViewGroup.MarginLayoutParams) iu0Var4).topMargin) - iu0Var4.j) >= (i9 = rectA.top)) {
                                z = false;
                            } else {
                                x(view4, i9 - i8);
                                z = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA7.bottom) - ((ViewGroup.MarginLayoutParams) iu0Var4).bottomMargin) + iu0Var4.j) < (i7 = rectA.bottom)) {
                                x(view4, height - i7);
                                z = true;
                            }
                            if (!z) {
                                x(view4, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i5 = (rectA7.left - ((ViewGroup.MarginLayoutParams) iu0Var4).leftMargin) - iu0Var4.i) >= (i6 = rectA.left)) {
                                z2 = false;
                            } else {
                                w(view4, i6 - i5);
                                z2 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA7.right) - ((ViewGroup.MarginLayoutParams) iu0Var4).rightMargin) + iu0Var4.i) < (i4 = rectA.right)) {
                                w(view4, width - i4);
                                z2 = true;
                            }
                            if (!z2) {
                                w(view4, 0);
                            }
                            rectA7.setEmpty();
                            d95Var.c(rectA7);
                        }
                    }
                }
                if (i != 2) {
                    rect = rect3;
                    rect.set(((iu0) view4.getLayoutParams()).p);
                    if (rect.equals(rectA2)) {
                        arrayList = arrayList3;
                        i3 = i14;
                    } else {
                        ((iu0) view4.getLayoutParams()).p.set(rectA2);
                    }
                } else {
                    rect = rect3;
                }
                int i17 = i2 + 1;
                i3 = i14;
                while (true) {
                    arrayList = arrayList3;
                    if (i17 >= i3) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i17);
                    iu0 iu0Var5 = (iu0) view5.getLayoutParams();
                    fu0 fu0Var3 = iu0Var5.a;
                    if (fu0Var3 != null && fu0Var3.f(view5, view4)) {
                        if (i == 0 && iu0Var5.o) {
                            iu0Var5.o = false;
                        } else {
                            if (i != 2) {
                                zH = fu0Var3.h(this, view5, view4);
                            } else {
                                fu0Var3.i(this, view4);
                                zH = true;
                            }
                            if (i == 1) {
                                iu0Var5.o = zH;
                            }
                        }
                    }
                    i17++;
                    arrayList3 = arrayList;
                }
            } else {
                arrayList = arrayList2;
                i3 = size;
                rect = rectA3;
                i2 = i10;
            }
            i10 = i2 + 1;
            rectA3 = rect;
            size = i3;
            arrayList2 = arrayList;
        }
    }

    public final void q(View view, int i) {
        int i2;
        iu0 iu0Var = (iu0) view.getLayoutParams();
        View view2 = iu0Var.k;
        if (view2 == null && iu0Var.f != -1) {
            a66.m("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
            return;
        }
        d95 d95Var = T;
        if (view2 != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            try {
                k(view2, rectA);
                iu0 iu0Var2 = (iu0) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                l(i, rectA, rectA2, iu0Var2, measuredWidth, measuredHeight);
                b(iu0Var2, rectA2, measuredWidth, measuredHeight);
                view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                return;
            } finally {
                rectA.setEmpty();
                d95Var.c(rectA);
                rectA2.setEmpty();
                d95Var.c(rectA2);
            }
        }
        int i3 = iu0Var.e;
        if (i3 < 0) {
            iu0 iu0Var3 = (iu0) view.getLayoutParams();
            Rect rectA3 = a();
            rectA3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) iu0Var3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) iu0Var3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) iu0Var3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) iu0Var3).bottomMargin);
            if (this.J != null) {
                WeakHashMap weakHashMap = nw7.a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectA3.left = this.J.b() + rectA3.left;
                    rectA3.top = this.J.d() + rectA3.top;
                    rectA3.right -= this.J.c();
                    rectA3.bottom -= this.J.a();
                }
            }
            Rect rectA4 = a();
            int i4 = iu0Var3.c;
            if ((i4 & 7) == 0) {
                i4 |= 8388611;
            }
            if ((i4 & 112) == 0) {
                i4 |= 48;
            }
            Gravity.apply(i4, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA3, rectA4, i);
            view.layout(rectA4.left, rectA4.top, rectA4.right, rectA4.bottom);
            rectA3.setEmpty();
            d95Var.c(rectA3);
            rectA4.setEmpty();
            d95Var.c(rectA4);
            return;
        }
        iu0 iu0Var4 = (iu0) view.getLayoutParams();
        int i5 = iu0Var4.c;
        if (i5 == 0) {
            i5 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i == 1) {
            i3 = width - i3;
        }
        int iM = m(i3) - measuredWidth2;
        if (i6 == 1) {
            iM += measuredWidth2 / 2;
        } else if (i6 == 5) {
            iM += measuredWidth2;
        }
        if (i7 != 16) {
            i2 = i7 != 80 ? 0 : measuredHeight2;
        } else {
            i2 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) iu0Var4).leftMargin, Math.min(iM, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) iu0Var4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) iu0Var4).topMargin, Math.min(i2, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) iu0Var4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final void r(int i, int i2, int i3, View view) {
        measureChildWithMargins(view, i, i2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        fu0 fu0Var = ((iu0) view.getLayoutParams()).a;
        if (fu0Var == null || !fu0Var.q(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.C) {
            return;
        }
        if (this.F == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                fu0 fu0Var = ((iu0) childAt.getLayoutParams()).a;
                if (fu0Var != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    fu0Var.k(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        v();
        this.C = true;
    }

    public final boolean s(fu0 fu0Var, View view, MotionEvent motionEvent, int i) {
        if (i == 0) {
            return fu0Var.k(this, view, motionEvent);
        }
        if (i == 1) {
            return fu0Var.v(this, view, motionEvent);
        }
        a66.i();
        return false;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.M = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.L;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.L = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.L.setState(getDrawableState());
                }
                Drawable drawable3 = this.L;
                WeakHashMap weakHashMap = nw7.a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.L.setVisible(getVisibility() == 0, false);
                this.L.setCallback(this);
            }
            WeakHashMap weakHashMap2 = nw7.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? getContext().getDrawable(i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.L;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.L.setVisible(z, false);
    }

    public final boolean t(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.z;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        y94 y94Var = S;
        if (y94Var != null) {
            Collections.sort(arrayList, y94Var);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zS = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList.get(i3);
            fu0 fu0Var = ((iu0) view.getLayoutParams()).a;
            if (zS && actionMasked != 0) {
                if (fu0Var != null) {
                    if (motionEventObtain == null) {
                        motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                    }
                    s(fu0Var, view, motionEventObtain, i);
                }
            } else if (!zS && fu0Var != null && (zS = s(fu0Var, view, motionEvent, i))) {
                this.F = view;
                if (actionMasked != 3 && actionMasked != 1) {
                    for (int i4 = 0; i4 < i3; i4++) {
                        View view2 = (View) arrayList.get(i4);
                        fu0 fu0Var2 = ((iu0) view2.getLayoutParams()).a;
                        if (fu0Var2 != null) {
                            if (motionEventObtain == null) {
                                motionEventObtain = MotionEvent.obtain(motionEvent);
                                motionEventObtain.setAction(3);
                            }
                            s(fu0Var2, view2, motionEventObtain, i);
                        }
                    }
                }
            }
        }
        arrayList.clear();
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        return zS;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0089 */
    /* JADX WARN: Code duplicated, block: B:31:0x007c */
    /* JADX WARN: Code duplicated, block: B:32:0x007e */
    /* JADX WARN: Code duplicated, block: B:34:0x0084 */
    /* JADX WARN: Code duplicated, block: B:37:0x008f */
    /*  JADX ERROR: OOOO000oooO0O in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.OOOO000oooO0O: Not found exit edge by exit block: B:38:0x0093
        	at oO0oooOO000.o0o0oOO0O00O00o.OooO0o0O00OOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
        	at O0oooOooOOO.o00OO0OoO0O00o.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:99)
        	at O0oooOooOOO.o00OO0OoO0O00o.O0Oo00Oo00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:181)
        	at O0oooOooOOO.o00OO0OoO0O00o.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:73)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:45)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:135)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:135)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:135)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.o00OO0OoO0O00o.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:305)
        	at O0oooOooOOO.o00OO0OoO0O00o.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:79)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:45)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.O0OOo00OooOo0.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:148)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.o00OO0OoO0O00o.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:420)
        	at O0oooOooOOO.OOoooOoOo0OO.o00OO0OoO0O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:45)
        	at O0oooOooOOO.OOoooOoOo0OO.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:64)
        	at O0oooOooOOO.OOoooOoOo0OO.oOooOO00oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:7)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:23)
        */
    public final void u() {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.u():void");
    }

    public final void v() {
        View view = this.F;
        if (view != null) {
            fu0 fu0Var = ((iu0) view.getLayoutParams()).a;
            if (fu0Var != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                fu0Var.v(this, this.F, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.F = null;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((iu0) getChildAt(i).getLayoutParams()).getClass();
        }
        this.C = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.L;
    }

    public final void y() {
        WeakHashMap weakHashMap = nw7.a;
        if (!getFitsSystemWindows()) {
            fw7.c(this, null);
            return;
        }
        if (this.N == null) {
            this.N = new ie(5, this);
        }
        fw7.c(this, this.N);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new iu0(getContext(), attributeSet);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }
}
