package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class cx5 {
    public t58 a;
    public RecyclerView b;
    public final b57 c;
    public final b57 d;
    public zr3 e;
    public boolean f;
    public boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;

    public cx5() {
        ax5 ax5Var = new ax5(this);
        r21 r21Var = new r21(this);
        this.c = new b57(ax5Var);
        this.d = new b57(r21Var);
        this.f = false;
        this.g = false;
        this.h = true;
        this.i = true;
    }

    public static int A(View view) {
        Rect rect = ((dx5) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int H(View view) {
        return ((dx5) view.getLayoutParams()).a.b();
    }

    public static bx5 I(Context context, AttributeSet attributeSet, int i, int i2) {
        bx5 bx5Var = new bx5();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ci5.a, i, i2);
        bx5Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        bx5Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        bx5Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        bx5Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return bx5Var;
    }

    public static boolean M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void N(View view, int i, int i2, int i3, int i4) {
        dx5 dx5Var = (dx5) view.getLayoutParams();
        Rect rect = dx5Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) dx5Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) dx5Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) dx5Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) dx5Var).bottomMargin);
    }

    public static int g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a */
    /* JADX WARN: Code duplicated, block: B:14:0x0022 */
    /* JADX WARN: Code duplicated, block: B:5:0x0010 */
    public static int w(boolean z, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static int z(View view) {
        Rect rect = ((dx5) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public final void A0(zr3 zr3Var) {
        zr3 zr3Var2 = this.e;
        if (zr3Var2 != null && zr3Var != zr3Var2 && zr3Var2.e) {
            zr3Var2.i();
        }
        this.e = zr3Var;
        RecyclerView recyclerView = this.b;
        qx5 qx5Var = recyclerView.A0;
        qx5Var.D.removeCallbacks(qx5Var);
        qx5Var.z.abortAnimation();
        if (zr3Var.h) {
            Log.w("RecyclerView", "An instance of " + zr3Var.getClass().getSimpleName() + " was started more than once. Each instance of" + zr3Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        zr3Var.b = recyclerView;
        zr3Var.c = this;
        int i = zr3Var.a;
        if (i == -1) {
            p70.s("Invalid target position");
            return;
        }
        recyclerView.D0.a = i;
        zr3Var.e = true;
        zr3Var.d = true;
        zr3Var.f = recyclerView.K.q(i);
        zr3Var.b.A0.b();
        zr3Var.h = true;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        uw5 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public boolean B0() {
        return false;
    }

    public final int C() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = nw7.a;
        return recyclerView.getLayoutDirection();
    }

    public final int D() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int F() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int J(ox0 ox0Var, nx5 nx5Var) {
        return -1;
    }

    public final void K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((dx5) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.I;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean L();

    public void O(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iC = recyclerView.C.C();
            for (int i2 = 0; i2 < iC; i2++) {
                recyclerView.C.B(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void P(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iC = recyclerView.C.C();
            for (int i2 = 0; i2 < iC; i2++) {
                recyclerView.C.B(i2).offsetTopAndBottom(i);
            }
        }
    }

    public abstract void S(RecyclerView recyclerView);

    public abstract View T(View view, int i, ox0 ox0Var, nx5 nx5Var);

    public void U(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        ox0 ox0Var = recyclerView.z;
        nx5 nx5Var = recyclerView.D0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        uw5 uw5Var = this.b.J;
        if (uw5Var != null) {
            accessibilityEvent.setItemCount(uw5Var.a());
        }
    }

    public void V(ox0 ox0Var, nx5 nx5Var, v5 v5Var) {
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            v5Var.a(8192);
            v5Var.p(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            v5Var.a(4096);
            v5Var.p(true);
        }
        v5Var.a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(J(ox0Var, nx5Var), x(ox0Var, nx5Var), false, 0));
    }

    public final void W(v5 v5Var, View view) {
        rx5 rx5VarJ = RecyclerView.J(view);
        if (rx5VarJ == null || rx5VarJ.h()) {
            return;
        }
        t58 t58Var = this.a;
        if (((ArrayList) t58Var.A).contains(rx5VarJ.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        X(recyclerView.z, recyclerView.D0, view, v5Var);
    }

    public final void b(int i, View view, boolean z) {
        rx5 rx5VarJ = RecyclerView.J(view);
        if (z || rx5VarJ.h()) {
            np6 np6Var = (np6) this.b.D.x;
            ww7 ww7VarA = (ww7) np6Var.get(rx5VarJ);
            if (ww7VarA == null) {
                ww7VarA = ww7.a();
                np6Var.put(rx5VarJ, ww7VarA);
            }
            ww7VarA.a |= 1;
        } else {
            this.b.D.k(rx5VarJ);
        }
        dx5 dx5Var = (dx5) view.getLayoutParams();
        if (rx5VarJ.p() || rx5VarJ.i()) {
            if (rx5VarJ.i()) {
                rx5VarJ.n.m(rx5VarJ);
            } else {
                rx5VarJ.j &= -33;
            }
            this.a.r(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            t58 t58Var = this.a;
            if (parent == recyclerView) {
                eg0 eg0Var = (eg0) t58Var.z;
                int iIndexOfChild = ((RecyclerView) ((rr5) t58Var.y).y).indexOfChild(view);
                int iZ = (iIndexOfChild == -1 || eg0Var.C(iIndexOfChild)) ? -1 : iIndexOfChild - eg0Var.z(iIndexOfChild);
                if (i == -1) {
                    i = this.a.C();
                }
                if (iZ == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.z());
                }
                if (iZ != i) {
                    cx5 cx5Var = this.b.K;
                    View viewU = cx5Var.u(iZ);
                    if (viewU == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iZ + cx5Var.b.toString());
                    }
                    cx5Var.u(iZ);
                    cx5Var.a.z(iZ);
                    dx5 dx5Var2 = (dx5) viewU.getLayoutParams();
                    rx5 rx5VarJ2 = RecyclerView.J(viewU);
                    boolean zH = rx5VarJ2.h();
                    RecyclerView recyclerView2 = cx5Var.b;
                    if (zH) {
                        np6 np6Var2 = (np6) recyclerView2.D.x;
                        ww7 ww7VarA2 = (ww7) np6Var2.get(rx5VarJ2);
                        if (ww7VarA2 == null) {
                            ww7VarA2 = ww7.a();
                            np6Var2.put(rx5VarJ2, ww7VarA2);
                        }
                        ww7VarA2.a = 1 | ww7VarA2.a;
                    } else {
                        recyclerView2.D.k(rx5VarJ2);
                    }
                    cx5Var.a.r(viewU, i, dx5Var2, rx5VarJ2.h());
                }
            } else {
                t58Var.q(i, view, false);
                dx5Var.c = true;
                zr3 zr3Var = this.e;
                if (zr3Var != null && zr3Var.e) {
                    zr3Var.b.getClass();
                    rx5 rx5VarJ3 = RecyclerView.J(view);
                    if ((rx5VarJ3 != null ? rx5VarJ3.b() : -1) == zr3Var.a) {
                        zr3Var.f = view;
                    }
                }
            }
        }
        if (dx5Var.d) {
            rx5VarJ.a.invalidate();
            dx5Var.d = false;
        }
    }

    public void c(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public abstract boolean d();

    public abstract void d0(ox0 ox0Var, nx5 nx5Var);

    public abstract boolean e();

    public abstract void e0(nx5 nx5Var);

    public boolean f(dx5 dx5Var) {
        return dx5Var != null;
    }

    public Parcelable g0() {
        return null;
    }

    public final void i0(ox0 ox0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.J(u(iV)).o()) {
                View viewU = u(iV);
                l0(iV);
                ox0Var.i(viewU);
            }
        }
    }

    public abstract int j(nx5 nx5Var);

    public final void j0(ox0 ox0Var) {
        ArrayList arrayList;
        int size = ((ArrayList) ox0Var.z).size();
        int i = size - 1;
        while (true) {
            arrayList = (ArrayList) ox0Var.z;
            if (i < 0) {
                break;
            }
            View view = ((rx5) arrayList.get(i)).a;
            rx5 rx5VarJ = RecyclerView.J(view);
            if (!rx5VarJ.o()) {
                rx5VarJ.n(false);
                if (rx5VarJ.j()) {
                    this.b.removeDetachedView(view, false);
                }
                yw5 yw5Var = this.b.l0;
                if (yw5Var != null) {
                    yw5Var.d(rx5VarJ);
                }
                rx5VarJ.n(true);
                rx5 rx5VarJ2 = RecyclerView.J(view);
                rx5VarJ2.n = null;
                rx5VarJ2.o = false;
                rx5VarJ2.j &= -33;
                ox0Var.j(rx5VarJ2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) ox0Var.A;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public abstract int k(nx5 nx5Var);

    public final void k0(View view, ox0 ox0Var) {
        t58 t58Var = this.a;
        rr5 rr5Var = (rr5) t58Var.y;
        int iIndexOfChild = ((RecyclerView) rr5Var.y).indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((eg0) t58Var.z).I(iIndexOfChild)) {
                t58Var.V(view);
            }
            rr5Var.U(iIndexOfChild);
        }
        ox0Var.i(view);
    }

    public abstract int l(nx5 nx5Var);

    public final void l0(int i) {
        if (u(i) != null) {
            t58 t58Var = this.a;
            int iE = t58Var.E(i);
            rr5 rr5Var = (rr5) t58Var.y;
            View childAt = ((RecyclerView) rr5Var.y).getChildAt(iE);
            if (childAt == null) {
                return;
            }
            if (((eg0) t58Var.z).I(iE)) {
                t58Var.V(childAt);
            }
            rr5Var.U(iE);
        }
    }

    public abstract int m(nx5 nx5Var);

    /* JADX WARN: Code duplicated, block: B:28:0x00ae */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba */
    public boolean m0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iE = E();
        int iG = G();
        int iF = this.n - F();
        int iD = this.o - D();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iE;
        int iMin = Math.min(0, i);
        int i2 = top - iG;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iF;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iD);
        if (C() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iE2 = E();
                int iG2 = G();
                int iF2 = this.n - F();
                int iD2 = this.o - D();
                Rect rect2 = this.b.G;
                y(focusedChild, rect2);
                if (rect2.left - i4 < iF2 && rect2.right - i4 > iE2 && rect2.top - i5 < iD2 && rect2.bottom - i5 > iG2) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                        return true;
                    }
                    recyclerView.e0(i4, i5, false);
                    return true;
                }
            }
        } else if (i4 == 0 || i5 != 0) {
            if (z) {
                recyclerView.scrollBy(i4, i5);
                return true;
            }
            recyclerView.e0(i4, i5, false);
            return true;
        }
        return false;
    }

    public abstract int n(nx5 nx5Var);

    public final void n0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int o(nx5 nx5Var);

    public abstract int o0(int i, ox0 ox0Var, nx5 nx5Var);

    public final void p(ox0 ox0Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            rx5 rx5VarJ = RecyclerView.J(viewU);
            if (!rx5VarJ.o()) {
                if (!rx5VarJ.f() || rx5VarJ.h() || this.b.J.b) {
                    u(iV);
                    this.a.z(iV);
                    ox0Var.k(viewU);
                    this.b.D.k(rx5VarJ);
                } else {
                    l0(iV);
                    ox0Var.j(rx5VarJ);
                }
            }
        }
    }

    public abstract void p0(int i);

    public View q(int i) {
        int iV = v();
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = u(i2);
            rx5 rx5VarJ = RecyclerView.J(viewU);
            if (rx5VarJ != null && rx5VarJ.b() == i && !rx5VarJ.o() && (this.b.D0.g || !rx5VarJ.h())) {
                return viewU;
            }
        }
        return null;
    }

    public abstract int q0(int i, ox0 ox0Var, nx5 nx5Var);

    public abstract dx5 r();

    public final void r0(RecyclerView recyclerView) {
        s0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public dx5 s(Context context, AttributeSet attributeSet) {
        return new dx5(context, attributeSet);
    }

    public final void s0(int i, int i2) {
        this.n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.l = mode;
        if (mode == 0 && !RecyclerView.Y0) {
            this.n = 0;
        }
        this.o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.m = mode2;
        if (mode2 != 0 || RecyclerView.Y0) {
            return;
        }
        this.o = 0;
    }

    public dx5 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof dx5) {
            return new dx5((dx5) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new dx5((ViewGroup.MarginLayoutParams) layoutParams) : new dx5(layoutParams);
    }

    public void t0(Rect rect, int i, int i2) {
        int iF = F() + E() + rect.width();
        int iD = D() + G() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = nw7.a;
        this.b.setMeasuredDimension(g(i, iF, recyclerView.getMinimumWidth()), g(i2, iD, this.b.getMinimumHeight()));
    }

    public final View u(int i) {
        t58 t58Var = this.a;
        if (t58Var != null) {
            return t58Var.B(i);
        }
        return null;
    }

    public final void u0(int i, int i2) {
        int iV = v();
        if (iV == 0) {
            this.b.o(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iV; i7++) {
            View viewU = u(i7);
            Rect rect = this.b.G;
            y(viewU, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.G.set(i6, i4, i3, i5);
        t0(this.b.G, i, i2);
    }

    public final int v() {
        t58 t58Var = this.a;
        if (t58Var != null) {
            return t58Var.C();
        }
        return 0;
    }

    public final void v0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.n = 0;
            this.o = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.C;
            this.n = recyclerView.getWidth();
            this.o = recyclerView.getHeight();
        }
        this.l = 1073741824;
        this.m = 1073741824;
    }

    public final boolean w0(View view, int i, int i2, dx5 dx5Var) {
        return (!view.isLayoutRequested() && this.h && M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) dx5Var).width) && M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) dx5Var).height)) ? false : true;
    }

    public int x(ox0 ox0Var, nx5 nx5Var) {
        return -1;
    }

    public boolean x0() {
        return false;
    }

    public void y(View view, Rect rect) {
        int[] iArr = RecyclerView.W0;
        dx5 dx5Var = (dx5) view.getLayoutParams();
        Rect rect2 = dx5Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) dx5Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) dx5Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) dx5Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) dx5Var).bottomMargin);
    }

    public final boolean y0(View view, int i, int i2, dx5 dx5Var) {
        return (this.h && M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) dx5Var).width) && M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) dx5Var).height)) ? false : true;
    }

    public abstract void z0(RecyclerView recyclerView, int i);

    public void Q() {
    }

    public void Z() {
    }

    public void R(RecyclerView recyclerView) {
    }

    public void f0(Parcelable parcelable) {
    }

    public void h0(int i) {
    }

    public void Y(int i, int i2) {
    }

    public void a0(int i, int i2) {
    }

    public void b0(int i, int i2) {
    }

    public void c0(int i, int i2) {
    }

    public void i(int i, zg0 zg0Var) {
    }

    public void X(ox0 ox0Var, nx5 nx5Var, View view, v5 v5Var) {
    }

    public void h(int i, int i2, nx5 nx5Var, zg0 zg0Var) {
    }
}
