package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.bx5;
import defpackage.by1;
import defpackage.cx5;
import defpackage.kx;
import defpackage.mx5;
import defpackage.rx5;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LinearLayoutManager extends cx5 implements mx5 {
    public final by1 A;
    public final hq B;
    public final int C;
    public final int[] D;
    public int p;
    public xr3 q;
    public kx r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public yr3 z;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new by1();
        this.B = new hq();
        this.C = 2;
        this.D = new int[2];
        bx5 bx5VarI = cx5.I(context, attributeSet, i, i2);
        b1(bx5VarI.a);
        boolean z = bx5VarI.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            n0();
        }
        c1(bx5VarI.d);
    }

    @Override // defpackage.cx5
    public boolean B0() {
        return this.z == null && this.s == this.v;
    }

    public void C0(nx5 nx5Var, int[] iArr) {
        int i;
        int iR = nx5Var.a != -1 ? this.r.r() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iR;
            iR = 0;
        }
        iArr[0] = iR;
        iArr[1] = i;
    }

    public void D0(nx5 nx5Var, xr3 xr3Var, zg0 zg0Var) {
        int i = xr3Var.d;
        if (i < 0 || i >= nx5Var.b()) {
            return;
        }
        zg0Var.c(i, Math.max(0, xr3Var.g));
    }

    public final int E0(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        I0();
        kx kxVar = this.r;
        boolean z = !this.w;
        return hl0.o(nx5Var, kxVar, L0(z), K0(z), this, this.w);
    }

    public final int F0(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        I0();
        kx kxVar = this.r;
        boolean z = !this.w;
        return hl0.p(nx5Var, kxVar, L0(z), K0(z), this, this.w, this.u);
    }

    public final int G0(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        I0();
        kx kxVar = this.r;
        boolean z = !this.w;
        return hl0.q(nx5Var, kxVar, L0(z), K0(z), this, this.w);
    }

    public final int H0(int i) {
        if (i == 1) {
            return (this.p != 1 && U0()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.p != 1 && U0()) ? -1 : 1;
        }
        if (i == 17) {
            return this.p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void I0() {
        if (this.q == null) {
            xr3 xr3Var = new xr3();
            xr3Var.a = true;
            xr3Var.h = 0;
            xr3Var.i = 0;
            xr3Var.k = null;
            this.q = xr3Var;
        }
    }

    public final int J0(ox0 ox0Var, xr3 xr3Var, nx5 nx5Var, boolean z) {
        int i;
        int i2 = xr3Var.c;
        int i3 = xr3Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                xr3Var.g = i3 + i2;
            }
            X0(ox0Var, xr3Var);
        }
        int i4 = xr3Var.c + xr3Var.h;
        while (true) {
            if ((!xr3Var.l && i4 <= 0) || (i = xr3Var.d) < 0 || i >= nx5Var.b()) {
                break;
            }
            hq hqVar = this.B;
            hqVar.a = 0;
            hqVar.b = false;
            hqVar.c = false;
            hqVar.d = false;
            V0(ox0Var, nx5Var, xr3Var, hqVar);
            if (!hqVar.b) {
                int i5 = xr3Var.b;
                int i6 = hqVar.a;
                xr3Var.b = (xr3Var.f * i6) + i5;
                if (!hqVar.c || xr3Var.k != null || !nx5Var.g) {
                    xr3Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = xr3Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    xr3Var.g = i8;
                    int i9 = xr3Var.c;
                    if (i9 < 0) {
                        xr3Var.g = i8 + i9;
                    }
                    X0(ox0Var, xr3Var);
                }
                if (z && hqVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - xr3Var.c;
    }

    public final View K0(boolean z) {
        return this.u ? O0(0, v(), z) : O0(v() - 1, -1, z);
    }

    @Override // defpackage.cx5
    public final boolean L() {
        return true;
    }

    public final View L0(boolean z) {
        return this.u ? O0(v() - 1, -1, z) : O0(0, v(), z);
    }

    public final int M0() {
        View viewO0 = O0(v() - 1, -1, false);
        if (viewO0 == null) {
            return -1;
        }
        return cx5.H(viewO0);
    }

    public final View N0(int i, int i2) {
        int i3;
        int i4;
        I0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.r.k(u(i)) < this.r.q()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.w(i, i2, i3, i4) : this.d.w(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z) {
        I0();
        int i3 = z ? 24579 : 320;
        return this.p == 0 ? this.c.w(i, i2, i3, 320) : this.d.w(i, i2, i3, 320);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075 */
    /* JADX WARN: Code duplicated, block: B:35:0x0079 */
    public View P0(ox0 ox0Var, nx5 nx5Var, boolean z, boolean z2) {
        int i;
        int iV;
        int i2;
        I0();
        int iV2 = v();
        if (z2) {
            iV = v() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iV2;
            iV = 0;
            i2 = 1;
        }
        int iB = nx5Var.b();
        int iQ = this.r.q();
        int iM = this.r.m();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iV != i) {
            View viewU = u(iV);
            int iH = cx5.H(viewU);
            int iK = this.r.k(viewU);
            int iH2 = this.r.h(viewU);
            if (iH >= 0 && iH < iB) {
                if (!((dx5) viewU.getLayoutParams()).a.h()) {
                    boolean z3 = iH2 <= iQ && iK < iQ;
                    boolean z4 = iK >= iM && iH2 > iM;
                    if (!z3 && !z4) {
                        return viewU;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewU;
                        } else if (view == null) {
                            view = viewU;
                        }
                    } else if (z3) {
                        view2 = viewU;
                    } else if (view == null) {
                        view = viewU;
                    }
                } else if (view3 == null) {
                    view3 = viewU;
                }
            }
            iV += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int Q0(int i, ox0 ox0Var, nx5 nx5Var, boolean z) {
        int iM;
        int iM2 = this.r.m() - i;
        if (iM2 <= 0) {
            return 0;
        }
        int i2 = -a1(-iM2, ox0Var, nx5Var);
        int i3 = i + i2;
        if (!z || (iM = this.r.m() - i3) <= 0) {
            return i2;
        }
        this.r.u(iM);
        return iM + i2;
    }

    public final int R0(int i, ox0 ox0Var, nx5 nx5Var, boolean z) {
        int iQ;
        int iQ2 = i - this.r.q();
        if (iQ2 <= 0) {
            return 0;
        }
        int i2 = -a1(iQ2, ox0Var, nx5Var);
        int i3 = i + i2;
        if (!z || (iQ = i3 - this.r.q()) <= 0) {
            return i2;
        }
        this.r.u(-iQ);
        return i2 - iQ;
    }

    public final View S0() {
        return u(this.u ? 0 : v() - 1);
    }

    @Override // defpackage.cx5
    public View T(View view, int i, ox0 ox0Var, nx5 nx5Var) {
        int iH0;
        View viewN0;
        Z0();
        if (v() != 0 && (iH0 = H0(i)) != Integer.MIN_VALUE) {
            I0();
            d1(iH0, (int) (this.r.r() * 0.33333334f), false, nx5Var);
            xr3 xr3Var = this.q;
            xr3Var.g = Integer.MIN_VALUE;
            xr3Var.a = false;
            J0(ox0Var, xr3Var, nx5Var, true);
            boolean z = this.u;
            if (iH0 == -1) {
                viewN0 = z ? N0(v() - 1, -1) : N0(0, v());
            } else {
                viewN0 = z ? N0(0, v()) : N0(v() - 1, -1);
            }
            View viewT0 = iH0 == -1 ? T0() : S0();
            if (!viewT0.hasFocusable()) {
                return viewN0;
            }
            if (viewN0 != null) {
                return viewT0;
            }
        }
        return null;
    }

    public final View T0() {
        return u(this.u ? v() - 1 : 0);
    }

    @Override // defpackage.cx5
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            View viewO0 = O0(0, v(), false);
            accessibilityEvent.setFromIndex(viewO0 == null ? -1 : cx5.H(viewO0));
            accessibilityEvent.setToIndex(M0());
        }
    }

    public final boolean U0() {
        return C() == 1;
    }

    public void V0(ox0 ox0Var, nx5 nx5Var, xr3 xr3Var, hq hqVar) {
        int i;
        int iJ;
        int i2;
        int iJ2;
        View viewB = xr3Var.b(ox0Var);
        if (viewB == null) {
            hqVar.b = true;
            return;
        }
        dx5 dx5Var = (dx5) viewB.getLayoutParams();
        List list = xr3Var.k;
        boolean z = this.u;
        int i3 = xr3Var.f;
        if (list == null) {
            if (z == (i3 == -1)) {
                b(-1, viewB, false);
            } else {
                b(0, viewB, false);
            }
        } else {
            if (z == (i3 == -1)) {
                b(-1, viewB, true);
            } else {
                b(0, viewB, true);
            }
        }
        dx5 dx5Var2 = (dx5) viewB.getLayoutParams();
        Rect rectK = this.b.K(viewB);
        int i4 = rectK.left + rectK.right;
        int i5 = rectK.top + rectK.bottom;
        int iW = cx5.w(d(), this.n, this.l, F() + E() + ((ViewGroup.MarginLayoutParams) dx5Var2).leftMargin + ((ViewGroup.MarginLayoutParams) dx5Var2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) dx5Var2).width);
        int iW2 = cx5.w(e(), this.o, this.m, D() + G() + ((ViewGroup.MarginLayoutParams) dx5Var2).topMargin + ((ViewGroup.MarginLayoutParams) dx5Var2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) dx5Var2).height);
        if (w0(viewB, iW, iW2, dx5Var2)) {
            viewB.measure(iW, iW2);
        }
        hqVar.a = this.r.i(viewB);
        if (this.p == 1) {
            if (U0()) {
                iJ2 = this.n - F();
                iJ = iJ2 - this.r.j(viewB);
            } else {
                int iE = E();
                iJ2 = this.r.j(viewB) + iE;
                iJ = iE;
            }
            int i6 = xr3Var.f;
            i2 = xr3Var.b;
            int i7 = hqVar.a;
            if (i6 == -1) {
                int i8 = i2 - i7;
                i = i2;
                i2 = i8;
            } else {
                i = i7 + i2;
            }
        } else {
            int iG = G();
            int iJ3 = this.r.j(viewB) + iG;
            int i9 = xr3Var.f;
            int i10 = xr3Var.b;
            int i11 = hqVar.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                iJ2 = i10;
                i2 = iG;
                i = iJ3;
                iJ = i12;
            } else {
                int i13 = i10 + i11;
                i = iJ3;
                iJ = i10;
                i2 = iG;
                iJ2 = i13;
            }
        }
        cx5.N(viewB, iJ, i2, iJ2, i);
        if (dx5Var.a.h() || dx5Var.a.k()) {
            hqVar.c = true;
        }
        hqVar.d = viewB.hasFocusable();
    }

    public final void X0(ox0 ox0Var, xr3 xr3Var) {
        if (!xr3Var.a || xr3Var.l) {
            return;
        }
        int i = xr3Var.g;
        int i2 = xr3Var.i;
        if (xr3Var.f == -1) {
            int iV = v();
            if (i < 0) {
                return;
            }
            int iL = (this.r.l() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iV; i3++) {
                    View viewU = u(i3);
                    if (this.r.k(viewU) < iL || this.r.t(viewU) < iL) {
                        Y0(ox0Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iV - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewU2 = u(i5);
                if (this.r.k(viewU2) < iL || this.r.t(viewU2) < iL) {
                    Y0(ox0Var, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iV2 = v();
        if (!this.u) {
            for (int i7 = 0; i7 < iV2; i7++) {
                View viewU3 = u(i7);
                if (this.r.h(viewU3) > i6 || this.r.s(viewU3) > i6) {
                    Y0(ox0Var, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iV2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewU4 = u(i9);
            if (this.r.h(viewU4) > i6 || this.r.s(viewU4) > i6) {
                Y0(ox0Var, i8, i9);
                return;
            }
        }
    }

    public final void Y0(ox0 ox0Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewU = u(i);
                l0(i);
                ox0Var.i(viewU);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewU2 = u(i3);
            l0(i3);
            ox0Var.i(viewU2);
        }
    }

    public final void Z0() {
        if (this.p == 1 || !U0()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    @Override // defpackage.mx5
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < cx5.H(u(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final int a1(int i, ox0 ox0Var, nx5 nx5Var) {
        if (v() != 0 && i != 0) {
            I0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            d1(i2, iAbs, true, nx5Var);
            xr3 xr3Var = this.q;
            int iJ0 = J0(ox0Var, xr3Var, nx5Var, false) + xr3Var.g;
            if (iJ0 >= 0) {
                if (iAbs > iJ0) {
                    i = i2 * iJ0;
                }
                this.r.u(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    public final void b1(int i) {
        if (i != 0 && i != 1) {
            p70.s(pa3.g(i, "invalid orientation:"));
            return;
        }
        c(null);
        if (i != this.p || this.r == null) {
            kx kxVarF = kx.f(this, i);
            this.r = kxVarF;
            this.A.f = kxVarF;
            this.p = i;
            n0();
        }
    }

    @Override // defpackage.cx5
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    public void c1(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        n0();
    }

    @Override // defpackage.cx5
    public final boolean d() {
        return this.p == 0;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a3 */
    /* JADX WARN: Code duplicated, block: B:104:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:111:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:114:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:118:0x01ed */
    /* JADX WARN: Code duplicated, block: B:120:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:121:0x01fb */
    /* JADX WARN: Code duplicated, block: B:123:0x0206 */
    /* JADX WARN: Code duplicated, block: B:126:0x0212 */
    /* JADX WARN: Code duplicated, block: B:130:0x0232 */
    /* JADX WARN: Code duplicated, block: B:132:0x0236 */
    /* JADX WARN: Code duplicated, block: B:134:0x0239 */
    /* JADX WARN: Code duplicated, block: B:136:0x023d */
    /* JADX WARN: Code duplicated, block: B:138:0x0240 */
    /* JADX WARN: Code duplicated, block: B:139:0x0242 */
    /* JADX WARN: Code duplicated, block: B:141:0x0246 */
    /* JADX WARN: Code duplicated, block: B:143:0x024a */
    /* JADX WARN: Code duplicated, block: B:145:0x0251 */
    /* JADX WARN: Code duplicated, block: B:146:0x0257 */
    /* JADX WARN: Code duplicated, block: B:95:0x018c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // defpackage.cx5
    public void d0(ox0 ox0Var, nx5 nx5Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z;
        boolean z2;
        View viewP0;
        boolean z3;
        kx kxVar;
        int iK;
        int iH;
        int iQ;
        int iM;
        boolean z4;
        boolean z5;
        kx kxVar2;
        int iR;
        dx5 dx5Var;
        int i;
        int iK2;
        int i2;
        int i3;
        ?? r4;
        List list;
        int i4;
        int i5;
        int iQ0;
        int i6;
        View viewQ;
        int iK3;
        int iM2;
        int i7;
        int i8 = -1;
        if (!(this.z == null && this.x == -1) && nx5Var.b() == 0) {
            i0(ox0Var);
            return;
        }
        yr3 yr3Var = this.z;
        if (yr3Var != null && (i7 = yr3Var.x) >= 0) {
            this.x = i7;
        }
        I0();
        boolean z6 = false;
        this.q.a = false;
        Z0();
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.a.A).contains(focusedChild)) {
            focusedChild = null;
        }
        by1 by1Var = this.A;
        if (!by1Var.e || this.x != -1 || this.z != null) {
            by1Var.f();
            by1Var.d = this.u ^ this.v;
            if (nx5Var.g || (i = this.x) == -1) {
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || ((ArrayList) this.a.A).contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        dx5Var = (dx5) focusedChild2.getLayoutParams();
                        if (!dx5Var.a.h() || dx5Var.a.b() < 0 || dx5Var.a.b() >= nx5Var.b()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2 || (viewP0 = P0(ox0Var, nx5Var, by1Var.d, z2)) == null) {
                                by1Var.b();
                                if (this.v) {
                                    iB = nx5Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                by1Var.b = iB;
                            } else {
                                int iH2 = cx5.H(viewP0);
                                z3 = by1Var.d;
                                kxVar = (kx) by1Var.f;
                                if (z3) {
                                    int iH3 = kxVar.h(viewP0);
                                    kxVar2 = (kx) by1Var.f;
                                    if (Integer.MIN_VALUE == kxVar2.a) {
                                        iR = 0;
                                    } else {
                                        iR = kxVar2.r() - kxVar2.a;
                                    }
                                    by1Var.c = iR + iH3;
                                } else {
                                    by1Var.c = kxVar.k(viewP0);
                                }
                                by1Var.b = iH2;
                                if (!nx5Var.g && B0()) {
                                    iK = this.r.k(viewP0);
                                    iH = this.r.h(viewP0);
                                    iQ = this.r.q();
                                    iM = this.r.m();
                                    if (iH <= iQ || iK >= iQ) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (iK >= iM || iH <= iM) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z4 || z5) {
                                        if (by1Var.d) {
                                            iQ = iM;
                                        }
                                        by1Var.c = iQ;
                                    }
                                }
                            }
                        } else {
                            by1Var.c(focusedChild2, cx5.H(focusedChild2));
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            by1Var.b();
                            if (this.v) {
                                iB = nx5Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            by1Var.b = iB;
                        } else {
                            int iH4 = cx5.H(viewP0);
                            z3 = by1Var.d;
                            kxVar = (kx) by1Var.f;
                            if (z3) {
                                int iH5 = kxVar.h(viewP0);
                                kxVar2 = (kx) by1Var.f;
                                if (Integer.MIN_VALUE == kxVar2.a) {
                                    iR = 0;
                                } else {
                                    iR = kxVar2.r() - kxVar2.a;
                                }
                                by1Var.c = iR + iH5;
                            } else {
                                by1Var.c = kxVar.k(viewP0);
                            }
                            by1Var.b = iH4;
                            if (!nx5Var.g) {
                                iK = this.r.k(viewP0);
                                iH = this.r.h(viewP0);
                                iQ = this.r.q();
                                iM = this.r.m();
                                if (iH <= iQ) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iK >= iM) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (by1Var.d) {
                                        iQ = iM;
                                    }
                                    by1Var.c = iQ;
                                } else {
                                    if (by1Var.d) {
                                        iQ = iM;
                                    }
                                    by1Var.c = iQ;
                                }
                            }
                        }
                    }
                } else {
                    by1Var.b();
                    if (this.v) {
                        iB = nx5Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    by1Var.b = iB;
                }
            } else if (i < 0 || i >= nx5Var.b()) {
                this.x = -1;
                this.y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        dx5Var = (dx5) focusedChild2.getLayoutParams();
                        if (dx5Var.a.h()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                by1Var.b();
                                if (this.v) {
                                    iB = nx5Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                by1Var.b = iB;
                            } else {
                                int iH6 = cx5.H(viewP0);
                                z3 = by1Var.d;
                                kxVar = (kx) by1Var.f;
                                if (z3) {
                                    int iH7 = kxVar.h(viewP0);
                                    kxVar2 = (kx) by1Var.f;
                                    if (Integer.MIN_VALUE == kxVar2.a) {
                                        iR = 0;
                                    } else {
                                        iR = kxVar2.r() - kxVar2.a;
                                    }
                                    by1Var.c = iR + iH7;
                                } else {
                                    by1Var.c = kxVar.k(viewP0);
                                }
                                by1Var.b = iH6;
                                if (!nx5Var.g) {
                                    iK = this.r.k(viewP0);
                                    iH = this.r.h(viewP0);
                                    iQ = this.r.q();
                                    iM = this.r.m();
                                    if (iH <= iQ) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iK >= iM) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (by1Var.d) {
                                            iQ = iM;
                                        }
                                        by1Var.c = iQ;
                                    } else {
                                        if (by1Var.d) {
                                            iQ = iM;
                                        }
                                        by1Var.c = iQ;
                                    }
                                }
                            }
                        } else {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                by1Var.b();
                                if (this.v) {
                                    iB = nx5Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                by1Var.b = iB;
                            } else {
                                int iH8 = cx5.H(viewP0);
                                z3 = by1Var.d;
                                kxVar = (kx) by1Var.f;
                                if (z3) {
                                    int iH9 = kxVar.h(viewP0);
                                    kxVar2 = (kx) by1Var.f;
                                    if (Integer.MIN_VALUE == kxVar2.a) {
                                        iR = 0;
                                    } else {
                                        iR = kxVar2.r() - kxVar2.a;
                                    }
                                    by1Var.c = iR + iH9;
                                } else {
                                    by1Var.c = kxVar.k(viewP0);
                                }
                                by1Var.b = iH8;
                                if (!nx5Var.g) {
                                    iK = this.r.k(viewP0);
                                    iH = this.r.h(viewP0);
                                    iQ = this.r.q();
                                    iM = this.r.m();
                                    if (iH <= iQ) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iK >= iM) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (by1Var.d) {
                                            iQ = iM;
                                        }
                                        by1Var.c = iQ;
                                    } else {
                                        if (by1Var.d) {
                                            iQ = iM;
                                        }
                                        by1Var.c = iQ;
                                    }
                                }
                            }
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            by1Var.b();
                            if (this.v) {
                                iB = nx5Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            by1Var.b = iB;
                        } else {
                            int iH10 = cx5.H(viewP0);
                            z3 = by1Var.d;
                            kxVar = (kx) by1Var.f;
                            if (z3) {
                                int iH11 = kxVar.h(viewP0);
                                kxVar2 = (kx) by1Var.f;
                                if (Integer.MIN_VALUE == kxVar2.a) {
                                    iR = 0;
                                } else {
                                    iR = kxVar2.r() - kxVar2.a;
                                }
                                by1Var.c = iR + iH11;
                            } else {
                                by1Var.c = kxVar.k(viewP0);
                            }
                            by1Var.b = iH10;
                            if (!nx5Var.g) {
                                iK = this.r.k(viewP0);
                                iH = this.r.h(viewP0);
                                iQ = this.r.q();
                                iM = this.r.m();
                                if (iH <= iQ) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iK >= iM) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (by1Var.d) {
                                        iQ = iM;
                                    }
                                    by1Var.c = iQ;
                                } else {
                                    if (by1Var.d) {
                                        iQ = iM;
                                    }
                                    by1Var.c = iQ;
                                }
                            }
                        }
                    }
                } else {
                    by1Var.b();
                    if (this.v) {
                        iB = nx5Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    by1Var.b = iB;
                }
            } else {
                int i9 = this.x;
                by1Var.b = i9;
                yr3 yr3Var2 = this.z;
                if (yr3Var2 != null && yr3Var2.x >= 0) {
                    boolean z7 = yr3Var2.z;
                    by1Var.d = z7;
                    kx kxVar3 = this.r;
                    if (z7) {
                        by1Var.c = kxVar3.m() - this.z.y;
                    } else {
                        by1Var.c = kxVar3.q() + this.z.y;
                    }
                } else if (this.y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i9);
                    if (viewQ2 == null) {
                        if (v() > 0) {
                            by1Var.d = (this.x < cx5.H(u(0))) == this.u;
                        }
                        by1Var.b();
                    } else if (this.r.i(viewQ2) > this.r.r()) {
                        by1Var.b();
                    } else {
                        int iK4 = this.r.k(viewQ2) - this.r.q();
                        kx kxVar4 = this.r;
                        if (iK4 < 0) {
                            by1Var.c = kxVar4.q();
                            by1Var.d = false;
                        } else if (kxVar4.m() - this.r.h(viewQ2) < 0) {
                            by1Var.c = this.r.m();
                            by1Var.d = true;
                        } else {
                            boolean z8 = by1Var.d;
                            kx kxVar5 = this.r;
                            if (z8) {
                                int iH12 = kxVar5.h(viewQ2);
                                kx kxVar6 = this.r;
                                iK2 = (Integer.MIN_VALUE == kxVar6.a ? 0 : kxVar6.r() - kxVar6.a) + iH12;
                            } else {
                                iK2 = kxVar5.k(viewQ2);
                            }
                            by1Var.c = iK2;
                        }
                    }
                } else {
                    boolean z9 = this.u;
                    by1Var.d = z9;
                    kx kxVar7 = this.r;
                    if (z9) {
                        by1Var.c = kxVar7.m() - this.y;
                    } else {
                        by1Var.c = kxVar7.q() + this.y;
                    }
                }
            }
            by1Var.e = true;
        } else if (focusedChild != null && (this.r.k(focusedChild) >= this.r.m() || this.r.h(focusedChild) <= this.r.q())) {
            by1Var.c(focusedChild, cx5.H(focusedChild));
        }
        xr3 xr3Var = this.q;
        xr3Var.f = xr3Var.j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        C0(nx5Var, iArr);
        int iQ2 = this.r.q() + Math.max(0, iArr[0]);
        int iN = this.r.n() + Math.max(0, iArr[1]);
        if (nx5Var.g && (i6 = this.x) != -1 && this.y != Integer.MIN_VALUE && (viewQ = q(i6)) != null) {
            boolean z10 = this.u;
            kx kxVar8 = this.r;
            if (z10) {
                iM2 = kxVar8.m() - this.r.h(viewQ);
                iK3 = this.y;
            } else {
                iK3 = kxVar8.k(viewQ) - this.r.q();
                iM2 = this.y;
            }
            int i10 = iM2 - iK3;
            if (i10 > 0) {
                iQ2 += i10;
            } else {
                iN -= i10;
            }
        }
        boolean z11 = by1Var.d;
        boolean z12 = this.u;
        if (!z11 ? !z12 : z12) {
            i8 = 1;
        }
        W0(ox0Var, nx5Var, by1Var, i8);
        p(ox0Var);
        this.q.l = this.r.o() == 0 && this.r.l() == 0;
        this.q.getClass();
        this.q.i = 0;
        boolean z13 = by1Var.d;
        int i11 = by1Var.b;
        if (z13) {
            f1(i11, by1Var.c);
            xr3 xr3Var2 = this.q;
            xr3Var2.h = iQ2;
            J0(ox0Var, xr3Var2, nx5Var, false);
            xr3 xr3Var3 = this.q;
            i3 = xr3Var3.b;
            int i12 = xr3Var3.d;
            int i13 = xr3Var3.c;
            if (i13 > 0) {
                iN += i13;
            }
            e1(by1Var.b, by1Var.c);
            xr3 xr3Var4 = this.q;
            xr3Var4.h = iN;
            xr3Var4.d += xr3Var4.e;
            J0(ox0Var, xr3Var4, nx5Var, false);
            xr3 xr3Var5 = this.q;
            i2 = xr3Var5.b;
            int i14 = xr3Var5.c;
            if (i14 > 0) {
                f1(i12, i3);
                xr3 xr3Var6 = this.q;
                xr3Var6.h = i14;
                J0(ox0Var, xr3Var6, nx5Var, false);
                i3 = this.q.b;
            }
        } else {
            e1(i11, by1Var.c);
            xr3 xr3Var7 = this.q;
            xr3Var7.h = iN;
            J0(ox0Var, xr3Var7, nx5Var, false);
            xr3 xr3Var8 = this.q;
            i2 = xr3Var8.b;
            int i15 = xr3Var8.d;
            int i16 = xr3Var8.c;
            if (i16 > 0) {
                iQ2 += i16;
            }
            f1(by1Var.b, by1Var.c);
            xr3 xr3Var9 = this.q;
            xr3Var9.h = iQ2;
            xr3Var9.d += xr3Var9.e;
            J0(ox0Var, xr3Var9, nx5Var, false);
            xr3 xr3Var10 = this.q;
            int i17 = xr3Var10.b;
            int i18 = xr3Var10.c;
            if (i18 > 0) {
                e1(i15, i2);
                xr3 xr3Var11 = this.q;
                xr3Var11.h = i18;
                J0(ox0Var, xr3Var11, nx5Var, false);
                i2 = this.q.b;
            }
            i3 = i17;
        }
        if (v() > 0) {
            if (this.u ^ this.v) {
                int iQ1 = Q0(i2, ox0Var, nx5Var, true);
                i4 = i3 + iQ1;
                i5 = i2 + iQ1;
                iQ0 = R0(i4, ox0Var, nx5Var, false);
            } else {
                int iR0 = R0(i3, ox0Var, nx5Var, true);
                i4 = i3 + iR0;
                i5 = i2 + iR0;
                iQ0 = Q0(i5, ox0Var, nx5Var, false);
            }
            i3 = i4 + iQ0;
            i2 = i5 + iQ0;
        }
        if (nx5Var.k && v() != 0 && !nx5Var.g && B0()) {
            List list2 = (List) ox0Var.C;
            int size = list2.size();
            int iH13 = cx5.H(u(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                rx5 rx5Var = (rx5) list2.get(i19);
                boolean zH = rx5Var.h();
                View view = rx5Var.a;
                if (!zH) {
                    boolean z14 = rx5Var.b() < iH13 ? true : z6;
                    boolean z15 = this.u;
                    kx kxVar9 = this.r;
                    if (z14 != z15) {
                        i20 += kxVar9.i(view);
                    } else {
                        i21 += kxVar9.i(view);
                    }
                }
                i19++;
                z6 = false;
            }
            this.q.k = list2;
            if (i20 > 0) {
                f1(cx5.H(T0()), i3);
                xr3 xr3Var12 = this.q;
                xr3Var12.h = i20;
                r4 = 0;
                xr3Var12.c = 0;
                xr3Var12.a(null);
                J0(ox0Var, this.q, nx5Var, false);
            } else {
                r4 = 0;
            }
            if (i21 > 0) {
                e1(cx5.H(S0()), i2);
                xr3 xr3Var13 = this.q;
                xr3Var13.h = i21;
                xr3Var13.c = r4;
                list = null;
                xr3Var13.a(null);
                J0(ox0Var, this.q, nx5Var, r4);
            } else {
                list = null;
            }
            this.q.k = list;
        }
        if (nx5Var.g) {
            by1Var.f();
        } else {
            kx kxVar10 = this.r;
            kxVar10.a = kxVar10.r();
        }
        this.s = this.v;
    }

    public final void d1(int i, int i2, boolean z, nx5 nx5Var) {
        int iQ;
        this.q.l = this.r.o() == 0 && this.r.l() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        C0(nx5Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        xr3 xr3Var = this.q;
        int i3 = z2 ? iMax2 : iMax;
        xr3Var.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        xr3Var.i = iMax;
        if (z2) {
            xr3Var.h = this.r.n() + i3;
            View viewS0 = S0();
            xr3 xr3Var2 = this.q;
            xr3Var2.e = this.u ? -1 : 1;
            int iH = cx5.H(viewS0);
            xr3 xr3Var3 = this.q;
            xr3Var2.d = iH + xr3Var3.e;
            xr3Var3.b = this.r.h(viewS0);
            iQ = this.r.h(viewS0) - this.r.m();
        } else {
            View viewT0 = T0();
            xr3 xr3Var4 = this.q;
            xr3Var4.h = this.r.q() + xr3Var4.h;
            xr3 xr3Var5 = this.q;
            xr3Var5.e = this.u ? 1 : -1;
            int iH2 = cx5.H(viewT0);
            xr3 xr3Var6 = this.q;
            xr3Var5.d = iH2 + xr3Var6.e;
            xr3Var6.b = this.r.k(viewT0);
            iQ = (-this.r.k(viewT0)) + this.r.q();
        }
        xr3 xr3Var7 = this.q;
        xr3Var7.c = i2;
        if (z) {
            xr3Var7.c = i2 - iQ;
        }
        xr3Var7.g = iQ;
    }

    @Override // defpackage.cx5
    public final boolean e() {
        return this.p == 1;
    }

    @Override // defpackage.cx5
    public void e0(nx5 nx5Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.f();
    }

    public final void e1(int i, int i2) {
        this.q.c = this.r.m() - i2;
        xr3 xr3Var = this.q;
        xr3Var.e = this.u ? -1 : 1;
        xr3Var.d = i;
        xr3Var.f = 1;
        xr3Var.b = i2;
        xr3Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.cx5
    public final void f0(Parcelable parcelable) {
        if (parcelable instanceof yr3) {
            yr3 yr3Var = (yr3) parcelable;
            this.z = yr3Var;
            if (this.x != -1) {
                yr3Var.x = -1;
            }
            n0();
        }
    }

    public final void f1(int i, int i2) {
        this.q.c = i2 - this.r.q();
        xr3 xr3Var = this.q;
        xr3Var.d = i;
        xr3Var.e = this.u ? 1 : -1;
        xr3Var.f = -1;
        xr3Var.b = i2;
        xr3Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.cx5
    public final Parcelable g0() {
        yr3 yr3Var = this.z;
        if (yr3Var != null) {
            yr3 yr3Var2 = new yr3();
            yr3Var2.x = yr3Var.x;
            yr3Var2.y = yr3Var.y;
            yr3Var2.z = yr3Var.z;
            return yr3Var2;
        }
        yr3 yr3Var3 = new yr3();
        if (v() <= 0) {
            yr3Var3.x = -1;
            return yr3Var3;
        }
        I0();
        boolean z = this.s ^ this.u;
        yr3Var3.z = z;
        if (z) {
            View viewS0 = S0();
            yr3Var3.y = this.r.m() - this.r.h(viewS0);
            yr3Var3.x = cx5.H(viewS0);
            return yr3Var3;
        }
        View viewT0 = T0();
        yr3Var3.x = cx5.H(viewT0);
        yr3Var3.y = this.r.k(viewT0) - this.r.q();
        return yr3Var3;
    }

    @Override // defpackage.cx5
    public final void h(int i, int i2, nx5 nx5Var, zg0 zg0Var) {
        if (this.p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        I0();
        d1(i > 0 ? 1 : -1, Math.abs(i), true, nx5Var);
        D0(nx5Var, this.q, zg0Var);
    }

    @Override // defpackage.cx5
    public final void i(int i, zg0 zg0Var) {
        boolean z;
        int i2;
        yr3 yr3Var = this.z;
        if (yr3Var == null || (i2 = yr3Var.x) < 0) {
            Z0();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = yr3Var.z;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            zg0Var.c(i2, 0);
            i2 += i3;
        }
    }

    @Override // defpackage.cx5
    public final int j(nx5 nx5Var) {
        return E0(nx5Var);
    }

    @Override // defpackage.cx5
    public int k(nx5 nx5Var) {
        return F0(nx5Var);
    }

    @Override // defpackage.cx5
    public int l(nx5 nx5Var) {
        return G0(nx5Var);
    }

    @Override // defpackage.cx5
    public final int m(nx5 nx5Var) {
        return E0(nx5Var);
    }

    @Override // defpackage.cx5
    public int n(nx5 nx5Var) {
        return F0(nx5Var);
    }

    @Override // defpackage.cx5
    public int o(nx5 nx5Var) {
        return G0(nx5Var);
    }

    @Override // defpackage.cx5
    public int o0(int i, ox0 ox0Var, nx5 nx5Var) {
        if (this.p == 1) {
            return 0;
        }
        return a1(i, ox0Var, nx5Var);
    }

    @Override // defpackage.cx5
    public final void p0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        yr3 yr3Var = this.z;
        if (yr3Var != null) {
            yr3Var.x = -1;
        }
        n0();
    }

    @Override // defpackage.cx5
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iH = i - cx5.H(u(0));
        if (iH >= 0 && iH < iV) {
            View viewU = u(iH);
            if (cx5.H(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // defpackage.cx5
    public int q0(int i, ox0 ox0Var, nx5 nx5Var) {
        if (this.p == 0) {
            return 0;
        }
        return a1(i, ox0Var, nx5Var);
    }

    @Override // defpackage.cx5
    public dx5 r() {
        return new dx5(-2, -2);
    }

    @Override // defpackage.cx5
    public final boolean x0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.cx5
    public void z0(RecyclerView recyclerView, int i) {
        zr3 zr3Var = new zr3(recyclerView.getContext());
        zr3Var.a = i;
        A0(zr3Var);
    }

    @Override // defpackage.cx5
    public final void S(RecyclerView recyclerView) {
    }

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new by1();
        this.B = new hq();
        this.C = 2;
        this.D = new int[2];
        b1(i);
        c(null);
        if (this.t) {
            this.t = false;
            n0();
        }
    }

    public void W0(ox0 ox0Var, nx5 nx5Var, by1 by1Var, int i) {
    }
}
