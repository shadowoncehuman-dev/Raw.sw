package defpackage;

import android.animation.Animator;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cf7 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public ze7 x;
    public ViewGroup y;

    /* JADX WARN: Code duplicated, block: B:101:0x0221 */
    /* JADX WARN: Code duplicated, block: B:102:0x022d */
    /* JADX WARN: Code duplicated, block: B:106:0x0244 */
    /* JADX WARN: Code duplicated, block: B:138:0x02c6 */
    /* JADX WARN: Code duplicated, block: B:140:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:144:0x02f6 */
    /* JADX WARN: Code duplicated, block: B:146:0x02fc */
    /* JADX WARN: Code duplicated, block: B:148:0x0302 */
    /* JADX WARN: Code duplicated, block: B:14:0x004e */
    /* JADX WARN: Code duplicated, block: B:150:0x0311 */
    /* JADX WARN: Code duplicated, block: B:153:0x0323 */
    /* JADX WARN: Code duplicated, block: B:155:0x032a */
    /* JADX WARN: Code duplicated, block: B:157:0x032d */
    /* JADX WARN: Code duplicated, block: B:159:0x033d */
    /* JADX WARN: Code duplicated, block: B:162:0x01eb */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 */
    /* JADX WARN: Code duplicated, block: B:194:0x020b */
    /* JADX WARN: Code duplicated, block: B:211:0x02de */
    /* JADX WARN: Code duplicated, block: B:213:? */
    /* JADX WARN: Code duplicated, block: B:21:0x008d */
    /* JADX WARN: Code duplicated, block: B:23:0x0091 */
    /* JADX WARN: Code duplicated, block: B:24:0x0093 */
    /* JADX WARN: Code duplicated, block: B:26:0x0096 */
    /* JADX WARN: Code duplicated, block: B:29:0x009e */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:46:0x0100 */
    /* JADX WARN: Code duplicated, block: B:48:0x0112 */
    /* JADX WARN: Code duplicated, block: B:61:0x0155 */
    /* JADX WARN: Code duplicated, block: B:63:0x0165 */
    /* JADX WARN: Code duplicated, block: B:76:0x01aa */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:94:0x0200 */
    /* JADX WARN: Code duplicated, block: B:99:0x0213 */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x0302, please report this as an issue */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i;
        fk6 fk6Var;
        fk6 fk6Var2;
        ok okVar;
        ok okVar2;
        int i2;
        int[] iArr;
        boolean z;
        int i3;
        int i4;
        ok okVarR;
        ArrayList arrayList2;
        int i5;
        int i6;
        xe7 xe7Var;
        int i7;
        ze7 ze7Var;
        Animator animator;
        ve7 ve7Var;
        hf7 hf7Var;
        hf7 hf7Var2;
        int i8;
        boolean z2;
        int i9;
        int i10;
        View view;
        hf7 hf7Var3;
        ok okVar3;
        int i11;
        int i12;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i13;
        View view4;
        View view5;
        ky3 ky3Var;
        int iF;
        int i14;
        View view6;
        boolean z3;
        int i15;
        Iterator it;
        ze7 ze7Var2 = this.x;
        ViewGroup viewGroup = this.y;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z4 = true;
        if (!df7.c.remove(viewGroup)) {
            return true;
        }
        ok okVarB = df7.b();
        ArrayList arrayList3 = (ArrayList) okVarB.get(viewGroup);
        if (arrayList3 != null) {
            arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
            arrayList3.add(ze7Var2);
            ze7Var2.a(new bf7(this, okVarB));
            i = 0;
            ze7Var2.h(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ze7) it.next()).E(viewGroup);
                }
            }
            ze7Var2.I = new ArrayList();
            ze7Var2.J = new ArrayList();
            fk6Var = ze7Var2.E;
            fk6Var2 = ze7Var2.F;
            okVar = new ok((ok) fk6Var.x);
            okVar2 = new ok((ok) fk6Var2.x);
            i2 = 0;
            while (true) {
                iArr = ze7Var2.H;
                if (i2 < iArr.length) {
                    break;
                }
                i8 = iArr[i2];
                if (i8 != (z4 ? 1 : 0)) {
                    z2 = z4;
                    i9 = i2;
                    for (i10 = ((np6) okVar).z - 1; i10 >= 0; i10--) {
                        view = (View) okVar.f(i10);
                        if (view == null && ze7Var2.x(view) && (hf7Var3 = (hf7) okVar2.remove(view)) != null && ze7Var2.x(hf7Var3.b)) {
                            ze7Var2.I.add((hf7) okVar.h(i10));
                            ze7Var2.J.add(hf7Var3);
                        }
                    }
                } else if (i8 != 2) {
                    z2 = z4;
                    i9 = i2;
                    okVar3 = (ok) fk6Var.A;
                    ok okVar4 = (ok) fk6Var2.A;
                    i11 = ((np6) okVar3).z;
                    for (i12 = 0; i12 < i11; i12++) {
                        view2 = (View) okVar3.j(i12);
                        if (view2 == null && ze7Var2.x(view2) && (view3 = (View) okVar4.get((String) okVar3.f(i12))) != null && ze7Var2.x(view3)) {
                            hf7 hf7Var4 = (hf7) okVar.get(view2);
                            hf7 hf7Var5 = (hf7) okVar2.get(view3);
                            if (hf7Var4 != null && hf7Var5 != null) {
                                ze7Var2.I.add(hf7Var4);
                                ze7Var2.J.add(hf7Var5);
                                okVar.remove(view2);
                                okVar2.remove(view3);
                            }
                        }
                    }
                } else if (i8 != 3) {
                    if (i8 == 4) {
                        ky3Var = (ky3) fk6Var.z;
                        ky3 ky3Var2 = (ky3) fk6Var2.z;
                        iF = ky3Var.f();
                        i14 = i;
                        while (i14 < iF) {
                            view6 = (View) ky3Var.g(i14);
                            if (view6 == null && ze7Var2.x(view6)) {
                                i15 = i2;
                                View view7 = (View) ky3Var2.b(ky3Var.d(i14));
                                if (view7 == null || !ze7Var2.x(view7)) {
                                    z3 = z4;
                                } else {
                                    hf7 hf7Var6 = (hf7) okVar.get(view6);
                                    z3 = z4;
                                    hf7 hf7Var7 = (hf7) okVar2.get(view7);
                                    if (hf7Var6 != null && hf7Var7 != null) {
                                        ze7Var2.I.add(hf7Var6);
                                        ze7Var2.J.add(hf7Var7);
                                        okVar.remove(view6);
                                        okVar2.remove(view7);
                                    }
                                }
                            } else {
                                z3 = z4;
                                i15 = i2;
                            }
                            i14++;
                            i2 = i15;
                            z4 = z3;
                        }
                    }
                    z2 = z4;
                    i9 = i2;
                } else {
                    z2 = z4;
                    i9 = i2;
                    sparseArray = (SparseArray) fk6Var.y;
                    SparseArray sparseArray2 = (SparseArray) fk6Var2.y;
                    size = sparseArray.size();
                    for (i13 = 0; i13 < size; i13++) {
                        view4 = (View) sparseArray.valueAt(i13);
                        if (view4 == null && ze7Var2.x(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i13))) != null && ze7Var2.x(view5)) {
                            hf7 hf7Var8 = (hf7) okVar.get(view4);
                            hf7 hf7Var9 = (hf7) okVar2.get(view5);
                            if (hf7Var8 != null && hf7Var9 != null) {
                                ze7Var2.I.add(hf7Var8);
                                ze7Var2.J.add(hf7Var9);
                                okVar.remove(view4);
                                okVar2.remove(view5);
                            }
                        }
                    }
                }
                i2 = i9 + 1;
                z4 = z2;
                i = 0;
            }
            z = z4;
            for (i3 = 0; i3 < ((np6) okVar).z; i3++) {
                hf7Var2 = (hf7) okVar.j(i3);
                if (ze7Var2.x(hf7Var2.b)) {
                    ze7Var2.I.add(hf7Var2);
                    ze7Var2.J.add(null);
                }
            }
            for (i4 = 0; i4 < ((np6) okVar2).z; i4++) {
                hf7Var = (hf7) okVar2.j(i4);
                if (ze7Var2.x(hf7Var.b)) {
                    ze7Var2.J.add(hf7Var);
                    ze7Var2.I.add(null);
                }
            }
            okVarR = ze7.r();
            int i16 = ((np6) okVarR).z;
            WindowId windowId = viewGroup.getWindowId();
            arrayList2 = new ArrayList();
            i5 = i16 - 1;
            while (i5 >= 0) {
                animator = (Animator) okVarR.f(i5);
                if (animator == null && (ve7Var = (ve7) okVarR.get(animator)) != null) {
                    ze7 ze7Var3 = ve7Var.e;
                    View view8 = ve7Var.a;
                    if (view8 != null && Objects.equals(windowId, ve7Var.d)) {
                        hf7 hf7Var10 = ve7Var.c;
                        boolean z5 = z;
                        hf7 hf7VarT = ze7Var2.t(view8, z5);
                        hf7 hf7VarP = ze7Var2.p(view8, z5);
                        if (hf7VarT == null && hf7VarP == null) {
                            hf7VarP = (hf7) ((ok) ze7Var2.F.x).get(view8);
                        }
                        if ((hf7VarT != null || hf7VarP != null) && ze7Var3.w(hf7Var10, hf7VarP)) {
                            ze7 ze7VarQ = ze7Var3.q();
                            ArrayList arrayList4 = ze7Var3.L;
                            if (ze7VarQ.W != null) {
                                animator.cancel();
                                arrayList4.remove(animator);
                                okVarR.h(i5);
                                if (arrayList4.size() == 0) {
                                    arrayList2.add(ze7Var3);
                                }
                            } else if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                okVarR.h(i5);
                            }
                        }
                    }
                }
                i5--;
                z = true;
            }
            for (i6 = 0; i6 < arrayList2.size(); i6++) {
                ze7Var = (ze7) arrayList2.get(i6);
                ze7Var.z(ze7Var, a66.A, false);
                if (!ze7Var.P) {
                    ze7Var.P = true;
                    ze7Var.z(ze7Var, a66.z, false);
                }
            }
            ze7Var2.m(viewGroup, ze7Var2.E, ze7Var2.F, ze7Var2.I, ze7Var2.J);
            if (ze7Var2.W == null) {
                ze7Var2.F();
                return true;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                return true;
            }
            ze7Var2.B();
            xe7 xe7Var2 = ze7Var2.W;
            ff7 ff7Var = xe7Var2.h;
            long j = ((ze7) ff7Var).V == 0 ? 1L : 0L;
            ff7Var.H(j, xe7Var2.a);
            xe7Var2.a = j;
            xe7Var = ze7Var2.W;
            xe7Var.b = true;
            i7 = xe7Var.d;
            if (i7 == 1) {
                xe7Var.d = 0;
                xe7Var.h();
                return true;
            }
            if (i7 == 2) {
                return true;
            }
            xe7Var.d = 0;
            xe7Var.g = xe7Var.g;
            xe7Var.i();
            xe7Var.e.a(0.0f);
            return true;
        }
        arrayList3 = new ArrayList();
        okVarB.put(viewGroup, arrayList3);
        arrayList3.add(ze7Var2);
        ze7Var2.a(new bf7(this, okVarB));
        i = 0;
        ze7Var2.h(viewGroup, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((ze7) it.next()).E(viewGroup);
            }
        }
        ze7Var2.I = new ArrayList();
        ze7Var2.J = new ArrayList();
        fk6Var = ze7Var2.E;
        fk6Var2 = ze7Var2.F;
        okVar = new ok((ok) fk6Var.x);
        okVar2 = new ok((ok) fk6Var2.x);
        i2 = 0;
        while (true) {
            iArr = ze7Var2.H;
            if (i2 < iArr.length) {
                break;
                break;
            }
            i8 = iArr[i2];
            if (i8 != (z4 ? 1 : 0)) {
                z2 = z4;
                i9 = i2;
                while (i10 >= 0) {
                    view = (View) okVar.f(i10);
                    if (view == null) {
                    }
                }
            } else if (i8 != 2) {
                z2 = z4;
                i9 = i2;
                okVar3 = (ok) fk6Var.A;
                ok okVar5 = (ok) fk6Var2.A;
                i11 = ((np6) okVar3).z;
                while (i12 < i11) {
                    view2 = (View) okVar3.j(i12);
                    if (view2 == null) {
                    }
                }
            } else if (i8 != 3) {
                if (i8 == 4) {
                    ky3Var = (ky3) fk6Var.z;
                    ky3 ky3Var3 = (ky3) fk6Var2.z;
                    iF = ky3Var.f();
                    i14 = i;
                    while (i14 < iF) {
                        view6 = (View) ky3Var.g(i14);
                        if (view6 == null) {
                            z3 = z4;
                            i15 = i2;
                        } else {
                            z3 = z4;
                            i15 = i2;
                        }
                        i14++;
                        i2 = i15;
                        z4 = z3;
                    }
                }
                z2 = z4;
                i9 = i2;
            } else {
                z2 = z4;
                i9 = i2;
                sparseArray = (SparseArray) fk6Var.y;
                SparseArray sparseArray3 = (SparseArray) fk6Var2.y;
                size = sparseArray.size();
                while (i13 < size) {
                    view4 = (View) sparseArray.valueAt(i13);
                    if (view4 == null) {
                    }
                }
            }
            i2 = i9 + 1;
            z4 = z2;
            i = 0;
        }
        z = z4;
        while (i3 < ((np6) okVar).z) {
            hf7Var2 = (hf7) okVar.j(i3);
            if (ze7Var2.x(hf7Var2.b)) {
                ze7Var2.I.add(hf7Var2);
                ze7Var2.J.add(null);
            }
        }
        while (i4 < ((np6) okVar2).z) {
            hf7Var = (hf7) okVar2.j(i4);
            if (ze7Var2.x(hf7Var.b)) {
                ze7Var2.J.add(hf7Var);
                ze7Var2.I.add(null);
            }
        }
        okVarR = ze7.r();
        int i17 = ((np6) okVarR).z;
        WindowId windowId2 = viewGroup.getWindowId();
        arrayList2 = new ArrayList();
        i5 = i17 - 1;
        while (i5 >= 0) {
            animator = (Animator) okVarR.f(i5);
            if (animator == null) {
            }
            i5--;
            z = true;
        }
        while (i6 < arrayList2.size()) {
            ze7Var = (ze7) arrayList2.get(i6);
            ze7Var.z(ze7Var, a66.A, false);
            if (!ze7Var.P) {
                ze7Var.P = true;
                ze7Var.z(ze7Var, a66.z, false);
            }
        }
        ze7Var2.m(viewGroup, ze7Var2.E, ze7Var2.F, ze7Var2.I, ze7Var2.J);
        if (ze7Var2.W == null) {
            ze7Var2.F();
            return true;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        ze7Var2.B();
        xe7 xe7Var3 = ze7Var2.W;
        ff7 ff7Var2 = xe7Var3.h;
        if (((ze7) ff7Var2).V == 0) {
        }
        ff7Var2.H(j, xe7Var3.a);
        xe7Var3.a = j;
        xe7Var = ze7Var2.W;
        xe7Var.b = true;
        i7 = xe7Var.d;
        if (i7 == 1) {
            xe7Var.d = 0;
            xe7Var.h();
            return true;
        }
        if (i7 == 2) {
            return true;
        }
        xe7Var.d = 0;
        xe7Var.g = xe7Var.g;
        xe7Var.i();
        xe7Var.e.a(0.0f);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.y;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        df7.c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) df7.b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ze7) it.next()).E(viewGroup);
            }
        }
        this.x.j(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
