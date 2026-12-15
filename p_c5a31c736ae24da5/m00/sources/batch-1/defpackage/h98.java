package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h98 implements DialogInterface.OnCancelListener {
    public final nm5 A;
    public final vo2 B;
    public final cr3 x;
    public volatile boolean y;
    public final AtomicReference z;

    public h98(cr3 cr3Var) {
        vo2 vo2Var = vo2.e;
        this.x = cr3Var;
        this.z = new AtomicReference(null);
        this.A = new nm5(Looper.getMainLooper(), 1);
        this.B = vo2Var;
    }

    public static cr3 b(Activity activity) {
        ja8 ja8Var;
        ae8 ae8Var;
        lq7.m(activity, "Activity must not be null");
        if (!(activity instanceof xf2)) {
            WeakHashMap weakHashMap = ja8.y;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (ja8Var = (ja8) weakReference.get()) != null) {
                return ja8Var;
            }
            try {
                ja8 ja8Var2 = (ja8) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (ja8Var2 == null || ja8Var2.isRemoving()) {
                    ja8Var2 = new ja8();
                    activity.getFragmentManager().beginTransaction().add(ja8Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(ja8Var2));
                return ja8Var2;
            } catch (ClassCastException e) {
                c82.m("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        xf2 xf2Var = (xf2) activity;
        WeakHashMap weakHashMap2 = ae8.u0;
        lg2 lg2VarO = xf2Var.o();
        WeakHashMap weakHashMap3 = ae8.u0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(xf2Var);
        if (weakReference2 != null && (ae8Var = (ae8) weakReference2.get()) != null) {
            return ae8Var;
        }
        try {
            ae8 ae8Var2 = (ae8) lg2VarO.D("SLifecycleFragmentImpl");
            if (ae8Var2 == null || ae8Var2.I) {
                ae8Var2 = new ae8();
                ov ovVar = new ov(lg2VarO);
                ovVar.h(0, ae8Var2, "SLifecycleFragmentImpl", 1);
                ovVar.e(true, true);
            }
            weakHashMap3.put(xf2Var, new WeakReference(ae8Var2));
            return ae8Var2;
        } catch (ClassCastException e2) {
            c82.m("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public final Activity a() {
        Activity activityG = this.x.g();
        lq7.l(activityG);
        return activityG;
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            this.z.set(bundle.getBoolean("resolving_error", false) ? new c98(new xp0(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    public void f() {
        this.y = true;
    }

    public void g() {
        this.y = false;
    }

    public abstract void h(xp0 xp0Var, int i);

    public abstract void i();

    public final void j(xp0 xp0Var, int i) {
        c98 c98Var = new c98(xp0Var, i);
        while (true) {
            AtomicReference atomicReference = this.z;
            if (atomicReference.compareAndSet(null, c98Var)) {
                this.A.post(new e98(this, 0, c98Var));
                return;
            } else if (atomicReference.get() != null && atomicReference.get() != null) {
                return;
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        xp0 xp0Var = new xp0(13, null, null);
        AtomicReference atomicReference = this.z;
        c98 c98Var = (c98) atomicReference.get();
        int i = c98Var == null ? -1 : c98Var.a;
        atomicReference.set(null);
        h(xp0Var, i);
    }

    public void d() {
    }

    public void e() {
    }
}
