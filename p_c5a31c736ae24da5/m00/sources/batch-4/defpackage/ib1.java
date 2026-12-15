package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ib1 {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public boolean f;

    public ib1(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static final ib1 i(ViewGroup viewGroup, kg2 kg2Var) {
        viewGroup.getClass();
        kg2Var.getClass();
        kg2Var.J().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof ib1) {
            return (ib1) tag;
        }
        ib1 ib1Var = new ib1(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, ib1Var);
        return ib1Var;
    }

    public static boolean j(ArrayList arrayList) {
        boolean z;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                ut6 ut6Var = (ut6) it.next();
                if (!ut6Var.k.isEmpty()) {
                    ArrayList arrayList2 = ut6Var.k;
                    if (arrayList2 != null && arrayList2.isEmpty()) {
                        break;
                    }
                    Iterator it2 = arrayList2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            break;
                        }
                    } while (((tt6) it2.next()).a());
                }
                z = false;
            }
        }
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ml0.n0(arrayList3, ((ut6) it3.next()).k);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(ut6 ut6Var) {
        ut6Var.getClass();
        if (ut6Var.i) {
            pa3.a(ut6Var.a, ut6Var.c.W(), this.a);
            ut6Var.i = false;
        }
    }

    public final void b(ArrayList arrayList, boolean z) {
        Object next;
        Object objPrevious;
        boolean z2;
        fh2 fh2Var;
        fh2 fh2Var2;
        int i;
        int i2 = 2;
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ut6 ut6Var = (ut6) next;
            View view = ut6Var.c.e0;
            view.getClass();
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    if (ut6Var.a != 2) {
                        break;
                    }
                } else {
                    if (visibility != 4 && visibility != 8) {
                        p70.s(pa3.g(visibility, "Unknown visibility "));
                        return;
                    }
                }
            }
        }
        ut6 ut6Var2 = (ut6) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            ut6 ut6Var3 = (ut6) objPrevious;
            View view2 = ut6Var3.c.e0;
            view2.getClass();
            if (view2.getAlpha() != 0.0f || view2.getVisibility() != 0) {
                int visibility2 = view2.getVisibility();
                if (visibility2 == 0) {
                    continue;
                } else if (visibility2 != 4 && visibility2 != 8) {
                    p70.s(pa3.g(visibility2, "Unknown visibility "));
                    return;
                }
            }
            if (ut6Var3.a == 2) {
                break;
            }
        }
        ut6 ut6Var4 = (ut6) objPrevious;
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Executing operations from " + ut6Var2 + " to " + ut6Var4);
        }
        ArrayList<ya1> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        uf2 uf2Var = ((ut6) gl0.J0(arrayList)).c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            sf2 sf2Var = ((ut6) it2.next()).c.h0;
            sf2 sf2Var2 = uf2Var.h0;
            sf2Var.b = sf2Var2.b;
            sf2Var.c = sf2Var2.c;
            sf2Var.d = sf2Var2.d;
            sf2Var.e = sf2Var2.e;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ut6 ut6Var5 = (ut6) it3.next();
            arrayList2.add(new ya1(ut6Var5, z));
            arrayList3.add(new hb1(ut6Var5, z, !z ? ut6Var5 != ut6Var4 : ut6Var5 != ut6Var2));
            ut6Var5.d.add(new va1(this, ut6Var5, 0));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (!((hb1) obj).R0()) {
                arrayList4.add(obj);
            }
        }
        ArrayList<hb1> arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            hb1 hb1Var = (hb1) obj2;
            Object obj3 = hb1Var.z;
            if (obj3 == null) {
                i = i2;
                fh2Var2 = null;
            } else {
                fh2Var2 = zg2.a;
                i = i2;
                if (!(obj3 instanceof Transition)) {
                    fh2 fh2Var3 = zg2.b;
                    if (fh2Var3 == null || !fh2Var3.f(obj3)) {
                        StringBuilder sb = new StringBuilder("Transition ");
                        sb.append(obj3);
                        uf2 uf2Var2 = ((ut6) ((ko8) hb1Var).y).c;
                        sb.append(" for fragment ");
                        sb.append(uf2Var2);
                        sb.append(" is not a valid framework Transition or AndroidX Transition");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    fh2Var2 = fh2Var3;
                }
            }
            if (fh2Var2 == null) {
                fh2Var2 = null;
            }
            if (fh2Var2 != null) {
                arrayList5.add(obj2);
            }
            i2 = i;
        }
        int i3 = i2;
        fh2 fh2Var4 = null;
        for (hb1 hb1Var2 : arrayList5) {
            Object obj4 = hb1Var2.z;
            ut6 ut6Var6 = (ut6) ((ko8) hb1Var2).y;
            if (obj4 == null) {
                fh2Var = null;
            } else {
                fh2Var = zg2.a;
                if (!(obj4 instanceof Transition)) {
                    fh2 fh2Var5 = zg2.b;
                    if (fh2Var5 == null || !fh2Var5.f(obj4)) {
                        StringBuilder sb2 = new StringBuilder("Transition ");
                        sb2.append(obj4);
                        uf2 uf2Var3 = ut6Var6.c;
                        sb2.append(" for fragment ");
                        sb2.append(uf2Var3);
                        sb2.append(" is not a valid framework Transition or AndroidX Transition");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    fh2Var = fh2Var5;
                }
            }
            fh2 fh2Var6 = fh2Var == null ? null : fh2Var;
            if (fh2Var4 != null && fh2Var6 != fh2Var4) {
                StringBuilder sb3 = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb3.append(ut6Var6.c);
                Object obj5 = hb1Var2.z;
                sb3.append(" returned Transition ");
                sb3.append(obj5);
                sb3.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            fh2Var4 = fh2Var6;
        }
        if (fh2Var4 != null) {
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            boolean z3 = false;
            ok okVar = new ok(0);
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            ok okVar2 = new ok(0);
            ok okVar3 = new ok(0);
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                ((hb1) it4.next()).getClass();
            }
            if (arrayList5.isEmpty()) {
                z2 = z3;
                break;
            }
            Iterator it5 = arrayList5.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z2 = z3;
                    break;
                }
                if (((hb1) it5.next()).z != null) {
                    z2 = false;
                    gb1 gb1Var = new gb1(arrayList5, ut6Var2, ut6Var4, fh2Var4, arrayList6, arrayList7, okVar, arrayList8, arrayList9, okVar2, okVar3, z);
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        ((ut6) ((ko8) ((hb1) it6.next())).y).j.add(gb1Var);
                    }
                    break;
                }
                z3 = false;
            }
        } else {
            z2 = false;
        }
        ArrayList<ya1> arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            ml0.n0(arrayList11, ((ut6) ((ko8) ((ya1) it7.next())).y).k);
        }
        boolean zIsEmpty = arrayList11.isEmpty();
        boolean z4 = z2;
        for (ya1 ya1Var : arrayList2) {
            Context context = this.a.getContext();
            ut6 ut6Var7 = (ut6) ((ko8) ya1Var).y;
            context.getClass();
            be1 be1VarH1 = ya1Var.h1(context);
            if (be1VarH1 != null) {
                if (((AnimatorSet) be1VarH1.z) == null) {
                    arrayList10.add(ya1Var);
                } else {
                    uf2 uf2Var4 = ut6Var7.c;
                    if (ut6Var7.k.isEmpty()) {
                        if (ut6Var7.a == 3) {
                            ut6Var7.i = z2;
                        }
                        ut6Var7.j.add(new ab1(ya1Var));
                        z4 = true;
                    } else if (kg2.L(i3)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + uf2Var4 + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (ya1 ya1Var2 : arrayList10) {
            ut6 ut6Var8 = (ut6) ((ko8) ya1Var2).y;
            uf2 uf2Var5 = ut6Var8.c;
            if (zIsEmpty) {
                if (!z4) {
                    ut6Var8.j.add(new xa1(ya1Var2));
                } else if (kg2.L(i3)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + uf2Var5 + " as Animations cannot run alongside Animators.");
                }
            } else if (kg2.L(i3)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + uf2Var5 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    public final void c(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ml0.n0(arrayList, ((ut6) it.next()).k);
        }
        List listB1 = gl0.b1(gl0.f1(arrayList));
        int size = listB1.size();
        for (int i = 0; i < size; i++) {
            ((tt6) listB1.get(i)).c(this.a);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            a((ut6) list.get(i2));
        }
        List listB2 = gl0.b1(list);
        int size3 = listB2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            ut6 ut6Var = (ut6) listB2.get(i3);
            if (ut6Var.k.isEmpty()) {
                ut6Var.b();
            }
        }
    }

    public final void d(int i, int i2, ug2 ug2Var) {
        synchronized (this.b) {
            try {
                uf2 uf2Var = ug2Var.c;
                uf2Var.getClass();
                ut6 ut6VarF = f(uf2Var);
                if (ut6VarF == null) {
                    uf2 uf2Var2 = ug2Var.c;
                    ut6VarF = (uf2Var2.J || uf2Var2.I) ? g(uf2Var2) : null;
                }
                if (ut6VarF != null) {
                    ut6VarF.d(i, i2);
                    return;
                }
                ut6 ut6Var = new ut6(i, i2, ug2Var);
                this.b.add(ut6Var);
                ut6Var.d.add(new va1(this, ut6Var, 1));
                ut6Var.d.add(new va1(this, ut6Var, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        boolean z;
        if (this.f) {
            return;
        }
        if (!this.a.isAttachedToWindow()) {
            h();
            this.e = false;
            return;
        }
        synchronized (this.b) {
            try {
                ArrayList<ut6> arrayListC1 = gl0.c1(this.c);
                this.c.clear();
                Iterator it = arrayListC1.iterator();
                while (true) {
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    ut6 ut6Var = (ut6) it.next();
                    if (this.b.isEmpty() || !ut6Var.c.J) {
                        z = false;
                    }
                    ut6Var.g = z;
                }
                for (ut6 ut6Var2 : arrayListC1) {
                    if (this.d) {
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + ut6Var2);
                        }
                        ut6Var2.b();
                    } else {
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + ut6Var2);
                        }
                        ut6Var2.a(this.a);
                    }
                    this.d = false;
                    if (!ut6Var2.f) {
                        this.c.add(ut6Var2);
                    }
                }
                if (!this.b.isEmpty()) {
                    m();
                    ArrayList arrayListC2 = gl0.c1(this.b);
                    if (arrayListC2.isEmpty()) {
                        return;
                    }
                    this.b.clear();
                    this.c.addAll(arrayListC2);
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(arrayListC2, this.e);
                    boolean zJ = j(arrayListC2);
                    Iterator it2 = arrayListC2.iterator();
                    boolean z2 = true;
                    while (it2.hasNext()) {
                        if (!((ut6) it2.next()).c.J) {
                            z2 = false;
                        }
                    }
                    if (!z2 || zJ) {
                        z = false;
                    }
                    this.d = z;
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zJ + " \ntransition = " + z2);
                    }
                    if (!z2) {
                        l(arrayListC2);
                        c(arrayListC2);
                    } else if (zJ) {
                        l(arrayListC2);
                        int size = arrayListC2.size();
                        for (int i = 0; i < size; i++) {
                            a((ut6) arrayListC2.get(i));
                        }
                    }
                    this.e = false;
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ut6 f(uf2 uf2Var) {
        Object next;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            ut6 ut6Var = (ut6) next;
            if (t73.d(ut6Var.c, uf2Var) && !ut6Var.e) {
                return (ut6) next;
            }
        }
        next = null;
        return (ut6) next;
    }

    public final ut6 g(uf2 uf2Var) {
        Object next;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            next = it.next();
            ut6 ut6Var = (ut6) next;
            if (t73.d(ut6Var.c, uf2Var) && !ut6Var.e) {
                return (ut6) next;
            }
        }
        next = null;
        return (ut6) next;
    }

    public final void h() {
        if (kg2.L(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                m();
                l(this.b);
                ArrayList<ut6> arrayListC1 = gl0.c1(this.c);
                Iterator it = arrayListC1.iterator();
                while (it.hasNext()) {
                    ((ut6) it.next()).g = false;
                }
                for (ut6 ut6Var : arrayListC1) {
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + ut6Var);
                    }
                    ut6Var.a(this.a);
                }
                ArrayList<ut6> arrayListC2 = gl0.c1(this.b);
                Iterator it2 = arrayListC2.iterator();
                while (it2.hasNext()) {
                    ((ut6) it2.next()).g = false;
                }
                for (ut6 ut6Var2 : arrayListC2) {
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + ut6Var2);
                    }
                    ut6Var2.a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        Object objPrevious;
        sf2 sf2Var;
        synchronized (this.b) {
            try {
                m();
                ArrayList arrayList = this.b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    ut6 ut6Var = (ut6) objPrevious;
                    View view = ut6Var.c.e0;
                    view.getClass();
                    char c = 4;
                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                        int visibility = view.getVisibility();
                        if (visibility == 0) {
                            c = 2;
                        } else if (visibility != 4) {
                            if (visibility != 8) {
                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                            }
                            c = 3;
                        }
                    }
                    if (ut6Var.a == 2 && c != 2) {
                        break;
                    }
                }
                ut6 ut6Var2 = (ut6) objPrevious;
                uf2 uf2Var = ut6Var2 != null ? ut6Var2.c : null;
                boolean z = false;
                if (uf2Var != null && (sf2Var = uf2Var.h0) != null) {
                    z = sf2Var.p;
                }
                this.f = z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ut6 ut6Var = (ut6) list.get(i);
            ug2 ug2Var = ut6Var.l;
            if (!ut6Var.h) {
                ut6Var.h = true;
                int i2 = ut6Var.b;
                if (i2 == 2) {
                    uf2 uf2Var = ug2Var.c;
                    uf2Var.getClass();
                    View viewFindFocus = uf2Var.e0.findFocus();
                    if (viewFindFocus != null) {
                        uf2Var.n().o = viewFindFocus;
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + uf2Var);
                        }
                    }
                    View viewW = ut6Var.c.W();
                    if (viewW.getParent() == null) {
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "Adding fragment " + uf2Var + " view " + viewW + " to container in onStart");
                        }
                        ug2Var.b();
                        viewW.setAlpha(0.0f);
                    }
                    if (viewW.getAlpha() == 0.0f && viewW.getVisibility() == 0) {
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "Making view " + viewW + " INVISIBLE in onStart");
                        }
                        viewW.setVisibility(4);
                    }
                    sf2 sf2Var = uf2Var.h0;
                    viewW.setAlpha(sf2Var == null ? 1.0f : sf2Var.n);
                    if (kg2.L(2)) {
                        StringBuilder sb = new StringBuilder("Setting view alpha to ");
                        sf2 sf2Var2 = uf2Var.h0;
                        sb.append(sf2Var2 != null ? sf2Var2.n : 1.0f);
                        sb.append(" in onStart");
                        Log.v("FragmentManager", sb.toString());
                    }
                } else if (i2 == 3) {
                    uf2 uf2Var2 = ug2Var.c;
                    uf2Var2.getClass();
                    View viewW2 = uf2Var2.W();
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewW2.findFocus() + " on view " + viewW2 + " for Fragment " + uf2Var2);
                    }
                    viewW2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ml0.n0(arrayList, ((ut6) it.next()).k);
        }
        List listB1 = gl0.b1(gl0.f1(arrayList));
        int size2 = listB1.size();
        for (int i3 = 0; i3 < size2; i3++) {
            tt6 tt6Var = (tt6) listB1.get(i3);
            tt6Var.getClass();
            ViewGroup viewGroup = this.a;
            viewGroup.getClass();
            if (!tt6Var.a) {
                tt6Var.e(viewGroup);
            }
            tt6Var.a = true;
        }
    }

    public final void m() {
        for (ut6 ut6Var : this.b) {
            int i = 2;
            if (ut6Var.b == 2) {
                int visibility = ut6Var.c.W().getVisibility();
                if (visibility != 0) {
                    i = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            p70.s(pa3.g(visibility, "Unknown visibility "));
                            return;
                        }
                        i = 3;
                    }
                }
                ut6Var.d(i, 1);
            }
        }
    }
}
