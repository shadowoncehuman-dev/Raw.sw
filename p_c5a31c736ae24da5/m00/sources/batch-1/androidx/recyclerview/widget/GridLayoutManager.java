package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import defpackage.ba5;
import defpackage.by1;
import defpackage.c82;
import defpackage.cx5;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final ba5 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new ba5(16);
        this.L = new Rect();
        n1(cx5.I(context, attributeSet, i, i2).b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final boolean B0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void D0(nx5 nx5Var, xr3 xr3Var, zg0 zg0Var) {
        int i;
        int i2 = this.F;
        for (int i3 = 0; i3 < this.F && (i = xr3Var.d) >= 0 && i < nx5Var.b() && i2 > 0; i3++) {
            zg0Var.c(xr3Var.d, Math.max(0, xr3Var.g));
            this.K.getClass();
            i2--;
            xr3Var.d += xr3Var.e;
        }
    }

    @Override // defpackage.cx5
    public final int J(ox0 ox0Var, nx5 nx5Var) {
        if (this.p == 0) {
            return this.F;
        }
        if (nx5Var.b() < 1) {
            return 0;
        }
        return j1(nx5Var.b() - 1, ox0Var, nx5Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View P0(ox0 ox0Var, nx5 nx5Var, boolean z, boolean z2) {
        int i;
        int iV;
        int iV2 = v();
        int i2 = 1;
        if (z2) {
            iV = v() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iV2;
            iV = 0;
        }
        int iB = nx5Var.b();
        I0();
        int iQ = this.r.q();
        int iM = this.r.m();
        View view = null;
        View view2 = null;
        while (iV != i) {
            View viewU = u(iV);
            int iH = cx5.H(viewU);
            if (iH >= 0 && iH < iB && k1(iH, ox0Var, nx5Var) == 0) {
                if (((dx5) viewU.getLayoutParams()).a.h()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.r.k(viewU) < iM && this.r.h(viewU) >= iQ) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            iV += i2;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View T(android.view.View r23, int r24, ox0 r25, nx5 r26) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.T(android.view.View, int, ox0, nx5):android.view.View");
    }

    @Override // defpackage.cx5
    public final void V(ox0 ox0Var, nx5 nx5Var, v5 v5Var) {
        super.V(ox0Var, nx5Var, v5Var);
        v5Var.j(GridView.class.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v31 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void V0(ox0 ox0Var, nx5 nx5Var, xr3 xr3Var, hq hqVar) {
        int i;
        int i2;
        int i3;
        int iJ;
        int iE;
        int iW;
        int iW2;
        ?? r12;
        int i4;
        View viewB;
        int iP = this.r.p();
        boolean z = iP != 1073741824;
        int i5 = v() > 0 ? this.G[this.F] : 0;
        if (z) {
            o1();
        }
        boolean z2 = xr3Var.e == 1;
        int iK1 = this.F;
        if (!z2) {
            iK1 = k1(xr3Var.d, ox0Var, nx5Var) + l1(xr3Var.d, ox0Var, nx5Var);
        }
        int i6 = 0;
        while (i6 < this.F && (i4 = xr3Var.d) >= 0 && i4 < nx5Var.b() && iK1 > 0) {
            int i7 = xr3Var.d;
            int iL1 = l1(i7, ox0Var, nx5Var);
            if (iL1 > this.F) {
                p70.s(dr0.l(dr0.n(i7, "Item at position ", iL1, " requires ", " spans but GridLayoutManager has only "), this.F, " spans."));
                return;
            }
            iK1 -= iL1;
            if (iK1 < 0 || (viewB = xr3Var.b(ox0Var)) == null) {
                break;
            }
            this.H[i6] = viewB;
            i6++;
        }
        if (i6 == 0) {
            hqVar.b = true;
            return;
        }
        if (z2) {
            i3 = 1;
            i2 = i6;
            i = 0;
        } else {
            i = i6 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i8 = 0;
        while (i != i2) {
            View view = this.H[i];
            sp2 sp2Var = (sp2) view.getLayoutParams();
            int iL2 = l1(cx5.H(view), ox0Var, nx5Var);
            sp2Var.f = iL2;
            sp2Var.e = i8;
            i8 += iL2;
            i += i3;
        }
        float f = 0.0f;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            View view2 = this.H[i10];
            if (xr3Var.k != null) {
                r12 = 0;
                r12 = 0;
                if (z2) {
                    b(-1, view2, true);
                } else {
                    b(0, view2, true);
                }
            } else if (z2) {
                r12 = 0;
                b(-1, view2, false);
            } else {
                r12 = 0;
                b(0, view2, false);
            }
            RecyclerView recyclerView = this.b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(recyclerView.K(view2));
            }
            m1(iP, view2, r12);
            int i11 = this.r.i(view2);
            if (i11 > i9) {
                i9 = i11;
            }
            float fJ = (this.r.j(view2) * 1.0f) / ((sp2) view2.getLayoutParams()).f;
            if (fJ > f) {
                f = fJ;
            }
        }
        if (z) {
            g1(Math.max(Math.round(f * this.F), i5));
            i9 = 0;
            for (int i12 = 0; i12 < i6; i12++) {
                View view3 = this.H[i12];
                m1(1073741824, view3, true);
                int i13 = this.r.i(view3);
                if (i13 > i9) {
                    i9 = i13;
                }
            }
        }
        for (int i14 = 0; i14 < i6; i14++) {
            View view4 = this.H[i14];
            if (this.r.i(view4) != i9) {
                sp2 sp2Var2 = (sp2) view4.getLayoutParams();
                Rect rect2 = ((dx5) sp2Var2).b;
                int i15 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) sp2Var2).topMargin + ((ViewGroup.MarginLayoutParams) sp2Var2).bottomMargin;
                int i16 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) sp2Var2).leftMargin + ((ViewGroup.MarginLayoutParams) sp2Var2).rightMargin;
                int iI1 = i1(sp2Var2.e, sp2Var2.f);
                if (this.p == 1) {
                    iW2 = cx5.w(false, iI1, 1073741824, i16, ((ViewGroup.MarginLayoutParams) sp2Var2).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i9 - i15, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - i16, 1073741824);
                    iW = cx5.w(false, iI1, 1073741824, i15, ((ViewGroup.MarginLayoutParams) sp2Var2).height);
                    iW2 = iMakeMeasureSpec;
                }
                if (y0(view4, iW2, iW, (dx5) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        int iG = 0;
        hqVar.a = i9;
        int i17 = this.p;
        int i18 = xr3Var.f;
        int iJ2 = xr3Var.b;
        if (i17 != 1) {
            if (i18 == -1) {
                iE = iJ2 - i9;
                iJ = iJ2;
            } else {
                iJ = iJ2 + i9;
                iE = iJ2;
            }
            iJ2 = 0;
        } else if (i18 == -1) {
            iG = iJ2 - i9;
            iE = 0;
            iJ = 0;
        } else {
            iJ = 0;
            iG = iJ2;
            iJ2 += i9;
            iE = 0;
        }
        int i19 = 0;
        while (true) {
            View[] viewArr = this.H;
            if (i19 >= i6) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view5 = viewArr[i19];
            sp2 sp2Var3 = (sp2) view5.getLayoutParams();
            if (this.p != 1) {
                iG = G() + this.G[sp2Var3.e];
                iJ2 = this.r.j(view5) + iG;
            } else if (U0()) {
                int iE2 = E() + this.G[this.F - sp2Var3.e];
                iJ = iE2;
                iE = iE2 - this.r.j(view5);
            } else {
                iE = E() + this.G[sp2Var3.e];
                iJ = this.r.j(view5) + iE;
            }
            cx5.N(view5, iE, iG, iJ, iJ2);
            if (((dx5) sp2Var3).a.h() || ((dx5) sp2Var3).a.k()) {
                hqVar.c = true;
            }
            hqVar.d = view5.hasFocusable() | hqVar.d;
            i19++;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void W0(ox0 ox0Var, nx5 nx5Var, by1 by1Var, int i) {
        o1();
        if (nx5Var.b() > 0 && !nx5Var.g) {
            boolean z = i == 1;
            int iK1 = k1(by1Var.b, ox0Var, nx5Var);
            if (z) {
                while (iK1 > 0) {
                    int i2 = by1Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    by1Var.b = i3;
                    iK1 = k1(i3, ox0Var, nx5Var);
                }
            } else {
                int iB = nx5Var.b() - 1;
                int i4 = by1Var.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iK2 = k1(i5, ox0Var, nx5Var);
                    if (iK2 <= iK1) {
                        break;
                    }
                    i4 = i5;
                    iK1 = iK2;
                }
                by1Var.b = i4;
            }
        }
        h1();
    }

    @Override // defpackage.cx5
    public final void X(ox0 ox0Var, nx5 nx5Var, View view, v5 v5Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof sp2)) {
            W(v5Var, view);
            return;
        }
        sp2 sp2Var = (sp2) layoutParams;
        int iJ1 = j1(((dx5) sp2Var).a.b(), ox0Var, nx5Var);
        int i = this.p;
        int i2 = sp2Var.e;
        int i3 = sp2Var.f;
        if (i == 0) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i2, i3, iJ1, 1, false, false));
        } else {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(iJ1, 1, i2, i3, false, false));
        }
    }

    @Override // defpackage.cx5
    public final void Y(int i, int i2) {
        ba5 ba5Var = this.K;
        ba5Var.L0();
        ((SparseIntArray) ba5Var.y).clear();
    }

    @Override // defpackage.cx5
    public final void Z() {
        ba5 ba5Var = this.K;
        ba5Var.L0();
        ((SparseIntArray) ba5Var.y).clear();
    }

    @Override // defpackage.cx5
    public final void a0(int i, int i2) {
        ba5 ba5Var = this.K;
        ba5Var.L0();
        ((SparseIntArray) ba5Var.y).clear();
    }

    @Override // defpackage.cx5
    public final void b0(int i, int i2) {
        ba5 ba5Var = this.K;
        ba5Var.L0();
        ((SparseIntArray) ba5Var.y).clear();
    }

    @Override // defpackage.cx5
    public final void c0(int i, int i2) {
        ba5 ba5Var = this.K;
        ba5Var.L0();
        ((SparseIntArray) ba5Var.y).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void c1(boolean z) {
        if (z) {
            c82.r("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.c1(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final void d0(ox0 ox0Var, nx5 nx5Var) {
        boolean z = nx5Var.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                sp2 sp2Var = (sp2) u(i).getLayoutParams();
                int iB = ((dx5) sp2Var).a.b();
                sparseIntArray2.put(iB, sp2Var.f);
                sparseIntArray.put(iB, sp2Var.e);
            }
        }
        super.d0(ox0Var, nx5Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final void e0(nx5 nx5Var) {
        super.e0(nx5Var);
        this.E = false;
    }

    @Override // defpackage.cx5
    public final boolean f(dx5 dx5Var) {
        return dx5Var instanceof sp2;
    }

    public final void g1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    public final void h1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int i1(int i, int i2) {
        if (this.p != 1 || !U0()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int j1(int i, ox0 ox0Var, nx5 nx5Var) {
        boolean z = nx5Var.g;
        ba5 ba5Var = this.K;
        if (!z) {
            int i2 = this.F;
            ba5Var.getClass();
            return ba5.H0(i, i2);
        }
        int iB = ox0Var.b(i);
        if (iB != -1) {
            int i3 = this.F;
            ba5Var.getClass();
            return ba5.H0(iB, i3);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final int k(nx5 nx5Var) {
        return F0(nx5Var);
    }

    public final int k1(int i, ox0 ox0Var, nx5 nx5Var) {
        boolean z = nx5Var.g;
        ba5 ba5Var = this.K;
        if (!z) {
            int i2 = this.F;
            ba5Var.getClass();
            return i % i2;
        }
        int i3 = this.J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iB = ox0Var.b(i);
        if (iB != -1) {
            int i4 = this.F;
            ba5Var.getClass();
            return iB % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final int l(nx5 nx5Var) {
        return G0(nx5Var);
    }

    public final int l1(int i, ox0 ox0Var, nx5 nx5Var) {
        boolean z = nx5Var.g;
        ba5 ba5Var = this.K;
        if (!z) {
            ba5Var.getClass();
            return 1;
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (ox0Var.b(i) != -1) {
            ba5Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public final void m1(int i, View view, boolean z) {
        int iW;
        int iW2;
        sp2 sp2Var = (sp2) view.getLayoutParams();
        Rect rect = ((dx5) sp2Var).b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) sp2Var).topMargin + ((ViewGroup.MarginLayoutParams) sp2Var).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) sp2Var).leftMargin + ((ViewGroup.MarginLayoutParams) sp2Var).rightMargin;
        int iI1 = i1(sp2Var.e, sp2Var.f);
        if (this.p == 1) {
            iW2 = cx5.w(false, iI1, i, i3, ((ViewGroup.MarginLayoutParams) sp2Var).width);
            iW = cx5.w(true, this.r.r(), this.m, i2, ((ViewGroup.MarginLayoutParams) sp2Var).height);
        } else {
            int iW3 = cx5.w(false, iI1, i, i2, ((ViewGroup.MarginLayoutParams) sp2Var).height);
            int iW4 = cx5.w(true, this.r.r(), this.l, i3, ((ViewGroup.MarginLayoutParams) sp2Var).width);
            iW = iW3;
            iW2 = iW4;
        }
        dx5 dx5Var = (dx5) view.getLayoutParams();
        if (z ? y0(view, iW2, iW, dx5Var) : w0(view, iW2, iW, dx5Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final int n(nx5 nx5Var) {
        return F0(nx5Var);
    }

    public final void n1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            p70.s(pa3.g(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.F = i;
        this.K.L0();
        n0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final int o(nx5 nx5Var) {
        return G0(nx5Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final int o0(int i, ox0 ox0Var, nx5 nx5Var) {
        o1();
        h1();
        return super.o0(i, ox0Var, nx5Var);
    }

    public final void o1() {
        int iD;
        int iG;
        if (this.p == 1) {
            iD = this.n - F();
            iG = E();
        } else {
            iD = this.o - D();
            iG = G();
        }
        g1(iD - iG);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final int q0(int i, ox0 ox0Var, nx5 nx5Var) {
        o1();
        h1();
        return super.q0(i, ox0Var, nx5Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.cx5
    public final dx5 r() {
        return this.p == 0 ? new sp2(-2, -1) : new sp2(-1, -2);
    }

    @Override // defpackage.cx5
    public final dx5 s(Context context, AttributeSet attributeSet) {
        sp2 sp2Var = new sp2(context, attributeSet);
        sp2Var.e = -1;
        sp2Var.f = 0;
        return sp2Var;
    }

    @Override // defpackage.cx5
    public final dx5 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            sp2 sp2Var = new sp2((ViewGroup.MarginLayoutParams) layoutParams);
            sp2Var.e = -1;
            sp2Var.f = 0;
            return sp2Var;
        }
        sp2 sp2Var2 = new sp2(layoutParams);
        sp2Var2.e = -1;
        sp2Var2.f = 0;
        return sp2Var2;
    }

    @Override // defpackage.cx5
    public final void t0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.t0(rect, i, i2);
        }
        int iF = F() + E();
        int iD = D() + G();
        if (this.p == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = nw7.a;
            iG2 = cx5.g(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iG = cx5.g(i, iArr[iArr.length - 1] + iF, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = nw7.a;
            iG = cx5.g(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iG2 = cx5.g(i2, iArr2[iArr2.length - 1] + iD, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // defpackage.cx5
    public final int x(ox0 ox0Var, nx5 nx5Var) {
        if (this.p == 1) {
            return this.F;
        }
        if (nx5Var.b() < 1) {
            return 0;
        }
        return j1(nx5Var.b() - 1, ox0Var, nx5Var) + 1;
    }

    public GridLayoutManager(int i) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new ba5(16);
        this.L = new Rect();
        n1(i);
    }
}
