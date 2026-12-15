package defpackage;

import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class un0 extends tn0 implements zx7, ar2, fd6, uw4 {
    public final ba5 A;
    public yx7 B;
    public final rn0 C;
    public final z47 D;
    public final AtomicInteger E;
    public final sn0 F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public final CopyOnWriteArrayList L;
    public boolean M;
    public boolean N;
    public final z47 O;
    public final z47 P;
    public final ep2 y = new ep2();
    public final t58 z;

    public un0() {
        xf2 xf2Var = (xf2) this;
        this.z = new t58(new mn0(xf2Var, 0));
        jj2 jj2Var = new jj2(this, new gf4(8, this));
        ba5 ba5Var = new ba5(jj2Var);
        this.A = ba5Var;
        this.C = new rn0(xf2Var);
        this.D = new z47(new ln0(xf2Var, 1));
        this.E = new AtomicInteger();
        this.F = new sn0(xf2Var);
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = new CopyOnWriteArrayList();
        ir3 ir3Var = this.x;
        if (ir3Var == null) {
            a66.m("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        ir3Var.a(new nn0(0, xf2Var));
        this.x.a(new nn0(1, xf2Var));
        this.x.a(new lw5(1, xf2Var));
        jj2Var.a();
        hm5.K(this);
        ((d74) ba5Var.y).Z("android:support:activity-result", new on0(xf2Var, 0));
        k(new pn0(xf2Var, 0));
        this.O = new z47(new ln0(xf2Var, 2));
        this.P = new z47(new ln0(xf2Var, 3));
    }

    public static void i(xf2 xf2Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!t73.d(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!t73.d(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // defpackage.uw4
    public final tw4 a() {
        return (tw4) this.P.getValue();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.C.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.ar2
    public final ei4 d() {
        ei4 ei4Var = new ei4(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = ei4Var.a;
        if (application != null) {
            linkedHashMap.put(vx7.d, getApplication());
        }
        linkedHashMap.put(hm5.b, this);
        linkedHashMap.put(hm5.c, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(hm5.d, extras);
        }
        return ei4Var;
    }

    @Override // defpackage.zx7
    public final yx7 e() {
        if (getApplication() == null) {
            a66.m("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this.B == null) {
            qn0 qn0Var = (qn0) getLastNonConfigurationInstance();
            if (qn0Var != null) {
                this.B = qn0Var.a;
            }
            if (this.B == null) {
                this.B = new yx7();
            }
        }
        yx7 yx7Var = this.B;
        yx7Var.getClass();
        return yx7Var;
    }

    @Override // defpackage.fd6
    public final d74 h() {
        return (d74) this.A.y;
    }

    @Override // defpackage.gr3
    public final ir3 j() {
        return this.x;
    }

    public final void k(zw4 zw4Var) {
        ep2 ep2Var = this.y;
        ep2Var.getClass();
        un0 un0Var = (un0) ep2Var.y;
        if (un0Var != null) {
            zw4Var.a(un0Var);
        }
        ((CopyOnWriteArraySet) ep2Var.x).add(zw4Var);
    }

    public final wx7 l() {
        return (wx7) this.O.getValue();
    }

    public final void m() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final x7 n(i7 i7Var, t78 t78Var) {
        sn0 sn0Var = this.F;
        sn0Var.getClass();
        String str = "activity_rq#" + this.E.getAndIncrement();
        LinkedHashMap linkedHashMap = sn0Var.c;
        ir3 ir3Var = this.x;
        if (ir3Var.d.compareTo(vq3.A) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            vq3 vq3Var = ir3Var.d;
            sb.append(" is attempting to register while current state is ");
            sb.append(vq3Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        sn0Var.d(str);
        w7 w7Var = (w7) linkedHashMap.get(str);
        if (w7Var == null) {
            w7Var = new w7(ir3Var);
        }
        t7 t7Var = new t7(sn0Var, str, i7Var, t78Var);
        w7Var.a.a(t7Var);
        w7Var.b.add(t7Var);
        linkedHashMap.put(str, w7Var);
        return new x7(sn0Var, str, t78Var, 0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.F.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        a().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.G.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ds0) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.tn0, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.A.T0(bundle);
        ep2 ep2Var = this.y;
        ep2Var.getClass();
        ep2Var.y = this;
        Iterator it = ((CopyOnWriteArraySet) ep2Var.x).iterator();
        while (it.hasNext()) {
            ((zw4) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = c26.y;
        a26.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.z.z).iterator();
        while (it.hasNext()) {
            ((dg2) it.next()).a.k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.z.z).iterator();
            while (it.hasNext()) {
                if (((dg2) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.M = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.M = false;
            Iterator it = this.J.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((ds0) it.next()).accept(new rh4(z));
            }
        } catch (Throwable th) {
            this.M = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.I.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ds0) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.z.z).iterator();
        while (it.hasNext()) {
            ((dg2) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.N = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.N = false;
            Iterator it = this.K.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((ds0) it.next()).accept(new x35(z));
            }
        } catch (Throwable th) {
            this.N = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.z.z).iterator();
        while (it.hasNext()) {
            ((dg2) it.next()).a.t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.F.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        qn0 qn0Var;
        yx7 yx7Var = this.B;
        if (yx7Var == null && (qn0Var = (qn0) getLastNonConfigurationInstance()) != null) {
            yx7Var = qn0Var.a;
        }
        if (yx7Var == null) {
            return null;
        }
        qn0 qn0Var2 = new qn0();
        qn0Var2.a = yx7Var;
        return qn0Var2;
    }

    @Override // defpackage.tn0, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        ir3 ir3Var = this.x;
        if (ir3Var != null) {
            ir3Var.c("setCurrentState");
            ir3Var.e(vq3.z);
        }
        super.onSaveInstanceState(bundle);
        this.A.U0(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ds0) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.L.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (xq7.B()) {
                Trace.beginSection(xq7.V("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            oj2 oj2Var = (oj2) this.D.getValue();
            synchronized (oj2Var.b) {
                try {
                    oj2Var.c = true;
                    Iterator it = oj2Var.d.iterator();
                    while (it.hasNext()) {
                        ((pj2) it.next()).invoke();
                    }
                    oj2Var.d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.C.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.C.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.C.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.J.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ds0) it.next()).accept(new rh4(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.N) {
            return;
        }
        Iterator it = this.K.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ds0) it.next()).accept(new x35(z));
        }
    }
}
