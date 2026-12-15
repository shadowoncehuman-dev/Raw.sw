package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.facebook.react.uimanager.events.EventDispatcher;
import io.sentry.a2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class mm1 extends ViewGroup {
    public static final int[] c0 = {R.attr.colorPrimaryDark};
    public static final int[] d0 = {R.attr.layout_gravity};
    public static final boolean e0;
    public float A;
    public final Paint B;
    public final qw7 C;
    public final qw7 D;
    public final lm1 E;
    public final lm1 F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public im1 O;
    public ArrayList P;
    public float Q;
    public float R;
    public Drawable S;
    public WindowInsets T;
    public boolean U;
    public final ArrayList V;
    public Rect W;
    public Matrix a0;
    public final rr5 b0;
    public float x;
    public final int y;
    public int z;

    static {
        e0 = Build.VERSION.SDK_INT >= 29;
    }

    public mm1(z97 z97Var) {
        super(z97Var, null, com.testranker.android.R.attr.drawerLayoutStyle);
        new hm1(0);
        this.z = -1728053248;
        this.B = new Paint();
        this.I = true;
        this.J = 3;
        this.K = 3;
        this.L = 3;
        this.M = 3;
        this.b0 = new rr5(14, this);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.y = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        lm1 lm1Var = new lm1(this, 3);
        this.E = lm1Var;
        lm1 lm1Var2 = new lm1(this, 5);
        this.F = lm1Var2;
        qw7 qw7Var = new qw7(getContext(), this, lm1Var);
        qw7Var.b = (int) (qw7Var.b * 1.0f);
        this.C = qw7Var;
        qw7Var.q = 1;
        qw7Var.n = f2;
        lm1Var.i = qw7Var;
        qw7 qw7Var2 = new qw7(getContext(), this, lm1Var2);
        qw7Var2.b = (int) (1.0f * qw7Var2.b);
        this.D = qw7Var2;
        qw7Var2.q = 2;
        qw7Var2.n = f2;
        lm1Var2.i = qw7Var2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = nw7.a;
        setImportantForAccessibility(1);
        nw7.p(this, new vs5(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new gm1());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = z97Var.obtainStyledAttributes(c0);
            try {
                this.S = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = z97Var.obtainStyledAttributes(null, zh5.a, com.testranker.android.R.attr.drawerLayoutStyle, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.x = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.x = getResources().getDimension(com.testranker.android.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.V = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public static String h(int i) {
        if ((i & 3) == 3) {
            return "LEFT";
        }
        return (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    public static boolean i(View view) {
        return ((jm1) view.getLayoutParams()).a == 0;
    }

    public static boolean j(View view) {
        if (k(view)) {
            return (((jm1) view.getLayoutParams()).d & 1) == 1;
        }
        a2.k(view, " is not a drawer", "View ");
        return false;
    }

    public static boolean k(View view) {
        int i = ((jm1) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = nw7.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i) {
        return (g(view) & i) == i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        boolean z = false;
        while (true) {
            arrayList2 = this.V;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (!k(childAt)) {
                arrayList2.add(childAt);
            } else if (j(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
            i3++;
        }
        if (!z) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList2.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        View childAt;
        super.addView(view, i, layoutParams);
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i2);
            if ((((jm1) childAt.getLayoutParams()).d & 1) == 1) {
                break;
            } else {
                i2++;
            }
        }
        if (childAt != null || k(view)) {
            WeakHashMap weakHashMap = nw7.a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap weakHashMap2 = nw7.a;
            view.setImportantForAccessibility(1);
        }
    }

    public final void b(View view) {
        if (!k(view)) {
            a2.k(view, " is not a sliding drawer", "View ");
            return;
        }
        jm1 jm1Var = (jm1) view.getLayoutParams();
        if (this.I) {
            jm1Var.b = 0.0f;
            jm1Var.d = 0;
        } else {
            jm1Var.d |= 4;
            if (a(view, 3)) {
                this.C.r(view, -view.getWidth(), view.getTop());
            } else {
                this.D.r(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z) {
        int childCount = getChildCount();
        boolean zR = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            jm1 jm1Var = (jm1) childAt.getLayoutParams();
            if (k(childAt) && (!z || jm1Var.c)) {
                zR |= a(childAt, 3) ? this.C.r(childAt, -childAt.getWidth(), childAt.getTop()) : this.D.r(childAt, getWidth(), childAt.getTop());
                jm1Var.c = false;
            }
        }
        lm1 lm1Var = this.E;
        lm1Var.k.removeCallbacks(lm1Var.j);
        lm1 lm1Var2 = this.F;
        lm1Var2.k.removeCallbacks(lm1Var2.j);
        if (zR) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof jm1) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((jm1) getChildAt(i).getLayoutParams()).b);
        }
        this.A = fMax;
        boolean zG = this.C.g();
        boolean zG2 = this.D.g();
        if (zG || zG2) {
            WeakHashMap weakHashMap = nw7.a;
            postInvalidateOnAnimation();
        }
    }

    public final View d(int i) {
        WeakHashMap weakHashMap = nw7.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((g(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.A <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.W == null) {
                this.W = new Rect();
            }
            childAt.getHitRect(this.W);
            if (this.W.contains((int) x, (int) y) && !i(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.a0 == null) {
                            this.a0 = new Matrix();
                        }
                        matrix.invert(this.a0);
                        motionEventObtain.transform(this.a0);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean zI = i(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zI) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && k(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.A;
        if (f > 0.0f && zI) {
            int i4 = this.z;
            Paint paint = this.B;
            paint.setColor((((int) ((((-16777216) & i4) >>> 24) * f)) << 24) | (i4 & 16777215));
            canvas.drawRect(i, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (k(childAt)) {
                if (!k(childAt)) {
                    a2.k(childAt, " is not a drawer", "View ");
                    return null;
                }
                if (((jm1) childAt.getLayoutParams()).b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int f(View view) {
        if (!k(view)) {
            a2.k(view, " is not a drawer", "View ");
            return 0;
        }
        int i = ((jm1) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = nw7.a;
        int layoutDirection = getLayoutDirection();
        if (i == 3) {
            int i2 = this.J;
            if (i2 != 3) {
                return i2;
            }
            int i3 = layoutDirection == 0 ? this.L : this.M;
            if (i3 != 3) {
                return i3;
            }
        } else if (i == 5) {
            int i4 = this.K;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.M : this.L;
            if (i5 != 3) {
                return i5;
            }
        } else if (i == 8388611) {
            int i6 = this.L;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.J : this.K;
            if (i7 != 3) {
                return i7;
            }
        } else if (i == 8388613) {
            int i8 = this.M;
            if (i8 != 3) {
                return i8;
            }
            int i9 = layoutDirection == 0 ? this.K : this.J;
            if (i9 != 3) {
                return i9;
            }
        }
        return 0;
    }

    public final int g(View view) {
        int i = ((jm1) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = nw7.a;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        jm1 jm1Var = new jm1(-1, -1);
        jm1Var.a = 0;
        return jm1Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof jm1) {
            jm1 jm1Var = (jm1) layoutParams;
            jm1 jm1Var2 = new jm1(jm1Var);
            jm1Var2.a = 0;
            jm1Var2.a = jm1Var.a;
            return jm1Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            jm1 jm1Var3 = new jm1((ViewGroup.MarginLayoutParams) layoutParams);
            jm1Var3.a = 0;
            return jm1Var3;
        }
        jm1 jm1Var4 = new jm1(layoutParams);
        jm1Var4.a = 0;
        return jm1Var4;
    }

    public float getDrawerElevation() {
        return this.x;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.S;
    }

    public final void l(View view) {
        if (!k(view)) {
            a2.k(view, " is not a sliding drawer", "View ");
            return;
        }
        jm1 jm1Var = (jm1) view.getLayoutParams();
        if (this.I) {
            jm1Var.b = 1.0f;
            jm1Var.d = 1;
            p(view, true);
            o(view);
        } else {
            jm1Var.d |= 2;
            if (a(view, 3)) {
                this.C.r(view, 0, view.getTop());
            } else {
                this.D.r(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void m(int i, int i2) {
        View viewD;
        WeakHashMap weakHashMap = nw7.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.J = i;
        } else if (i2 == 5) {
            this.K = i;
        } else if (i2 == 8388611) {
            this.L = i;
        } else if (i2 == 8388613) {
            this.M = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.C : this.D).a();
        }
        if (i != 1) {
            if (i == 2 && (viewD = d(absoluteGravity)) != null) {
                l(viewD);
                return;
            }
            return;
        }
        View viewD2 = d(absoluteGravity);
        if (viewD2 != null) {
            b(viewD2);
        }
    }

    public final void n(View view, float f) {
        jm1 jm1Var = (jm1) view.getLayoutParams();
        if (f == jm1Var.b) {
            return;
        }
        jm1Var.b = f;
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ao5 ao5Var = (ao5) ((im1) this.P.get(size));
                ao5Var.getClass();
                EventDispatcher eventDispatcher = ao5Var.b;
                mm1 mm1Var = ao5Var.a;
                eventDispatcher.e(new nm1(f, t73.s(mm1Var), mm1Var.getId()));
            }
        }
    }

    public final void o(View view) {
        p5 p5Var = p5.m;
        nw7.m(view, p5Var.a());
        nw7.j(view, 0);
        if (!j(view) || f(view) == 2) {
            return;
        }
        nw7.n(view, p5Var, null, this.b0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.U || this.S == null) {
            return;
        }
        WindowInsets windowInsets = this.T;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.S.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.S.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071 */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewH;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int actionMasked = motionEvent.getActionMasked();
        qw7 qw7Var = this.C;
        boolean zQ = qw7Var.q(motionEvent) | this.D.q(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.N = false;
            } else if (actionMasked == 2) {
                float[] fArr4 = qw7Var.d;
                if (fArr4 != null) {
                    int length = fArr4.length;
                    for (int i = 0; i < length; i++) {
                        if ((qw7Var.k & (1 << i)) != 0) {
                            float[] fArr5 = qw7Var.d;
                            if (fArr5 != null && (fArr = qw7Var.e) != null && (fArr2 = qw7Var.f) != null && (fArr3 = qw7Var.g) != null) {
                                float f = fArr2[i] - fArr5[i];
                                float f2 = fArr3[i] - fArr[i];
                                float f3 = (f2 * f2) + (f * f);
                                int i2 = qw7Var.b;
                                if (f3 > i2 * i2) {
                                    lm1 lm1Var = this.E;
                                    lm1Var.k.removeCallbacks(lm1Var.j);
                                    lm1 lm1Var2 = this.F;
                                    lm1Var2.k.removeCallbacks(lm1Var2.j);
                                    break;
                                }
                            } else {
                                Log.w("ViewDragHelper", "Inconsistent pointer event stream: pointer is down, but there is no initial motion recorded. Is something intercepting or modifying events?");
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                c(true);
                this.N = false;
            }
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.Q = x;
            this.R = y;
            z = this.A > 0.0f && (viewH = qw7Var.h((int) x, (int) y)) != null && i(viewH);
            this.N = false;
        }
        if (!zQ && !z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (!((jm1) getChildAt(i3).getLayoutParams()).c) {
                }
            }
            if (!this.N) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || e() == null) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewE = e();
        if (viewE != null && f(viewE) == 0) {
            c(false);
        }
        return viewE != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        boolean z2 = true;
        this.H = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                jm1 jm1Var = (jm1) childAt.getLayoutParams();
                if (i(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) jm1Var).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) jm1Var).topMargin, childAt.getMeasuredWidth() + i8, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) jm1Var).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (jm1Var.b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        int i9 = i6 - ((int) (jm1Var.b * f3));
                        f = (i6 - i9) / f3;
                        i5 = i9;
                    }
                    boolean z3 = f != jm1Var.b ? z2 : false;
                    int i10 = jm1Var.a & 112;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) jm1Var).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = i11 - ((ViewGroup.MarginLayoutParams) jm1Var).bottomMargin;
                            if (i14 > i15) {
                                i12 = i15 - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) jm1Var).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) jm1Var).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) jm1Var).bottomMargin);
                    }
                    if (z3) {
                        n(childAt, f);
                    }
                    int i18 = jm1Var.b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (e0 && (rootWindowInsets = getRootWindowInsets()) != null) {
            n53 n53VarL = h48.g(null, rootWindowInsets).a.l();
            qw7 qw7Var = this.C;
            qw7Var.o = Math.max(qw7Var.p, n53VarL.a);
            qw7 qw7Var2 = this.D;
            qw7Var2.o = Math.max(qw7Var2.p, n53VarL.c);
        }
        this.H = false;
        this.I = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038 */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                p70.s("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
                return;
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.T != null) {
            WeakHashMap weakHashMap = nw7.a;
            if (getFitsSystemWindows()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        WeakHashMap weakHashMap2 = nw7.a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                jm1 jm1Var = (jm1) childAt.getLayoutParams();
                if (z) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(jm1Var.a, layoutDirection);
                    boolean fitsSystemWindows = childAt.getFitsSystemWindows();
                    WindowInsets windowInsetsReplaceSystemWindowInsets = this.T;
                    if (fitsSystemWindows) {
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) jm1Var).leftMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) jm1Var).topMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) jm1Var).rightMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) jm1Var).bottomMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom();
                    }
                }
                if (i(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) jm1Var).leftMargin) - ((ViewGroup.MarginLayoutParams) jm1Var).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) jm1Var).topMargin) - ((ViewGroup.MarginLayoutParams) jm1Var).bottomMargin, 1073741824));
                } else {
                    if (!k(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float elevation = childAt.getElevation();
                    float f = this.x;
                    if (elevation != f) {
                        childAt.setElevation(f);
                    }
                    int iG = g(childAt) & 7;
                    boolean z4 = iG == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        a66.n(h(iG), " but this DrawerLayout already has a drawer view along that edge", "Child drawer has absolute gravity ");
                        return;
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.y + ((ViewGroup.MarginLayoutParams) jm1Var).leftMargin + ((ViewGroup.MarginLayoutParams) jm1Var).rightMargin, ((ViewGroup.MarginLayoutParams) jm1Var).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) jm1Var).topMargin + ((ViewGroup.MarginLayoutParams) jm1Var).bottomMargin, ((ViewGroup.MarginLayoutParams) jm1Var).height));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewD;
        if (!(parcelable instanceof km1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        km1 km1Var = (km1) parcelable;
        super.onRestoreInstanceState(((z0) km1Var).x);
        int i = km1Var.z;
        if (i != 0 && (viewD = d(i)) != null) {
            l(viewD);
        }
        int i2 = km1Var.A;
        if (i2 != 3) {
            m(i2, 3);
        }
        int i3 = km1Var.B;
        if (i3 != 3) {
            m(i3, 5);
        }
        int i4 = km1Var.C;
        if (i4 != 3) {
            m(i4, 8388611);
        }
        int i5 = km1Var.D;
        if (i5 != 3) {
            m(i5, 8388613);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        km1 km1Var = new km1(super.onSaveInstanceState());
        km1Var.z = 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            jm1 jm1Var = (jm1) getChildAt(i).getLayoutParams();
            int i2 = jm1Var.d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                km1Var.z = jm1Var.a;
                break;
            }
        }
        km1Var.A = this.J;
        km1Var.B = this.K;
        km1Var.C = this.L;
        km1Var.D = this.M;
        return km1Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        qw7 qw7Var = this.C;
        qw7Var.j(motionEvent);
        this.D.j(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.Q = x;
            this.R = y;
            this.N = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            c(true);
            this.N = false;
            return true;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        View viewH = qw7Var.h((int) x2, (int) y2);
        if (viewH != null && i(viewH)) {
            float f = x2 - this.Q;
            float f2 = y2 - this.R;
            int i = qw7Var.b;
            if ((f2 * f2) + (f * f) < i * i) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = getChildAt(i2);
                    if ((((jm1) childAt.getLayoutParams()).d & 1) == 1) {
                        break;
                    }
                    i2++;
                }
                z = childAt == null || f(childAt) == 2;
            }
        }
        c(z);
        return true;
    }

    public final void p(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || k(childAt)) && !(z && childAt == view)) {
                WeakHashMap weakHashMap = nw7.a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap weakHashMap2 = nw7.a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.x = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (k(childAt)) {
                float f2 = this.x;
                WeakHashMap weakHashMap = nw7.a;
                childAt.setElevation(f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(im1 im1Var) {
        ArrayList arrayList;
        im1 im1Var2 = this.O;
        if (im1Var2 != null && (arrayList = this.P) != null) {
            arrayList.remove(im1Var2);
        }
        if (im1Var != null) {
            if (this.P == null) {
                this.P = new ArrayList();
            }
            this.P.add(im1Var);
        }
        this.O = im1Var;
    }

    public void setDrawerLockMode(int i) {
        m(i, 3);
        m(i, 5);
    }

    public void setScrimColor(int i) {
        this.z = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.S = i != 0 ? getContext().getDrawable(i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.S = new ColorDrawable(i);
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.S = drawable;
        invalidate();
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        jm1 jm1Var = new jm1(context, attributeSet);
        jm1Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d0);
        jm1Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return jm1Var;
    }
}
