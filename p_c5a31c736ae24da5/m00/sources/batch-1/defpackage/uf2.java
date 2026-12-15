package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.testranker.android.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class uf2 implements ComponentCallbacks, View.OnCreateContextMenuListener, gr3, zx7, ar2, fd6 {
    public static final Object s0 = new Object();
    public Bundle A;
    public Bundle C;
    public uf2 D;
    public int F;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public kg2 Q;
    public wf2 R;
    public uf2 T;
    public int U;
    public int V;
    public String W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public boolean c0;
    public ViewGroup d0;
    public View e0;
    public boolean f0;
    public sf2 h0;
    public boolean i0;
    public boolean j0;
    public String k0;
    public vq3 l0;
    public ir3 m0;
    public kh2 n0;
    public final gi4 o0;
    public ba5 p0;
    public final ArrayList q0;
    public final qf2 r0;
    public Bundle y;
    public SparseArray z;
    public int x = -1;
    public String B = UUID.randomUUID().toString();
    public String E = null;
    public Boolean G = null;
    public lg2 S = new lg2();
    public final boolean b0 = true;
    public boolean g0 = true;

    public uf2() {
        new pf2(0, this);
        this.l0 = vq3.B;
        this.o0 = new gi4();
        new AtomicInteger();
        this.q0 = new ArrayList();
        this.r0 = new qf2(this);
        u();
    }

    public void A(int i, int i2, Intent intent) {
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void B(Context context) {
        this.c0 = true;
        wf2 wf2Var = this.R;
        if ((wf2Var == null ? null : wf2Var.H) != null) {
            this.c0 = true;
        }
    }

    public void C(Bundle bundle) {
        Bundle bundle2;
        this.c0 = true;
        Bundle bundle3 = this.y;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.S.Y(bundle2);
            lg2 lg2Var = this.S;
            ((kg2) lg2Var).H = false;
            ((kg2) lg2Var).I = false;
            ((kg2) lg2Var).O.g = false;
            lg2Var.u(1);
        }
        lg2 lg2Var2 = this.S;
        if (((kg2) lg2Var2).v >= 1) {
            return;
        }
        ((kg2) lg2Var2).H = false;
        ((kg2) lg2Var2).I = false;
        ((kg2) lg2Var2).O.g = false;
        lg2Var2.u(1);
    }

    public Animator D(boolean z) {
        return null;
    }

    public View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void G() {
        this.c0 = true;
    }

    public void H() {
        this.c0 = true;
    }

    public void I() {
        this.c0 = true;
    }

    public LayoutInflater J(Bundle bundle) {
        wf2 wf2Var = this.R;
        if (wf2Var == null) {
            a66.m("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        xf2 xf2Var = wf2Var.L;
        LayoutInflater layoutInflaterCloneInContext = xf2Var.getLayoutInflater().cloneInContext(xf2Var);
        layoutInflaterCloneInContext.setFactory2(((kg2) this.S).f);
        return layoutInflaterCloneInContext;
    }

    public void K() {
        this.c0 = true;
    }

    public void N() {
        this.c0 = true;
    }

    public void P() {
        this.c0 = true;
    }

    public void Q() {
        this.c0 = true;
    }

    public void S(Bundle bundle) {
        this.c0 = true;
    }

    public void T(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.S.S();
        this.O = true;
        this.n0 = new kh2(this, e(), new lt1(8, this));
        View viewF = F(layoutInflater, viewGroup);
        this.e0 = viewF;
        kh2 kh2Var = this.n0;
        if (viewF == null) {
            if (kh2Var.A == null) {
                this.n0 = null;
                return;
            } else {
                a66.m("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        kh2Var.c();
        if (kg2.L(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.e0 + " for Fragment " + this);
        }
        View view = this.e0;
        kh2 kh2Var2 = this.n0;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, kh2Var2);
        View view2 = this.e0;
        kh2 kh2Var3 = this.n0;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, kh2Var3);
        View view3 = this.e0;
        kh2 kh2Var4 = this.n0;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, kh2Var4);
        this.o0.i(this.n0);
    }

    public final xf2 U() {
        xf2 xf2VarO = o();
        if (xf2VarO != null) {
            return xf2VarO;
        }
        c82.i(this, " not attached to an activity.", "Fragment ");
        return null;
    }

    public final Context V() {
        Context contextQ = q();
        if (contextQ != null) {
            return contextQ;
        }
        c82.i(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final View W() {
        View view = this.e0;
        if (view != null) {
            return view;
        }
        c82.i(this, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        return null;
    }

    public final void X(int i, int i2, int i3, int i4) {
        if (this.h0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        n().b = i;
        n().c = i2;
        n().d = i3;
        n().e = i4;
    }

    public final void Y(Bundle bundle) {
        kg2 kg2Var = this.Q;
        if (kg2Var != null) {
            if (kg2Var == null ? false : kg2Var.Q()) {
                a66.m("Fragment already added and state has been saved");
                return;
            }
        }
        this.C = bundle;
    }

    public final void Z() {
        if (this.h0 == null || !n().p) {
            return;
        }
        if (this.R == null) {
            n().p = false;
        } else if (Looper.myLooper() != this.R.J.getLooper()) {
            this.R.J.postAtFrontOfQueue(new pf2(1, this));
        } else {
            k(true);
        }
    }

    @Override // defpackage.ar2
    public final ei4 d() {
        Application application;
        Context applicationContext = V().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && kg2.L(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + V().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        ei4 ei4Var = new ei4(0);
        LinkedHashMap linkedHashMap = ei4Var.a;
        if (application != null) {
            linkedHashMap.put(vx7.d, application);
        }
        linkedHashMap.put(hm5.b, this);
        linkedHashMap.put(hm5.c, this);
        Bundle bundle = this.C;
        if (bundle != null) {
            linkedHashMap.put(hm5.d, bundle);
        }
        return ei4Var;
    }

    @Override // defpackage.zx7
    public final yx7 e() {
        if (this.Q == null) {
            a66.m("Can't access ViewModels from detached fragment");
            return null;
        }
        if (r() == 1) {
            a66.m("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.Q.O.d;
        yx7 yx7Var = (yx7) map.get(this.B);
        if (yx7Var != null) {
            return yx7Var;
        }
        yx7 yx7Var2 = new yx7();
        map.put(this.B, yx7Var2);
        return yx7Var2;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public Activity g() {
        return o();
    }

    @Override // defpackage.fd6
    public final d74 h() {
        return (d74) this.p0.y;
    }

    @Override // defpackage.gr3
    public final ir3 j() {
        return this.m0;
    }

    public final void k(boolean z) {
        ViewGroup viewGroup;
        kg2 kg2Var;
        sf2 sf2Var = this.h0;
        if (sf2Var != null) {
            sf2Var.p = false;
        }
        if (this.e0 == null || (viewGroup = this.d0) == null || (kg2Var = this.Q) == null) {
            return;
        }
        ib1 ib1VarI = ib1.i(viewGroup, kg2Var);
        ib1VarI.k();
        if (z) {
            this.R.J.post(new c7(16, ib1VarI));
        } else {
            ib1VarI.e();
        }
    }

    public ek8 l() {
        return new rf2(this);
    }

    public void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.U));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.V));
        printWriter.print(" mTag=");
        printWriter.println(this.W);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.x);
        printWriter.print(" mWho=");
        printWriter.print(this.B);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.P);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.H);
        printWriter.print(" mRemoving=");
        printWriter.print(this.I);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.K);
        printWriter.print(" mInLayout=");
        printWriter.println(this.L);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.X);
        printWriter.print(" mDetached=");
        printWriter.print(this.Y);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.b0);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.a0);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.Z);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.g0);
        if (this.Q != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.Q);
        }
        if (this.R != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.R);
        }
        if (this.T != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.T);
        }
        if (this.C != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.C);
        }
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.y);
        }
        if (this.z != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.z);
        }
        if (this.A != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.A);
        }
        uf2 uf2VarX = this.D;
        if (uf2VarX == null) {
            kg2 kg2Var = this.Q;
            uf2VarX = (kg2Var == null || (str2 = this.E) == null) ? null : kg2Var.c.x(str2);
        }
        if (uf2VarX != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(uf2VarX);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.F);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        sf2 sf2Var = this.h0;
        printWriter.println(sf2Var == null ? false : sf2Var.a);
        sf2 sf2Var2 = this.h0;
        if ((sf2Var2 == null ? 0 : sf2Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            sf2 sf2Var3 = this.h0;
            printWriter.println(sf2Var3 == null ? 0 : sf2Var3.b);
        }
        sf2 sf2Var4 = this.h0;
        if ((sf2Var4 == null ? 0 : sf2Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            sf2 sf2Var5 = this.h0;
            printWriter.println(sf2Var5 == null ? 0 : sf2Var5.c);
        }
        sf2 sf2Var6 = this.h0;
        if ((sf2Var6 == null ? 0 : sf2Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            sf2 sf2Var7 = this.h0;
            printWriter.println(sf2Var7 == null ? 0 : sf2Var7.d);
        }
        sf2 sf2Var8 = this.h0;
        if ((sf2Var8 == null ? 0 : sf2Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            sf2 sf2Var9 = this.h0;
            printWriter.println(sf2Var9 != null ? sf2Var9.e : 0);
        }
        if (this.d0 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.d0);
        }
        if (this.e0 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.e0);
        }
        if (q() != null) {
            new d74(this, e()).P(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.S + ":");
        this.S.v(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final sf2 n() {
        if (this.h0 == null) {
            sf2 sf2Var = new sf2();
            sf2Var.g = null;
            Object obj = s0;
            sf2Var.h = obj;
            sf2Var.i = null;
            sf2Var.j = obj;
            sf2Var.k = obj;
            sf2Var.n = 1.0f;
            sf2Var.o = null;
            this.h0 = sf2Var;
        }
        return this.h0;
    }

    public final xf2 o() {
        wf2 wf2Var = this.R;
        if (wf2Var == null) {
            return null;
        }
        return wf2Var.H;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.c0 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        U().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.c0 = true;
    }

    public final kg2 p() {
        if (this.R != null) {
            return this.S;
        }
        c82.i(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    public final Context q() {
        wf2 wf2Var = this.R;
        if (wf2Var == null) {
            return null;
        }
        return wf2Var.I;
    }

    public final int r() {
        vq3 vq3Var = this.l0;
        return (vq3Var == vq3.y || this.T == null) ? vq3Var.ordinal() : Math.min(vq3Var.ordinal(), this.T.r());
    }

    public final kg2 s() {
        kg2 kg2Var = this.Q;
        if (kg2Var != null) {
            return kg2Var;
        }
        c82.i(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.R == null) {
            c82.i(this, " not attached to Activity", "Fragment ");
            return;
        }
        kg2 kg2VarS = s();
        if (kg2VarS.C != null) {
            String str = this.B;
            gg2 gg2Var = new gg2();
            gg2Var.x = str;
            gg2Var.y = i;
            kg2VarS.F.addLast(gg2Var);
            kg2VarS.C.a(intent);
            return;
        }
        wf2 wf2Var = kg2VarS.w;
        wf2Var.getClass();
        intent.getClass();
        if (i == -1) {
            wf2Var.I.startActivity(intent, null);
        } else {
            a66.m("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public final String t(int i) {
        return V().getResources().getString(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.B);
        if (this.U != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.U));
        }
        if (this.W != null) {
            sb.append(" tag=");
            sb.append(this.W);
        }
        sb.append(")");
        return sb.toString();
    }

    public final void u() {
        this.m0 = new ir3(this);
        this.p0 = new ba5(new jj2(this, new gf4(8, this)));
        ArrayList arrayList = this.q0;
        qf2 qf2Var = this.r0;
        if (arrayList.contains(qf2Var)) {
            return;
        }
        if (this.x >= 0) {
            qf2Var.a();
        } else {
            arrayList.add(qf2Var);
        }
    }

    public final void v() {
        u();
        this.k0 = this.B;
        this.B = UUID.randomUUID().toString();
        this.H = false;
        this.I = false;
        this.K = false;
        this.L = false;
        this.N = false;
        this.P = 0;
        this.Q = null;
        this.S = new lg2();
        this.R = null;
        this.U = 0;
        this.V = 0;
        this.W = null;
        this.X = false;
        this.Y = false;
    }

    public final boolean w() {
        return this.R != null && this.H;
    }

    public final boolean x() {
        if (this.X) {
            return true;
        }
        kg2 kg2Var = this.Q;
        if (kg2Var != null) {
            uf2 uf2Var = this.T;
            kg2Var.getClass();
            if (uf2Var == null ? false : uf2Var.x()) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        return this.P > 0;
    }

    public void z() {
        this.c0 = true;
    }

    public void L(boolean z) {
    }

    public void M(Menu menu) {
    }

    public void O(Bundle bundle) {
    }

    public void R(View view) {
    }

    public void E(Menu menu, MenuInflater menuInflater) {
    }
}
