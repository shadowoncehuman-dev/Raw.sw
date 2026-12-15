package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import defpackage.a66;
import defpackage.b95;
import defpackage.bm4;
import defpackage.bv0;
import defpackage.c82;
import defpackage.ci5;
import defpackage.cm4;
import defpackage.cx5;
import defpackage.ex5;
import defpackage.fx5;
import defpackage.pm4;
import defpackage.rx5;
import defpackage.zw5;
import io.sentry.a2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, bm4 {
    public static final int[] W0 = {R.attr.nestedScrollingEnabled};
    public static final float X0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean Y0 = true;
    public static final boolean Z0 = true;
    public static final boolean a1 = true;
    public static final Class[] b1;
    public static final tw5 c1;
    public static final ox5 d1;
    public kx5 A;
    public final qx5 A0;
    public final k8 B;
    public ml2 B0;
    public final t58 C;
    public final zg0 C0;
    public final dz6 D;
    public final nx5 D0;
    public boolean E;
    public fx5 E0;
    public final sw5 F;
    public ArrayList F0;
    public final Rect G;
    public boolean G0;
    public final Rect H;
    public boolean H0;
    public final RectF I;
    public final z98 I0;
    public uw5 J;
    public boolean J0;
    public cx5 K;
    public tx5 K0;
    public final ArrayList L;
    public final int[] L0;
    public final ArrayList M;
    public cm4 M0;
    public final ArrayList N;
    public final int[] N0;
    public l22 O;
    public final int[] O0;
    public boolean P;
    public final int[] P0;
    public boolean Q;
    public final ArrayList Q0;
    public boolean R;
    public final sw5 R0;
    public int S;
    public boolean S0;
    public boolean T;
    public int T0;
    public boolean U;
    public int U0;
    public boolean V;
    public final pm4 V0;
    public int W;
    public boolean a0;
    public final AccessibilityManager b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public int f0;
    public xw5 g0;
    public EdgeEffect h0;
    public EdgeEffect i0;
    public EdgeEffect j0;
    public EdgeEffect k0;
    public yw5 l0;
    public int m0;
    public int n0;
    public VelocityTracker o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public ex5 u0;
    public final int v0;
    public final int w0;
    public final float x;
    public final float x0;
    public final jx5 y;
    public final float y0;
    public final ox0 z;
    public boolean z0;

    static {
        Class cls = Integer.TYPE;
        b1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        c1 = new tw5(0);
        d1 = new ox5();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        float fA;
        int i2;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i);
        this.y = new jx5(this);
        this.z = new ox0(this);
        this.D = new dz6(3);
        this.F = new sw5(this, 0);
        this.G = new Rect();
        this.H = new Rect();
        this.I = new RectF();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.S = 0;
        this.c0 = false;
        this.d0 = false;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = d1;
        t91 t91Var = new t91();
        ((yw5) t91Var).a = null;
        ((yw5) t91Var).b = new ArrayList();
        ((yw5) t91Var).c = 120L;
        ((yw5) t91Var).d = 120L;
        ((yw5) t91Var).e = 250L;
        ((yw5) t91Var).f = 250L;
        t91Var.g = true;
        t91Var.h = new ArrayList();
        t91Var.i = new ArrayList();
        t91Var.j = new ArrayList();
        t91Var.k = new ArrayList();
        t91Var.l = new ArrayList();
        t91Var.m = new ArrayList();
        t91Var.n = new ArrayList();
        t91Var.o = new ArrayList();
        t91Var.p = new ArrayList();
        t91Var.q = new ArrayList();
        t91Var.r = new ArrayList();
        this.l0 = t91Var;
        this.m0 = 0;
        this.n0 = -1;
        this.x0 = Float.MIN_VALUE;
        this.y0 = Float.MIN_VALUE;
        this.z0 = true;
        this.A0 = new qx5(this);
        this.C0 = a1 ? new zg0() : null;
        nx5 nx5Var = new nx5();
        nx5Var.a = -1;
        nx5Var.b = 0;
        nx5Var.c = 0;
        nx5Var.d = 1;
        nx5Var.e = 0;
        nx5Var.f = false;
        nx5Var.g = false;
        nx5Var.h = false;
        nx5Var.i = false;
        nx5Var.j = false;
        nx5Var.k = false;
        this.D0 = nx5Var;
        this.G0 = false;
        this.H0 = false;
        z98 z98Var = new z98(29, this);
        this.I0 = z98Var;
        this.J0 = false;
        this.L0 = new int[2];
        this.N0 = new int[2];
        this.O0 = new int[2];
        this.P0 = new int[2];
        this.Q0 = new ArrayList();
        this.R0 = new sw5(this, 1);
        this.T0 = 0;
        this.U0 = 0;
        this.V0 = new pm4(27, this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.t0 = viewConfiguration.getScaledTouchSlop();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            Method method = ow7.a;
            fA = wd.n(viewConfiguration);
        } else {
            fA = ow7.a(viewConfiguration, context);
        }
        this.x0 = fA;
        this.y0 = i3 >= 26 ? wd.o(viewConfiguration) : ow7.a(viewConfiguration, context);
        this.v0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.w0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.x = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.l0.a = z98Var;
        this.B = new k8(new j18(28, this));
        this.C = new t58(new rr5(26, this));
        WeakHashMap weakHashMap = nw7.a;
        if ((i3 >= 26 ? hw7.a(this) : 0) == 0 && i3 >= 26) {
            hw7.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.b0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new tx5(this));
        int[] iArr = ci5.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        nw7.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.E = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                p70.s("Trying to set fast scroller without both required drawables.".concat(z()));
                throw null;
            }
            Resources resources = getContext().getResources();
            i2 = 4;
            new l22(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.testranker.android.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.testranker.android.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.testranker.android.R.dimen.fastscroll_margin));
        } else {
            i2 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(cx5.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(b1);
                        objArr = new Object[i2];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[2] = Integer.valueOf(i);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((cx5) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    jf4.g(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    jf4.g(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    jf4.g(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    jf4.g(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    jf4.g(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = W0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        nw7.o(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(com.testranker.android.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public static RecyclerView E(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewE = E(viewGroup.getChildAt(i));
            if (recyclerViewE != null) {
                return recyclerViewE;
            }
        }
        return null;
    }

    public static rx5 J(View view) {
        if (view == null) {
            return null;
        }
        return ((dx5) view.getLayoutParams()).a;
    }

    private cm4 getScrollingChildHelper() {
        if (this.M0 == null) {
            this.M0 = new cm4(this);
        }
        return this.M0;
    }

    public static void j(rx5 rx5Var) {
        WeakReference weakReference = rx5Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == rx5Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            rx5Var.b = null;
        }
    }

    public static int m(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && v05.O(edgeEffect) != 0.0f) {
            int iRound = Math.round(v05.V(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || v05.O(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round(v05.V(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public final void A(nx5 nx5Var) {
        if (getScrollState() != 2) {
            nx5Var.getClass();
            return;
        }
        OverScroller overScroller = this.A0.z;
        overScroller.getFinalX();
        overScroller.getCurrX();
        nx5Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View B(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 */
    public final boolean C(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.N;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            l22 l22Var = (l22) arrayList.get(i);
            int i2 = l22Var.v;
            if (i2 == 1) {
                boolean zD = l22Var.d(motionEvent.getX(), motionEvent.getY());
                boolean zC = l22Var.c(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zD || zC)) {
                    if (zC) {
                        l22Var.w = 1;
                        l22Var.p = (int) motionEvent.getX();
                    } else if (zD) {
                        l22Var.w = 2;
                        l22Var.m = (int) motionEvent.getY();
                    }
                    l22Var.f(2);
                    if (action != 3) {
                        this.O = l22Var;
                        return true;
                    }
                }
            } else if (i2 != 2) {
                continue;
            } else if (action != 3) {
                this.O = l22Var;
                return true;
            }
        }
        return false;
    }

    public final void D(int[] iArr) {
        t58 t58Var = this.C;
        int iC = t58Var.C();
        if (iC == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iC; i3++) {
            rx5 rx5VarJ = J(t58Var.B(i3));
            if (!rx5VarJ.o()) {
                int iB = rx5VarJ.b();
                if (iB < i) {
                    i = iB;
                }
                if (iB > i2) {
                    i2 = iB;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final rx5 F(int i) {
        rx5 rx5Var = null;
        if (this.c0) {
            return null;
        }
        t58 t58Var = this.C;
        int iG = t58Var.G();
        for (int i2 = 0; i2 < iG; i2++) {
            rx5 rx5VarJ = J(t58Var.F(i2));
            if (rx5VarJ != null && !rx5VarJ.h() && G(rx5VarJ) == i) {
                if (!((ArrayList) t58Var.A).contains(rx5VarJ.a)) {
                    return rx5VarJ;
                }
                rx5Var = rx5VarJ;
            }
        }
        return rx5Var;
    }

    public final int G(rx5 rx5Var) {
        if ((rx5Var.j & 524) == 0 && rx5Var.e()) {
            int i = rx5Var.c;
            ArrayList arrayList = (ArrayList) this.B.c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                j8 j8Var = (j8) arrayList.get(i2);
                int i3 = j8Var.a;
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i4 = j8Var.b;
                        if (i4 <= i) {
                            int i5 = j8Var.d;
                            if (i4 + i5 <= i) {
                                i -= i5;
                            }
                        } else {
                            continue;
                        }
                    } else if (i3 == 8) {
                        int i6 = j8Var.b;
                        if (i6 == i) {
                            i = j8Var.d;
                        } else {
                            if (i6 < i) {
                                i--;
                            }
                            if (j8Var.d <= i) {
                                i++;
                            }
                        }
                    }
                } else if (j8Var.b <= i) {
                    i += j8Var.d;
                }
            }
            return i;
        }
        return -1;
    }

    public final long H(rx5 rx5Var) {
        return this.J.b ? rx5Var.e : rx5Var.c;
    }

    public final rx5 I(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return J(view);
        }
        of7.k(view, " is not a direct child of ", this, "View ");
        return null;
    }

    public final Rect K(View view) {
        dx5 dx5Var = (dx5) view.getLayoutParams();
        boolean z = dx5Var.c;
        Rect rect = dx5Var.b;
        if (!z || (this.D0.g && (dx5Var.a.k() || dx5Var.a.f()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.G;
            rect2.set(0, 0, 0, 0);
            ((zw5) arrayList.get(i)).getClass();
            ((dx5) view.getLayoutParams()).a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        dx5Var.c = false;
        return rect;
    }

    public final boolean L() {
        return !this.R || this.c0 || this.B.l();
    }

    public final boolean M() {
        return this.e0 > 0;
    }

    public final void N(int i) {
        if (this.K == null) {
            return;
        }
        setScrollState(2);
        this.K.p0(i);
        awakenScrollBars();
    }

    public final void O() {
        t58 t58Var = this.C;
        int iG = t58Var.G();
        for (int i = 0; i < iG; i++) {
            ((dx5) t58Var.F(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.z.B;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dx5 dx5Var = (dx5) ((rx5) arrayList.get(i2)).a.getLayoutParams();
            if (dx5Var != null) {
                dx5Var.c = true;
            }
        }
    }

    public final void P(int i, int i2, boolean z) {
        int i3 = i + i2;
        t58 t58Var = this.C;
        int iG = t58Var.G();
        for (int i4 = 0; i4 < iG; i4++) {
            rx5 rx5VarJ = J(t58Var.F(i4));
            if (rx5VarJ != null && !rx5VarJ.o()) {
                int i5 = rx5VarJ.c;
                nx5 nx5Var = this.D0;
                if (i5 >= i3) {
                    rx5VarJ.l(-i2, z);
                    nx5Var.f = true;
                } else if (i5 >= i) {
                    rx5VarJ.a(8);
                    rx5VarJ.l(-i2, z);
                    rx5VarJ.c = i - 1;
                    nx5Var.f = true;
                }
            }
        }
        ox0 ox0Var = this.z;
        ArrayList arrayList = (ArrayList) ox0Var.B;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rx5 rx5Var = (rx5) arrayList.get(size);
            if (rx5Var != null) {
                int i6 = rx5Var.c;
                if (i6 >= i3) {
                    rx5Var.l(-i2, z);
                } else if (i6 >= i) {
                    rx5Var.a(8);
                    ox0Var.h(size);
                }
            }
        }
        requestLayout();
    }

    public final void Q() {
        this.e0++;
    }

    public final void R(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.e0 - 1;
        this.e0 = i2;
        if (i2 < 1) {
            this.e0 = 0;
            if (z) {
                int i3 = this.W;
                this.W = 0;
                if (i3 != 0 && (accessibilityManager = this.b0) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.Q0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    rx5 rx5Var = (rx5) arrayList.get(size);
                    if (rx5Var.a.getParent() == this && !rx5Var.o() && (i = rx5Var.q) != -1) {
                        View view = rx5Var.a;
                        WeakHashMap weakHashMap = nw7.a;
                        view.setImportantForAccessibility(i);
                        rx5Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void S(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.n0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.n0 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.r0 = x;
            this.p0 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.s0 = y;
            this.q0 = y;
        }
    }

    public final void T() {
        if (this.J0 || !this.P) {
            return;
        }
        WeakHashMap weakHashMap = nw7.a;
        postOnAnimation(this.R0);
        this.J0 = true;
    }

    public final void U() {
        boolean z;
        boolean z2 = this.c0;
        k8 k8Var = this.B;
        boolean z3 = false;
        if (z2) {
            k8Var.s((ArrayList) k8Var.c);
            k8Var.s((ArrayList) k8Var.d);
            k8Var.a = 0;
            if (this.d0) {
                this.K.Z();
            }
        }
        if (this.l0 != null && this.K.B0()) {
            k8Var.r();
        } else {
            k8Var.e();
        }
        boolean z4 = this.G0 || this.H0;
        boolean z5 = this.R && this.l0 != null && ((z = this.c0) || z4 || this.K.f) && (!z || this.J.b);
        nx5 nx5Var = this.D0;
        nx5Var.j = z5;
        if (z5 && z4 && !this.c0 && this.l0 != null && this.K.B0()) {
            z3 = true;
        }
        nx5Var.k = z3;
    }

    public final void V(rx5 rx5Var, jl jlVar) {
        rx5Var.j &= -8193;
        boolean z = this.D0.h;
        dz6 dz6Var = this.D;
        if (z && rx5Var.k() && !rx5Var.h() && !rx5Var.o()) {
            ((ky3) dz6Var.y).e(H(rx5Var), rx5Var);
        }
        np6 np6Var = (np6) dz6Var.x;
        ww7 ww7VarA = (ww7) np6Var.get(rx5Var);
        if (ww7VarA == null) {
            ww7VarA = ww7.a();
            np6Var.put(rx5Var, ww7VarA);
        }
        ww7VarA.b = jlVar;
        ww7VarA.a |= 4;
    }

    public final int W(float f, int i) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.h0;
        float f2 = 0.0f;
        if (edgeEffect == null || v05.O(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.j0;
            if (edgeEffect2 != null && v05.O(edgeEffect2) != 0.0f) {
                boolean zCanScrollHorizontally = canScrollHorizontally(1);
                EdgeEffect edgeEffect3 = this.j0;
                if (zCanScrollHorizontally) {
                    edgeEffect3.onRelease();
                } else {
                    float fV = v05.V(edgeEffect3, width, height);
                    if (v05.O(this.j0) == 0.0f) {
                        this.j0.onRelease();
                    }
                    f2 = fV;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollHorizontally2 = canScrollHorizontally(-1);
            EdgeEffect edgeEffect4 = this.h0;
            if (zCanScrollHorizontally2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -v05.V(edgeEffect4, -width, 1.0f - height);
                if (v05.O(this.h0) == 0.0f) {
                    this.h0.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    public final int X(float f, int i) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.i0;
        float f2 = 0.0f;
        if (edgeEffect == null || v05.O(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.k0;
            if (edgeEffect2 != null && v05.O(edgeEffect2) != 0.0f) {
                boolean zCanScrollVertically = canScrollVertically(1);
                EdgeEffect edgeEffect3 = this.k0;
                if (zCanScrollVertically) {
                    edgeEffect3.onRelease();
                } else {
                    float fV = v05.V(edgeEffect3, height, 1.0f - width);
                    if (v05.O(this.k0) == 0.0f) {
                        this.k0.onRelease();
                    }
                    f2 = fV;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollVertically2 = canScrollVertically(-1);
            EdgeEffect edgeEffect4 = this.i0;
            if (zCanScrollVertically2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -v05.V(edgeEffect4, -height, width);
                if (v05.O(this.i0) == 0.0f) {
                    this.i0.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    public final void Y(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.G;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof dx5) {
            dx5 dx5Var = (dx5) layoutParams;
            if (!dx5Var.c) {
                Rect rect2 = dx5Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.K.m0(this, view, this.G, !this.R, view2 == null);
    }

    public final void Z() {
        VelocityTracker velocityTracker = this.o0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        h0(0);
        EdgeEffect edgeEffect = this.h0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.h0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.i0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.i0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.j0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.j0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.k0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.k0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = nw7.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:33:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe */
    /* JADX WARN: Code duplicated, block: B:41:0x0106 */
    public final boolean a0(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        n();
        uw5 uw5Var = this.J;
        int[] iArr = this.P0;
        if (uw5Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            b0(i, i2, iArr);
            i4 = iArr[0];
            i5 = iArr[1];
            i6 = i - i4;
            i7 = i2 - i5;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.M.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        t(i4, i5, i6, i7, this.N0, i3, iArr);
        int i8 = iArr[0];
        int i9 = i6 - i8;
        int i10 = iArr[1];
        int i11 = i7 - i10;
        boolean z3 = (i8 == 0 && i10 == 0) ? false : true;
        int i12 = this.r0;
        int[] iArr2 = this.N0;
        int i13 = iArr2[0];
        this.r0 = i12 - i13;
        int i14 = this.s0;
        int i15 = iArr2[1];
        this.s0 = i14 - i15;
        int[] iArr3 = this.O0;
        iArr3[0] = iArr3[0] + i13;
        iArr3[1] = iArr3[1] + i15;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z = true;
            } else {
                float x = motionEvent.getX();
                float f = i9;
                float y = motionEvent.getY();
                float f2 = i11;
                if (f < 0.0f) {
                    w();
                    z = true;
                    v05.V(this.h0, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    z = true;
                    if (f > 0.0f) {
                        x();
                        v05.V(this.j0, f / getWidth(), y / getHeight());
                    } else {
                        z2 = false;
                    }
                    if (f2 < 0.0f) {
                        y();
                        v05.V(this.i0, (-f2) / getHeight(), x / getWidth());
                    } else if (f2 > 0.0f) {
                        v();
                        v05.V(this.k0, f2 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z2 || f != 0.0f || f2 != 0.0f) {
                        WeakHashMap weakHashMap = nw7.a;
                        postInvalidateOnAnimation();
                    }
                    z2 = z;
                    if (z2) {
                        WeakHashMap weakHashMap2 = nw7.a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = nw7.a;
                        postInvalidateOnAnimation();
                    }
                }
                z2 = z;
                if (f2 < 0.0f) {
                    y();
                    v05.V(this.i0, (-f2) / getHeight(), x / getWidth());
                } else if (f2 > 0.0f) {
                    v();
                    v05.V(this.k0, f2 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z2) {
                    WeakHashMap weakHashMap4 = nw7.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = nw7.a;
                    postInvalidateOnAnimation();
                }
                z2 = z;
                if (z2) {
                    WeakHashMap weakHashMap6 = nw7.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = nw7.a;
                    postInvalidateOnAnimation();
                }
            }
            l(i, i2);
        } else {
            z = true;
        }
        if (i4 != 0 || i5 != 0) {
            u(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z3 && i4 == 0 && i5 == 0) {
            return false;
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        cx5 cx5Var = this.K;
        if (cx5Var != null) {
            cx5Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(int i, int i2, int[] iArr) {
        rx5 rx5Var;
        f0();
        Q();
        int i3 = hd7.a;
        Trace.beginSection("RV Scroll");
        nx5 nx5Var = this.D0;
        A(nx5Var);
        ox0 ox0Var = this.z;
        int iO0 = i != 0 ? this.K.o0(i, ox0Var, nx5Var) : 0;
        int iQ0 = i2 != 0 ? this.K.q0(i2, ox0Var, nx5Var) : 0;
        Trace.endSection();
        t58 t58Var = this.C;
        int iC = t58Var.C();
        for (int i4 = 0; i4 < iC; i4++) {
            View viewB = t58Var.B(i4);
            rx5 rx5VarI = I(viewB);
            if (rx5VarI != null && (rx5Var = rx5VarI.i) != null) {
                View view = rx5Var.a;
                int left = viewB.getLeft();
                int top = viewB.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        R(true);
        g0(false);
        if (iArr != null) {
            iArr[0] = iO0;
            iArr[1] = iQ0;
        }
    }

    public final void c0(int i) {
        zr3 zr3Var;
        if (this.U) {
            return;
        }
        setScrollState(0);
        qx5 qx5Var = this.A0;
        qx5Var.D.removeCallbacks(qx5Var);
        qx5Var.z.abortAnimation();
        cx5 cx5Var = this.K;
        if (cx5Var != null && (zr3Var = cx5Var.e) != null) {
            zr3Var.i();
        }
        cx5 cx5Var2 = this.K;
        if (cx5Var2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            cx5Var2.p0(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof dx5) && this.K.f((dx5) layoutParams);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        cx5 cx5Var = this.K;
        if (cx5Var != null && cx5Var.d()) {
            return this.K.j(this.D0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        cx5 cx5Var = this.K;
        if (cx5Var != null && cx5Var.d()) {
            return this.K.k(this.D0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        cx5 cx5Var = this.K;
        if (cx5Var != null && cx5Var.d()) {
            return this.K.l(this.D0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        cx5 cx5Var = this.K;
        if (cx5Var != null && cx5Var.e()) {
            return this.K.m(this.D0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        cx5 cx5Var = this.K;
        if (cx5Var != null && cx5Var.e()) {
            return this.K.n(this.D0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        cx5 cx5Var = this.K;
        if (cx5Var != null && cx5Var.e()) {
            return this.K.o(this.D0);
        }
        return 0;
    }

    public final boolean d0(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float fO = v05.O(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.x * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = X0;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fO;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((zw5) arrayList.get(i)).b(canvas, this);
        }
        EdgeEffect edgeEffect = this.h0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.E ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.h0;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.i0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.E) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.i0;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.j0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.E ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.j0;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.k0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.E) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.k0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.l0 == null || arrayList.size() <= 0 || !this.l0.f()) ? z : true) {
            WeakHashMap weakHashMap = nw7.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i, int i2, boolean z) {
        cx5 cx5Var = this.K;
        if (cx5Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.U) {
            return;
        }
        if (!cx5Var.d()) {
            i = 0;
        }
        if (!this.K.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().g(i3, 1);
        }
        this.A0.c(i, i2, Integer.MIN_VALUE, null);
    }

    public final void f(rx5 rx5Var) {
        View view = rx5Var.a;
        boolean z = view.getParent() == this;
        this.z.m(I(view));
        boolean zJ = rx5Var.j();
        t58 t58Var = this.C;
        if (zJ) {
            t58Var.r(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            t58Var.q(-1, view, true);
            return;
        }
        int iIndexOfChild = ((RecyclerView) ((rr5) t58Var.y).y).indexOfChild(view);
        if (iIndexOfChild < 0) {
            c82.k(view, "view is not a child, cannot hide ");
        } else {
            ((eg0) t58Var.z).K(iIndexOfChild);
            t58Var.K(view);
        }
    }

    public final void f0() {
        int i = this.S + 1;
        this.S = i;
        if (i != 1 || this.U) {
            return;
        }
        this.T = false;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0154 */
    /* JADX WARN: Code duplicated, block: B:110:0x0156 */
    /* JADX WARN: Code duplicated, block: B:111:0x0158 */
    /* JADX WARN: Code duplicated, block: B:112:0x015a */
    /* JADX WARN: Code duplicated, block: B:114:0x015e */
    /* JADX WARN: Code duplicated, block: B:116:0x0162 */
    /* JADX WARN: Code duplicated, block: B:118:0x0165 */
    /* JADX WARN: Code duplicated, block: B:120:0x0180 */
    /* JADX WARN: Code duplicated, block: B:122:0x0183 */
    /* JADX WARN: Code duplicated, block: B:124:0x0186 */
    /* JADX WARN: Code duplicated, block: B:126:0x0189 */
    /* JADX WARN: Code duplicated, block: B:127:0x018b */
    /* JADX WARN: Code duplicated, block: B:128:0x018d */
    /* JADX WARN: Code duplicated, block: B:131:0x0191 */
    /* JADX WARN: Code duplicated, block: B:132:0x0193 */
    /* JADX WARN: Code duplicated, block: B:133:0x0195 */
    /* JADX WARN: Code duplicated, block: B:24:0x004c */
    /* JADX WARN: Code duplicated, block: B:80:0x010e */
    /* JADX WARN: Code duplicated, block: B:81:0x0110 */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0162, code lost:
    
        if (r16 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0180, code lost:
    
        if (r5 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0183, code lost:
    
        if (r16 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0186, code lost:
    
        if (r5 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x018e, code lost:
    
        if ((r5 * r6) <= 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0196, code lost:
    
        if ((r5 * r6) >= 0) goto L136;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:118:0x0165, please report this as an issue */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View focusSearch(android.view.View r18, int r19) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(zw5 zw5Var) {
        cx5 cx5Var = this.K;
        if (cx5Var != null) {
            cx5Var.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.M;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(zw5Var);
        O();
        requestLayout();
    }

    public final void g0(boolean z) {
        if (this.S < 1) {
            this.S = 1;
        }
        if (!z && !this.U) {
            this.T = false;
        }
        if (this.S == 1) {
            if (z && this.T && !this.U && this.K != null && this.J != null) {
                p();
            }
            if (!this.U) {
                this.T = false;
            }
        }
        this.S--;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        cx5 cx5Var = this.K;
        if (cx5Var != null) {
            return cx5Var.r();
        }
        a66.m("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        cx5 cx5Var = this.K;
        if (cx5Var != null) {
            return cx5Var.s(getContext(), attributeSet);
        }
        a66.m("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public uw5 getAdapter() {
        return this.J;
    }

    @Override // android.view.View
    public int getBaseline() {
        cx5 cx5Var = this.K;
        if (cx5Var == null) {
            return super.getBaseline();
        }
        cx5Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.E;
    }

    public tx5 getCompatAccessibilityDelegate() {
        return this.K0;
    }

    public xw5 getEdgeEffectFactory() {
        return this.g0;
    }

    public yw5 getItemAnimator() {
        return this.l0;
    }

    public int getItemDecorationCount() {
        return this.M.size();
    }

    public cx5 getLayoutManager() {
        return this.K;
    }

    public int getMaxFlingVelocity() {
        return this.w0;
    }

    public int getMinFlingVelocity() {
        return this.v0;
    }

    public long getNanoTime() {
        if (a1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public ex5 getOnFlingListener() {
        return this.u0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.z0;
    }

    public hx5 getRecycledViewPool() {
        return this.z.c();
    }

    public int getScrollState() {
        return this.m0;
    }

    public final void h(fx5 fx5Var) {
        if (this.F0 == null) {
            this.F0 = new ArrayList();
        }
        this.F0.add(fx5Var);
    }

    public final void h0(int i) {
        getScrollingChildHelper().h(i);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (!M()) {
            if (this.f0 > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(z()));
            }
        } else if (str == null) {
            a66.m("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(z()));
        } else {
            a66.m(str);
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.P;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.U;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void k() {
        t58 t58Var = this.C;
        int iG = t58Var.G();
        for (int i = 0; i < iG; i++) {
            rx5 rx5VarJ = J(t58Var.F(i));
            if (!rx5VarJ.o()) {
                rx5VarJ.d = -1;
                rx5VarJ.g = -1;
            }
        }
        ox0 ox0Var = this.z;
        ArrayList arrayList = (ArrayList) ox0Var.z;
        ArrayList arrayList2 = (ArrayList) ox0Var.B;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            rx5 rx5Var = (rx5) arrayList2.get(i2);
            rx5Var.d = -1;
            rx5Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            rx5 rx5Var2 = (rx5) arrayList.get(i3);
            rx5Var2.d = -1;
            rx5Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) ox0Var.A;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                rx5 rx5Var3 = (rx5) ((ArrayList) ox0Var.A).get(i4);
                rx5Var3.d = -1;
                rx5Var3.g = -1;
            }
        }
    }

    public final void l(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.h0;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.h0.onRelease();
            zIsFinished = this.h0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.j0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.j0.onRelease();
            zIsFinished |= this.j0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.i0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.i0.onRelease();
            zIsFinished |= this.i0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.k0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.k0.onRelease();
            zIsFinished |= this.k0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = nw7.a;
            postInvalidateOnAnimation();
        }
    }

    public final void n() {
        if (!this.R || this.c0) {
            int i = hd7.a;
            Trace.beginSection("RV FullInvalidate");
            p();
            Trace.endSection();
            return;
        }
        k8 k8Var = this.B;
        if (k8Var.l()) {
            int i2 = k8Var.a;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (k8Var.l()) {
                    int i3 = hd7.a;
                    Trace.beginSection("RV FullInvalidate");
                    p();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = hd7.a;
            Trace.beginSection("RV PartialInvalidate");
            f0();
            Q();
            k8Var.r();
            if (!this.T) {
                t58 t58Var = this.C;
                int iC = t58Var.C();
                for (int i5 = 0; i5 < iC; i5++) {
                    rx5 rx5VarJ = J(t58Var.B(i5));
                    if (rx5VarJ != null && !rx5VarJ.o() && rx5VarJ.k()) {
                        p();
                    }
                }
                k8Var.d();
            }
            g0(true);
            R(true);
            Trace.endSection();
        }
    }

    public final void o(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = nw7.a;
        setMeasuredDimension(cx5.g(i, paddingRight, getMinimumWidth()), cx5.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.e0 = 0;
        this.P = true;
        this.R = this.R && !isLayoutRequested();
        this.z.e();
        cx5 cx5Var = this.K;
        if (cx5Var != null) {
            cx5Var.g = true;
            cx5Var.R(this);
        }
        this.J0 = false;
        if (a1) {
            ThreadLocal threadLocal = ml2.B;
            ml2 ml2Var = (ml2) threadLocal.get();
            this.B0 = ml2Var;
            if (ml2Var == null) {
                ml2 ml2Var2 = new ml2();
                ml2Var2.x = new ArrayList();
                ml2Var2.A = new ArrayList();
                this.B0 = ml2Var2;
                WeakHashMap weakHashMap = nw7.a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                ml2 ml2Var3 = this.B0;
                ml2Var3.z = (long) (1.0E9f / refreshRate);
                threadLocal.set(ml2Var3);
            }
            this.B0.x.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ml2 ml2Var;
        zr3 zr3Var;
        super.onDetachedFromWindow();
        yw5 yw5Var = this.l0;
        if (yw5Var != null) {
            yw5Var.e();
        }
        int i = 0;
        setScrollState(0);
        qx5 qx5Var = this.A0;
        qx5Var.D.removeCallbacks(qx5Var);
        qx5Var.z.abortAnimation();
        cx5 cx5Var = this.K;
        if (cx5Var != null && (zr3Var = cx5Var.e) != null) {
            zr3Var.i();
        }
        this.P = false;
        cx5 cx5Var2 = this.K;
        if (cx5Var2 != null) {
            cx5Var2.g = false;
            cx5Var2.S(this);
        }
        this.Q0.clear();
        removeCallbacks(this.R0);
        this.D.getClass();
        while (ww7.d.f() != null) {
        }
        ox0 ox0Var = this.z;
        ArrayList arrayList = (ArrayList) ox0Var.B;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            eo7.f(((rx5) arrayList.get(i2)).a);
        }
        ox0Var.f(((RecyclerView) ox0Var.E).J, false);
        while (i < getChildCount()) {
            int i3 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                a66.a();
                return;
            }
            b95 b95Var = (b95) childAt.getTag(com.testranker.android.R.id.pooling_container_listener_holder_tag);
            if (b95Var == null) {
                b95Var = new b95();
                childAt.setTag(com.testranker.android.R.id.pooling_container_listener_holder_tag, b95Var);
            }
            ArrayList arrayList2 = b95Var.a;
            int iK = hl0.K(arrayList2);
            if (-1 < iK) {
                throw d37.h(iK, arrayList2);
            }
            i = i3;
        }
        if (!a1 || (ml2Var = this.B0) == null) {
            return;
        }
        ml2Var.x.remove(this);
        this.B0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zw5) arrayList.get(i)).a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064 */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.K != null && !this.U && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.K.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.K.d()) {
                    axisValue = motionEvent.getAxisValue(10);
                } else {
                    axisValue = 0.0f;
                }
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.K.e()) {
                    f = -axisValue2;
                    axisValue = 0.0f;
                } else if (this.K.d()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                int i = (int) (axisValue * this.x0);
                int i2 = (int) (f * this.y0);
                cx5 cx5Var = this.K;
                if (cx5Var == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return false;
                }
                if (!this.U) {
                    int[] iArr = this.P0;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zD = cx5Var.d();
                    boolean zE = this.K.e();
                    int i3 = zE ? (zD ? 1 : 0) | 2 : zD ? 1 : 0;
                    float y = motionEvent.getY();
                    float x = motionEvent.getX();
                    int iW = i - W(y, i);
                    int iX = i2 - X(x, i2);
                    getScrollingChildHelper().g(i3, 1);
                    if (s(zD ? iW : 0, zE ? iX : 0, 1, this.P0, this.N0)) {
                        iW -= iArr[0];
                        iX -= iArr[1];
                    }
                    a0(zD ? iW : 0, zE ? iX : 0, motionEvent, 1);
                    ml2 ml2Var = this.B0;
                    if (ml2Var != null && (iW != 0 || iX != 0)) {
                        ml2Var.a(this, iW, iX);
                    }
                    h0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.U) {
            this.O = null;
            if (C(motionEvent)) {
                Z();
                setScrollState(0);
                return true;
            }
            cx5 cx5Var = this.K;
            if (cx5Var != null) {
                boolean zD = cx5Var.d();
                boolean zE = this.K.e();
                if (this.o0 == null) {
                    this.o0 = VelocityTracker.obtain();
                }
                this.o0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.V) {
                        this.V = false;
                    }
                    this.n0 = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.r0 = x;
                    this.p0 = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.s0 = y;
                    this.q0 = y;
                    EdgeEffect edgeEffect = this.h0;
                    if (edgeEffect == null || v05.O(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        v05.V(this.h0, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.j0;
                    boolean z3 = z;
                    if (edgeEffect2 != null) {
                        z3 = z;
                        if (v05.O(edgeEffect2) != 0.0f) {
                            z3 = z;
                            if (!canScrollHorizontally(1)) {
                                v05.V(this.j0, 0.0f, motionEvent.getY() / getHeight());
                                z3 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect3 = this.i0;
                    boolean z4 = z3;
                    if (edgeEffect3 != null) {
                        z4 = z3;
                        if (v05.O(edgeEffect3) != 0.0f) {
                            z4 = z3;
                            if (!canScrollVertically(-1)) {
                                v05.V(this.i0, 0.0f, motionEvent.getX() / getWidth());
                                z4 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect4 = this.k0;
                    boolean z5 = z4;
                    if (edgeEffect4 != null) {
                        z5 = z4;
                        if (v05.O(edgeEffect4) != 0.0f) {
                            z5 = z4;
                            if (!canScrollVertically(1)) {
                                v05.V(this.k0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                                z5 = true;
                            }
                        }
                    }
                    if (z5 || this.m0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        h0(1);
                    }
                    int[] iArr = this.O0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zD;
                    if (zE) {
                        i = (zD ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.o0.clear();
                    h0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.n0);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.n0 + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.m0 != 1) {
                        int i2 = x2 - this.p0;
                        int i3 = y2 - this.q0;
                        if (!zD || Math.abs(i2) <= this.t0) {
                            z2 = false;
                        } else {
                            this.r0 = x2;
                            z2 = true;
                        }
                        if (zE && Math.abs(i3) > this.t0) {
                            this.s0 = y2;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    Z();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.n0 = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.r0 = x3;
                    this.p0 = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.s0 = y3;
                    this.q0 = y3;
                } else if (actionMasked == 6) {
                    S(motionEvent);
                }
                if (this.m0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = hd7.a;
        Trace.beginSection("RV OnLayout");
        p();
        Trace.endSection();
        this.R = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        cx5 cx5Var = this.K;
        if (cx5Var == null) {
            o(i, i2);
            return;
        }
        boolean zL = cx5Var.L();
        boolean z = false;
        nx5 nx5Var = this.D0;
        if (zL) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.K.b.o(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.S0 = z;
            if (z || this.J == null) {
                return;
            }
            if (nx5Var.d == 1) {
                q();
            }
            this.K.s0(i, i2);
            nx5Var.i = true;
            r();
            this.K.u0(i, i2);
            if (this.K.x0()) {
                this.K.s0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                nx5Var.i = true;
                r();
                this.K.u0(i, i2);
            }
            this.T0 = getMeasuredWidth();
            this.U0 = getMeasuredHeight();
            return;
        }
        if (this.Q) {
            this.K.b.o(i, i2);
            return;
        }
        if (this.a0) {
            f0();
            Q();
            U();
            R(true);
            if (nx5Var.k) {
                nx5Var.g = true;
            } else {
                this.B.e();
                nx5Var.g = false;
            }
            this.a0 = false;
            g0(false);
        } else if (nx5Var.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        uw5 uw5Var = this.J;
        if (uw5Var != null) {
            nx5Var.e = uw5Var.a();
        } else {
            nx5Var.e = 0;
        }
        f0();
        this.K.b.o(i, i2);
        g0(false);
        nx5Var.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (M()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof kx5)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        kx5 kx5Var = (kx5) parcelable;
        this.A = kx5Var;
        super.onRestoreInstanceState(((z0) kx5Var).x);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        kx5 kx5Var = new kx5(super.onSaveInstanceState());
        kx5 kx5Var2 = this.A;
        if (kx5Var2 != null) {
            kx5Var.z = kx5Var2.z;
            return kx5Var;
        }
        cx5 cx5Var = this.K;
        if (cx5Var != null) {
            kx5Var.z = cx5Var.g0();
            return kx5Var;
        }
        kx5Var.z = null;
        return kx5Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.k0 = null;
        this.i0 = null;
        this.j0 = null;
        this.h0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0344 */
    /* JADX WARN: Code duplicated, block: B:200:0x0386 */
    /* JADX WARN: Code duplicated, block: B:239:0x040e */
    /* JADX WARN: Code duplicated, block: B:302:0x04d4 */
    /* JADX WARN: Code duplicated, block: B:304:0x04da */
    /* JADX WARN: Code duplicated, block: B:305:0x04dc */
    /* JADX WARN: Code duplicated, block: B:306:0x04df */
    /* JADX WARN: Code duplicated, block: B:97:0x01f6 */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03a8, code lost:
    
        if (r3 == 0) goto L308;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v34, types: [cx5] */
    /* JADX WARN: Type inference failed for: r1v17, types: [cm4] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [cm4] */
    /* JADX WARN: Type inference failed for: r3v16, types: [a05] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20, types: [int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:124:0x027d */
    /* JADX WARN: Code duplicated, block: B:163:0x034e */
    /* JADX WARN: Code duplicated, block: B:182:0x038e */
    /* JADX WARN: Code duplicated, block: B:184:0x0391 */
    /* JADX WARN: Code duplicated, block: B:190:0x03a6 */
    /* JADX WARN: Code duplicated, block: B:192:0x03ac */
    /* JADX WARN: Code duplicated, block: B:195:0x03b1 */
    /* JADX WARN: Code duplicated, block: B:198:0x03b9 */
    /* JADX WARN: Code duplicated, block: B:201:0x03c0 */
    /* JADX WARN: Code duplicated, block: B:204:0x03ca */
    /* JADX WARN: Code duplicated, block: B:207:0x03d7 */
    /* JADX WARN: Code duplicated, block: B:210:0x03de */
    /* JADX WARN: Code duplicated, block: B:213:0x03e8 */
    /* JADX WARN: Code duplicated, block: B:215:0x03ed */
    /* JADX WARN: Code duplicated, block: B:243:0x03cd */
    /* JADX WARN: Code duplicated, block: B:244:0x03cd */
    /* JADX WARN: Code duplicated, block: B:245:0x03c8 */
    /* JADX WARN: Code duplicated, block: B:246:0x03eb */
    /* JADX WARN: Code duplicated, block: B:247:0x03e6 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        boolean z;
        long j;
        rx5 rx5Var;
        int i;
        int iB;
        int i2;
        int iMin;
        rx5 rx5VarF;
        View view;
        rx5 rx5VarF2;
        View view2;
        int i3;
        View viewFindViewById;
        View view3;
        boolean z2;
        np6 np6Var;
        jl jlVar;
        boolean zG;
        boolean z3;
        if (this.J == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.K == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        nx5 nx5Var = this.D0;
        boolean z4 = false;
        nx5Var.i = false;
        boolean z5 = true;
        Object[] objArr = this.S0 && !(this.T0 == getWidth() && this.U0 == getHeight());
        this.T0 = 0;
        this.U0 = 0;
        this.S0 = false;
        if (nx5Var.d == 1) {
            q();
            this.K.r0(this);
            r();
        } else {
            k8 k8Var = this.B;
            if ((((ArrayList) k8Var.d).isEmpty() || ((ArrayList) k8Var.c).isEmpty()) && !objArr == true && this.K.n == getWidth() && this.K.o == getHeight()) {
                this.K.r0(this);
            } else {
                this.K.r0(this);
                r();
            }
        }
        nx5Var.a(4);
        f0();
        Q();
        nx5Var.d = 1;
        boolean z6 = nx5Var.j;
        t58 t58Var = this.C;
        ox0 ox0Var = this.z;
        dz6 dz6Var = this.D;
        if (z6) {
            int iC = t58Var.C() - 1;
            while (iC >= 0) {
                rx5 rx5VarJ = J(t58Var.B(iC));
                if (rx5VarJ.o()) {
                    z3 = z5;
                } else {
                    long jH = H(rx5VarJ);
                    this.l0.getClass();
                    jl jlVar2 = new jl();
                    jlVar2.c(rx5VarJ);
                    ky3 ky3Var = (ky3) dz6Var.y;
                    z3 = z5;
                    np6 np6Var2 = (np6) dz6Var.x;
                    rx5 rx5Var2 = (rx5) ky3Var.b(jH);
                    if (rx5Var2 == null || rx5Var2.o()) {
                        dz6Var.a(rx5VarJ, jlVar2);
                    } else {
                        ww7 ww7Var = (ww7) np6Var2.get(rx5Var2);
                        boolean z7 = (ww7Var == null || (ww7Var.a & 1) == 0) ? z4 : z3;
                        ww7 ww7Var2 = (ww7) np6Var2.get(rx5VarJ);
                        boolean z8 = (ww7Var2 == null || (ww7Var2.a & 1) == 0) ? z4 : z3;
                        if (z7 && rx5Var2 == rx5VarJ) {
                            dz6Var.a(rx5VarJ, jlVar2);
                        } else {
                            jl jlVarH = dz6Var.h(rx5Var2, 4);
                            dz6Var.a(rx5VarJ, jlVar2);
                            jl jlVarH2 = dz6Var.h(rx5VarJ, 8);
                            if (jlVarH == null) {
                                int iC2 = t58Var.C();
                                for (int i4 = 0; i4 < iC2; i4++) {
                                    rx5 rx5VarJ2 = J(t58Var.B(i4));
                                    if (rx5VarJ2 != rx5VarJ && H(rx5VarJ2) == jH) {
                                        uw5 uw5Var = this.J;
                                        if (uw5Var == null || !uw5Var.b) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(rx5VarJ2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(rx5VarJ);
                                            a2.j(sb, z());
                                            return;
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(rx5VarJ2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(rx5VarJ);
                                        a2.j(sb2, z());
                                        return;
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + rx5Var2 + " cannot be found but it is necessary for " + rx5VarJ + z());
                            } else {
                                rx5Var2.n(false);
                                if (z7) {
                                    f(rx5Var2);
                                }
                                if (rx5Var2 != rx5VarJ) {
                                    if (z8) {
                                        f(rx5VarJ);
                                    }
                                    rx5Var2.h = rx5VarJ;
                                    f(rx5Var2);
                                    ox0Var.m(rx5Var2);
                                    rx5VarJ.n(false);
                                    rx5VarJ.i = rx5Var2;
                                }
                                if (this.l0.a(rx5Var2, rx5VarJ, jlVarH, jlVarH2)) {
                                    T();
                                }
                            }
                        }
                    }
                }
                iC--;
                z5 = z3;
                z4 = false;
            }
            z = z5;
            np6 np6Var3 = (np6) dz6Var.x;
            int i5 = np6Var3.z - 1;
            while (i5 >= 0) {
                rx5 rx5Var3 = (rx5) np6Var3.f(i5);
                ww7 ww7Var3 = (ww7) np6Var3.h(i5);
                int i6 = ww7Var3.a;
                int i7 = i6 & 3;
                pm4 pm4Var = this.V0;
                if (i7 == 3) {
                    RecyclerView recyclerView = (RecyclerView) pm4Var.y;
                    recyclerView.K.k0(rx5Var3.a, recyclerView.z);
                } else if ((i6 & 1) != 0) {
                    jl jlVar3 = ww7Var3.b;
                    if (jlVar3 == null) {
                        RecyclerView recyclerView2 = (RecyclerView) pm4Var.y;
                        recyclerView2.K.k0(rx5Var3.a, recyclerView2.z);
                    } else {
                        pm4Var.u(rx5Var3, jlVar3, ww7Var3.c);
                    }
                } else if ((i6 & 14) == 14) {
                    pm4Var.t(rx5Var3, ww7Var3.b, ww7Var3.c);
                } else {
                    if ((i6 & 12) == 12) {
                        jl jlVar4 = ww7Var3.b;
                        jl jlVar5 = ww7Var3.c;
                        pm4Var.getClass();
                        rx5Var3.n(false);
                        RecyclerView recyclerView3 = (RecyclerView) pm4Var.y;
                        boolean z9 = recyclerView3.c0;
                        yw5 yw5Var = recyclerView3.l0;
                        if (!z9) {
                            t91 t91Var = (t91) yw5Var;
                            t91Var.getClass();
                            int i8 = jlVar4.a;
                            int i9 = jlVar5.a;
                            if (i8 == i9) {
                                np6Var = np6Var3;
                                if (jlVar4.b == jlVar5.b) {
                                    t91Var.c(rx5Var3);
                                    zG = false;
                                }
                                if (zG) {
                                    recyclerView3.T();
                                }
                            } else {
                                np6Var = np6Var3;
                            }
                            zG = t91Var.g(rx5Var3, i8, jlVar4.b, i9, jlVar5.b);
                            if (zG) {
                                recyclerView3.T();
                            }
                        } else if (yw5Var.a(rx5Var3, rx5Var3, jlVar4, jlVar5)) {
                            recyclerView3.T();
                        }
                        jlVar = null;
                    } else {
                        np6Var = np6Var3;
                        if ((i6 & 4) != 0) {
                            jlVar = null;
                            pm4Var.u(rx5Var3, ww7Var3.b, null);
                        } else {
                            jlVar = null;
                            if ((i6 & 8) != 0) {
                                pm4Var.t(rx5Var3, ww7Var3.b, ww7Var3.c);
                            }
                        }
                    }
                    ww7Var3.a = 0;
                    ww7Var3.b = jlVar;
                    ww7Var3.c = jlVar;
                    ww7.d.c(ww7Var3);
                    i5--;
                    np6Var3 = np6Var;
                }
                np6Var = np6Var3;
                jlVar = null;
                ww7Var3.a = 0;
                ww7Var3.b = jlVar;
                ww7Var3.c = jlVar;
                ww7.d.c(ww7Var3);
                i5--;
                np6Var3 = np6Var;
            }
        } else {
            z = true;
        }
        View view4 = null;
        this.K.j0(ox0Var);
        nx5Var.b = nx5Var.e;
        this.c0 = false;
        this.d0 = false;
        nx5Var.j = false;
        nx5Var.k = false;
        this.K.f = false;
        ArrayList arrayList = (ArrayList) ox0Var.A;
        if (arrayList != null) {
            arrayList.clear();
        }
        cx5 cx5Var = this.K;
        if (cx5Var.k) {
            cx5Var.j = 0;
            cx5Var.k = false;
            ox0Var.n();
        }
        this.K.e0(nx5Var);
        boolean z10 = z;
        R(z10);
        g0(false);
        ((np6) dz6Var.x).clear();
        ((ky3) dz6Var.y).a();
        int[] iArr = this.L0;
        int i10 = iArr[0];
        int i11 = iArr[z10 ? 1 : 0];
        D(iArr);
        if (iArr[0] != i10 || iArr[z10 ? 1 : 0] != i11) {
            u(0, 0);
        }
        if (this.z0 && this.J != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j = nx5Var.m;
                if (j == -1) {
                    rx5Var = null;
                } else {
                    rx5Var = null;
                }
                if (rx5Var != null) {
                    view3 = rx5Var.a;
                    if (!((ArrayList) t58Var.A).contains(view3)) {
                        if (t58Var.C() > 0) {
                            i = nx5Var.l;
                            if (i == -1) {
                                i = 0;
                            }
                            iB = nx5Var.b();
                            i2 = i;
                            while (true) {
                                if (i2 < iB) {
                                    rx5VarF2 = F(i2);
                                    if (rx5VarF2 != null) {
                                        view2 = rx5VarF2.a;
                                        if (view2.hasFocusable()) {
                                            view4 = view2;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iB, i) - 1; iMin >= 0; iMin--) {
                                    rx5VarF = F(iMin);
                                    if (rx5VarF == null) {
                                        break;
                                        break;
                                    }
                                    view = rx5VarF.a;
                                    if (view.hasFocusable()) {
                                        view4 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (t58Var.C() > 0) {
                        i = nx5Var.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = nx5Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                rx5VarF2 = F(i2);
                                if (rx5VarF2 != null) {
                                    view2 = rx5VarF2.a;
                                    if (view2.hasFocusable()) {
                                        view4 = view2;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                rx5VarF = F(iMin);
                                if (rx5VarF == null) {
                                    break;
                                    break;
                                }
                                view = rx5VarF.a;
                                if (view.hasFocusable()) {
                                    view4 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (t58Var.C() > 0) {
                    i = nx5Var.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = nx5Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            rx5VarF2 = F(i2);
                            if (rx5VarF2 != null) {
                                view2 = rx5VarF2.a;
                                if (view2.hasFocusable()) {
                                    view4 = view2;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            rx5VarF = F(iMin);
                            if (rx5VarF == null) {
                                break;
                                break;
                            }
                            view = rx5VarF.a;
                            if (view.hasFocusable()) {
                                view4 = view;
                                break;
                            }
                        }
                    }
                }
                if (view4 != null) {
                    i3 = nx5Var.n;
                    if (i3 != -1) {
                        view4 = viewFindViewById;
                    }
                    view4.requestFocus();
                }
            } else if (((ArrayList) t58Var.A).contains(getFocusedChild())) {
                j = nx5Var.m;
                if (j == -1 && (z2 = this.J.b) && z2) {
                    int iG = t58Var.G();
                    rx5Var = null;
                    for (int i12 = 0; i12 < iG; i12++) {
                        rx5 rx5VarJ3 = J(t58Var.F(i12));
                        if (rx5VarJ3 != null && !rx5VarJ3.h() && rx5VarJ3.e == j) {
                            if (!((ArrayList) t58Var.A).contains(rx5VarJ3.a)) {
                                rx5Var = rx5VarJ3;
                                break;
                            }
                            rx5Var = rx5VarJ3;
                        }
                    }
                } else {
                    rx5Var = null;
                }
                if (rx5Var != null) {
                    view3 = rx5Var.a;
                    if (!((ArrayList) t58Var.A).contains(view3) && view3.hasFocusable()) {
                        view4 = view3;
                    } else if (t58Var.C() > 0) {
                        i = nx5Var.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = nx5Var.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                rx5VarF2 = F(i2);
                                if (rx5VarF2 != null) {
                                    view2 = rx5VarF2.a;
                                    if (view2.hasFocusable()) {
                                        view4 = view2;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                rx5VarF = F(iMin);
                                if (rx5VarF == null) {
                                    break;
                                }
                                view = rx5VarF.a;
                                if (view.hasFocusable()) {
                                    view4 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (t58Var.C() > 0) {
                    i = nx5Var.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = nx5Var.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            rx5VarF2 = F(i2);
                            if (rx5VarF2 != null) {
                                view2 = rx5VarF2.a;
                                if (view2.hasFocusable()) {
                                    view4 = view2;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            rx5VarF = F(iMin);
                            if (rx5VarF == null) {
                                break;
                                break;
                            }
                            view = rx5VarF.a;
                            if (view.hasFocusable()) {
                                view4 = view;
                                break;
                            }
                        }
                    }
                }
                if (view4 != null) {
                    i3 = nx5Var.n;
                    if (i3 != -1 && (viewFindViewById = view4.findViewById(i3)) != null && viewFindViewById.isFocusable()) {
                        view4 = viewFindViewById;
                    }
                    view4.requestFocus();
                }
            }
        }
        nx5Var.m = -1L;
        nx5Var.l = -1;
        nx5Var.n = -1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066 */
    public final void q() {
        int iG;
        ww7 ww7Var;
        View viewB;
        nx5 nx5Var = this.D0;
        nx5Var.a(1);
        A(nx5Var);
        nx5Var.i = false;
        f0();
        dz6 dz6Var = this.D;
        np6 np6Var = (np6) dz6Var.x;
        np6 np6Var2 = (np6) dz6Var.x;
        np6Var.clear();
        ky3 ky3Var = (ky3) dz6Var.y;
        ky3Var.a();
        Q();
        U();
        rx5 rx5VarI = null;
        View focusedChild = (this.z0 && hasFocus() && this.J != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewB = B(focusedChild)) != null) {
            rx5VarI = I(viewB);
        }
        if (rx5VarI == null) {
            nx5Var.m = -1L;
            nx5Var.l = -1;
            nx5Var.n = -1;
        } else {
            nx5Var.m = this.J.b ? rx5VarI.e : -1L;
            if (this.c0) {
                iG = -1;
            } else if (rx5VarI.h()) {
                iG = rx5VarI.d;
            } else {
                RecyclerView recyclerView = rx5VarI.r;
                if (recyclerView == null) {
                    iG = -1;
                } else {
                    iG = recyclerView.G(rx5VarI);
                }
            }
            nx5Var.l = iG;
            View focusedChild2 = rx5VarI.a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            nx5Var.n = id;
        }
        nx5Var.h = nx5Var.j && this.H0;
        this.H0 = false;
        this.G0 = false;
        nx5Var.g = nx5Var.k;
        nx5Var.e = this.J.a();
        D(this.L0);
        boolean z = nx5Var.j;
        t58 t58Var = this.C;
        if (z) {
            int iC = t58Var.C();
            for (int i = 0; i < iC; i++) {
                rx5 rx5VarJ = J(t58Var.B(i));
                if (!rx5VarJ.o() && (!rx5VarJ.f() || this.J.b)) {
                    yw5 yw5Var = this.l0;
                    yw5.b(rx5VarJ);
                    rx5VarJ.c();
                    yw5Var.getClass();
                    jl jlVar = new jl();
                    jlVar.c(rx5VarJ);
                    ww7 ww7VarA = (ww7) np6Var2.get(rx5VarJ);
                    if (ww7VarA == null) {
                        ww7VarA = ww7.a();
                        np6Var2.put(rx5VarJ, ww7VarA);
                    }
                    ww7VarA.b = jlVar;
                    ww7VarA.a |= 4;
                    if (nx5Var.h && rx5VarJ.k() && !rx5VarJ.h() && !rx5VarJ.o() && !rx5VarJ.f()) {
                        ky3Var.e(H(rx5VarJ), rx5VarJ);
                    }
                }
            }
        }
        if (nx5Var.k) {
            int iG2 = t58Var.G();
            for (int i2 = 0; i2 < iG2; i2++) {
                rx5 rx5VarJ2 = J(t58Var.F(i2));
                if (!rx5VarJ2.o() && rx5VarJ2.d == -1) {
                    rx5VarJ2.d = rx5VarJ2.c;
                }
            }
            boolean z2 = nx5Var.f;
            nx5Var.f = false;
            this.K.d0(this.z, nx5Var);
            nx5Var.f = z2;
            for (int i3 = 0; i3 < t58Var.C(); i3++) {
                rx5 rx5VarJ3 = J(t58Var.B(i3));
                if (!rx5VarJ3.o() && ((ww7Var = (ww7) np6Var2.get(rx5VarJ3)) == null || (ww7Var.a & 4) == 0)) {
                    yw5.b(rx5VarJ3);
                    boolean z3 = (rx5VarJ3.j & 8192) != 0;
                    yw5 yw5Var2 = this.l0;
                    rx5VarJ3.c();
                    yw5Var2.getClass();
                    jl jlVar2 = new jl();
                    jlVar2.c(rx5VarJ3);
                    if (z3) {
                        V(rx5VarJ3, jlVar2);
                    } else {
                        ww7 ww7VarA2 = (ww7) np6Var2.get(rx5VarJ3);
                        if (ww7VarA2 == null) {
                            ww7VarA2 = ww7.a();
                            np6Var2.put(rx5VarJ3, ww7VarA2);
                        }
                        ww7VarA2.a |= 2;
                        ww7VarA2.b = jlVar2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        R(true);
        g0(false);
        nx5Var.d = 2;
    }

    public final void r() {
        f0();
        Q();
        nx5 nx5Var = this.D0;
        nx5Var.a(6);
        this.B.e();
        nx5Var.e = this.J.a();
        nx5Var.c = 0;
        if (this.A != null) {
            uw5 uw5Var = this.J;
            int iY = bv0.y(uw5Var.c);
            if (iY == 1 ? uw5Var.a() > 0 : iY != 2) {
                Parcelable parcelable = this.A.z;
                if (parcelable != null) {
                    this.K.f0(parcelable);
                }
                this.A = null;
            }
        }
        nx5Var.g = false;
        this.K.d0(this.z, nx5Var);
        nx5Var.f = false;
        nx5Var.j = nx5Var.j && this.l0 != null;
        nx5Var.d = 4;
        R(true);
        g0(false);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        rx5 rx5VarJ = J(view);
        if (rx5VarJ != null) {
            if (rx5VarJ.j()) {
                rx5VarJ.j &= -257;
            } else if (!rx5VarJ.o()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(rx5VarJ);
                q80.f(sb, z());
                return;
            }
        }
        view.clearAnimation();
        J(view);
        uw5 uw5Var = this.J;
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        zr3 zr3Var = this.K.e;
        if ((zr3Var == null || !zr3Var.e) && !M() && view2 != null) {
            Y(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.K.m0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.N;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((l22) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.S != 0 || this.U) {
            this.T = true;
        } else {
            super.requestLayout();
        }
    }

    public final boolean s(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        cx5 cx5Var = this.K;
        if (cx5Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.U) {
            return;
        }
        boolean zD = cx5Var.d();
        boolean zE = this.K.e();
        if (zD || zE) {
            if (!zD) {
                i = 0;
            }
            if (!zE) {
                i2 = 0;
            }
            a0(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!M()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.W |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(tx5 tx5Var) {
        this.K0 = tx5Var;
        nw7.p(this, tx5Var);
    }

    public void setAdapter(uw5 uw5Var) {
        setLayoutFrozen(false);
        uw5 uw5Var2 = this.J;
        jx5 jx5Var = this.y;
        if (uw5Var2 != null) {
            uw5Var2.a.unregisterObserver(jx5Var);
            this.J.getClass();
        }
        yw5 yw5Var = this.l0;
        if (yw5Var != null) {
            yw5Var.e();
        }
        cx5 cx5Var = this.K;
        ox0 ox0Var = this.z;
        if (cx5Var != null) {
            cx5Var.i0(ox0Var);
            this.K.j0(ox0Var);
        }
        ((ArrayList) ox0Var.z).clear();
        ox0Var.g();
        k8 k8Var = this.B;
        k8Var.s((ArrayList) k8Var.c);
        k8Var.s((ArrayList) k8Var.d);
        k8Var.a = 0;
        uw5 uw5Var3 = this.J;
        this.J = uw5Var;
        if (uw5Var != null) {
            uw5Var.a.registerObserver(jx5Var);
        }
        cx5 cx5Var2 = this.K;
        if (cx5Var2 != null) {
            cx5Var2.Q();
        }
        uw5 uw5Var4 = this.J;
        ((ArrayList) ox0Var.z).clear();
        ox0Var.g();
        ox0Var.f(uw5Var3, true);
        hx5 hx5VarC = ox0Var.c();
        if (uw5Var3 != null) {
            hx5VarC.b--;
        }
        if (hx5VarC.b == 0) {
            SparseArray sparseArray = hx5VarC.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                gx5 gx5Var = (gx5) sparseArray.valueAt(i);
                Iterator it = gx5Var.a.iterator();
                while (it.hasNext()) {
                    eo7.f(((rx5) it.next()).a);
                }
                gx5Var.a.clear();
            }
        }
        if (uw5Var4 != null) {
            hx5VarC.b++;
        }
        ox0Var.e();
        this.D0.f = true;
        this.d0 |= false;
        this.c0 = true;
        t58 t58Var = this.C;
        int iG = t58Var.G();
        for (int i2 = 0; i2 < iG; i2++) {
            rx5 rx5VarJ = J(t58Var.F(i2));
            if (rx5VarJ != null && !rx5VarJ.o()) {
                rx5VarJ.a(6);
            }
        }
        O();
        ArrayList arrayList = (ArrayList) ox0Var.B;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            rx5 rx5Var = (rx5) arrayList.get(i3);
            if (rx5Var != null) {
                rx5Var.a(6);
                rx5Var.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            }
        }
        uw5 uw5Var5 = ((RecyclerView) ox0Var.E).J;
        if (uw5Var5 == null || !uw5Var5.b) {
            ox0Var.g();
        }
        requestLayout();
    }

    public void setChildDrawingOrderCallback(ww5 ww5Var) {
        if (ww5Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.E) {
            this.k0 = null;
            this.i0 = null;
            this.j0 = null;
            this.h0 = null;
        }
        this.E = z;
        super.setClipToPadding(z);
        if (this.R) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(xw5 xw5Var) {
        xw5Var.getClass();
        this.g0 = xw5Var;
        this.k0 = null;
        this.i0 = null;
        this.j0 = null;
        this.h0 = null;
    }

    public void setHasFixedSize(boolean z) {
        this.Q = z;
    }

    public void setItemAnimator(yw5 yw5Var) {
        yw5 yw5Var2 = this.l0;
        if (yw5Var2 != null) {
            yw5Var2.e();
            this.l0.a = null;
        }
        this.l0 = yw5Var;
        if (yw5Var != null) {
            yw5Var.a = this.I0;
        }
    }

    public void setItemViewCacheSize(int i) {
        ox0 ox0Var = this.z;
        ox0Var.x = i;
        ox0Var.n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(cx5 cx5Var) {
        RecyclerView recyclerView;
        zr3 zr3Var;
        if (cx5Var == this.K) {
            return;
        }
        setScrollState(0);
        qx5 qx5Var = this.A0;
        qx5Var.D.removeCallbacks(qx5Var);
        qx5Var.z.abortAnimation();
        cx5 cx5Var2 = this.K;
        if (cx5Var2 != null && (zr3Var = cx5Var2.e) != null) {
            zr3Var.i();
        }
        cx5 cx5Var3 = this.K;
        ox0 ox0Var = this.z;
        if (cx5Var3 != null) {
            yw5 yw5Var = this.l0;
            if (yw5Var != null) {
                yw5Var.e();
            }
            this.K.i0(ox0Var);
            this.K.j0(ox0Var);
            ((ArrayList) ox0Var.z).clear();
            ox0Var.g();
            if (this.P) {
                cx5 cx5Var4 = this.K;
                cx5Var4.g = false;
                cx5Var4.S(this);
            }
            this.K.v0(null);
            this.K = null;
        } else {
            ((ArrayList) ox0Var.z).clear();
            ox0Var.g();
        }
        t58 t58Var = this.C;
        ((eg0) t58Var.z).J();
        ArrayList arrayList = (ArrayList) t58Var.A;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = (RecyclerView) ((rr5) t58Var.y).y;
            if (size < 0) {
                break;
            }
            rx5 rx5VarJ = J((View) arrayList.get(size));
            if (rx5VarJ != null) {
                int i = rx5VarJ.p;
                if (recyclerView.M()) {
                    rx5VarJ.q = i;
                    recyclerView.Q0.add(rx5VarJ);
                } else {
                    View view = rx5VarJ.a;
                    WeakHashMap weakHashMap = nw7.a;
                    view.setImportantForAccessibility(i);
                }
                rx5VarJ.p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            J(childAt);
            uw5 uw5Var = recyclerView.J;
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.K = cx5Var;
        if (cx5Var != null) {
            if (cx5Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(cx5Var);
                String strZ = cx5Var.b.z();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(strZ);
                throw new IllegalArgumentException(sb.toString());
            }
            cx5Var.v0(this);
            if (this.P) {
                cx5 cx5Var5 = this.K;
                cx5Var5.g = true;
                cx5Var5.R(this);
            }
        }
        ox0Var.n();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            p70.s("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        cm4 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = nw7.a;
            viewGroup.stopNestedScroll();
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(ex5 ex5Var) {
        this.u0 = ex5Var;
    }

    @Deprecated
    public void setOnScrollListener(fx5 fx5Var) {
        this.E0 = fx5Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.z0 = z;
    }

    public void setRecycledViewPool(hx5 hx5Var) {
        ox0 ox0Var = this.z;
        RecyclerView recyclerView = (RecyclerView) ox0Var.E;
        ox0Var.f(recyclerView.J, false);
        hx5 hx5Var2 = (hx5) ox0Var.D;
        if (hx5Var2 != null) {
            hx5Var2.b--;
        }
        ox0Var.D = hx5Var;
        if (hx5Var != null && recyclerView.getAdapter() != null) {
            ((hx5) ox0Var.D).b++;
        }
        ox0Var.e();
    }

    public void setScrollState(int i) {
        zr3 zr3Var;
        if (i == this.m0) {
            return;
        }
        this.m0 = i;
        if (i != 2) {
            qx5 qx5Var = this.A0;
            qx5Var.D.removeCallbacks(qx5Var);
            qx5Var.z.abortAnimation();
            cx5 cx5Var = this.K;
            if (cx5Var != null && (zr3Var = cx5Var.e) != null) {
                zr3Var.i();
            }
        }
        cx5 cx5Var2 = this.K;
        if (cx5Var2 != null) {
            cx5Var2.h0(i);
        }
        fx5 fx5Var = this.E0;
        if (fx5Var != null) {
            fx5Var.a(this, i);
        }
        ArrayList arrayList = this.F0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((fx5) this.F0.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.t0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.t0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(px5 px5Var) {
        this.z.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        zr3 zr3Var;
        if (z != this.U) {
            i("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.U = false;
                if (this.T && this.K != null && this.J != null) {
                    requestLayout();
                }
                this.T = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.U = true;
            this.V = true;
            setScrollState(0);
            qx5 qx5Var = this.A0;
            qx5Var.D.removeCallbacks(qx5Var);
            qx5Var.z.abortAnimation();
            cx5 cx5Var = this.K;
            if (cx5Var == null || (zr3Var = cx5Var.e) == null) {
                return;
            }
            zr3Var.i();
        }
    }

    public final void t(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void u(int i, int i2) {
        this.f0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        fx5 fx5Var = this.E0;
        if (fx5Var != null) {
            fx5Var.b(this, i, i2);
        }
        ArrayList arrayList = this.F0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((fx5) this.F0.get(size)).b(this, i, i2);
            }
        }
        this.f0--;
    }

    public final void v() {
        if (this.k0 != null) {
            return;
        }
        ((ox5) this.g0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.k0 = edgeEffect;
        if (this.E) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void w() {
        if (this.h0 != null) {
            return;
        }
        ((ox5) this.g0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.h0 = edgeEffect;
        if (this.E) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.j0 != null) {
            return;
        }
        ((ox5) this.g0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.j0 = edgeEffect;
        if (this.E) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void y() {
        if (this.i0 != null) {
            return;
        }
        ((ox5) this.g0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.i0 = edgeEffect;
        if (this.E) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String z() {
        return " " + super.toString() + ", adapter:" + this.J + ", layout:" + this.K + ", context:" + getContext();
    }

    @Deprecated
    public void setRecyclerListener(ix5 ix5Var) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        cx5 cx5Var = this.K;
        if (cx5Var != null) {
            return cx5Var.t(layoutParams);
        }
        a66.m("RecyclerView has no LayoutManager".concat(z()));
        return null;
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.testranker.android.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
