package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gb1 extends tt6 {
    public final ArrayList c;
    public final ut6 d;
    public final ut6 e;
    public final fh2 f;
    public final ArrayList g;
    public final ArrayList h;
    public final ok i;
    public final yc0 j = new yc0();
    public Object k;
    public boolean l;

    public gb1(ArrayList arrayList, ut6 ut6Var, ut6 ut6Var2, fh2 fh2Var, ArrayList arrayList2, ArrayList arrayList3, ok okVar, ArrayList arrayList4, ArrayList arrayList5, ok okVar2, ok okVar3, boolean z) {
        this.c = arrayList;
        this.d = ut6Var;
        this.e = ut6Var2;
        this.f = fh2Var;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = okVar;
    }

    public static void f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = tw7.a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                f(childAt, arrayList);
            }
        }
    }

    public final boolean a() {
        Object obj;
        fh2 fh2Var = this.f;
        if (!fh2Var.j()) {
            return false;
        }
        ArrayList<hb1> arrayList = this.c;
        if (arrayList.isEmpty()) {
            return true;
        }
        for (hb1 hb1Var : arrayList) {
            if (Build.VERSION.SDK_INT < 34 || (obj = hb1Var.z) == null || !fh2Var.k(obj)) {
                return false;
            }
        }
        return true;
    }

    public final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.j.a();
    }

    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        ArrayList<hb1> arrayList = this.c;
        if (!zIsLaidOut || this.l) {
            for (hb1 hb1Var : arrayList) {
                ut6 ut6Var = (ut6) ((ko8) hb1Var).y;
                if (kg2.L(2)) {
                    if (this.l) {
                        Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + ut6Var);
                    } else {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + ut6Var);
                    }
                }
                ((ut6) ((ko8) hb1Var).y).c(this);
            }
            this.l = false;
            return;
        }
        Object obj = this.k;
        fh2 fh2Var = this.f;
        ut6 ut6Var2 = this.e;
        ut6 ut6Var3 = this.d;
        if (obj != null) {
            fh2Var.c(obj);
            if (kg2.L(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + ut6Var3 + " to " + ut6Var2);
                return;
            }
            return;
        }
        Pair pairG = g(viewGroup);
        ArrayList arrayList2 = (ArrayList) pairG.x;
        Object obj2 = pairG.y;
        ArrayList<ut6> arrayList3 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add((ut6) ((ko8) ((hb1) it.next())).y);
        }
        for (ut6 ut6Var4 : arrayList3) {
            fh2Var.r(ut6Var4.c, obj2, this.j, new db1(ut6Var4, this, 1));
        }
        i(arrayList2, viewGroup, new eb1(this, viewGroup, obj2));
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + ut6Var3 + " to " + ut6Var2);
        }
    }

    public final void d(nv nvVar, ViewGroup viewGroup) {
        nvVar.getClass();
        viewGroup.getClass();
        Object obj = this.k;
        if (obj != null) {
            this.f.p(obj, nvVar.c);
        }
    }

    public final void e(ViewGroup viewGroup) {
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        ArrayList arrayList = this.c;
        if (!zIsLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ut6 ut6Var = (ut6) ((ko8) ((hb1) it.next())).y;
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + ut6Var);
                }
            }
            return;
        }
        h();
        if (a() && h()) {
            yx5 yx5Var = new yx5();
            Pair pairG = g(viewGroup);
            ArrayList arrayList2 = (ArrayList) pairG.x;
            Object obj = pairG.y;
            ArrayList<ut6> arrayList3 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add((ut6) ((ko8) ((hb1) it2.next())).y);
            }
            for (ut6 ut6Var2 : arrayList3) {
                ta taVar = new ta(18, yx5Var);
                uf2 uf2Var = ut6Var2.c;
                this.f.s(obj, this.j, taVar, new db1(ut6Var2, this, 0));
            }
            i(arrayList2, viewGroup, new fb1(this, viewGroup, obj, yx5Var));
        }
    }

    public final Pair g(ViewGroup viewGroup) {
        fh2 fh2Var;
        View view = new View(viewGroup.getContext());
        new Rect();
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((hb1) it.next()).getClass();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        Object objM = null;
        Object objM2 = null;
        while (true) {
            boolean zHasNext = it2.hasNext();
            fh2Var = this.f;
            if (!zHasNext) {
                break;
            }
            hb1 hb1Var = (hb1) it2.next();
            ut6 ut6Var = (ut6) ((ko8) hb1Var).y;
            Object objG = fh2Var.g(hb1Var.z);
            if (objG != null) {
                ArrayList arrayList3 = new ArrayList();
                uf2 uf2Var = ut6Var.c;
                View view2 = uf2Var.e0;
                view2.getClass();
                f(view2, arrayList3);
                if (arrayList3.isEmpty()) {
                    fh2Var.a(view, objG);
                } else {
                    fh2Var.b(objG, arrayList3);
                    fh2Var.o(objG, objG, arrayList3);
                    if (ut6Var.a == 3) {
                        ut6Var.i = false;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList4.remove(uf2Var.e0);
                        fh2Var.n(objG, uf2Var.e0, arrayList4);
                        mx4.a(viewGroup, new ta(19, arrayList3));
                    }
                }
                if (ut6Var.a == 2) {
                    arrayList2.addAll(arrayList3);
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + objG);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        for (Object obj : arrayList3) {
                            obj.getClass();
                            Log.v("FragmentManager", "View: " + ((View) obj));
                        }
                    }
                } else {
                    fh2Var.q(objG);
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + objG);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        for (Object obj2 : arrayList3) {
                            obj2.getClass();
                            Log.v("FragmentManager", "View: " + ((View) obj2));
                        }
                    }
                }
                if (hb1Var.A) {
                    objM = fh2Var.m(objM, objG);
                } else {
                    objM2 = fh2Var.m(objM2, objG);
                }
            }
        }
        Object objL = fh2Var.l(objM, objM2);
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Final merged transition: " + objL + " for container " + viewGroup);
        }
        return new Pair(arrayList2, objL);
    }

    public final boolean h() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((ut6) ((ko8) ((hb1) it.next())).y).c.J) {
                return false;
            }
        }
        return true;
    }

    public final void i(ArrayList arrayList, ViewGroup viewGroup, pj2 pj2Var) {
        zg2.a(4, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.h;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            View view = (View) arrayList3.get(i);
            WeakHashMap weakHashMap = nw7.a;
            arrayList2.add(view.getTransitionName());
            view.setTransitionName(null);
        }
        boolean zL = kg2.L(2);
        ArrayList arrayList4 = this.g;
        if (zL) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object obj : arrayList4) {
                obj.getClass();
                View view2 = (View) obj;
                StringBuilder sb = new StringBuilder("View: ");
                sb.append(view2);
                sb.append(" Name: ");
                WeakHashMap weakHashMap2 = nw7.a;
                sb.append(view2.getTransitionName());
                Log.v("FragmentManager", sb.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            for (Object obj2 : arrayList3) {
                obj2.getClass();
                View view3 = (View) obj2;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view3);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap3 = nw7.a;
                sb2.append(view3.getTransitionName());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        pj2Var.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < size2; i2++) {
            View view4 = (View) arrayList4.get(i2);
            WeakHashMap weakHashMap4 = nw7.a;
            String transitionName = view4.getTransitionName();
            arrayList5.add(transitionName);
            if (transitionName != null) {
                view4.setTransitionName(null);
                String str = (String) this.i.get(transitionName);
                for (int i3 = 0; i3 < size2; i3++) {
                    if (str.equals(arrayList2.get(i3))) {
                        ((View) arrayList3.get(i3)).setTransitionName(transitionName);
                        break;
                    }
                }
            }
        }
        mx4.a(viewGroup, new eh2(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        zg2.a(0, arrayList);
        this.f.t(arrayList4, arrayList3);
    }
}
