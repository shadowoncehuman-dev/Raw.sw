package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class om2 {
    public static final PointF p = new PointF();
    public static final float[] q = new float[2];
    public static final Matrix r = new Matrix();
    public static final float[] s = new float[2];
    public static final uy t = new uy(11);
    public final wj5 a;
    public final tj5 b;
    public final ViewGroup c;
    public final k66 d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayDeque h = new ArrayDeque();
    public final ArrayList i = new ArrayList();
    public final SparseArray j = new SparseArray();
    public final HashSet k = new HashSet();
    public boolean l;
    public int m;
    public boolean n;
    public int o;

    public om2(wj5 wj5Var, tj5 tj5Var, dk4 dk4Var, ViewGroup viewGroup, k66 k66Var) {
        this.a = wj5Var;
        this.b = tj5Var;
        this.c = viewGroup;
        this.d = k66Var;
    }

    public static boolean j(mm2 mm2Var, MotionEvent motionEvent) {
        return ((mm2Var instanceof vt2) || (mm2Var instanceof uj5) || !u02.b(motionEvent)) ? false : true;
    }

    public final void a() {
        ArrayList arrayList = this.g;
        for (mm2 mm2Var : gl0.b1(arrayList)) {
            if (!mm2Var.M) {
                arrayList.remove(mm2Var);
                this.k.remove(Integer.valueOf(mm2Var.d));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = this.f;
        Iterator it = gl0.t0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = ((s56) it).y;
            if (!listIterator.hasPrevious()) {
                ml0.o0(arrayList, new ul(26), true);
                this.n = false;
                return;
            }
            mm2 mm2Var = (mm2) listIterator.previous();
            if (o71.c(mm2Var.h) && !mm2Var.M) {
                mm2Var.f = null;
                mm2Var.F = null;
                Arrays.fill(mm2Var.a, -1);
                mm2Var.b = 0;
                mm2Var.q = 0;
                lm2[] lm2VarArr = mm2Var.r;
                zk.Z(lm2VarArr, null, 0, lm2VarArr.length);
                mm2Var.p = 0;
                mm2Var.z();
                mm2Var.L = false;
                mm2Var.M = false;
                mm2Var.K = Integer.MAX_VALUE;
            }
        }
    }

    public final boolean c(View view, List list, float[] fArr) {
        a85 a85VarG;
        boolean z;
        if (!k(view) && (a85VarG = dk4.g(view)) != a85.x) {
            if (!(view instanceof ViewGroup) || a85VarG == a85.z) {
                z = false;
            } else {
                ViewGroup viewGroup = (ViewGroup) view;
                z = false;
                for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    childAt.getClass();
                    if (childAt.getVisibility() == 0 && childAt.getAlpha() >= this.e) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        PointF pointF = p;
                        o71.t(f, f2, viewGroup, childAt, pointF);
                        if (!f(childAt) || o71.q(childAt, pointF.x, pointF.y)) {
                            float f3 = fArr[0];
                            float f4 = fArr[1];
                            fArr[0] = pointF.x;
                            fArr[1] = pointF.y;
                            boolean zC = c(childAt, list, fArr);
                            fArr[0] = f3;
                            fArr[1] = f4;
                            z = zC;
                            if (zC) {
                                break;
                            }
                        }
                    }
                }
            }
            boolean z2 = a85VarG != a85.y && o71.q(view, fArr[0], fArr[1]);
            if (z || z2) {
                if (!list.contains(view)) {
                    list.add(view);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x018b */
    /* JADX WARN: Code duplicated, block: B:97:0x023e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final void d(mm2 mm2Var, MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        int i4;
        View view = mm2Var.f;
        int[] iArr = mm2Var.a;
        View view2 = view;
        if (view == null) {
            view2 = mm2Var.g;
        }
        if (view2 != null) {
            wj5 wj5Var = this.a;
            ?? r3 = view2;
            if (view2 != wj5Var) {
                while (true) {
                    ViewParent parent = r3.getParent();
                    ?? r7 = parent instanceof ViewGroup ? (ViewGroup) parent : 0;
                    if (r7 != 0 && r7.indexOfChild(r3) >= 0) {
                        if (r7 == wj5Var) {
                            break;
                        } else {
                            r3 = r7;
                        }
                    }
                }
            }
            if (!mm2Var.l || (i = mm2Var.h) == 1 || i == 3 || i == 5) {
                return;
            }
            int i5 = 2;
            if (motionEvent.getActionMasked() == 2) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i6 = 0; i6 < pointerCount; i6++) {
                    if (iArr[motionEvent.getPointerId(i6)] == -1) {
                    }
                }
                return;
            }
            if (iArr[motionEvent.getPointerId(motionEvent.getActionIndex())] == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            View viewN = mm2Var.n();
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.getClass();
            l(viewN, motionEventObtain);
            if (mm2Var.s) {
                lm2[] lm2VarArr = mm2Var.r;
                int[] iArr2 = mm2Var.c;
                if (motionEventObtain.getActionMasked() == 0 || motionEventObtain.getActionMasked() == 5) {
                    i2 = 0;
                    mm2Var.n = null;
                    mm2Var.p = 1;
                    int pointerId = motionEventObtain.getPointerId(motionEventObtain.getActionIndex());
                    lm2 lm2Var = new lm2(motionEventObtain.getX(motionEventObtain.getActionIndex()), motionEventObtain.getY(motionEventObtain.getActionIndex()), (motionEvent.getX(motionEventObtain.getActionIndex()) + (motionEvent.getRawX() - motionEvent.getX())) - iArr2[0], (motionEvent.getY(motionEventObtain.getActionIndex()) + (motionEvent.getRawY() - motionEvent.getY())) - iArr2[1], pointerId);
                    lm2VarArr[pointerId] = lm2Var;
                    mm2Var.q++;
                    mm2Var.c(lm2Var);
                    mm2Var.l();
                    mm2Var.i();
                    mm2Var.j(motionEventObtain, motionEvent);
                } else if (motionEventObtain.getActionMasked() == 1 || motionEventObtain.getActionMasked() == 6) {
                    mm2Var.j(motionEventObtain, motionEvent);
                    int pointerId2 = motionEventObtain.getPointerId(motionEventObtain.getActionIndex());
                    if (lm2VarArr[pointerId2] == null) {
                        i2 = 0;
                    } else {
                        mm2Var.l();
                        mm2Var.n = null;
                        mm2Var.p = 3;
                        i2 = 0;
                        lm2 lm2Var2 = new lm2(motionEventObtain.getX(motionEventObtain.getActionIndex()), motionEventObtain.getY(motionEventObtain.getActionIndex()), (motionEvent.getX(motionEventObtain.getActionIndex()) + (motionEvent.getRawX() - motionEvent.getX())) - iArr2[0], (motionEvent.getY(motionEventObtain.getActionIndex()) + (motionEvent.getRawY() - motionEvent.getY())) - iArr2[1], pointerId2);
                        lm2VarArr[pointerId2] = lm2Var2;
                        mm2Var.c(lm2Var2);
                        lm2VarArr[pointerId2] = null;
                        mm2Var.q--;
                        mm2Var.i();
                    }
                } else {
                    if (motionEventObtain.getActionMasked() == 2) {
                        mm2Var.j(motionEventObtain, motionEvent);
                    }
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            if (!mm2Var.M || actionMasked != 2) {
                if (mm2Var.l && (i3 = mm2Var.h) != 3 && i3 != 1 && i3 != 5 && mm2Var.b >= 1) {
                    try {
                        MotionEvent[] motionEventArr = {mm2Var.b(motionEventObtain), mm2Var.b(motionEvent)};
                        MotionEvent motionEvent2 = motionEventArr[i2];
                        MotionEvent motionEvent3 = motionEventArr[1];
                        mm2Var.D = motionEvent2.getActionMasked() == 6 ? motionEvent2.getPointerCount() - 1 : motionEvent2.getPointerCount();
                        mm2Var.i = motionEvent2.getX();
                        mm2Var.j = motionEvent2.getY();
                        boolean zS = mm2Var.s(mm2Var.n(), mm2Var.i, mm2Var.j);
                        mm2Var.k = zS;
                        if (mm2Var.E && !zS && ((i4 = mm2Var.h) == 4 || i4 == 2)) {
                            mm2Var.m();
                        } else {
                            mm2Var.y = a51.j(motionEvent2, true);
                            mm2Var.z = a51.k(motionEvent2, true);
                            mm2Var.B = motionEvent2.getRawX() - motionEvent2.getX();
                            mm2Var.C = motionEvent2.getRawY() - motionEvent2.getY();
                            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                                int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
                                if (toolType == 1) {
                                    i5 = i2;
                                } else if (toolType == 2) {
                                    i5 = 1;
                                } else if (toolType != 3) {
                                    if (toolType != 4) {
                                        i5 = 4;
                                    } else {
                                        i5 = 1;
                                    }
                                }
                                mm2Var.I = i5;
                            }
                            if (u02.b(motionEvent)) {
                                mm2Var.x(motionEvent2, motionEvent3);
                            } else {
                                mm2Var.w(motionEvent2, motionEvent3);
                            }
                            if (!motionEvent2.equals(motionEventObtain)) {
                                motionEvent2.recycle();
                            }
                            if (!t73.d(motionEvent3, motionEvent)) {
                                motionEvent3.recycle();
                            }
                        }
                    } catch (km2 unused) {
                        mm2Var.m();
                    }
                }
                if (mm2Var.h == 4 && mm2Var.L) {
                    if (mm2Var.N) {
                        mm2Var.N = i2;
                        mm2Var.C();
                    }
                    mm2Var.g(motionEventObtain);
                }
                if (actionMasked == 1 || actionMasked == 6 || actionMasked == 10) {
                    int pointerId3 = motionEventObtain.getPointerId(motionEventObtain.getActionIndex());
                    if (iArr[pointerId3] != -1) {
                        iArr[pointerId3] = -1;
                        mm2Var.b--;
                    }
                }
            }
            motionEventObtain.recycle();
            return;
        }
        mm2Var.e();
    }

    public final boolean e(ViewGroup viewGroup, float[] fArr, int i, MotionEvent motionEvent) {
        if (!k(viewGroup)) {
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                childAt.getClass();
                if (childAt.getVisibility() == 0 && childAt.getAlpha() >= this.e) {
                    float f = fArr[0];
                    float f2 = fArr[1];
                    PointF pointF = p;
                    o71.t(f, f2, viewGroup, childAt, pointF);
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    fArr[0] = pointF.x;
                    fArr[1] = pointF.y;
                    boolean zN = (!f(childAt) || o71.q(childAt, fArr[0], fArr[1])) ? n(childAt, fArr, i, motionEvent) : false;
                    fArr[0] = f3;
                    fArr[1] = f4;
                    if (zN) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e */
    public final boolean f(View view) {
        boolean zD;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getClipChildren()) {
                zD = true;
            } else if (!(viewGroup instanceof us5)) {
                if (viewGroup instanceof po5) {
                    if (!t73.d(((po5) viewGroup).getOverflow(), "visible")) {
                        zD = true;
                    }
                } else if (viewGroup instanceof uu5) {
                    zD = t73.d(((uu5) viewGroup).getOverflow(), "hidden");
                }
                zD = false;
            } else if (t73.d(((us5) viewGroup).getOverflow(), "visible")) {
                zD = false;
            } else {
                zD = true;
            }
            if (!zD) {
                return false;
            }
        }
        return true;
    }

    public final void g(mm2 mm2Var, View view) {
        mm2Var.getClass();
        ArrayList arrayList = this.f;
        if (arrayList.contains(mm2Var)) {
            return;
        }
        mm2Var.L = false;
        mm2Var.M = false;
        mm2Var.K = Integer.MAX_VALUE;
        if (mm2Var.f != null || mm2Var.F != null) {
            a66.m("Already prepared or hasn't been reset");
            return;
        }
        Arrays.fill(mm2Var.a, -1);
        mm2Var.b = 0;
        mm2Var.h = 0;
        mm2Var.f = view;
        mm2Var.F = this;
        Activity activityA = u02.a(view != null ? view.getContext() : null);
        View viewFindViewById = activityA != null ? activityA.findViewById(R.id.content) : null;
        int[] iArr = mm2Var.c;
        if (viewFindViewById != null) {
            viewFindViewById.getLocationOnScreen(iArr);
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        mm2Var.y();
        if (!mm2Var.G(arrayList)) {
            mm2Var.e();
        }
        arrayList.add(mm2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h(View view, float[] fArr, int i, MotionEvent motionEvent, boolean z) {
        float f;
        View view2;
        boolean z2;
        ArrayList arrayList;
        float f2 = fArr[0];
        float f3 = fArr[1];
        if (z) {
            View childAt = ((lj5) view).getChildAt(0);
            PointF pointF = p;
            childAt.getClass();
            o71.t(fArr[0], fArr[1], (ViewGroup) view, childAt, pointF);
            f = pointF.x;
            f3 = pointF.y;
            view2 = childAt;
        } else {
            f = f2;
            view2 = view;
        }
        ArrayList arrayListG = this.b.g(view);
        if (arrayListG != null) {
            synchronized (arrayListG) {
                Iterator it = arrayListG.iterator();
                it.getClass();
                z2 = false;
                while (it.hasNext()) {
                    mm2 mm2Var = (mm2) it.next();
                    if (mm2Var.l && mm2Var.s(view2, f, f3) && !j(mm2Var, motionEvent)) {
                        g(mm2Var, view);
                        mm2Var.K(i);
                        z2 = true;
                    }
                }
            }
        } else {
            z2 = false;
        }
        float width = view.getWidth();
        float f4 = fArr[0];
        Integer numValueOf = null;
        if (0.0f <= f4 && f4 <= width) {
            float height = view.getHeight();
            float f5 = fArr[1];
            if (0.0f <= f5 && f5 <= height) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    Matrix matrix = view.getMatrix();
                    float[] fArr2 = q;
                    fArr2[0] = 0.0f;
                    fArr2[1] = 0.0f;
                    matrix.mapPoints(fArr2);
                    float left = fArr2[0] + view.getLeft();
                    float top = fArr2[1] + view.getTop();
                    if (left < 0.0f || left + view.getWidth() > viewGroup.getWidth() || top < 0.0f || top + view.getHeight() > viewGroup.getHeight()) {
                        boolean z3 = false;
                        for (ViewParent parent2 = view.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                            if (parent2 instanceof ViewGroup) {
                                if ((parent2 instanceof wj5) && ((wj5) parent2).y) {
                                    break;
                                }
                                View view3 = (ViewGroup) parent2;
                                ArrayList arrayListG2 = this.b.g((View) parent2);
                                if (arrayListG2 != null) {
                                    synchronized (arrayListG2) {
                                        Iterator it2 = arrayListG2.iterator();
                                        it2.getClass();
                                        while (it2.hasNext()) {
                                            mm2 mm2Var2 = (mm2) it2.next();
                                            if (!j(mm2Var2, motionEvent) && mm2Var2.l && mm2Var2.s(view, fArr[0], fArr[1])) {
                                                g(mm2Var2, view3);
                                                mm2Var2.K(i);
                                                z3 = true;
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        if (z3) {
                            z2 = true;
                        }
                    }
                }
            }
        }
        if (view instanceof nn5) {
            try {
                numValueOf = Integer.valueOf(((nn5) view).reactTagForTouch(fArr[0], fArr[1]));
            } catch (IllegalStateException unused) {
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() != view.getId()) {
                    tj5 tj5Var = this.b;
                    int iIntValue = numValueOf.intValue();
                    synchronized (tj5Var) {
                        arrayList = (ArrayList) tj5Var.c.get(iIntValue);
                    }
                    if (arrayList != null) {
                        synchronized (arrayList) {
                            Iterator it3 = arrayList.iterator();
                            it3.getClass();
                            while (it3.hasNext()) {
                                mm2 mm2Var3 = (mm2) it3.next();
                                if (!j(mm2Var3, motionEvent)) {
                                    g(mm2Var3, view);
                                    mm2Var3.K(i);
                                    z2 = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return z2;
    }

    public final void i() {
        if (this.l || this.m != 0) {
            this.n = true;
        } else {
            b();
        }
    }

    public final boolean k(View view) {
        return (view instanceof wj5) && view != this.a && ((wj5) view).y;
    }

    public final void l(View view, MotionEvent motionEvent) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!t73.d(viewGroup, this.a)) {
            l(viewGroup, motionEvent);
        }
        if (viewGroup != null) {
            motionEvent.setLocation((motionEvent.getX() + viewGroup.getScrollX()) - view.getLeft(), (motionEvent.getY() + viewGroup.getScrollY()) - view.getTop());
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = r;
        matrix.invert(matrix2);
        motionEvent.transform(matrix2);
    }

    public final void m(View view, PointF pointF) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!t73.d(viewGroup, this.a)) {
            m(viewGroup, pointF);
        }
        if (viewGroup != null) {
            pointF.x += viewGroup.getScrollX() - view.getLeft();
            pointF.y += viewGroup.getScrollY() - view.getTop();
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = r;
        matrix.invert(matrix2);
        float f = pointF.x;
        float[] fArr = s;
        fArr[0] = f;
        fArr[1] = pointF.y;
        matrix2.mapPoints(fArr);
        pointF.x = fArr[0];
        pointF.y = fArr[1];
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0054 */
    public final boolean n(View view, float[] fArr, int i, MotionEvent motionEvent) {
        int iOrdinal;
        if (!k(view) && (iOrdinal = dk4.g(view).ordinal()) != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        c82.b();
                        return false;
                    }
                    boolean zE = view instanceof ViewGroup ? e((ViewGroup) view, fArr, i, motionEvent) : false;
                    if (h(view, fArr, i, motionEvent, false) || zE || o71.j(view, fArr)) {
                        return true;
                    }
                } else if (h(view, fArr, i, motionEvent, false) || o71.j(view, fArr)) {
                    return true;
                }
            } else {
                if (view instanceof ViewGroup) {
                    boolean zE2 = e((ViewGroup) view, fArr, i, motionEvent);
                    if (zE2) {
                        h(view, fArr, i, motionEvent, false);
                        return zE2;
                    }
                    if (view instanceof lj5) {
                        h(view, fArr, i, motionEvent, ((lj5) view).getChildCount() == 1);
                    }
                    return zE2;
                }
                if (view instanceof EditText) {
                    return h(view, fArr, i, motionEvent, false);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0115 */
    /* JADX WARN: Code duplicated, block: B:102:0x0111 */
    /* JADX WARN: Code duplicated, block: B:104:0x00fa */
    /* JADX WARN: Code duplicated, block: B:106:0x0134 */
    /* JADX WARN: Code duplicated, block: B:107:0x0137 */
    /* JADX WARN: Code duplicated, block: B:109:0x011d */
    /* JADX WARN: Code duplicated, block: B:112:0x00bc */
    /* JADX WARN: Code duplicated, block: B:115:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:131:0x0095 */
    /* JADX WARN: Code duplicated, block: B:20:0x0032 */
    /* JADX WARN: Code duplicated, block: B:23:0x003c */
    /* JADX WARN: Code duplicated, block: B:25:0x004b */
    /* JADX WARN: Code duplicated, block: B:27:0x0050 */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae */
    /* JADX WARN: Code duplicated, block: B:74:0x0105 */
    /* JADX WARN: Code duplicated, block: B:80:0x0128 */
    /* JADX WARN: Code duplicated, block: B:89:0x0143 */
    /* JADX WARN: Code duplicated, block: B:91:0x015c */
    /* JADX WARN: Code duplicated, block: B:95:0x016f */
    /* JADX WARN: Code duplicated, block: B:97:0x0174 */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x007c, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(mm2 r15) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om2.o(mm2):void");
    }
}
