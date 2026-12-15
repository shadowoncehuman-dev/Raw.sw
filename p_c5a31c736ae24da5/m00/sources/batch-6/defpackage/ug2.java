package defpackage;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentContainerView;
import com.testranker.android.R;
import io.sentry.a2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ug2 {
    public final d74 a;
    public final fk6 b;
    public final uf2 c;
    public boolean d = false;
    public int e = -1;

    public ug2(d74 d74Var, fk6 fk6Var, ClassLoader classLoader, eg2 eg2Var, Bundle bundle) {
        this.a = d74Var;
        this.b = fk6Var;
        tg2 tg2Var = (tg2) bundle.getParcelable("state");
        uf2 uf2VarA = eg2Var.a(tg2Var.x);
        uf2VarA.B = tg2Var.y;
        uf2VarA.K = tg2Var.z;
        uf2VarA.M = tg2Var.A;
        uf2VarA.N = true;
        uf2VarA.U = tg2Var.B;
        uf2VarA.V = tg2Var.C;
        uf2VarA.W = tg2Var.D;
        uf2VarA.Z = tg2Var.E;
        uf2VarA.I = tg2Var.F;
        uf2VarA.Y = tg2Var.G;
        uf2VarA.X = tg2Var.H;
        uf2VarA.l0 = vq3.values()[tg2Var.I];
        uf2VarA.E = tg2Var.J;
        uf2VarA.F = tg2Var.K;
        uf2VarA.g0 = tg2Var.L;
        this.c = uf2VarA;
        uf2VarA.y = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        uf2VarA.Y(bundle2);
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + uf2VarA);
        }
    }

    public final void a() {
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + uf2Var);
        }
        Bundle bundle = uf2Var.y;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        uf2Var.S.S();
        uf2Var.x = 3;
        uf2Var.c0 = false;
        uf2Var.z();
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (kg2.L(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + uf2Var);
        }
        if (uf2Var.e0 != null) {
            Bundle bundle2 = uf2Var.y;
            Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = uf2Var.z;
            if (sparseArray != null) {
                uf2Var.e0.restoreHierarchyState(sparseArray);
                uf2Var.z = null;
            }
            uf2Var.c0 = false;
            uf2Var.S(bundle3);
            if (!uf2Var.c0) {
                p70.h(uf2Var, " did not call through to super.onViewStateRestored()");
                return;
            } else if (uf2Var.e0 != null) {
                uf2Var.n0.b(uq3.ON_CREATE);
            }
        }
        uf2Var.y = null;
        lg2 lg2Var = uf2Var.S;
        ((kg2) lg2Var).H = false;
        ((kg2) lg2Var).I = false;
        ((kg2) lg2Var).O.g = false;
        lg2Var.u(4);
        this.a.B(uf2Var, false);
    }

    public final void b() {
        View view;
        View view2;
        uf2 uf2Var = this.c;
        uf2 uf2VarE = kg2.E(uf2Var.d0);
        uf2 uf2Var2 = uf2Var.T;
        if (uf2VarE != null && uf2VarE != uf2Var2) {
            int i = uf2Var.V;
            vg2 vg2Var = wg2.a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(uf2Var);
            sb.append(" within the view of parent fragment ");
            sb.append(uf2VarE);
            sb.append(" via container with ID ");
            wg2.b(new z68(uf2Var, dr0.l(sb, i, " without using parent's childFragmentManager")));
            wg2.a(uf2Var).getClass();
        }
        ArrayList arrayList = (ArrayList) this.b.x;
        ViewGroup viewGroup = uf2Var.d0;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(uf2Var);
            for (int i2 = iIndexOf - 1; i2 >= 0; i2--) {
                uf2 uf2Var3 = (uf2) arrayList.get(i2);
                if (uf2Var3.d0 == viewGroup && (view2 = uf2Var3.e0) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                uf2 uf2Var4 = (uf2) arrayList.get(iIndexOf);
                if (uf2Var4.d0 == viewGroup && (view = uf2Var4.e0) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        uf2Var.d0.addView(uf2Var.e0, iIndexOfChild);
    }

    public final void c() {
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "moveto ATTACHED: " + uf2Var);
        }
        uf2 uf2Var2 = uf2Var.D;
        ug2 ug2Var = null;
        fk6 fk6Var = this.b;
        if (uf2Var2 != null) {
            ug2 ug2Var2 = (ug2) ((HashMap) fk6Var.y).get(uf2Var2.B);
            if (ug2Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(uf2Var);
                uf2 uf2Var3 = uf2Var.D;
                sb.append(" declared target fragment ");
                sb.append(uf2Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            uf2Var.E = uf2Var.D.B;
            uf2Var.D = null;
            ug2Var = ug2Var2;
        } else {
            String str = uf2Var.E;
            if (str != null && (ug2Var = (ug2) ((HashMap) fk6Var.y).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(uf2Var);
                sb2.append(" declared target fragment ");
                a66.m(bv0.j(sb2, uf2Var.E, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (ug2Var != null) {
            ug2Var.k();
        }
        kg2 kg2Var = uf2Var.Q;
        uf2Var.R = kg2Var.w;
        uf2Var.T = kg2Var.y;
        d74 d74Var = this.a;
        d74Var.H(uf2Var, false);
        ArrayList arrayList = uf2Var.q0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((qf2) it.next()).a();
        }
        arrayList.clear();
        uf2Var.S.b(uf2Var.R, uf2Var.l(), uf2Var);
        uf2Var.x = 0;
        uf2Var.c0 = false;
        uf2Var.B(uf2Var.R.I);
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it2 = uf2Var.Q.p.iterator();
        while (it2.hasNext()) {
            ((pg2) it2.next()).b();
        }
        lg2 lg2Var = uf2Var.S;
        ((kg2) lg2Var).H = false;
        ((kg2) lg2Var).I = false;
        ((kg2) lg2Var).O.g = false;
        lg2Var.u(0);
        d74Var.C(uf2Var, false);
    }

    public final int d() {
        uf2 uf2Var = this.c;
        if (uf2Var.Q == null) {
            return uf2Var.x;
        }
        int iMin = this.e;
        int iOrdinal = uf2Var.l0.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (uf2Var.K) {
            boolean z = uf2Var.L;
            int i2 = this.e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = uf2Var.e0;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, uf2Var.x) : Math.min(iMin, 1);
            }
        }
        if (uf2Var.M && uf2Var.d0 == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!uf2Var.H) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = uf2Var.d0;
        if (viewGroup != null) {
            ib1 ib1VarI = ib1.i(viewGroup, uf2Var.s());
            ut6 ut6VarF = ib1VarI.f(uf2Var);
            int i3 = ut6VarF != null ? ut6VarF.b : 0;
            ut6 ut6VarG = ib1VarI.g(uf2Var);
            i = ut6VarG != null ? ut6VarG.b : 0;
            int i4 = i3 == 0 ? -1 : vt6.a[bv0.y(i3)];
            if (i4 != -1 && i4 != 1) {
                i = i3;
            }
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (uf2Var.I) {
            iMin = uf2Var.y() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (uf2Var.f0 && uf2Var.x < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (uf2Var.J) {
            iMin = Math.max(iMin, 3);
        }
        if (kg2.L(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + uf2Var);
        }
        return iMin;
    }

    public final void e() {
        Bundle bundle;
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "moveto CREATED: " + uf2Var);
        }
        Bundle bundle2 = uf2Var.y;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (uf2Var.j0) {
            uf2Var.x = 1;
            Bundle bundle4 = uf2Var.y;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            uf2Var.S.Y(bundle);
            lg2 lg2Var = uf2Var.S;
            ((kg2) lg2Var).H = false;
            ((kg2) lg2Var).I = false;
            ((kg2) lg2Var).O.g = false;
            lg2Var.u(1);
            return;
        }
        d74 d74Var = this.a;
        d74Var.I(uf2Var, false);
        uf2Var.S.S();
        uf2Var.x = 1;
        uf2Var.c0 = false;
        uf2Var.m0.a(new lw5(3, uf2Var));
        uf2Var.C(bundle3);
        uf2Var.j0 = true;
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onCreate()");
        } else {
            uf2Var.m0.d(uq3.ON_CREATE);
            d74Var.D(uf2Var, false);
        }
    }

    public final void f() {
        String resourceName;
        uf2 uf2Var = this.c;
        if (uf2Var.K) {
            return;
        }
        if (kg2.L(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + uf2Var);
        }
        Bundle bundle = uf2Var.y;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterJ = uf2Var.J(bundle2);
        ViewGroup viewGroup2 = uf2Var.d0;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = uf2Var.V;
            if (i != 0) {
                if (i == -1) {
                    a2.k(uf2Var, " for a container view with no id", "Cannot create fragment ");
                    return;
                }
                viewGroup = (ViewGroup) uf2Var.Q.x.t(i);
                if (viewGroup == null) {
                    if (!uf2Var.N && !uf2Var.M) {
                        try {
                            resourceName = uf2Var.V().getResources().getResourceName(uf2Var.V);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(uf2Var.V) + " (" + resourceName + ") for fragment " + uf2Var);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    vg2 vg2Var = wg2.a;
                    wg2.b(new y68(uf2Var, viewGroup));
                    wg2.a(uf2Var).getClass();
                }
            }
        }
        uf2Var.d0 = viewGroup;
        uf2Var.T(layoutInflaterJ, viewGroup, bundle2);
        if (uf2Var.e0 != null) {
            if (kg2.L(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + uf2Var);
            }
            uf2Var.e0.setSaveFromParentEnabled(false);
            uf2Var.e0.setTag(R.id.fragment_container_view_tag, uf2Var);
            if (viewGroup != null) {
                b();
            }
            if (uf2Var.X) {
                uf2Var.e0.setVisibility(8);
            }
            boolean zIsAttachedToWindow = uf2Var.e0.isAttachedToWindow();
            View view = uf2Var.e0;
            if (zIsAttachedToWindow) {
                WeakHashMap weakHashMap = nw7.a;
                view.requestApplyInsets();
            } else {
                view.addOnAttachStateChangeListener(new qd0(2, view));
            }
            Bundle bundle3 = uf2Var.y;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            uf2Var.R(uf2Var.e0);
            uf2Var.S.u(2);
            this.a.N(uf2Var, uf2Var.e0, false);
            int visibility = uf2Var.e0.getVisibility();
            uf2Var.n().n = uf2Var.e0.getAlpha();
            if (uf2Var.d0 != null && visibility == 0) {
                View viewFindFocus = uf2Var.e0.findFocus();
                if (viewFindFocus != null) {
                    uf2Var.n().o = viewFindFocus;
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + uf2Var);
                    }
                }
                uf2Var.e0.setAlpha(0.0f);
            }
        }
        uf2Var.x = 2;
    }

    public final void g() {
        uf2 uf2VarX;
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "movefrom CREATED: " + uf2Var);
        }
        boolean zIsChangingConfigurations = true;
        boolean z = uf2Var.I && !uf2Var.y();
        fk6 fk6Var = this.b;
        if (z) {
            fk6Var.T(uf2Var.B, null);
        }
        if (!z) {
            og2 og2Var = (og2) fk6Var.A;
            if (!((og2Var.b.containsKey(uf2Var.B) && og2Var.e) ? og2Var.f : true)) {
                String str = uf2Var.E;
                if (str != null && (uf2VarX = fk6Var.x(str)) != null && uf2VarX.Z) {
                    uf2Var.D = uf2VarX;
                }
                uf2Var.x = 0;
                return;
            }
        }
        wf2 wf2Var = uf2Var.R;
        if (wf2Var != null) {
            zIsChangingConfigurations = ((og2) fk6Var.A).f;
        } else {
            xf2 xf2Var = wf2Var.I;
            if (xf2Var != null) {
                zIsChangingConfigurations = true ^ xf2Var.isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            ((og2) fk6Var.A).c(uf2Var, false);
        }
        uf2Var.S.l();
        uf2Var.m0.d(uq3.ON_DESTROY);
        uf2Var.x = 0;
        uf2Var.c0 = false;
        uf2Var.j0 = false;
        uf2Var.G();
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.E(uf2Var, false);
        for (ug2 ug2Var : fk6Var.A()) {
            if (ug2Var != null) {
                uf2 uf2Var2 = ug2Var.c;
                if (uf2Var.B.equals(uf2Var2.E)) {
                    uf2Var2.D = uf2Var;
                    uf2Var2.E = null;
                }
            }
        }
        String str2 = uf2Var.E;
        if (str2 != null) {
            uf2Var.D = fk6Var.x(str2);
        }
        fk6Var.K(this);
    }

    public final void h() {
        View view;
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + uf2Var);
        }
        ViewGroup viewGroup = uf2Var.d0;
        if (viewGroup != null && (view = uf2Var.e0) != null) {
            viewGroup.removeView(view);
        }
        uf2Var.S.u(1);
        if (uf2Var.e0 != null) {
            kh2 kh2Var = uf2Var.n0;
            kh2Var.c();
            if (kh2Var.A.d.compareTo(vq3.z) >= 0) {
                uf2Var.n0.b(uq3.ON_DESTROY);
            }
        }
        uf2Var.x = 1;
        uf2Var.c0 = false;
        uf2Var.H();
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onDestroyView()");
            return;
        }
        yx7 yx7VarE = uf2Var.e();
        yx7VarE.getClass();
        bx0 bx0Var = bx0.b;
        bx0Var.getClass();
        fk6 fk6Var = new fk6(yx7VarE, uu3.d, bx0Var);
        nh3 nh3VarB = iz5.a.b(uu3.class);
        String strE = nh3VarB.e();
        if (strE == null) {
            p70.s("Local and anonymous classes can not be ViewModels");
            return;
        }
        rt6 rt6Var = ((uu3) fk6Var.E(nh3VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strE))).b;
        int iD = rt6Var.d();
        for (int i = 0; i < iD; i++) {
            ((tu3) rt6Var.e(i)).j();
        }
        uf2Var.O = false;
        this.a.O(uf2Var, false);
        uf2Var.d0 = null;
        uf2Var.e0 = null;
        uf2Var.n0 = null;
        uf2Var.o0.i(null);
        uf2Var.L = false;
    }

    public final void i() {
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + uf2Var);
        }
        uf2Var.x = -1;
        uf2Var.c0 = false;
        uf2Var.I();
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onDetach()");
            return;
        }
        lg2 lg2Var = uf2Var.S;
        if (!((kg2) lg2Var).J) {
            lg2Var.l();
            uf2Var.S = new lg2();
        }
        this.a.F(uf2Var, false);
        uf2Var.x = -1;
        uf2Var.R = null;
        uf2Var.T = null;
        uf2Var.Q = null;
        if (!uf2Var.I || uf2Var.y()) {
            og2 og2Var = (og2) this.b.A;
            if (!((og2Var.b.containsKey(uf2Var.B) && og2Var.e) ? og2Var.f : true)) {
                return;
            }
        }
        if (kg2.L(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + uf2Var);
        }
        uf2Var.v();
    }

    public final void j() {
        uf2 uf2Var = this.c;
        if (uf2Var.K && uf2Var.L && !uf2Var.O) {
            if (kg2.L(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + uf2Var);
            }
            Bundle bundle = uf2Var.y;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            uf2Var.T(uf2Var.J(bundle2), null, bundle2);
            View view = uf2Var.e0;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                uf2Var.e0.setTag(R.id.fragment_container_view_tag, uf2Var);
                if (uf2Var.X) {
                    uf2Var.e0.setVisibility(8);
                }
                Bundle bundle3 = uf2Var.y;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                uf2Var.R(uf2Var.e0);
                uf2Var.S.u(2);
                this.a.N(uf2Var, uf2Var.e0, false);
                uf2Var.x = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        fk6 fk6Var = this.b;
        boolean z = this.d;
        uf2 uf2Var = this.c;
        if (z) {
            if (kg2.L(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + uf2Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                int i = uf2Var.x;
                int i2 = 3;
                if (iD == i) {
                    if (!z2 && i == -1 && uf2Var.I && !uf2Var.y()) {
                        if (kg2.L(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + uf2Var);
                        }
                        ((og2) fk6Var.A).c(uf2Var, true);
                        fk6Var.K(this);
                        if (kg2.L(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + uf2Var);
                        }
                        uf2Var.v();
                    }
                    if (uf2Var.i0) {
                        if (uf2Var.e0 != null && (viewGroup = uf2Var.d0) != null) {
                            ib1 ib1VarI = ib1.i(viewGroup, uf2Var.s());
                            if (uf2Var.X) {
                                if (kg2.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + uf2Var);
                                }
                                ib1VarI.d(3, 1, this);
                            } else {
                                if (kg2.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + uf2Var);
                                }
                                ib1VarI.d(2, 1, this);
                            }
                        }
                        kg2 kg2Var = uf2Var.Q;
                        if (kg2Var != null && uf2Var.H && kg2.M(uf2Var)) {
                            kg2Var.G = true;
                        }
                        uf2Var.i0 = false;
                        uf2Var.S.o();
                    }
                    this.d = false;
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            uf2Var.x = 1;
                            break;
                        case 2:
                            uf2Var.L = false;
                            uf2Var.x = 2;
                            break;
                        case 3:
                            if (kg2.L(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + uf2Var);
                            }
                            if (uf2Var.e0 != null && uf2Var.z == null) {
                                o();
                            }
                            if (uf2Var.e0 != null && (viewGroup2 = uf2Var.d0) != null) {
                                ib1 ib1VarI2 = ib1.i(viewGroup2, uf2Var.s());
                                if (kg2.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + uf2Var);
                                }
                                ib1VarI2.d(1, 3, this);
                            }
                            uf2Var.x = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            uf2Var.x = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (uf2Var.e0 != null && (viewGroup3 = uf2Var.d0) != null) {
                                ib1 ib1VarI3 = ib1.i(viewGroup3, uf2Var.s());
                                int visibility = uf2Var.e0.getVisibility();
                                if (visibility == 0) {
                                    i2 = 2;
                                } else if (visibility == 4) {
                                    i2 = 4;
                                } else if (visibility != 8) {
                                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                                }
                                if (kg2.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + uf2Var);
                                }
                                ib1VarI3.d(i2, 2, this);
                            }
                            uf2Var.x = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            uf2Var.x = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void l() {
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "movefrom RESUMED: " + uf2Var);
        }
        uf2Var.S.u(5);
        if (uf2Var.e0 != null) {
            uf2Var.n0.b(uq3.ON_PAUSE);
        }
        uf2Var.m0.d(uq3.ON_PAUSE);
        uf2Var.x = 6;
        uf2Var.c0 = false;
        uf2Var.K();
        if (uf2Var.c0) {
            this.a.G(uf2Var, false);
        } else {
            p70.h(uf2Var, " did not call through to super.onPause()");
        }
    }

    public final void m(ClassLoader classLoader) {
        uf2 uf2Var = this.c;
        Bundle bundle = uf2Var.y;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (uf2Var.y.getBundle("savedInstanceState") == null) {
            uf2Var.y.putBundle("savedInstanceState", new Bundle());
        }
        try {
            uf2Var.z = uf2Var.y.getSparseParcelableArray("viewState");
            uf2Var.A = uf2Var.y.getBundle("viewRegistryState");
            tg2 tg2Var = (tg2) uf2Var.y.getParcelable("state");
            if (tg2Var != null) {
                uf2Var.E = tg2Var.J;
                uf2Var.F = tg2Var.K;
                uf2Var.g0 = tg2Var.L;
            }
            if (uf2Var.g0) {
                return;
            }
            uf2Var.f0 = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + uf2Var, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 */
    public final void n() {
        boolean zRequestFocus;
        String str;
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "moveto RESUMED: " + uf2Var);
        }
        sf2 sf2Var = uf2Var.h0;
        View view = sf2Var == null ? null : sf2Var.o;
        if (view != null) {
            if (view == uf2Var.e0) {
                zRequestFocus = view.requestFocus();
                if (kg2.L(2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(view);
                    sb.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(uf2Var);
                    sb.append(" resulting in focused view ");
                    sb.append(uf2Var.e0.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == uf2Var.e0) {
                            zRequestFocus = view.requestFocus();
                            if (kg2.L(2)) {
                                StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                                sb2.append(view);
                                sb2.append(" ");
                                if (zRequestFocus) {
                                    str = "succeeded";
                                } else {
                                    str = "failed";
                                }
                                sb2.append(str);
                                sb2.append(" on Fragment ");
                                sb2.append(uf2Var);
                                sb2.append(" resulting in focused view ");
                                sb2.append(uf2Var.e0.findFocus());
                                Log.v("FragmentManager", sb2.toString());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        uf2Var.n().o = null;
        uf2Var.S.S();
        uf2Var.S.z(true);
        uf2Var.x = 7;
        uf2Var.c0 = false;
        uf2Var.N();
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onResume()");
            return;
        }
        ir3 ir3Var = uf2Var.m0;
        uq3 uq3Var = uq3.ON_RESUME;
        ir3Var.d(uq3Var);
        if (uf2Var.e0 != null) {
            uf2Var.n0.A.d(uq3Var);
        }
        lg2 lg2Var = uf2Var.S;
        ((kg2) lg2Var).H = false;
        ((kg2) lg2Var).I = false;
        ((kg2) lg2Var).O.g = false;
        lg2Var.u(7);
        this.a.J(uf2Var, false);
        this.b.T(uf2Var.B, null);
        uf2Var.y = null;
        uf2Var.z = null;
        uf2Var.A = null;
    }

    public final void o() {
        uf2 uf2Var = this.c;
        if (uf2Var.e0 == null) {
            return;
        }
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + uf2Var + " with view " + uf2Var.e0);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        uf2Var.e0.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            uf2Var.z = sparseArray;
        }
        Bundle bundle = new Bundle();
        uf2Var.n0.B.U0(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        uf2Var.A = bundle;
    }

    public final void p() {
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "moveto STARTED: " + uf2Var);
        }
        uf2Var.S.S();
        uf2Var.S.z(true);
        uf2Var.x = 5;
        uf2Var.c0 = false;
        uf2Var.P();
        if (!uf2Var.c0) {
            p70.h(uf2Var, " did not call through to super.onStart()");
            return;
        }
        ir3 ir3Var = uf2Var.m0;
        uq3 uq3Var = uq3.ON_START;
        ir3Var.d(uq3Var);
        if (uf2Var.e0 != null) {
            uf2Var.n0.A.d(uq3Var);
        }
        lg2 lg2Var = uf2Var.S;
        ((kg2) lg2Var).H = false;
        ((kg2) lg2Var).I = false;
        ((kg2) lg2Var).O.g = false;
        lg2Var.u(5);
        this.a.L(uf2Var, false);
    }

    public final void q() {
        boolean zL = kg2.L(3);
        uf2 uf2Var = this.c;
        if (zL) {
            Log.d("FragmentManager", "movefrom STARTED: " + uf2Var);
        }
        lg2 lg2Var = uf2Var.S;
        ((kg2) lg2Var).I = true;
        ((kg2) lg2Var).O.g = true;
        lg2Var.u(4);
        if (uf2Var.e0 != null) {
            uf2Var.n0.b(uq3.ON_STOP);
        }
        uf2Var.m0.d(uq3.ON_STOP);
        uf2Var.x = 4;
        uf2Var.c0 = false;
        uf2Var.Q();
        if (uf2Var.c0) {
            this.a.M(uf2Var, false);
        } else {
            p70.h(uf2Var, " did not call through to super.onStop()");
        }
    }

    public ug2(d74 d74Var, fk6 fk6Var, uf2 uf2Var) {
        this.a = d74Var;
        this.b = fk6Var;
        this.c = uf2Var;
    }

    public ug2(d74 d74Var, fk6 fk6Var, uf2 uf2Var, Bundle bundle) {
        this.a = d74Var;
        this.b = fk6Var;
        this.c = uf2Var;
        uf2Var.z = null;
        uf2Var.A = null;
        uf2Var.P = 0;
        uf2Var.L = false;
        uf2Var.H = false;
        uf2 uf2Var2 = uf2Var.D;
        uf2Var.E = uf2Var2 != null ? uf2Var2.B : null;
        uf2Var.D = null;
        uf2Var.y = bundle;
        uf2Var.C = bundle.getBundle("arguments");
    }
}
