package defpackage;

import android.graphics.Rect;
import android.net.Uri;
import android.os.Trace;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import io.sentry.a2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ox0 {
    public Object A;
    public final Serializable B;
    public final Object C;
    public Object D;
    public final Object E;
    public int x;
    public int y;
    public final Object z;

    public ox0(RecyclerView recyclerView) {
        this.E = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.z = arrayList;
        this.A = null;
        this.B = new ArrayList();
        this.C = Collections.unmodifiableList(arrayList);
        this.x = 2;
        this.y = 2;
    }

    public void a(rx5 rx5Var, boolean z) {
        RecyclerView.j(rx5Var);
        View view = rx5Var.a;
        RecyclerView recyclerView = (RecyclerView) this.E;
        tx5 tx5Var = recyclerView.K0;
        if (tx5Var != null) {
            sx5 sx5Var = tx5Var.e;
            nw7.p(view, sx5Var != null ? (f5) sx5Var.e.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = recyclerView.L;
            if (arrayList.size() > 0) {
                throw d37.h(0, arrayList);
            }
            if (recyclerView.D0 != null) {
                recyclerView.D.l(rx5Var);
            }
        }
        rx5Var.s = null;
        rx5Var.r = null;
        hx5 hx5VarC = c();
        hx5VarC.getClass();
        int i = rx5Var.f;
        ArrayList arrayList2 = hx5VarC.a(i).a;
        if (((gx5) hx5VarC.a.get(i)).b <= arrayList2.size()) {
            eo7.f(view);
        } else {
            rx5Var.m();
            arrayList2.add(rx5Var);
        }
    }

    public int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.E;
        nx5 nx5Var = recyclerView.D0;
        if (i >= 0 && i < nx5Var.b()) {
            return !nx5Var.g ? i : recyclerView.B.h(i, 0);
        }
        StringBuilder sbL = d37.l("invalid position ", i, ". State item count is ");
        sbL.append(nx5Var.b());
        sbL.append(recyclerView.z());
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public hx5 c() {
        if (((hx5) this.D) == null) {
            hx5 hx5Var = new hx5();
            hx5Var.a = new SparseArray();
            hx5Var.b = 0;
            hx5Var.c = Collections.newSetFromMap(new IdentityHashMap());
            this.D = hx5Var;
            e();
        }
        return (hx5) this.D;
    }

    public View d(int i) {
        return l(i, Long.MAX_VALUE).a;
    }

    public void e() {
        RecyclerView recyclerView;
        uw5 uw5Var;
        hx5 hx5Var = (hx5) this.D;
        if (hx5Var == null || (uw5Var = (recyclerView = (RecyclerView) this.E).J) == null || !recyclerView.P) {
            return;
        }
        hx5Var.c.add(uw5Var);
    }

    public void f(uw5 uw5Var, boolean z) {
        hx5 hx5Var = (hx5) this.D;
        if (hx5Var != null) {
            SparseArray sparseArray = hx5Var.a;
            Set set = hx5Var.c;
            set.remove(uw5Var);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i = 0; i < sparseArray.size(); i++) {
                ArrayList arrayList = ((gx5) sparseArray.get(sparseArray.keyAt(i))).a;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    eo7.f(((rx5) arrayList.get(i2)).a);
                }
            }
        }
    }

    public void g() {
        ArrayList arrayList = (ArrayList) this.B;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.a1) {
            zg0 zg0Var = ((RecyclerView) this.E).C0;
            int[] iArr = (int[]) zg0Var.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            zg0Var.d = 0;
        }
    }

    public void h(int i) {
        ArrayList arrayList = (ArrayList) this.B;
        a((rx5) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public void i(View view) {
        RecyclerView recyclerView = (RecyclerView) this.E;
        rx5 rx5VarJ = RecyclerView.J(view);
        if (rx5VarJ.j()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (rx5VarJ.i()) {
            rx5VarJ.n.m(rx5VarJ);
        } else if (rx5VarJ.p()) {
            rx5VarJ.j &= -33;
        }
        j(rx5VarJ);
        if (recyclerView.l0 == null || rx5VarJ.g()) {
            return;
        }
        recyclerView.l0.d(rx5VarJ);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038 */
    /* JADX WARN: Code duplicated, block: B:41:0x007e */
    /* JADX WARN: Code duplicated, block: B:43:0x008c */
    /* JADX WARN: Code duplicated, block: B:45:0x0093 */
    /* JADX WARN: Code duplicated, block: B:48:0x009e */
    /* JADX WARN: Code duplicated, block: B:75:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:76:0x00a1 */
    public void j(rx5 rx5Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList = (ArrayList) this.B;
        RecyclerView recyclerView = (RecyclerView) this.E;
        zg0 zg0Var = recyclerView.C0;
        boolean zI = rx5Var.i();
        View view = rx5Var.a;
        boolean z3 = false;
        boolean z4 = true;
        if (zI || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(rx5Var.i());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.z());
            throw new IllegalArgumentException(sb.toString());
        }
        if (rx5Var.j()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(rx5Var);
            q80.f(sb2, recyclerView.z());
            return;
        }
        if (rx5Var.o()) {
            p70.s("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.z()));
            return;
        }
        if ((rx5Var.j & 16) == 0) {
            WeakHashMap weakHashMap = nw7.a;
            if (view.hasTransientState()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (rx5Var.g()) {
            if (this.y <= 0 || (rx5Var.j & 526) != 0) {
                z2 = false;
            } else {
                int size = arrayList.size();
                if (size >= this.y && size > 0) {
                    h(0);
                    size--;
                }
                if (RecyclerView.a1 && size > 0) {
                    int i5 = rx5Var.c;
                    if (((int[]) zg0Var.c) != null) {
                        int i6 = zg0Var.d * 2;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                i = size - 1;
                                loop1: while (i >= 0) {
                                    i2 = ((rx5) arrayList.get(i)).c;
                                    if (((int[]) zg0Var.c) != null) {
                                        break;
                                    }
                                    i3 = zg0Var.d * 2;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            break loop1;
                                        } else if (((int[]) zg0Var.c)[i4] == i2) {
                                            break;
                                        } else {
                                            i4 += 2;
                                        }
                                    }
                                    i--;
                                }
                                size = i + 1;
                            } else if (((int[]) zg0Var.c)[i7] != i5) {
                                i7 += 2;
                            }
                        }
                    } else {
                        i = size - 1;
                        loop1: while (i >= 0) {
                            i2 = ((rx5) arrayList.get(i)).c;
                            if (((int[]) zg0Var.c) != null) {
                                break;
                                break;
                            }
                            i3 = zg0Var.d * 2;
                            i4 = 0;
                            while (true) {
                                if (i4 < i3) {
                                    break loop1;
                                    break loop1;
                                } else if (((int[]) zg0Var.c)[i4] == i2) {
                                    break;
                                } else {
                                    i4 += 2;
                                }
                            }
                            i--;
                        }
                        size = i + 1;
                    }
                }
                arrayList.add(size, rx5Var);
                z2 = true;
            }
            if (z2) {
                z4 = false;
            } else {
                a(rx5Var, true);
            }
            z3 = z2;
        } else {
            z4 = false;
        }
        recyclerView.D.l(rx5Var);
        if (z3 || z4 || !z) {
            return;
        }
        eo7.f(view);
        rx5Var.s = null;
        rx5Var.r = null;
    }

    public void k(View view) {
        yw5 yw5Var;
        RecyclerView recyclerView = (RecyclerView) this.E;
        rx5 rx5VarJ = RecyclerView.J(view);
        if ((rx5VarJ.j & 12) == 0 && rx5VarJ.k() && (yw5Var = recyclerView.l0) != null) {
            t91 t91Var = (t91) yw5Var;
            if (rx5VarJ.c().isEmpty() && t91Var.g && !rx5VarJ.f()) {
                if (((ArrayList) this.A) == null) {
                    this.A = new ArrayList();
                }
                rx5VarJ.n = this;
                rx5VarJ.o = true;
                ((ArrayList) this.A).add(rx5VarJ);
                return;
            }
        }
        if (rx5VarJ.f() && !rx5VarJ.h() && !recyclerView.J.b) {
            p70.s("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.z()));
            return;
        }
        rx5VarJ.n = this;
        rx5VarJ.o = false;
        ((ArrayList) this.z).add(rx5VarJ);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:111:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:115:0x01eb */
    /* JADX WARN: Code duplicated, block: B:178:0x032e */
    /* JADX WARN: Code duplicated, block: B:245:0x045c */
    /* JADX WARN: Code duplicated, block: B:247:0x0465 */
    /* JADX WARN: Code duplicated, block: B:248:0x0468 */
    /* JADX WARN: Code duplicated, block: B:250:0x046b */
    /* JADX WARN: Code duplicated, block: B:252:0x0471 */
    /* JADX WARN: Code duplicated, block: B:256:0x0490 */
    /* JADX WARN: Code duplicated, block: B:258:0x0494 */
    /* JADX WARN: Code duplicated, block: B:261:0x04a5 */
    /* JADX WARN: Code duplicated, block: B:266:0x04c6 */
    /* JADX WARN: Code duplicated, block: B:284:0x04ff */
    /* JADX WARN: Code duplicated, block: B:287:0x0504 */
    /* JADX WARN: Code duplicated, block: B:36:0x0095 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v20, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r13v8, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v4, types: [ox0] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r26v0, types: [ox0] */
    /* JADX WARN: Type inference failed for: r9v17, types: [t58] */
    /* JADX WARN: Type inference failed for: r9v22, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$OOoooOoOo0OO
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public rx5 l(int i, long j) {
        rx5 rx5Var;
        boolean z;
        boolean z2;
        rx5 rx5VarD;
        long j2;
        long j3;
        boolean z3;
        uw5 uw5Var;
        boolean z4;
        long nanoTime;
        long j4;
        AccessibilityManager accessibilityManager;
        boolean z5;
        f5 f5VarE;
        ArrayList arrayList;
        ViewGroup.LayoutParams layoutParams;
        dx5 dx5Var;
        RecyclerView recyclerViewE;
        rx5 rx5Var2;
        int i2;
        rx5 rx5Var3;
        ?? r12;
        rx5 rx5Var4;
        uw5 uw5Var2;
        boolean z6;
        rx5 rx5Var5;
        rx5 rx5Var6;
        int size;
        int iH;
        ArrayList arrayList2 = (ArrayList) this.z;
        ArrayList arrayList3 = (ArrayList) this.B;
        RecyclerView recyclerView = (RecyclerView) this.E;
        nx5 nx5Var = recyclerView.D0;
        if (i < 0 || i >= nx5Var.b()) {
            StringBuilder sbN = dr0.n(i, "Invalid item position ", i, "(", "). Item count:");
            sbN.append(nx5Var.b());
            sbN.append(recyclerView.z());
            throw new IndexOutOfBoundsException(sbN.toString());
        }
        if (nx5Var.g) {
            ArrayList arrayList4 = (ArrayList) this.A;
            if (arrayList4 != null && (size = arrayList4.size()) != 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        if (recyclerView.J.b && (iH = recyclerView.B.h(i, 0)) > 0 && iH < recyclerView.J.a()) {
                            long jB = recyclerView.J.b(iH);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    rx5Var5 = null;
                                    z = true;
                                    rx5Var6 = null;
                                    break;
                                }
                                rx5 rx5Var7 = (rx5) ((ArrayList) this.A).get(i4);
                                if (!rx5Var7.p()) {
                                    rx5Var5 = null;
                                    z = true;
                                    if (rx5Var7.e == jB) {
                                        rx5Var7.a(32);
                                        rx5Var6 = rx5Var7;
                                        break;
                                    }
                                }
                                i4++;
                            }
                        } else {
                            rx5Var5 = null;
                            z = true;
                            rx5Var6 = null;
                            break;
                        }
                    } else {
                        rx5 rx5Var8 = (rx5) ((ArrayList) this.A).get(i3);
                        if (!rx5Var8.p() && rx5Var8.b() == i) {
                            rx5Var8.a(32);
                            rx5Var5 = null;
                            z = true;
                            rx5Var6 = rx5Var8;
                            break;
                        }
                        i3++;
                    }
                }
            } else {
                rx5Var5 = null;
                z = true;
                rx5Var6 = null;
                break;
            }
            if (rx5Var6 != null) {
                z2 = z;
                rx5VarD = rx5Var6;
                rx5Var = rx5Var5;
            } else {
                z2 = false;
                rx5VarD = rx5Var6;
                rx5Var = rx5Var5;
            }
        } else {
            rx5Var = null;
            z = true;
            z2 = false;
            rx5VarD = null;
        }
        if (rx5VarD == null) {
            int size2 = arrayList2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size2) {
                    ArrayList arrayList5 = (ArrayList) recyclerView.C.A;
                    int size3 = arrayList5.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size3) {
                            r12 = rx5Var;
                            break;
                        }
                        r12 = (View) arrayList5.get(i6);
                        rx5 rx5VarJ = RecyclerView.J(r12);
                        if (rx5VarJ.b() == i && !rx5VarJ.f() && !rx5VarJ.h()) {
                            break;
                        }
                        i6++;
                    }
                    if (r12 == 0) {
                        int size4 = arrayList3.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size4) {
                                rx5Var4 = rx5Var;
                                break;
                            }
                            rx5 rx5Var9 = (rx5) arrayList3.get(i7);
                            if (!rx5Var9.f() && rx5Var9.b() == i && !rx5Var9.d()) {
                                arrayList3.remove(i7);
                                rx5Var4 = rx5Var9;
                                break;
                            }
                            i7++;
                        }
                    } else {
                        rx5 rx5VarJ2 = RecyclerView.J(r12);
                        ?? r9 = recyclerView.C;
                        eg0 eg0Var = (eg0) ((t58) r9).z;
                        int iIndexOfChild = ((RecyclerView) ((rr5) ((t58) r9).y).y).indexOfChild(r12);
                        if (iIndexOfChild < 0) {
                            c82.k(r12, "view is not a child, cannot hide ");
                            return rx5Var;
                        }
                        if (!eg0Var.C(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + r12);
                        }
                        eg0Var.y(iIndexOfChild);
                        r9.V(r12);
                        t58 t58Var = recyclerView.C;
                        eg0 eg0Var2 = (eg0) t58Var.z;
                        int iIndexOfChild2 = ((RecyclerView) ((rr5) t58Var.y).y).indexOfChild(r12);
                        int iZ = (iIndexOfChild2 == -1 || eg0Var2.C(iIndexOfChild2)) ? -1 : iIndexOfChild2 - eg0Var2.z(iIndexOfChild2);
                        if (iZ == -1) {
                            StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb.append(rx5VarJ2);
                            a2.j(sb, recyclerView.z());
                            return rx5Var;
                        }
                        recyclerView.C.z(iZ);
                        k(r12);
                        rx5VarJ2.a(8224);
                        rx5Var4 = rx5VarJ2;
                        break;
                    }
                } else {
                    rx5 rx5Var10 = (rx5) arrayList2.get(i5);
                    if (!rx5Var10.p() && rx5Var10.b() == i && !rx5Var10.f() && (nx5Var.g || !rx5Var10.h())) {
                        rx5Var10.a(32);
                        rx5Var4 = rx5Var10;
                        break;
                    }
                    i5++;
                }
            }
            if (rx5Var4 != null) {
                if (rx5Var4.h()) {
                    z6 = nx5Var.g;
                } else {
                    int i8 = rx5Var4.c;
                    if (i8 < 0 || i8 >= recyclerView.J.a()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + rx5Var4 + recyclerView.z());
                    }
                    if (nx5Var.g) {
                        uw5Var2 = recyclerView.J;
                        if (uw5Var2.b) {
                            z6 = z;
                        } else {
                            z6 = z;
                        }
                    } else {
                        recyclerView.J.getClass();
                        if (rx5Var4.f != 0) {
                            z6 = false;
                        } else {
                            uw5Var2 = recyclerView.J;
                            if (uw5Var2.b || rx5Var4.e == uw5Var2.b(rx5Var4.c)) {
                                z6 = z;
                            } else {
                                z6 = false;
                            }
                        }
                    }
                }
                if (z6) {
                    rx5VarD = rx5Var4;
                    z2 = z;
                } else {
                    rx5Var4.a(4);
                    if (rx5Var4.i()) {
                        recyclerView.removeDetachedView(rx5Var4.a, false);
                        rx5Var4.n.m(rx5Var4);
                    } else if (rx5Var4.p()) {
                        rx5Var4.j &= -33;
                    }
                    j(rx5Var4);
                    rx5VarD = rx5Var;
                }
            } else {
                rx5VarD = rx5Var4;
            }
        }
        if (rx5VarD == null) {
            int iH2 = recyclerView.B.h(i, 0);
            if (iH2 >= 0) {
                j2 = 3;
                if (iH2 < recyclerView.J.a()) {
                    recyclerView.J.getClass();
                    uw5 uw5Var3 = recyclerView.J;
                    if (uw5Var3.b) {
                        long jB2 = uw5Var3.b(iH2);
                        int size5 = arrayList2.size() - 1;
                        ?? r15 = rx5Var;
                        while (true) {
                            if (size5 < 0) {
                                i2 = iH2;
                                j3 = 4;
                                int size6 = arrayList3.size() - 1;
                                while (true) {
                                    if (size6 >= 0) {
                                        rx5 rx5Var11 = (rx5) arrayList3.get(size6);
                                        if (rx5Var11.e != jB2 || rx5Var11.d()) {
                                            size6--;
                                        } else {
                                            if (rx5Var11.f == 0) {
                                                arrayList3.remove(size6);
                                                rx5Var3 = rx5Var11;
                                                break;
                                            }
                                            h(size6);
                                        }
                                    }
                                    rx5Var3 = null;
                                    break;
                                }
                            }
                            j3 = 4;
                            rx5Var3 = (rx5) arrayList2.get(size5);
                            i2 = iH2;
                            long j5 = rx5Var3.e;
                            View view = rx5Var3.a;
                            if (j5 == jB2 && !rx5Var3.p()) {
                                if (rx5Var3.f == 0) {
                                    rx5Var3.a(32);
                                    if (!rx5Var3.h() || nx5Var.g) {
                                        break;
                                        break;
                                    }
                                    rx5Var3.j = (rx5Var3.j & (-15)) | 2;
                                    break;
                                }
                                arrayList2.remove(size5);
                                recyclerView.removeDetachedView(view, false);
                                rx5 rx5VarJ3 = RecyclerView.J(view);
                                rx5VarJ3.n = r15;
                                rx5VarJ3.o = false;
                                rx5VarJ3.j &= -33;
                                j(rx5VarJ3);
                            }
                            size5--;
                            iH2 = i2;
                            r15 = 0;
                        }
                        if (rx5Var3 != null) {
                            rx5Var3.c = i2;
                            rx5VarD = rx5Var3;
                            z2 = z;
                        } else {
                            rx5VarD = rx5Var3;
                        }
                    } else {
                        j3 = 4;
                        rx5VarD = rx5VarD;
                    }
                    if (rx5VarD == null) {
                        gx5 gx5Var = (gx5) c().a.get(0);
                        if (gx5Var == null) {
                            rx5Var2 = null;
                            break;
                        }
                        ArrayList arrayList6 = gx5Var.a;
                        if (!arrayList6.isEmpty()) {
                            int size7 = arrayList6.size() - 1;
                            while (true) {
                                if (size7 < 0) {
                                    rx5Var2 = null;
                                    break;
                                }
                                if (!((rx5) arrayList6.get(size7)).d()) {
                                    rx5Var2 = (rx5) arrayList6.remove(size7);
                                    break;
                                }
                                size7--;
                            }
                        } else {
                            rx5Var2 = null;
                            break;
                        }
                        if (rx5Var2 != null) {
                            rx5Var2.m();
                            int[] iArr = RecyclerView.W0;
                        }
                        rx5VarD = rx5Var2;
                    }
                    if (rx5VarD == null) {
                        long nanoTime2 = recyclerView.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            long j6 = ((hx5) this.D).a(0).c;
                            if (j6 != 0 && j6 + nanoTime2 >= j) {
                                return null;
                            }
                        }
                        uw5 uw5Var4 = recyclerView.J;
                        uw5Var4.getClass();
                        try {
                            int i9 = hd7.a;
                            Trace.beginSection("RV CreateView");
                            rx5VarD = uw5Var4.d(recyclerView);
                            View view2 = rx5VarD.a;
                            if (view2.getParent() != null) {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                            rx5VarD.f = 0;
                            Trace.endSection();
                            if (RecyclerView.a1 && (recyclerViewE = RecyclerView.E(view2)) != null) {
                                rx5VarD.b = new WeakReference(recyclerViewE);
                            }
                            long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                            gx5 gx5VarA = ((hx5) this.D).a(0);
                            long j7 = gx5VarA.c;
                            if (j7 != 0) {
                                nanoTime3 = (nanoTime3 / j3) + ((j7 / j3) * 3);
                            }
                            gx5VarA.c = nanoTime3;
                        } catch (Throwable th) {
                            int i10 = hd7.a;
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            }
            StringBuilder sbN2 = dr0.n(i, "Inconsistency detected. Invalid item position ", iH2, "(offset:", ").state:");
            sbN2.append(nx5Var.b());
            sbN2.append(recyclerView.z());
            throw new IndexOutOfBoundsException(sbN2.toString());
        }
        j2 = 3;
        j3 = 4;
        View view3 = rx5VarD.a;
        if (z2 && !nx5Var.g) {
            int i11 = rx5VarD.j;
            if ((i11 & 8192) != 0) {
                rx5VarD.j = i11 & (-8193);
                if (nx5Var.j) {
                    yw5.b(rx5VarD);
                    yw5 yw5Var = recyclerView.l0;
                    rx5VarD.c();
                    yw5Var.getClass();
                    jl jlVar = new jl();
                    jlVar.c(rx5VarD);
                    recyclerView.V(rx5VarD, jlVar);
                }
            }
        }
        if (nx5Var.g && rx5VarD.e()) {
            rx5VarD.g = i;
            z5 = z;
            z3 = false;
        } else if (rx5VarD.e() && (rx5VarD.j & 2) == 0 && !rx5VarD.f()) {
            z5 = z;
            z3 = false;
        } else {
            z3 = false;
            int iH3 = recyclerView.B.h(i, 0);
            rx5VarD.s = null;
            rx5VarD.r = recyclerView;
            int i12 = rx5VarD.f;
            long nanoTime4 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j8 = ((hx5) this.D).a(i12).d;
                if (j8 == 0 || j8 + nanoTime4 < j) {
                    uw5Var = recyclerView.J;
                    uw5Var.getClass();
                    if (rx5VarD.s == null) {
                        z4 = z;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        rx5VarD.c = iH3;
                        if (uw5Var.b) {
                            rx5VarD.e = uw5Var.b(iH3);
                        }
                        rx5VarD.j = (rx5VarD.j & (-520)) | 1;
                        int i13 = hd7.a;
                        Trace.beginSection("RV OnBindView");
                    }
                    rx5VarD.s = uw5Var;
                    rx5VarD.c();
                    uw5Var.c(rx5VarD, iH3);
                    if (z4) {
                        arrayList = rx5VarD.k;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        rx5VarD.j &= -1025;
                        layoutParams = view3.getLayoutParams();
                        if (layoutParams instanceof dx5) {
                            ((dx5) layoutParams).c = z;
                        }
                        int i14 = hd7.a;
                        Trace.endSection();
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    gx5 gx5VarA2 = ((hx5) this.D).a(rx5VarD.f);
                    j4 = gx5VarA2.d;
                    if (j4 != 0) {
                        nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                    }
                    gx5VarA2.d = nanoTime;
                    accessibilityManager = recyclerView.b0;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        WeakHashMap weakHashMap = nw7.a;
                        z5 = true;
                        if (view3.getImportantForAccessibility() == 0) {
                            view3.setImportantForAccessibility(1);
                        }
                        tx5 tx5Var = recyclerView.K0;
                        if (tx5Var != null) {
                            sx5 sx5Var = tx5Var.e;
                            if (sx5Var != null && (f5VarE = nw7.e(view3)) != null && f5VarE != sx5Var) {
                                sx5Var.e.put(view3, f5VarE);
                            }
                            nw7.p(view3, sx5Var);
                        }
                    } else {
                        z5 = true;
                    }
                    if (nx5Var.g) {
                        rx5VarD.g = i;
                    }
                    z3 = z5;
                } else {
                    z5 = z;
                }
            } else {
                uw5Var = recyclerView.J;
                uw5Var.getClass();
                if (rx5VarD.s == null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                if (z4) {
                    rx5VarD.c = iH3;
                    if (uw5Var.b) {
                        rx5VarD.e = uw5Var.b(iH3);
                    }
                    rx5VarD.j = (rx5VarD.j & (-520)) | 1;
                    int i15 = hd7.a;
                    Trace.beginSection("RV OnBindView");
                }
                rx5VarD.s = uw5Var;
                rx5VarD.c();
                uw5Var.c(rx5VarD, iH3);
                if (z4) {
                    arrayList = rx5VarD.k;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    rx5VarD.j &= -1025;
                    layoutParams = view3.getLayoutParams();
                    if (layoutParams instanceof dx5) {
                        ((dx5) layoutParams).c = z;
                    }
                    int i16 = hd7.a;
                    Trace.endSection();
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime4;
                gx5 gx5VarA3 = ((hx5) this.D).a(rx5VarD.f);
                j4 = gx5VarA3.d;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                gx5VarA3.d = nanoTime;
                accessibilityManager = recyclerView.b0;
                if (accessibilityManager == null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (nx5Var.g) {
                    rx5VarD.g = i;
                }
                z3 = z5;
            }
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        if (layoutParams2 == null) {
            dx5Var = (dx5) recyclerView.generateDefaultLayoutParams();
            view3.setLayoutParams(dx5Var);
        } else if (recyclerView.checkLayoutParams(layoutParams2)) {
            dx5Var = (dx5) layoutParams2;
        } else {
            dx5Var = (dx5) recyclerView.generateLayoutParams(layoutParams2);
            view3.setLayoutParams(dx5Var);
        }
        dx5Var.a = rx5VarD;
        dx5Var.d = (z2 && z3) ? z5 : false;
        return rx5VarD;
    }

    public void m(rx5 rx5Var) {
        if (rx5Var.o) {
            ((ArrayList) this.A).remove(rx5Var);
        } else {
            ((ArrayList) this.z).remove(rx5Var);
        }
        rx5Var.n = null;
        rx5Var.o = false;
        rx5Var.j &= -33;
    }

    public void n() {
        ArrayList arrayList = (ArrayList) this.B;
        cx5 cx5Var = ((RecyclerView) this.E).K;
        this.y = this.x + (cx5Var != null ? cx5Var.j : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.y; size--) {
            h(size);
        }
    }

    public ox0(Uri uri, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i, int i2) {
        fArr.getClass();
        this.z = uri;
        this.A = uri2;
        this.B = exc;
        this.C = fArr;
        this.D = rect;
        this.E = rect2;
        this.x = i;
        this.y = i2;
    }
}
