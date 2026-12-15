package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.bv0;
import defpackage.bx5;
import defpackage.c7;
import defpackage.cx5;
import defpackage.kx;
import defpackage.mr6;
import defpackage.mx5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class StaggeredGridLayoutManager extends cx5 implements mx5 {
    public final d68 B;
    public final int C;
    public boolean D;
    public boolean E;
    public ky6 F;
    public final Rect G;
    public final hy6 H;
    public final boolean I;
    public int[] J;
    public final c7 K;
    public final int p;
    public final mr6[] q;
    public final kx r;
    public final kx s;
    public final int t;
    public int u;
    public final po3 v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        d68 d68Var = new d68(29, false);
        this.B = d68Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new hy6(this);
        this.I = true;
        this.K = new c7(27, this);
        bx5 bx5VarI = cx5.I(context, attributeSet, i, i2);
        int i3 = bx5VarI.a;
        if (i3 != 0 && i3 != 1) {
            p70.s("invalid orientation.");
            throw null;
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            kx kxVar = this.r;
            this.r = this.s;
            this.s = kxVar;
            n0();
        }
        int i4 = bx5VarI.b;
        c(null);
        if (i4 != this.p) {
            d68Var.l();
            n0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new mr6[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new mr6(this, i5);
            }
            n0();
        }
        boolean z = bx5VarI.c;
        c(null);
        ky6 ky6Var = this.F;
        if (ky6Var != null && ky6Var.E != z) {
            ky6Var.E = z;
        }
        this.w = z;
        n0();
        po3 po3Var = new po3();
        po3Var.a = true;
        po3Var.f = 0;
        po3Var.g = 0;
        this.v = po3Var;
        this.r = kx.f(this, this.t);
        this.s = kx.f(this, 1 - this.t);
    }

    public static int c1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // defpackage.cx5
    public final boolean B0() {
        return this.F == null;
    }

    public final boolean C0() {
        int iJ0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iJ0 = K0();
                J0();
            } else {
                iJ0 = J0();
                K0();
            }
            if (iJ0 == 0 && O0() != null) {
                this.B.l();
                this.f = true;
                n0();
                return true;
            }
        }
        return false;
    }

    public final int D0(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return hl0.p(nx5Var, this.r, G0(z), F0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int E0(ox0 ox0Var, po3 po3Var, nx5 nx5Var) {
        int i;
        mr6[] mr6VarArr;
        int iL0;
        BitSet bitSet;
        mr6[] mr6VarArr2;
        mr6 mr6Var;
        ?? r5;
        int iL;
        int i2;
        int i3;
        int iM;
        BitSet bitSet2;
        int i4;
        int i5;
        ox0 ox0Var2 = ox0Var;
        BitSet bitSet3 = this.y;
        int i6 = this.p;
        bitSet3.set(0, i6, true);
        po3 po3Var2 = this.v;
        if (po3Var2.i) {
            i = po3Var.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = po3Var.e == 1 ? po3Var.g + po3Var.b : po3Var.f - po3Var.b;
        }
        int i7 = po3Var.e;
        int i8 = 0;
        while (true) {
            mr6VarArr = this.q;
            if (i8 >= i6) {
                break;
            }
            if (!((ArrayList) mr6VarArr[i8].f).isEmpty()) {
                b1(mr6VarArr[i8], i7, i);
            }
            i8++;
        }
        boolean z = this.x;
        kx kxVar = this.r;
        int iM2 = z ? kxVar.m() : kxVar.q();
        boolean z2 = false;
        while (true) {
            int i9 = po3Var.c;
            if (i9 < 0 || i9 >= nx5Var.b() || (!po3Var2.i && bitSet3.isEmpty())) {
                break;
            }
            View viewD = ox0Var2.d(po3Var.c);
            po3Var.c += po3Var.d;
            iy6 iy6Var = (iy6) viewD.getLayoutParams();
            int iB = ((dx5) iy6Var).a.b();
            d68 d68Var = this.B;
            int[] iArr = (int[]) d68Var.y;
            int i10 = (iArr == null || iB >= iArr.length) ? -1 : iArr[iB];
            if (i10 == -1) {
                if (S0(po3Var.e)) {
                    i5 = i6 - 1;
                    i6 = -1;
                    i4 = -1;
                } else {
                    i4 = 1;
                    i5 = 0;
                }
                mr6 mr6Var2 = null;
                int i11 = i4;
                if (po3Var.e == 1) {
                    int iQ = kxVar.q();
                    mr6VarArr2 = mr6VarArr;
                    int i12 = i5;
                    int i13 = Integer.MAX_VALUE;
                    while (i12 != i6) {
                        int i14 = i12;
                        mr6 mr6Var3 = mr6VarArr2[i14];
                        BitSet bitSet4 = bitSet3;
                        int i15 = mr6Var3.i(iQ);
                        if (i15 < i13) {
                            i13 = i15;
                            mr6Var2 = mr6Var3;
                        }
                        i12 = i14 + i11;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    mr6VarArr2 = mr6VarArr;
                    int iM3 = kxVar.m();
                    int i16 = i5;
                    int i17 = Integer.MIN_VALUE;
                    while (i16 != i6) {
                        mr6 mr6Var4 = mr6VarArr2[i16];
                        int i18 = i6;
                        int iL2 = mr6Var4.l(iM3);
                        if (iL2 > i17) {
                            i17 = iL2;
                            mr6Var2 = mr6Var4;
                        }
                        i16 += i11;
                        i6 = i18;
                    }
                }
                mr6Var = mr6Var2;
                d68Var.n(iB);
                ((int[]) d68Var.y)[iB] = mr6Var.e;
            } else {
                bitSet = bitSet3;
                i6 = i6;
                mr6VarArr2 = mr6VarArr;
                mr6Var = mr6VarArr2[i10];
            }
            iy6Var.e = mr6Var;
            if (po3Var.e == 1) {
                r5 = 0;
                b(-1, viewD, false);
            } else {
                r5 = 0;
                b(0, viewD, false);
            }
            int i19 = this.t;
            if (i19 == 1) {
                Q0(viewD, cx5.w(r5, this.u, this.l, r5, ((ViewGroup.MarginLayoutParams) iy6Var).width), cx5.w(true, this.o, this.m, D() + G(), ((ViewGroup.MarginLayoutParams) iy6Var).height));
            } else {
                Q0(viewD, cx5.w(true, this.n, this.l, F() + E(), ((ViewGroup.MarginLayoutParams) iy6Var).width), cx5.w(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) iy6Var).height));
            }
            if (po3Var.e == 1) {
                i2 = mr6Var.i(iM2);
                iL = kxVar.i(viewD) + i2;
            } else {
                iL = mr6Var.l(iM2);
                i2 = iL - kxVar.i(viewD);
            }
            int i20 = po3Var.e;
            mr6 mr6Var5 = iy6Var.e;
            if (i20 == 1) {
                mr6Var5.getClass();
                iy6 iy6Var2 = (iy6) viewD.getLayoutParams();
                iy6Var2.e = mr6Var5;
                ArrayList arrayList = (ArrayList) mr6Var5.f;
                arrayList.add(viewD);
                mr6Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    mr6Var5.b = Integer.MIN_VALUE;
                }
                if (((dx5) iy6Var2).a.h() || ((dx5) iy6Var2).a.k()) {
                    mr6Var5.d = ((StaggeredGridLayoutManager) mr6Var5.g).r.i(viewD) + mr6Var5.d;
                }
            } else {
                mr6Var5.getClass();
                iy6 iy6Var3 = (iy6) viewD.getLayoutParams();
                iy6Var3.e = mr6Var5;
                ArrayList arrayList2 = (ArrayList) mr6Var5.f;
                arrayList2.add(0, viewD);
                mr6Var5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    mr6Var5.c = Integer.MIN_VALUE;
                }
                if (((dx5) iy6Var3).a.h() || ((dx5) iy6Var3).a.k()) {
                    mr6Var5.d = ((StaggeredGridLayoutManager) mr6Var5.g).r.i(viewD) + mr6Var5.d;
                }
            }
            boolean zP0 = P0();
            kx kxVar2 = this.s;
            if (zP0 && i19 == 1) {
                iM = kxVar2.m() - (((i6 - 1) - mr6Var.e) * this.u);
                i3 = iM - kxVar2.i(viewD);
            } else {
                int iQ2 = (mr6Var.e * this.u) + kxVar2.q();
                int i21 = kxVar2.i(viewD) + iQ2;
                i3 = iQ2;
                iM = i21;
            }
            z2 = true;
            if (i19 == 1) {
                cx5.N(viewD, i3, i2, iM, iL);
            } else {
                cx5.N(viewD, i2, i3, iL, iM);
            }
            b1(mr6Var, po3Var2.e, i);
            ox0Var2 = ox0Var;
            U0(ox0Var2, po3Var2);
            if (po3Var2.h && viewD.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(mr6Var.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i6 = i6;
            mr6VarArr = mr6VarArr2;
        }
        if (!z2) {
            U0(ox0Var2, po3Var2);
        }
        if (po3Var2.e == -1) {
            iL0 = kxVar.q() - M0(kxVar.q());
        } else {
            iL0 = L0(kxVar.m()) - kxVar.m();
        }
        if (iL0 > 0) {
            return Math.min(po3Var.b, iL0);
        }
        return 0;
    }

    public final View F0(boolean z) {
        kx kxVar = this.r;
        int iQ = kxVar.q();
        int iM = kxVar.m();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iK = kxVar.k(viewU);
            int iH = kxVar.h(viewU);
            if (iH > iQ && iK < iM) {
                if (iH <= iM || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View G0(boolean z) {
        kx kxVar = this.r;
        int iQ = kxVar.q();
        int iM = kxVar.m();
        int iV = v();
        View view = null;
        for (int i = 0; i < iV; i++) {
            View viewU = u(i);
            int iK = kxVar.k(viewU);
            if (kxVar.h(viewU) > iQ && iK < iM) {
                if (iK >= iQ || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void H0(ox0 ox0Var, nx5 nx5Var, boolean z) {
        int iM;
        int iL0 = L0(Integer.MIN_VALUE);
        if (iL0 != Integer.MIN_VALUE && (iM = this.r.m() - iL0) > 0) {
            int i = iM - (-Y0(-iM, ox0Var, nx5Var));
            if (!z || i <= 0) {
                return;
            }
            this.r.u(i);
        }
    }

    public final void I0(ox0 ox0Var, nx5 nx5Var, boolean z) {
        int iQ;
        int iM0 = M0(Integer.MAX_VALUE);
        if (iM0 != Integer.MAX_VALUE && (iQ = iM0 - this.r.q()) > 0) {
            int iY0 = iQ - Y0(iQ, ox0Var, nx5Var);
            if (!z || iY0 <= 0) {
                return;
            }
            this.r.u(-iY0);
        }
    }

    public final int J0() {
        if (v() == 0) {
            return 0;
        }
        return cx5.H(u(0));
    }

    public final int K0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return cx5.H(u(iV - 1));
    }

    @Override // defpackage.cx5
    public final boolean L() {
        return this.C != 0;
    }

    public final int L0(int i) {
        int i2 = this.q[0].i(i);
        for (int i3 = 1; i3 < this.p; i3++) {
            int i4 = this.q[i3].i(i);
            if (i4 > i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    public final int M0(int i) {
        int iL = this.q[0].l(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iL2 = this.q[i2].l(i);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035 */
    /* JADX WARN: Code duplicated, block: B:22:0x0037 */
    /* JADX WARN: Code duplicated, block: B:24:0x003e */
    /* JADX WARN: Code duplicated, block: B:27:0x004d */
    /* JADX WARN: Code duplicated, block: B:30:0x0053 */
    /* JADX WARN: Code duplicated, block: B:33:0x0065 */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 */
    /* JADX WARN: Code duplicated, block: B:39:0x007a */
    /* JADX WARN: Code duplicated, block: B:42:0x0093 */
    /* JADX WARN: Code duplicated, block: B:43:0x009d */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac */
    /* JADX WARN: Code duplicated, block: B:47:0x00af */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:61:0x0050 */
    /* JADX WARN: Code duplicated, block: B:62:0x0051 */
    /* JADX WARN: Code duplicated, block: B:63:0x0077 */
    /* JADX WARN: Code duplicated, block: B:64:0x0078 */
    /* JADX WARN: Code duplicated, block: B:65:? */
    /* JADX WARN: Code duplicated, block: B:66:? */
    public final void N0(int i, int i2, int i3) {
        int i4;
        int i5;
        d68 d68Var;
        int[] iArr;
        int iK0;
        ArrayList arrayList;
        int size;
        jy6 jy6Var;
        int size2;
        int i6;
        int i7;
        int[] iArr2;
        int iK1 = this.x ? K0() : J0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            d68Var = this.B;
            iArr = (int[]) d68Var.y;
            if (iArr != null && i5 < iArr.length) {
                arrayList = (ArrayList) d68Var.z;
                if (arrayList == null) {
                    i7 = -1;
                } else {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            jy6Var = null;
                            break;
                        }
                        jy6Var = (jy6) ((ArrayList) d68Var.z).get(size);
                        if (jy6Var.x == i5) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (jy6Var != null) {
                        ((ArrayList) d68Var.z).remove(jy6Var);
                    }
                    size2 = ((ArrayList) d68Var.z).size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            i6 = -1;
                            break;
                        } else if (((jy6) ((ArrayList) d68Var.z).get(i6)).x >= i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        jy6 jy6Var2 = (jy6) ((ArrayList) d68Var.z).get(i6);
                        ((ArrayList) d68Var.z).remove(i6);
                        i7 = jy6Var2.x;
                    } else {
                        i7 = -1;
                    }
                }
                iArr2 = (int[]) d68Var.y;
                if (i7 == -1) {
                    Arrays.fill(iArr2, i5, iArr2.length, -1);
                    int length = ((int[]) d68Var.y).length;
                } else {
                    Arrays.fill((int[]) d68Var.y, i5, Math.min(i7 + 1, iArr2.length), -1);
                }
            }
            if (i3 != 1) {
                d68Var.B(i, i2);
            } else if (i3 != 2) {
                d68Var.C(i, i2);
            } else if (i3 == 8) {
                d68Var.C(i, 1);
                d68Var.B(i2, 1);
            }
            if (i4 <= iK1) {
                return;
            }
            if (this.x) {
                iK0 = J0();
            } else {
                iK0 = K0();
            }
            if (i5 <= iK0) {
                n0();
            }
        }
        i4 = i + i2;
        i5 = i;
        d68Var = this.B;
        iArr = (int[]) d68Var.y;
        if (iArr != null) {
            arrayList = (ArrayList) d68Var.z;
            if (arrayList == null) {
                i7 = -1;
            } else {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        jy6Var = null;
                        break;
                    }
                    jy6Var = (jy6) ((ArrayList) d68Var.z).get(size);
                    if (jy6Var.x == i5) {
                        break;
                        break;
                    }
                    size--;
                }
                if (jy6Var != null) {
                    ((ArrayList) d68Var.z).remove(jy6Var);
                }
                size2 = ((ArrayList) d68Var.z).size();
                i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        i6 = -1;
                        break;
                    } else {
                        if (((jy6) ((ArrayList) d68Var.z).get(i6)).x >= i5) {
                            break;
                            break;
                        }
                        i6++;
                    }
                }
                if (i6 != -1) {
                    jy6 jy6Var3 = (jy6) ((ArrayList) d68Var.z).get(i6);
                    ((ArrayList) d68Var.z).remove(i6);
                    i7 = jy6Var3.x;
                } else {
                    i7 = -1;
                }
            }
            iArr2 = (int[]) d68Var.y;
            if (i7 == -1) {
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                int length2 = ((int[]) d68Var.y).length;
            } else {
                Arrays.fill((int[]) d68Var.y, i5, Math.min(i7 + 1, iArr2.length), -1);
            }
        }
        if (i3 != 1) {
            d68Var.B(i, i2);
        } else if (i3 != 2) {
            d68Var.C(i, i2);
        } else if (i3 == 8) {
            d68Var.C(i, 1);
            d68Var.B(i2, 1);
        }
        if (i4 <= iK1) {
            return;
        }
        if (this.x) {
            iK0 = J0();
        } else {
            iK0 = K0();
        }
        if (i5 <= iK0) {
            n0();
        }
    }

    @Override // defpackage.cx5
    public final void O(int i) {
        super.O(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            mr6 mr6Var = this.q[i2];
            int i3 = mr6Var.b;
            if (i3 != Integer.MIN_VALUE) {
                mr6Var.b = i3 + i;
            }
            int i4 = mr6Var.c;
            if (i4 != Integer.MIN_VALUE) {
                mr6Var.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:74:0x002a */
    public final View O0() {
        boolean z;
        boolean z2;
        int iV = v();
        int i = iV - 1;
        int i2 = this.p;
        BitSet bitSet = new BitSet(i2);
        bitSet.set(0, i2, true);
        byte b = (this.t == 1 && P0()) ? (byte) 1 : (byte) -1;
        if (this.x) {
            iV = -1;
        } else {
            i = 0;
        }
        int i3 = i < iV ? 1 : -1;
        while (i != iV) {
            View viewU = u(i);
            iy6 iy6Var = (iy6) viewU.getLayoutParams();
            boolean z3 = bitSet.get(iy6Var.e.e);
            kx kxVar = this.r;
            if (z3) {
                mr6 mr6Var = iy6Var.e;
                if (this.x) {
                    int i4 = mr6Var.c;
                    if (i4 == Integer.MIN_VALUE) {
                        mr6Var.b();
                        i4 = mr6Var.c;
                    }
                    if (i4 < kxVar.m()) {
                        ((iy6) ((View) bv0.d(1, (ArrayList) mr6Var.f)).getLayoutParams()).getClass();
                        return viewU;
                    }
                } else {
                    int i5 = mr6Var.b;
                    ArrayList arrayList = (ArrayList) mr6Var.f;
                    if (i5 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        iy6 iy6Var2 = (iy6) view.getLayoutParams();
                        mr6Var.b = ((StaggeredGridLayoutManager) mr6Var.g).r.k(view);
                        iy6Var2.getClass();
                        i5 = mr6Var.b;
                    }
                    if (i5 > kxVar.q()) {
                        ((iy6) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewU;
                    }
                }
                bitSet.clear(iy6Var.e.e);
            }
            i += i3;
            if (i != iV) {
                View viewU2 = u(i);
                if (this.x) {
                    int iH = kxVar.h(viewU);
                    int iH2 = kxVar.h(viewU2);
                    if (iH >= iH2) {
                        if (iH == iH2) {
                            if (iy6Var.e.e - ((iy6) viewU2.getLayoutParams()).e.e < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewU;
                }
                int iK = kxVar.k(viewU);
                int iK2 = kxVar.k(viewU2);
                if (iK <= iK2) {
                    if (iK == iK2) {
                        if (iy6Var.e.e - ((iy6) viewU2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewU;
            }
        }
        return null;
    }

    @Override // defpackage.cx5
    public final void P(int i) {
        super.P(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            mr6 mr6Var = this.q[i2];
            int i3 = mr6Var.b;
            if (i3 != Integer.MIN_VALUE) {
                mr6Var.b = i3 + i;
            }
            int i4 = mr6Var.c;
            if (i4 != Integer.MIN_VALUE) {
                mr6Var.c = i4 + i;
            }
        }
    }

    public final boolean P0() {
        return C() == 1;
    }

    @Override // defpackage.cx5
    public final void Q() {
        this.B.l();
        for (int i = 0; i < this.p; i++) {
            this.q[i].c();
        }
    }

    public final void Q0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.K(view));
        }
        iy6 iy6Var = (iy6) view.getLayoutParams();
        int iC1 = c1(i, ((ViewGroup.MarginLayoutParams) iy6Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) iy6Var).rightMargin + rect.right);
        int iC2 = c1(i2, ((ViewGroup.MarginLayoutParams) iy6Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) iy6Var).bottomMargin + rect.bottom);
        if (w0(view, iC1, iC2, iy6Var)) {
            view.measure(iC1, iC2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0189 */
    /* JADX WARN: Code duplicated, block: B:108:0x018b */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0 */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb */
    /* JADX WARN: Code duplicated, block: B:254:0x03e8 */
    /* JADX WARN: Code duplicated, block: B:265:0x01de */
    /* JADX WARN: Code duplicated, block: B:269:0x01de */
    public final void R0(ox0 ox0Var, nx5 nx5Var, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ky6 ky6Var;
        int iV;
        int i2;
        int iH;
        int iH2;
        int iV2;
        boolean z4;
        int i3;
        boolean z5;
        ky6 ky6Var2 = this.F;
        hy6 hy6Var = this.H;
        if (!(ky6Var2 == null && this.z == -1) && nx5Var.b() == 0) {
            i0(ox0Var);
            hy6Var.a();
            return;
        }
        boolean z6 = hy6Var.e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = hy6Var.g;
        boolean z7 = (z6 && this.z == -1 && this.F == null) ? false : true;
        mr6[] mr6VarArr = this.q;
        int i4 = this.p;
        d68 d68Var = this.B;
        if (z7) {
            hy6Var.a();
            ky6 ky6Var3 = this.F;
            kx kxVar = this.r;
            if (ky6Var3 != null) {
                int i5 = ky6Var3.z;
                if (i5 > 0) {
                    if (i5 == i4) {
                        for (int i6 = 0; i6 < i4; i6++) {
                            mr6VarArr[i6].c();
                            ky6 ky6Var4 = this.F;
                            int iM = ky6Var4.A[i6];
                            if (iM != Integer.MIN_VALUE) {
                                iM += ky6Var4.F ? kxVar.m() : kxVar.q();
                            }
                            mr6 mr6Var = mr6VarArr[i6];
                            mr6Var.b = iM;
                            mr6Var.c = iM;
                        }
                    } else {
                        ky6Var3.A = null;
                        ky6Var3.z = 0;
                        ky6Var3.B = 0;
                        ky6Var3.C = null;
                        ky6Var3.D = null;
                        ky6Var3.x = ky6Var3.y;
                    }
                }
                ky6 ky6Var5 = this.F;
                this.E = ky6Var5.G;
                boolean z8 = ky6Var5.E;
                c(null);
                ky6 ky6Var6 = this.F;
                if (ky6Var6 != null && ky6Var6.E != z8) {
                    ky6Var6.E = z8;
                }
                this.w = z8;
                n0();
                X0();
                ky6 ky6Var7 = this.F;
                int i7 = ky6Var7.x;
                if (i7 != -1) {
                    this.z = i7;
                    hy6Var.c = ky6Var7.F;
                } else {
                    hy6Var.c = this.x;
                }
                if (ky6Var7.B > 1) {
                    d68Var.y = ky6Var7.C;
                    d68Var.z = ky6Var7.D;
                }
            } else {
                X0();
                hy6Var.c = this.x;
            }
            if (nx5Var.g || (i3 = this.z) == -1) {
                if (this.D) {
                    int iB = nx5Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iH2 = 0;
                            break;
                        }
                        iH2 = cx5.H(u(iV2));
                        if (iH2 < 0 && iH2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = nx5Var.b();
                    iV = v();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iV) {
                            iH2 = 0;
                            break;
                        }
                        iH = cx5.H(u(i2));
                        if (iH < 0 && iH < iB2) {
                            iH2 = iH;
                            break;
                        }
                        i2++;
                    }
                }
                hy6Var.a = iH2;
                hy6Var.b = Integer.MIN_VALUE;
                z4 = true;
            } else if (i3 < 0 || i3 >= nx5Var.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = nx5Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iH2 = 0;
                            break;
                        } else {
                            iH2 = cx5.H(u(iV2));
                            if (iH2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = nx5Var.b();
                    iV = v();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iV) {
                            iH2 = 0;
                            break;
                        } else {
                            iH = cx5.H(u(i2));
                            if (iH < 0) {
                            }
                            i2++;
                        }
                    }
                }
                hy6Var.a = iH2;
                hy6Var.b = Integer.MIN_VALUE;
                z4 = true;
            } else {
                ky6 ky6Var8 = this.F;
                if (ky6Var8 == null || ky6Var8.x == -1 || ky6Var8.z < 1) {
                    View viewQ = q(this.z);
                    if (viewQ != null) {
                        hy6Var.a = this.x ? K0() : J0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (hy6Var.c) {
                                hy6Var.b = (kxVar.m() - this.A) - kxVar.h(viewQ);
                            } else {
                                hy6Var.b = (kxVar.q() + this.A) - kxVar.k(viewQ);
                            }
                        } else if (kxVar.i(viewQ) > kxVar.r()) {
                            hy6Var.b = hy6Var.c ? kxVar.m() : kxVar.q();
                        } else {
                            int iK = kxVar.k(viewQ) - kxVar.q();
                            if (iK < 0) {
                                hy6Var.b = -iK;
                            } else {
                                int iM2 = kxVar.m() - kxVar.h(viewQ);
                                if (iM2 < 0) {
                                    hy6Var.b = iM2;
                                } else {
                                    hy6Var.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i8 = this.z;
                        hy6Var.a = i8;
                        int i9 = this.A;
                        if (i9 == Integer.MIN_VALUE) {
                            if (v() != 0) {
                                if ((i8 < J0()) != this.x) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                            } else if (this.x) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            hy6Var.c = z5;
                            kx kxVar2 = staggeredGridLayoutManager.r;
                            hy6Var.b = z5 ? kxVar2.m() : kxVar2.q();
                        } else {
                            boolean z9 = hy6Var.c;
                            kx kxVar3 = staggeredGridLayoutManager.r;
                            if (z9) {
                                hy6Var.b = kxVar3.m() - i9;
                            } else {
                                hy6Var.b = kxVar3.q() + i9;
                            }
                        }
                        z4 = true;
                        hy6Var.d = true;
                    }
                } else {
                    hy6Var.b = Integer.MIN_VALUE;
                    hy6Var.a = this.z;
                }
                z4 = true;
            }
            hy6Var.e = z4;
        }
        if (this.F == null && this.z == -1 && !(hy6Var.c == this.D && P0() == this.E)) {
            d68Var.l();
            i = 1;
            hy6Var.d = true;
        } else {
            i = 1;
        }
        if (v() > 0 && ((ky6Var = this.F) == null || ky6Var.z < i)) {
            if (hy6Var.d) {
                for (int i10 = 0; i10 < i4; i10++) {
                    mr6VarArr[i10].c();
                    int i11 = hy6Var.b;
                    if (i11 != Integer.MIN_VALUE) {
                        mr6 mr6Var2 = mr6VarArr[i10];
                        mr6Var2.b = i11;
                        mr6Var2.c = i11;
                    }
                }
            } else if (z7 || hy6Var.f == null) {
                for (int i12 = 0; i12 < i4; i12++) {
                    mr6 mr6Var3 = mr6VarArr[i12];
                    boolean z10 = this.x;
                    int i13 = hy6Var.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) mr6Var3.g;
                    int i14 = z10 ? mr6Var3.i(Integer.MIN_VALUE) : mr6Var3.l(Integer.MIN_VALUE);
                    mr6Var3.c();
                    if (i14 != Integer.MIN_VALUE && ((!z10 || i14 >= staggeredGridLayoutManager2.r.m()) && (z10 || i14 <= staggeredGridLayoutManager2.r.q()))) {
                        if (i13 != Integer.MIN_VALUE) {
                            i14 += i13;
                        }
                        mr6Var3.c = i14;
                        mr6Var3.b = i14;
                    }
                }
                int length = mr6VarArr.length;
                int[] iArr = hy6Var.f;
                if (iArr == null || iArr.length < length) {
                    hy6Var.f = new int[staggeredGridLayoutManager.q.length];
                }
                for (int i15 = 0; i15 < length; i15++) {
                    hy6Var.f[i15] = mr6VarArr[i15].l(Integer.MIN_VALUE);
                }
            } else {
                for (int i16 = 0; i16 < i4; i16++) {
                    mr6 mr6Var4 = mr6VarArr[i16];
                    mr6Var4.c();
                    int i17 = hy6Var.f[i16];
                    mr6Var4.b = i17;
                    mr6Var4.c = i17;
                }
            }
        }
        p(ox0Var);
        po3 po3Var = this.v;
        po3Var.a = false;
        kx kxVar4 = this.s;
        int iR = kxVar4.r();
        this.u = iR / i4;
        View.MeasureSpec.makeMeasureSpec(iR, kxVar4.o());
        a1(hy6Var.a, nx5Var);
        if (hy6Var.c) {
            Z0(-1);
            E0(ox0Var, po3Var, nx5Var);
            Z0(1);
            po3Var.c = hy6Var.a + po3Var.d;
            E0(ox0Var, po3Var, nx5Var);
        } else {
            Z0(1);
            E0(ox0Var, po3Var, nx5Var);
            Z0(-1);
            po3Var.c = hy6Var.a + po3Var.d;
            E0(ox0Var, po3Var, nx5Var);
        }
        if (kxVar4.o() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i18 = 0; i18 < iV3; i18++) {
                View viewU = u(i18);
                float fI = kxVar4.i(viewU);
                if (fI >= fMax) {
                    ((iy6) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fI);
                }
            }
            int i19 = this.u;
            int iRound = Math.round(fMax * i4);
            if (kxVar4.o() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, kxVar4.r());
            }
            this.u = iRound / i4;
            View.MeasureSpec.makeMeasureSpec(iRound, kxVar4.o());
            if (this.u != i19) {
                for (int i20 = 0; i20 < iV3; i20++) {
                    View viewU2 = u(i20);
                    iy6 iy6Var = (iy6) viewU2.getLayoutParams();
                    iy6Var.getClass();
                    boolean zP0 = P0();
                    int i21 = this.t;
                    if (zP0 && i21 == 1) {
                        int i22 = -((i4 - 1) - iy6Var.e.e);
                        viewU2.offsetLeftAndRight((this.u * i22) - (i22 * i19));
                    } else {
                        int i23 = iy6Var.e.e;
                        int i24 = this.u * i23;
                        int i25 = i23 * i19;
                        if (i21 == 1) {
                            viewU2.offsetLeftAndRight(i24 - i25);
                        } else {
                            viewU2.offsetTopAndBottom(i24 - i25);
                        }
                    }
                }
            }
        }
        if (v() <= 0) {
            z2 = true;
        } else if (this.x) {
            z2 = true;
            H0(ox0Var, nx5Var, true);
            I0(ox0Var, nx5Var, false);
        } else {
            z2 = true;
            I0(ox0Var, nx5Var, true);
            H0(ox0Var, nx5Var, false);
        }
        if (!z || nx5Var.g || this.C == 0 || v() <= 0 || O0() == null) {
            z3 = false;
        } else {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            if (C0()) {
                z3 = z2;
            } else {
                z3 = false;
            }
        }
        if (nx5Var.g) {
            hy6Var.a();
        }
        this.D = hy6Var.c;
        this.E = P0();
        if (z3) {
            hy6Var.a();
            R0(ox0Var, nx5Var, false);
        }
    }

    @Override // defpackage.cx5
    public final void S(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].c();
        }
        recyclerView.requestLayout();
    }

    public final boolean S0(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == P0();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048 */
    /* JADX WARN: Code duplicated, block: B:34:0x004f */
    @Override // defpackage.cx5
    public final View T(View view, int i, ox0 ox0Var, nx5 nx5Var) {
        View viewB;
        int i2;
        if (v() != 0) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (viewB = recyclerView.B(view)) == null || ((ArrayList) this.a.A).contains(viewB)) {
                viewB = null;
            }
            if (viewB != null) {
                X0();
                int i3 = this.t;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i == 66 ? i3 == 0 : !(i != 130 || i3 != 1)) {
                                    i2 = 1;
                                }
                            } else if (i3 == 1) {
                                i2 = -1;
                            }
                            i2 = Integer.MIN_VALUE;
                        } else if (i3 == 0) {
                            i2 = -1;
                        } else {
                            i2 = Integer.MIN_VALUE;
                        }
                    } else if (i3 != 1 && P0()) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                } else if (i3 != 1 && P0()) {
                    i2 = 1;
                } else {
                    i2 = -1;
                }
                if (i2 != Integer.MIN_VALUE) {
                    iy6 iy6Var = (iy6) viewB.getLayoutParams();
                    iy6Var.getClass();
                    mr6 mr6Var = iy6Var.e;
                    int iK0 = i2 == 1 ? K0() : J0();
                    a1(iK0, nx5Var);
                    Z0(i2);
                    po3 po3Var = this.v;
                    po3Var.c = po3Var.d + iK0;
                    po3Var.b = (int) (this.r.r() * 0.33333334f);
                    po3Var.h = true;
                    po3Var.a = false;
                    E0(ox0Var, po3Var, nx5Var);
                    this.D = this.x;
                    View viewJ = mr6Var.j(iK0, i2);
                    if (viewJ != null && viewJ != viewB) {
                        return viewJ;
                    }
                    boolean zS0 = S0(i2);
                    mr6[] mr6VarArr = this.q;
                    int i4 = this.p;
                    if (zS0) {
                        for (int i5 = i4 - 1; i5 >= 0; i5--) {
                            View viewJ2 = mr6VarArr[i5].j(iK0, i2);
                            if (viewJ2 != null && viewJ2 != viewB) {
                                return viewJ2;
                            }
                        }
                    } else {
                        for (int i6 = 0; i6 < i4; i6++) {
                            View viewJ3 = mr6VarArr[i6].j(iK0, i2);
                            if (viewJ3 != null && viewJ3 != viewB) {
                                return viewJ3;
                            }
                        }
                    }
                    boolean z = (this.w ^ true) == (i2 == -1);
                    View viewQ = q(z ? mr6Var.e() : mr6Var.f());
                    if (viewQ != null && viewQ != viewB) {
                        return viewQ;
                    }
                    if (S0(i2)) {
                        for (int i7 = i4 - 1; i7 >= 0; i7--) {
                            if (i7 != mr6Var.e) {
                                View viewQ2 = q(z ? mr6VarArr[i7].e() : mr6VarArr[i7].f());
                                if (viewQ2 != null && viewQ2 != viewB) {
                                    return viewQ2;
                                }
                            }
                        }
                    } else {
                        for (int i8 = 0; i8 < i4; i8++) {
                            View viewQ3 = q(z ? mr6VarArr[i8].e() : mr6VarArr[i8].f());
                            if (viewQ3 != null && viewQ3 != viewB) {
                                return viewQ3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void T0(int i, nx5 nx5Var) {
        int iJ0;
        int i2;
        if (i > 0) {
            iJ0 = K0();
            i2 = 1;
        } else {
            iJ0 = J0();
            i2 = -1;
        }
        po3 po3Var = this.v;
        po3Var.a = true;
        a1(iJ0, nx5Var);
        Z0(i2);
        po3Var.c = iJ0 + po3Var.d;
        po3Var.b = Math.abs(i);
    }

    @Override // defpackage.cx5
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            View viewG0 = G0(false);
            View viewF0 = F0(false);
            if (viewG0 == null || viewF0 == null) {
                return;
            }
            int iH = cx5.H(viewG0);
            int iH2 = cx5.H(viewF0);
            if (iH < iH2) {
                accessibilityEvent.setFromIndex(iH);
                accessibilityEvent.setToIndex(iH2);
            } else {
                accessibilityEvent.setFromIndex(iH2);
                accessibilityEvent.setToIndex(iH);
            }
        }
    }

    public final void U0(ox0 ox0Var, po3 po3Var) {
        if (!po3Var.a || po3Var.i) {
            return;
        }
        int i = po3Var.b;
        int i2 = po3Var.e;
        if (i == 0) {
            if (i2 == -1) {
                V0(ox0Var, po3Var.g);
                return;
            } else {
                W0(ox0Var, po3Var.f);
                return;
            }
        }
        int i3 = this.p;
        mr6[] mr6VarArr = this.q;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = po3Var.f;
            int iL = mr6VarArr[0].l(i5);
            while (i4 < i3) {
                int iL2 = mr6VarArr[i4].l(i5);
                if (iL2 > iL) {
                    iL = iL2;
                }
                i4++;
            }
            int i6 = i5 - iL;
            int iMin = po3Var.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, po3Var.b);
            }
            V0(ox0Var, iMin);
            return;
        }
        int i7 = po3Var.g;
        int i8 = mr6VarArr[0].i(i7);
        while (i4 < i3) {
            int i9 = mr6VarArr[i4].i(i7);
            if (i9 < i8) {
                i8 = i9;
            }
            i4++;
        }
        int i10 = i8 - po3Var.g;
        int iMin2 = po3Var.f;
        if (i10 >= 0) {
            iMin2 += Math.min(i10, po3Var.b);
        }
        W0(ox0Var, iMin2);
    }

    public final void V0(ox0 ox0Var, int i) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            kx kxVar = this.r;
            if (kxVar.k(viewU) < i || kxVar.t(viewU) < i) {
                return;
            }
            iy6 iy6Var = (iy6) viewU.getLayoutParams();
            iy6Var.getClass();
            if (((ArrayList) iy6Var.e.f).size() == 1) {
                return;
            }
            mr6 mr6Var = iy6Var.e;
            ArrayList arrayList = (ArrayList) mr6Var.f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            iy6 iy6Var2 = (iy6) view.getLayoutParams();
            iy6Var2.e = null;
            if (((dx5) iy6Var2).a.h() || ((dx5) iy6Var2).a.k()) {
                mr6Var.d -= ((StaggeredGridLayoutManager) mr6Var.g).r.i(view);
            }
            if (size == 1) {
                mr6Var.b = Integer.MIN_VALUE;
            }
            mr6Var.c = Integer.MIN_VALUE;
            k0(viewU, ox0Var);
        }
    }

    public final void W0(ox0 ox0Var, int i) {
        while (v() > 0) {
            View viewU = u(0);
            kx kxVar = this.r;
            if (kxVar.h(viewU) > i || kxVar.s(viewU) > i) {
                return;
            }
            iy6 iy6Var = (iy6) viewU.getLayoutParams();
            iy6Var.getClass();
            if (((ArrayList) iy6Var.e.f).size() == 1) {
                return;
            }
            mr6 mr6Var = iy6Var.e;
            ArrayList arrayList = (ArrayList) mr6Var.f;
            View view = (View) arrayList.remove(0);
            iy6 iy6Var2 = (iy6) view.getLayoutParams();
            iy6Var2.e = null;
            if (arrayList.size() == 0) {
                mr6Var.c = Integer.MIN_VALUE;
            }
            if (((dx5) iy6Var2).a.h() || ((dx5) iy6Var2).a.k()) {
                mr6Var.d -= ((StaggeredGridLayoutManager) mr6Var.g).r.i(view);
            }
            mr6Var.b = Integer.MIN_VALUE;
            k0(viewU, ox0Var);
        }
    }

    public final void X0() {
        if (this.t == 1 || !P0()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // defpackage.cx5
    public final void Y(int i, int i2) {
        N0(i, i2, 1);
    }

    public final int Y0(int i, ox0 ox0Var, nx5 nx5Var) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        T0(i, nx5Var);
        po3 po3Var = this.v;
        int iE0 = E0(ox0Var, po3Var, nx5Var);
        if (po3Var.b >= iE0) {
            i = i < 0 ? -iE0 : iE0;
        }
        this.r.u(-i);
        this.D = this.x;
        po3Var.b = 0;
        U0(ox0Var, po3Var);
        return i;
    }

    @Override // defpackage.cx5
    public final void Z() {
        this.B.l();
        n0();
    }

    public final void Z0(int i) {
        po3 po3Var = this.v;
        po3Var.e = i;
        po3Var.d = this.x != (i == -1) ? -1 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c */
    @Override // defpackage.mx5
    public final PointF a(int i) {
        int i2 = -1;
        if (v() != 0) {
            if ((i < J0()) == this.x) {
                i2 = 1;
            }
        } else if (this.x) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    @Override // defpackage.cx5
    public final void a0(int i, int i2) {
        N0(i, i2, 8);
    }

    public final void a1(int i, nx5 nx5Var) {
        int iR;
        int iR2;
        int i2;
        po3 po3Var = this.v;
        boolean z = false;
        po3Var.b = 0;
        po3Var.c = i;
        zr3 zr3Var = this.e;
        kx kxVar = this.r;
        if (zr3Var == null || !zr3Var.e || (i2 = nx5Var.a) == -1) {
            iR = 0;
            iR2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iR = kxVar.r();
                iR2 = 0;
            } else {
                iR2 = kxVar.r();
                iR = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.E) {
            po3Var.g = kxVar.l() + iR;
            po3Var.f = -iR2;
        } else {
            po3Var.f = kxVar.q() - iR2;
            po3Var.g = kxVar.m() + iR;
        }
        po3Var.h = false;
        po3Var.a = true;
        if (kxVar.o() == 0 && kxVar.l() == 0) {
            z = true;
        }
        po3Var.i = z;
    }

    @Override // defpackage.cx5
    public final void b0(int i, int i2) {
        N0(i, i2, 2);
    }

    public final void b1(mr6 mr6Var, int i, int i2) {
        int i3 = mr6Var.d;
        int i4 = mr6Var.e;
        BitSet bitSet = this.y;
        if (i != -1) {
            int i5 = mr6Var.c;
            if (i5 == Integer.MIN_VALUE) {
                mr6Var.b();
                i5 = mr6Var.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = mr6Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) mr6Var.f).get(0);
            iy6 iy6Var = (iy6) view.getLayoutParams();
            mr6Var.b = ((StaggeredGridLayoutManager) mr6Var.g).r.k(view);
            iy6Var.getClass();
            i6 = mr6Var.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // defpackage.cx5
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // defpackage.cx5
    public final void c0(int i, int i2) {
        N0(i, i2, 4);
    }

    @Override // defpackage.cx5
    public final boolean d() {
        return this.t == 0;
    }

    @Override // defpackage.cx5
    public final void d0(ox0 ox0Var, nx5 nx5Var) {
        R0(ox0Var, nx5Var, true);
    }

    @Override // defpackage.cx5
    public final boolean e() {
        return this.t == 1;
    }

    @Override // defpackage.cx5
    public final void e0(nx5 nx5Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // defpackage.cx5
    public final boolean f(dx5 dx5Var) {
        return dx5Var instanceof iy6;
    }

    @Override // defpackage.cx5
    public final void f0(Parcelable parcelable) {
        if (parcelable instanceof ky6) {
            ky6 ky6Var = (ky6) parcelable;
            this.F = ky6Var;
            if (this.z != -1) {
                ky6Var.x = -1;
                ky6Var.y = -1;
                ky6Var.A = null;
                ky6Var.z = 0;
                ky6Var.B = 0;
                ky6Var.C = null;
                ky6Var.D = null;
            }
            n0();
        }
    }

    @Override // defpackage.cx5
    public final Parcelable g0() {
        int iL;
        int iQ;
        int[] iArr;
        ky6 ky6Var = this.F;
        if (ky6Var != null) {
            ky6 ky6Var2 = new ky6();
            ky6Var2.z = ky6Var.z;
            ky6Var2.x = ky6Var.x;
            ky6Var2.y = ky6Var.y;
            ky6Var2.A = ky6Var.A;
            ky6Var2.B = ky6Var.B;
            ky6Var2.C = ky6Var.C;
            ky6Var2.E = ky6Var.E;
            ky6Var2.F = ky6Var.F;
            ky6Var2.G = ky6Var.G;
            ky6Var2.D = ky6Var.D;
            return ky6Var2;
        }
        ky6 ky6Var3 = new ky6();
        ky6Var3.E = this.w;
        ky6Var3.F = this.D;
        ky6Var3.G = this.E;
        d68 d68Var = this.B;
        if (d68Var == null || (iArr = (int[]) d68Var.y) == null) {
            ky6Var3.B = 0;
        } else {
            ky6Var3.C = iArr;
            ky6Var3.B = iArr.length;
            ky6Var3.D = (ArrayList) d68Var.z;
        }
        if (v() <= 0) {
            ky6Var3.x = -1;
            ky6Var3.y = -1;
            ky6Var3.z = 0;
            return ky6Var3;
        }
        ky6Var3.x = this.D ? K0() : J0();
        View viewF0 = this.x ? F0(true) : G0(true);
        ky6Var3.y = viewF0 != null ? cx5.H(viewF0) : -1;
        int i = this.p;
        ky6Var3.z = i;
        ky6Var3.A = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.D;
            kx kxVar = this.r;
            mr6[] mr6VarArr = this.q;
            if (z) {
                iL = mr6VarArr[i2].i(Integer.MIN_VALUE);
                if (iL != Integer.MIN_VALUE) {
                    iQ = kxVar.m();
                    iL -= iQ;
                }
            } else {
                iL = mr6VarArr[i2].l(Integer.MIN_VALUE);
                if (iL != Integer.MIN_VALUE) {
                    iQ = kxVar.q();
                    iL -= iQ;
                }
            }
            ky6Var3.A[i2] = iL;
        }
        return ky6Var3;
    }

    @Override // defpackage.cx5
    public final void h(int i, int i2, nx5 nx5Var, zg0 zg0Var) {
        po3 po3Var;
        int i3;
        if (this.t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        T0(i, nx5Var);
        int[] iArr = this.J;
        int i4 = this.p;
        if (iArr == null || iArr.length < i4) {
            this.J = new int[i4];
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            po3Var = this.v;
            if (i5 >= i4) {
                break;
            }
            int i7 = po3Var.d;
            mr6[] mr6VarArr = this.q;
            if (i7 == -1) {
                int i8 = po3Var.f;
                i3 = i8 - mr6VarArr[i5].l(i8);
            } else {
                i3 = mr6VarArr[i5].i(po3Var.g) - po3Var.g;
            }
            if (i3 >= 0) {
                this.J[i6] = i3;
                i6++;
            }
            i5++;
        }
        Arrays.sort(this.J, 0, i6);
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = po3Var.c;
            if (i10 < 0 || i10 >= nx5Var.b()) {
                return;
            }
            zg0Var.c(po3Var.c, this.J[i9]);
            po3Var.c += po3Var.d;
        }
    }

    @Override // defpackage.cx5
    public final void h0(int i) {
        if (i == 0) {
            C0();
        }
    }

    @Override // defpackage.cx5
    public final int j(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return hl0.o(nx5Var, this.r, G0(z), F0(z), this, this.I);
    }

    @Override // defpackage.cx5
    public final int k(nx5 nx5Var) {
        return D0(nx5Var);
    }

    @Override // defpackage.cx5
    public final int l(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return hl0.q(nx5Var, this.r, G0(z), F0(z), this, this.I);
    }

    @Override // defpackage.cx5
    public final int m(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return hl0.o(nx5Var, this.r, G0(z), F0(z), this, this.I);
    }

    @Override // defpackage.cx5
    public final int n(nx5 nx5Var) {
        return D0(nx5Var);
    }

    @Override // defpackage.cx5
    public final int o(nx5 nx5Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return hl0.q(nx5Var, this.r, G0(z), F0(z), this, this.I);
    }

    @Override // defpackage.cx5
    public final int o0(int i, ox0 ox0Var, nx5 nx5Var) {
        return Y0(i, ox0Var, nx5Var);
    }

    @Override // defpackage.cx5
    public final void p0(int i) {
        ky6 ky6Var = this.F;
        if (ky6Var != null && ky6Var.x != i) {
            ky6Var.A = null;
            ky6Var.z = 0;
            ky6Var.x = -1;
            ky6Var.y = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        n0();
    }

    @Override // defpackage.cx5
    public final int q0(int i, ox0 ox0Var, nx5 nx5Var) {
        return Y0(i, ox0Var, nx5Var);
    }

    @Override // defpackage.cx5
    public final dx5 r() {
        return this.t == 0 ? new iy6(-2, -1) : new iy6(-1, -2);
    }

    @Override // defpackage.cx5
    public final dx5 s(Context context, AttributeSet attributeSet) {
        return new iy6(context, attributeSet);
    }

    @Override // defpackage.cx5
    public final dx5 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new iy6((ViewGroup.MarginLayoutParams) layoutParams) : new iy6(layoutParams);
    }

    @Override // defpackage.cx5
    public final void t0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        int iF = F() + E();
        int iD = D() + G();
        int i3 = this.t;
        int i4 = this.p;
        if (i3 == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = nw7.a;
            iG2 = cx5.g(i2, iHeight, recyclerView.getMinimumHeight());
            iG = cx5.g(i, (this.u * i4) + iF, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = nw7.a;
            iG = cx5.g(i, iWidth, recyclerView2.getMinimumWidth());
            iG2 = cx5.g(i2, (this.u * i4) + iD, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // defpackage.cx5
    public final void z0(RecyclerView recyclerView, int i) {
        zr3 zr3Var = new zr3(recyclerView.getContext());
        zr3Var.a = i;
        A0(zr3Var);
    }
}
