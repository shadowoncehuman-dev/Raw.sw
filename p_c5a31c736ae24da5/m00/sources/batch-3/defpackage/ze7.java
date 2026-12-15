package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ze7 implements Cloneable {
    public static final Animator[] Y = new Animator[0];
    public static final int[] Z = {2, 1, 3, 4};
    public static final dk4 a0 = new dk4(9);
    public static final ThreadLocal b0 = new ThreadLocal();
    public ArrayList I;
    public ArrayList J;
    public ye7[] K;
    public fa2 T;
    public long V;
    public xe7 W;
    public long X;
    public final String x = getClass().getName();
    public long y = -1L;
    public long z = -1L;
    public TimeInterpolator A = null;
    public final ArrayList B = new ArrayList();
    public final ArrayList C = new ArrayList();
    public ArrayList D = null;
    public fk6 E = new fk6(22);
    public fk6 F = new fk6(22);
    public ff7 G = null;
    public final int[] H = Z;
    public final ArrayList L = new ArrayList();
    public Animator[] M = Y;
    public int N = 0;
    public boolean O = false;
    public boolean P = false;
    public ze7 Q = null;
    public ArrayList R = null;
    public ArrayList S = new ArrayList();
    public dk4 U = a0;

    public static void c(fk6 fk6Var, View view, hf7 hf7Var) {
        ok okVar = (ok) fk6Var.x;
        ok okVar2 = (ok) fk6Var.A;
        SparseArray sparseArray = (SparseArray) fk6Var.y;
        ky3 ky3Var = (ky3) fk6Var.z;
        okVar.put(view, hf7Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = nw7.a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (okVar2.containsKey(transitionName)) {
                okVar2.put(transitionName, null);
            } else {
                okVar2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (ky3Var.c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    ky3Var.e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ky3Var.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    ky3Var.e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static ok r() {
        ThreadLocal threadLocal = b0;
        ok okVar = (ok) threadLocal.get();
        if (okVar != null) {
            return okVar;
        }
        ok okVar2 = new ok(0);
        threadLocal.set(okVar2);
        return okVar2;
    }

    public static boolean y(hf7 hf7Var, hf7 hf7Var2, String str) {
        Object obj = hf7Var.a.get(str);
        Object obj2 = hf7Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.P) {
            return;
        }
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.M);
        this.M = Y;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.M = animatorArr;
        z(this, a66.B, false);
        this.O = true;
    }

    public void B() {
        ok okVarR = r();
        this.V = 0L;
        int i = 0;
        while (true) {
            int size = this.S.size();
            ArrayList arrayList = this.S;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            Animator animator = (Animator) arrayList.get(i);
            ve7 ve7Var = (ve7) okVarR.get(animator);
            if (animator != null && ve7Var != null) {
                Animator animator2 = ve7Var.f;
                long j = this.z;
                if (j >= 0) {
                    animator2.setDuration(j);
                }
                long j2 = this.y;
                if (j2 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j2);
                }
                TimeInterpolator timeInterpolator = this.A;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.L.add(animator);
                this.V = Math.max(this.V, animator.getTotalDuration());
            }
            i++;
        }
    }

    public ze7 C(ye7 ye7Var) {
        ze7 ze7Var;
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            if (!arrayList.remove(ye7Var) && (ze7Var = this.Q) != null) {
                ze7Var.C(ye7Var);
            }
            if (this.R.size() == 0) {
                this.R = null;
            }
        }
        return this;
    }

    public void D(View view) {
        this.C.remove(view);
    }

    public void E(View view) {
        if (this.O) {
            if (!this.P) {
                ArrayList arrayList = this.L;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.M);
                this.M = Y;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.M = animatorArr;
                z(this, a66.C, false);
            }
            this.O = false;
        }
    }

    public void F() {
        O();
        ok okVarR = r();
        for (Animator animator : this.S) {
            if (okVarR.containsKey(animator)) {
                O();
                if (animator != null) {
                    animator.addListener(new ue7(this, okVarR));
                    long j = this.z;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.y;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.A;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new j6(9, this));
                    animator.start();
                }
            }
        }
        this.S.clear();
        n();
    }

    public void H(long j, long j2) {
        long j3 = this.V;
        int i = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.P = false;
            z(this, a66.y, z);
        }
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.M);
        this.M = Y;
        while (i < size) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            ((AnimatorSet) animator).setCurrentPlayTime(Math.min(Math.max(0L, j), animator.getTotalDuration()));
            i++;
            j3 = j3;
        }
        long j4 = j3;
        this.M = animatorArr;
        if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j4) {
            this.P = true;
        }
        z(this, a66.z, z);
    }

    public void I(long j) {
        this.z = j;
    }

    public void K(TimeInterpolator timeInterpolator) {
        this.A = timeInterpolator;
    }

    public void L(dk4 dk4Var) {
        if (dk4Var == null) {
            this.U = a0;
        } else {
            this.U = dk4Var;
        }
    }

    public void M(fa2 fa2Var) {
        this.T = fa2Var;
    }

    public void N(long j) {
        this.y = j;
    }

    public final void O() {
        if (this.N == 0) {
            z(this, a66.y, false);
            this.P = false;
        }
        this.N++;
    }

    public String P(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.z != -1) {
            sb.append("dur(");
            sb.append(this.z);
            sb.append(") ");
        }
        if (this.y != -1) {
            sb.append("dly(");
            sb.append(this.y);
            sb.append(") ");
        }
        if (this.A != null) {
            sb.append("interp(");
            sb.append(this.A);
            sb.append(") ");
        }
        ArrayList arrayList = this.B;
        int size = arrayList.size();
        ArrayList arrayList2 = this.C;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(ye7 ye7Var) {
        if (this.R == null) {
            this.R = new ArrayList();
        }
        this.R.add(ye7Var);
    }

    public void b(View view) {
        this.C.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.M);
        this.M = Y;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.M = animatorArr;
        z(this, a66.A, false);
    }

    public abstract void d(hf7 hf7Var);

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.D.get(i)).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            hf7 hf7Var = new hf7(view);
            if (z) {
                g(hf7Var);
            } else {
                d(hf7Var);
            }
            hf7Var.c.add(this);
            f(hf7Var);
            if (z) {
                c(this.E, view, hf7Var);
            } else {
                c(this.F, view, hf7Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), z);
            }
        }
    }

    public void f(hf7 hf7Var) {
        if (this.T != null) {
            HashMap map = hf7Var.a;
            if (map.isEmpty()) {
                return;
            }
            this.T.getClass();
            String[] strArr = fa2.C;
            for (int i = 0; i < 2; i++) {
                if (!map.containsKey(strArr[i])) {
                    this.T.getClass();
                    View view = hf7Var.b;
                    Integer numValueOf = (Integer) map.get("android:visibility:visibility");
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(view.getVisibility());
                    }
                    map.put("android:visibilityPropagation:visibility", numValueOf);
                    int[] iArr = {iRound, 0};
                    view.getLocationOnScreen(iArr);
                    int iRound = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + iRound;
                    int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = iRound2;
                    iArr[1] = (view.getHeight() / 2) + iRound2;
                    map.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void g(hf7 hf7Var);

    public final void h(ViewGroup viewGroup, boolean z) {
        j(z);
        ArrayList arrayList = this.B;
        int size = arrayList.size();
        ArrayList arrayList2 = this.C;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                hf7 hf7Var = new hf7(viewFindViewById);
                if (z) {
                    g(hf7Var);
                } else {
                    d(hf7Var);
                }
                hf7Var.c.add(this);
                f(hf7Var);
                if (z) {
                    c(this.E, viewFindViewById, hf7Var);
                } else {
                    c(this.F, viewFindViewById, hf7Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            hf7 hf7Var2 = new hf7(view);
            if (z) {
                g(hf7Var2);
            } else {
                d(hf7Var2);
            }
            hf7Var2.c.add(this);
            f(hf7Var2);
            if (z) {
                c(this.E, view, hf7Var2);
            } else {
                c(this.F, view, hf7Var2);
            }
        }
    }

    public final void j(boolean z) {
        if (z) {
            ((ok) this.E.x).clear();
            ((SparseArray) this.E.y).clear();
            ((ky3) this.E.z).a();
        } else {
            ((ok) this.F.x).clear();
            ((SparseArray) this.F.y).clear();
            ((ky3) this.F.z).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k */
    public ze7 clone() {
        try {
            ze7 ze7Var = (ze7) super.clone();
            ze7Var.S = new ArrayList();
            ze7Var.E = new fk6(22);
            ze7Var.F = new fk6(22);
            ze7Var.I = null;
            ze7Var.J = null;
            ze7Var.W = null;
            ze7Var.Q = this;
            ze7Var.R = null;
            return ze7Var;
        } catch (CloneNotSupportedException e) {
            c82.o(e);
            return null;
        }
    }

    public Animator l(ViewGroup viewGroup, hf7 hf7Var, hf7 hf7Var2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:102:0x01ac */
    /* JADX WARN: Code duplicated, block: B:104:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:106:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:107:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:108:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:109:0x01cd */
    /* JADX WARN: Code duplicated, block: B:110:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:120:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:123:0x0205 */
    /* JADX WARN: Code duplicated, block: B:79:0x013c */
    /* JADX WARN: Code duplicated, block: B:89:0x018c */
    /* JADX WARN: Code duplicated, block: B:91:0x0194 */
    /* JADX WARN: Code duplicated, block: B:92:0x0196 */
    /* JADX WARN: Code duplicated, block: B:94:0x0199 */
    /* JADX WARN: Code duplicated, block: B:96:0x01a0 */
    public void m(ViewGroup viewGroup, fk6 fk6Var, fk6 fk6Var2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorL;
        int i;
        int i2;
        View view;
        hf7 hf7Var;
        Animator animator;
        np6 np6Var;
        long j;
        int i3;
        int i4;
        int iRound;
        int iRound2;
        int width;
        int height;
        int i5;
        int i6;
        int i7;
        int i8;
        int iAbs;
        int i9;
        int width2;
        long j2;
        long jRound;
        int[] iArr;
        int[] iArr2;
        Animator animator2;
        ok okVarR = r();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z = q().W != null;
        long jMin = Long.MAX_VALUE;
        int i10 = 0;
        np6 np6Var2 = okVarR;
        while (i10 < size) {
            hf7 hf7Var2 = (hf7) arrayList.get(i10);
            hf7 hf7Var3 = (hf7) arrayList2.get(i10);
            if (hf7Var2 != null && !hf7Var2.c.contains(this)) {
                hf7Var2 = null;
            }
            if (hf7Var3 != null && !hf7Var3.c.contains(this)) {
                hf7Var3 = null;
            }
            if (!(hf7Var2 == null && hf7Var3 == null) && ((hf7Var2 == null || hf7Var3 == null || w(hf7Var2, hf7Var3)) && (animatorL = l(viewGroup, hf7Var2, hf7Var3)) != null)) {
                String str = this.x;
                if (hf7Var3 != null) {
                    i2 = 1;
                    view = hf7Var3.b;
                    String[] strArrS = s();
                    if (strArrS != null && strArrS.length > 0) {
                        hf7Var = new hf7(view);
                        animator2 = animatorL;
                        i = i10;
                        hf7 hf7Var4 = (hf7) ((ok) fk6Var2.x).get(view);
                        if (hf7Var4 != null) {
                            int i11 = 0;
                            while (i11 < strArrS.length) {
                                String str2 = strArrS[i11];
                                hf7Var.a.put(str2, hf7Var4.a.get(str2));
                                i11++;
                                strArrS = strArrS;
                            }
                        }
                        int i12 = np6Var2.z;
                        for (int i13 = 0; i13 < i12; i13++) {
                            ve7 ve7Var = (ve7) np6Var2.get((Animator) np6Var2.f(i13));
                            if (ve7Var.c != null && ve7Var.a == view && ve7Var.b.equals(str) && ve7Var.c.equals(hf7Var)) {
                                animator2 = null;
                                break;
                            }
                        }
                    } else {
                        animator2 = animatorL;
                        i = i10;
                        hf7Var = null;
                    }
                    animator = animator2;
                } else {
                    i = i10;
                    i2 = 1;
                    view = hf7Var2.b;
                    hf7Var = null;
                    animator = animatorL;
                }
                if (animator != null) {
                    fa2 fa2Var = this.T;
                    if (fa2Var != null) {
                        if (hf7Var2 == null && hf7Var3 == null) {
                            jRound = 0;
                        } else {
                            int i14 = -1;
                            if (hf7Var3 != null) {
                                int iIntValue = 8;
                                if (hf7Var2 == null) {
                                    j = 0;
                                } else {
                                    j = 0;
                                    Integer num = (Integer) hf7Var2.a.get("android:visibilityPropagation:visibility");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                                if (iIntValue != 0) {
                                    hf7Var2 = hf7Var3;
                                    i3 = i2;
                                }
                                if (hf7Var2 == null && (iArr2 = (int[]) hf7Var2.a.get("android:visibilityPropagation:center")) != null) {
                                    i4 = iArr2[0];
                                } else {
                                    i4 = -1;
                                }
                                if (hf7Var2 != null && (iArr = (int[]) hf7Var2.a.get("android:visibilityPropagation:center")) != null) {
                                    i14 = iArr[i2];
                                }
                                int[] iArr3 = new int[2];
                                viewGroup.getLocationOnScreen(iArr3);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr3[0];
                                iRound2 = Math.round(viewGroup.getTranslationY()) + iArr3[i2];
                                width = viewGroup.getWidth() + iRound;
                                height = viewGroup.getHeight() + iRound2;
                                i5 = (iRound + width) / 2;
                                i6 = (iRound2 + height) / 2;
                                i7 = fa2Var.x;
                                if (i7 == 8388611) {
                                    i8 = i2;
                                    if (i7 == 8388613) {
                                        if (viewGroup.getLayoutDirection() == i8) {
                                            i7 = 3;
                                        } else {
                                            i7 = 5;
                                        }
                                    }
                                } else if (viewGroup.getLayoutDirection() == i2) {
                                    i7 = 5;
                                } else {
                                    i7 = 3;
                                }
                                if (i7 != 3) {
                                    iAbs = Math.abs(i6 - i14) + (width - i4);
                                } else if (i7 != 5) {
                                    iAbs = Math.abs(i6 - i14) + (i4 - iRound);
                                } else if (i7 != 48) {
                                    iAbs = Math.abs(i5 - i4) + (height - i14);
                                } else if (i7 != 80) {
                                    iAbs = 0;
                                } else {
                                    iAbs = Math.abs(i5 - i4) + (i14 - iRound2);
                                }
                                float f = iAbs;
                                i9 = fa2Var.x;
                                if (i9 != 3 || i9 == 5 || i9 == 8388611 || i9 == 8388613) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getHeight();
                                }
                                float f2 = f / width2;
                                j2 = this.z;
                                if (j2 < j) {
                                    j2 = 300;
                                }
                                jRound = Math.round(((((long) i3) * j2) / 3.0f) * f2);
                            } else {
                                j = 0;
                            }
                            i3 = -1;
                            if (hf7Var2 == null) {
                                i4 = -1;
                            } else {
                                i4 = iArr2[0];
                            }
                            if (hf7Var2 != null) {
                                i14 = iArr[i2];
                            }
                            int[] iArr4 = new int[2];
                            viewGroup.getLocationOnScreen(iArr4);
                            iRound = Math.round(viewGroup.getTranslationX()) + iArr4[0];
                            iRound2 = Math.round(viewGroup.getTranslationY()) + iArr4[i2];
                            width = viewGroup.getWidth() + iRound;
                            height = viewGroup.getHeight() + iRound2;
                            i5 = (iRound + width) / 2;
                            i6 = (iRound2 + height) / 2;
                            i7 = fa2Var.x;
                            if (i7 == 8388611) {
                                i8 = i2;
                                if (i7 == 8388613) {
                                    if (viewGroup.getLayoutDirection() == i8) {
                                        i7 = 3;
                                    } else {
                                        i7 = 5;
                                    }
                                }
                            } else if (viewGroup.getLayoutDirection() == i2) {
                                i7 = 5;
                            } else {
                                i7 = 3;
                            }
                            if (i7 != 3) {
                                iAbs = Math.abs(i6 - i14) + (width - i4);
                            } else if (i7 != 5) {
                                iAbs = Math.abs(i6 - i14) + (i4 - iRound);
                            } else if (i7 != 48) {
                                iAbs = Math.abs(i5 - i4) + (height - i14);
                            } else if (i7 != 80) {
                                iAbs = 0;
                            } else {
                                iAbs = Math.abs(i5 - i4) + (i14 - iRound2);
                            }
                            float f3 = iAbs;
                            i9 = fa2Var.x;
                            if (i9 != 3) {
                                width2 = viewGroup.getWidth();
                            } else {
                                width2 = viewGroup.getWidth();
                            }
                            float f4 = f3 / width2;
                            j2 = this.z;
                            if (j2 < j) {
                                j2 = 300;
                            }
                            jRound = Math.round(((((long) i3) * j2) / 3.0f) * f4);
                        }
                        sparseIntArray.put(this.S.size(), (int) jRound);
                        jMin = Math.min(jRound, jMin);
                        np6Var = np6Var2;
                    } else {
                        np6Var = np6Var2;
                    }
                    WindowId windowId = viewGroup.getWindowId();
                    ve7 ve7Var2 = new ve7();
                    ve7Var2.a = view;
                    ve7Var2.b = str;
                    ve7Var2.c = hf7Var;
                    ve7Var2.d = windowId;
                    ve7Var2.e = this;
                    ve7Var2.f = animator;
                    Object obj = animator;
                    if (z) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator);
                        obj = animatorSet;
                    }
                    np6Var.put(obj, ve7Var2);
                    this.S.add(obj);
                }
                i10 = i + 1;
                np6Var2 = np6Var;
                size = size;
                z = z;
            } else {
                size = size;
                z = z;
                i = i10;
            }
            np6Var = np6Var2;
            i10 = i + 1;
            np6Var2 = np6Var;
            size = size;
            z = z;
        }
        np6 np6Var3 = np6Var2;
        if (sparseIntArray.size() != 0) {
            for (int i15 = 0; i15 < sparseIntArray.size(); i15++) {
                ve7 ve7Var3 = (ve7) np6Var3.get((Animator) this.S.get(sparseIntArray.keyAt(i15)));
                ve7Var3.f.setStartDelay(ve7Var3.f.getStartDelay() + (((long) sparseIntArray.valueAt(i15)) - jMin));
            }
        }
    }

    public final void n() {
        int i = this.N - 1;
        this.N = i;
        if (i == 0) {
            z(this, a66.z, false);
            for (int i2 = 0; i2 < ((ky3) this.E.z).f(); i2++) {
                View view = (View) ((ky3) this.E.z).g(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((ky3) this.F.z).f(); i3++) {
                View view2 = (View) ((ky3) this.F.z).g(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.P = true;
        }
    }

    public void o() {
        ArrayList arrayList = this.D;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(TextView.class)) {
            arrayList.add(TextView.class);
        }
        this.D = arrayList;
    }

    public final hf7 p(View view, boolean z) {
        ff7 ff7Var = this.G;
        if (ff7Var != null) {
            return ff7Var.p(view, z);
        }
        ArrayList arrayList = z ? this.I : this.J;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            hf7 hf7Var = (hf7) arrayList.get(i);
            if (hf7Var == null) {
                return null;
            }
            if (hf7Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (hf7) (z ? this.J : this.I).get(i);
        }
        return null;
    }

    public final ze7 q() {
        ff7 ff7Var = this.G;
        return ff7Var != null ? ff7Var.q() : this;
    }

    public String[] s() {
        return null;
    }

    public final hf7 t(View view, boolean z) {
        ff7 ff7Var = this.G;
        if (ff7Var != null) {
            return ff7Var.t(view, z);
        }
        return (hf7) ((ok) (z ? this.E : this.F).x).get(view);
    }

    public final String toString() {
        return P("");
    }

    public boolean u() {
        return !this.L.isEmpty();
    }

    public boolean v() {
        return this instanceof pe0;
    }

    public boolean w(hf7 hf7Var, hf7 hf7Var2) {
        if (hf7Var != null && hf7Var2 != null) {
            String[] strArrS = s();
            if (strArrS != null) {
                for (String str : strArrS) {
                    if (y(hf7Var, hf7Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = hf7Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (y(hf7Var, hf7Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean x(View view) {
        int id = view.getId();
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.D.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = this.B;
        int size2 = arrayList2.size();
        ArrayList arrayList3 = this.C;
        return (size2 == 0 && arrayList3.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || arrayList3.contains(view);
    }

    public final void z(ze7 ze7Var, a66 a66Var, boolean z) {
        ze7 ze7Var2 = this.Q;
        if (ze7Var2 != null) {
            ze7Var2.z(ze7Var, a66Var, z);
        }
        ArrayList arrayList = this.R;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.R.size();
        ye7[] ye7VarArr = this.K;
        if (ye7VarArr == null) {
            ye7VarArr = new ye7[size];
        }
        this.K = null;
        ye7[] ye7VarArr2 = (ye7[]) this.R.toArray(ye7VarArr);
        for (int i = 0; i < size; i++) {
            ye7 ye7Var = ye7VarArr2[i];
            switch (a66Var.x) {
                case 23:
                    ye7Var.d(ze7Var);
                    break;
                case 24:
                    ye7Var.e(ze7Var);
                    break;
                case 25:
                    ye7Var.g(ze7Var);
                    break;
                case 26:
                    ye7Var.b();
                    break;
                default:
                    ye7Var.f();
                    break;
            }
            ye7VarArr2[i] = null;
        }
        this.K = ye7VarArr2;
    }

    public void J(t78 t78Var) {
    }
}
