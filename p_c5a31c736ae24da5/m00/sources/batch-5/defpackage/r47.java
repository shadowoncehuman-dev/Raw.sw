package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class r47 extends ViewGroup implements em4, dm4, bm4 {
    public static final int[] k0 = {R.attr.enabled};
    public final int A;
    public float B;
    public float C;
    public final jl D;
    public final cm4 E;
    public final int[] F;
    public final int[] G;
    public final int[] H;
    public boolean I;
    public final int J;
    public int K;
    public float L;
    public float M;
    public boolean N;
    public int O;
    public final DecelerateInterpolator P;
    public final wg0 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public final dh0 W;
    public l47 a0;
    public l47 b0;
    public m47 c0;
    public m47 d0;
    public boolean e0;
    public int f0;
    public boolean g0;
    public final xf6 h0;
    public final n47 i0;
    public final n47 j0;
    public View x;
    public p47 y;
    public boolean z;

    public r47(z97 z97Var) {
        super(z97Var, null);
        this.z = false;
        this.B = -1.0f;
        this.F = new int[2];
        this.G = new int[2];
        this.H = new int[2];
        this.O = -1;
        this.R = -1;
        st5 st5Var = (st5) this;
        this.h0 = new xf6(st5Var, 1);
        this.i0 = new n47(st5Var, 0);
        this.j0 = new n47(st5Var, 1);
        this.A = ViewConfiguration.get(z97Var).getScaledTouchSlop();
        this.J = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.P = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f0 = (int) (displayMetrics.density * 40.0f);
        wg0 wg0Var = new wg0(getContext());
        float f = wg0Var.getContext().getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = wg0Var.getContext().obtainStyledAttributes(di5.a);
        wg0Var.y = typedArrayObtainStyledAttributes.getColor(0, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = nw7.a;
        wg0Var.setElevation(f * 4.0f);
        shapeDrawable.getPaint().setColor(wg0Var.y);
        wg0Var.setBackground(shapeDrawable);
        this.Q = wg0Var;
        dh0 dh0Var = new dh0(getContext());
        this.W = dh0Var;
        dh0Var.c(1);
        this.Q.setImageDrawable(this.W);
        this.Q.setVisibility(8);
        addView(this.Q);
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.U = i;
        this.B = i;
        this.D = new jl();
        this.E = new cm4(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.f0;
        this.K = i2;
        this.T = i2;
        k(1.0f);
        TypedArray typedArrayObtainStyledAttributes2 = z97Var.obtainStyledAttributes((AttributeSet) null, k0);
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i) {
        this.Q.getBackground().setAlpha(i);
        this.W.setAlpha(i);
    }

    public abstract boolean a();

    public final void b() {
        if (this.x == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.Q)) {
                    this.x = childAt;
                    return;
                }
            }
        }
    }

    public final void c(float f) {
        if (f > this.B) {
            m(true, true);
            return;
        }
        this.z = false;
        dh0 dh0Var = this.W;
        ch0 ch0Var = dh0Var.x;
        ch0Var.e = 0.0f;
        ch0Var.f = 0.0f;
        dh0Var.invalidateSelf();
        xf6 xf6Var = new xf6(this, 2);
        this.S = this.K;
        n47 n47Var = this.j0;
        n47Var.reset();
        n47Var.setDuration(200L);
        n47Var.setInterpolator(this.P);
        wg0 wg0Var = this.Q;
        wg0Var.x = xf6Var;
        wg0Var.clearAnimation();
        wg0Var.startAnimation(n47Var);
        ch0 ch0Var2 = dh0Var.x;
        if (ch0Var2.n) {
            ch0Var2.n = false;
        }
        dh0Var.invalidateSelf();
    }

    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i5 != 0) {
            return;
        }
        int i6 = iArr[1];
        if (i5 == 0) {
            this.E.d(i, i2, i3, i4, this.G, i5, iArr);
        }
        int i7 = i4 - (iArr[1] - i6);
        int i8 = i7 == 0 ? this.G[1] + i4 : i7;
        if (i8 >= 0 || a()) {
            return;
        }
        float fAbs = this.C + Math.abs(i8);
        this.C = fAbs;
        j(fAbs);
        iArr[1] = iArr[1] + i7;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.E.a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.E.b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.E.c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.E.d(i, i2, i3, i4, iArr, 0, null);
    }

    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        d(view, i, i2, i3, i4, i5, this.H);
    }

    public final boolean f(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            return onStartNestedScroll(view, view2, i);
        }
        return false;
    }

    public final void g(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int i3 = this.R;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        return i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        jl jlVar = this.D;
        return jlVar.b | jlVar.a;
    }

    public int getProgressCircleDiameter() {
        return this.f0;
    }

    public int getProgressViewEndOffset() {
        return this.U;
    }

    public int getProgressViewStartOffset() {
        return this.T;
    }

    public final void h(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.E.f(0);
    }

    public final void i(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.E.d;
    }

    public final void j(float f) {
        float f2;
        m47 m47Var;
        m47 m47Var2;
        dh0 dh0Var = this.W;
        ch0 ch0Var = dh0Var.x;
        if (!ch0Var.n) {
            ch0Var.n = true;
        }
        dh0Var.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f / this.B));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.B;
        int i = this.V;
        if (i > 0) {
            f2 = i;
        } else {
            boolean z = this.g0;
            int i2 = this.U;
            if (z) {
                i2 -= this.T;
            }
            f2 = i2;
        }
        double dMax = Math.max(0.0f, Math.min(fAbs, f2 * 2.0f) / f2) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i3 = this.T + ((int) ((f2 * fMin) + (f2 * fPow * 2.0f)));
        wg0 wg0Var = this.Q;
        if (wg0Var.getVisibility() != 0) {
            wg0Var.setVisibility(0);
        }
        wg0Var.setScaleX(1.0f);
        wg0Var.setScaleY(1.0f);
        if (f < this.B) {
            if (dh0Var.x.t > 76 && ((m47Var2 = this.c0) == null || !m47Var2.hasStarted() || m47Var2.hasEnded())) {
                m47 m47Var3 = new m47(this, dh0Var.x.t, 76);
                m47Var3.setDuration(300L);
                wg0Var.x = null;
                wg0Var.clearAnimation();
                wg0Var.startAnimation(m47Var3);
                this.c0 = m47Var3;
            }
        } else if (dh0Var.x.t < 255 && ((m47Var = this.d0) == null || !m47Var.hasStarted() || m47Var.hasEnded())) {
            m47 m47Var4 = new m47(this, dh0Var.x.t, 255);
            m47Var4.setDuration(300L);
            wg0Var.x = null;
            wg0Var.clearAnimation();
            wg0Var.startAnimation(m47Var4);
            this.d0 = m47Var4;
        }
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        ch0 ch0Var2 = dh0Var.x;
        ch0Var2.e = 0.0f;
        ch0Var2.f = fMin2;
        dh0Var.invalidateSelf();
        float fMin3 = Math.min(1.0f, fMax);
        ch0 ch0Var3 = dh0Var.x;
        if (fMin3 != ch0Var3.p) {
            ch0Var3.p = fMin3;
        }
        dh0Var.invalidateSelf();
        dh0Var.x.g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        dh0Var.invalidateSelf();
        setTargetOffsetTopAndBottom(i3 - this.K);
    }

    public final void k(float f) {
        int i = this.S;
        setTargetOffsetTopAndBottom((i + ((int) ((this.T - i) * f))) - this.Q.getTop());
    }

    public final void l() {
        this.Q.clearAnimation();
        this.W.stop();
        this.Q.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.T - this.K);
        this.K = this.Q.getTop();
    }

    public final void m(boolean z, boolean z2) {
        if (this.z != z) {
            this.e0 = z2;
            b();
            this.z = z;
            wg0 wg0Var = this.Q;
            xf6 xf6Var = this.h0;
            if (!z) {
                l47 l47Var = new l47(this, 1);
                this.b0 = l47Var;
                l47Var.setDuration(150L);
                wg0Var.x = xf6Var;
                wg0Var.clearAnimation();
                wg0Var.startAnimation(this.b0);
                return;
            }
            this.S = this.K;
            n47 n47Var = this.i0;
            n47Var.reset();
            n47Var.setDuration(200L);
            n47Var.setInterpolator(this.P);
            if (xf6Var != null) {
                wg0Var.x = xf6Var;
            }
            wg0Var.clearAnimation();
            wg0Var.startAnimation(n47Var);
        }
    }

    public final void n(float f) {
        float f2 = this.M;
        float f3 = f - f2;
        float f4 = this.A;
        if (f3 <= f4 || this.N) {
            return;
        }
        this.L = f2 + f4;
        this.N = true;
        this.W.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005f */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.z && !this.I) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.N = false;
                    this.O = -1;
                } else if (actionMasked == 2) {
                    int i = this.O;
                    if (i == -1) {
                        Log.e("r47", "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    if (iFindPointerIndex >= 0) {
                        n(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.N = false;
                    this.O = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.O) {
                        this.O = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.N;
            }
            setTargetOffsetTopAndBottom(this.T - this.Q.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.O = pointerId;
            this.N = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.M = motionEvent.getY(iFindPointerIndex2);
                return this.N;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.x == null) {
            b();
        }
        View view = this.x;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.Q.getMeasuredWidth();
        int measuredHeight2 = this.Q.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.K;
        this.Q.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.x == null) {
            b();
        }
        View view = this.x;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.Q.measure(View.MeasureSpec.makeMeasureSpec(this.f0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f0, 1073741824));
        this.R = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.Q) {
                this.R = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.E.a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.E.b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.C;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = (int) f;
                    this.C = 0.0f;
                } else {
                    this.C = f - f2;
                    iArr[1] = i2;
                }
                j(this.C);
            }
        }
        if (this.g0 && i2 > 0 && this.C == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.Q.setVisibility(8);
        }
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        int[] iArr2 = this.F;
        if (dispatchNestedPreScroll(i3, i4, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        d(view, i, i2, i3, i4, 0, this.H);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.D.a = i;
        startNestedScroll(i & 2);
        this.C = 0.0f;
        this.I = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        q47 q47Var = (q47) parcelable;
        super.onRestoreInstanceState(q47Var.getSuperState());
        setRefreshing(q47Var.x);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new q47(super.onSaveInstanceState(), this.z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.z || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.D.a = 0;
        this.I = false;
        float f = this.C;
        if (f > 0.0f) {
            c(f);
            this.C = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.z && !this.I) {
            if (actionMasked == 0) {
                this.O = motionEvent.getPointerId(0);
                this.N = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
                if (iFindPointerIndex < 0) {
                    Log.e("r47", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.N) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.L) * 0.5f;
                    this.N = false;
                    c(y);
                }
                this.O = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.O);
                if (iFindPointerIndex2 < 0) {
                    Log.e("r47", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                n(y2);
                if (this.N) {
                    float f = (y2 - this.L) * 0.5f;
                    if (f > 0.0f) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        j(f);
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.O) {
                            this.O = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 < 0) {
                    Log.e("r47", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.O = motionEvent.getPointerId(actionIndex2);
                return true;
            }
        }
        return false;
    }

    public void setAnimationProgress(float f) {
        this.Q.setScaleX(f);
        this.Q.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        b();
        dh0 dh0Var = this.W;
        ch0 ch0Var = dh0Var.x;
        ch0Var.i = iArr;
        ch0Var.a(0);
        ch0Var.a(0);
        dh0Var.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = context.getColor(iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.B = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        l();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        cm4 cm4Var = this.E;
        if (cm4Var.d) {
            ViewGroup viewGroup = cm4Var.c;
            WeakHashMap weakHashMap = nw7.a;
            viewGroup.stopNestedScroll();
        }
        cm4Var.d = z;
    }

    public void setOnRefreshListener(p47 p47Var) {
        this.y = p47Var;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.Q.setBackgroundColor(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(getContext().getColor(i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.z == z) {
            m(z, false);
            return;
        }
        this.z = z;
        boolean z2 = this.g0;
        int i = this.U;
        if (!z2) {
            i += this.T;
        }
        setTargetOffsetTopAndBottom(i - this.K);
        this.e0 = false;
        wg0 wg0Var = this.Q;
        wg0Var.setVisibility(0);
        this.W.setAlpha(255);
        l47 l47Var = new l47(this, 0);
        this.a0 = l47Var;
        l47Var.setDuration(this.J);
        xf6 xf6Var = this.h0;
        if (xf6Var != null) {
            wg0Var.x = xf6Var;
        }
        wg0Var.clearAnimation();
        wg0Var.startAnimation(this.a0);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.f0 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f0 = (int) (displayMetrics.density * 40.0f);
            }
            this.Q.setImageDrawable(null);
            this.W.c(i);
            this.Q.setImageDrawable(this.W);
        }
    }

    public void setSlingshotDistance(int i) {
        this.V = i;
    }

    public void setTargetOffsetTopAndBottom(int i) {
        wg0 wg0Var = this.Q;
        wg0Var.bringToFront();
        WeakHashMap weakHashMap = nw7.a;
        wg0Var.offsetTopAndBottom(i);
        this.K = wg0Var.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.E.g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.E.h(0);
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
    }

    public void setOnChildScrollUpCallback(o47 o47Var) {
    }
}
