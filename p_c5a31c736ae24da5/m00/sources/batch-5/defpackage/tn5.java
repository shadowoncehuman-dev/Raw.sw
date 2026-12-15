package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class tn5 {
    public final Activity a;
    public ps5 b;
    public final Bundle c;
    public final f21 d;
    public final sr5 e;
    public final so5 f;
    public pt5 g;

    public tn5(Activity activity, so5 so5Var, Bundle bundle) {
        activity.getClass();
        this.a = activity;
        this.c = bundle;
        this.d = new f21(6);
        this.f = so5Var;
    }

    public ps5 a() {
        ps5 ps5Var = new ps5(this.a);
        ps5Var.setIsFabric(true);
        return ps5Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d */
    public final rg1 b() {
        sr5 sr5Var;
        if (ak4.c.enableBridgelessArchitecture()) {
            so5 so5Var = this.f;
            if ((so5Var != null ? ((ReactHostImpl) so5Var).f : null) == null) {
                sr5Var = this.e;
                if (sr5Var != null) {
                    sr5Var.a();
                    return sr5Var.a().f;
                }
            } else if (so5Var != null) {
                return ((ReactHostImpl) so5Var).f;
            }
        } else {
            sr5Var = this.e;
            if (sr5Var != null && sr5Var.c()) {
                sr5Var.a();
                return sr5Var.a().f;
            }
        }
        return null;
    }

    public final void c(String str) {
        Bundle bundle = this.c;
        str.getClass();
        gr5 gr5Var = ak4.c;
        if (!gr5Var.enableBridgelessArchitecture()) {
            if (this.b != null) {
                a66.m("Cannot loadApp while app is already running.");
                return;
            }
            ps5 ps5VarA = a();
            this.b = ps5VarA;
            sr5 sr5Var = this.e;
            if (sr5Var != null) {
                xp5 xp5VarA = sr5Var.a();
                Trace.beginSection(xq7.V("startReactApplication"));
                try {
                    UiThreadUtil.assertOnUiThread();
                    sn2.b(ps5VarA.x == null, "This root view has already been attached to a catalyst instance manager");
                    ps5VarA.x = xp5VarA;
                    ps5VarA.y = str;
                    ps5VarA.z = bundle;
                    g12.a(xp5.r, "ReactInstanceManager.createReactContextInBackground()");
                    UiThreadUtil.assertOnUiThread();
                    if (!xp5VarA.m) {
                        xp5VarA.m = true;
                        xp5VarA.d();
                    }
                    if (gr5Var.enableEagerRootViewAttachment()) {
                        if (!ps5VarA.F) {
                            DisplayMetrics displayMetrics = ps5VarA.getContext().getResources().getDisplayMetrics();
                            ps5VarA.G = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
                            ps5VarA.H = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
                        }
                        ps5VarA.c();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            }
            return;
        }
        so5 so5Var = this.f;
        if (this.g == null && so5Var != null) {
            Activity activity = this.a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
            activity.getClass();
            qt5 qt5Var = new qt5(activity, str, bundle);
            rt5 rt5Var = new rt5(activity, qt5Var);
            rt5Var.setShouldLogContentAppeared(true);
            AtomicReference atomicReference = qt5Var.c;
            while (true) {
                if (!atomicReference.compareAndSet(null, rt5Var)) {
                    if (atomicReference.get() != null) {
                        a66.m("Trying to call ReactSurface.attachView(), but the view is already attached.");
                        break;
                    }
                } else {
                    Context context = rt5Var.getContext();
                    context.getClass();
                    qt5Var.b = context;
                    break;
                }
            }
            reactHostImpl.getClass();
            if (reactHostImpl instanceof ReactHostImpl) {
                AtomicReference atomicReference2 = qt5Var.d;
                while (!atomicReference2.compareAndSet(null, reactHostImpl)) {
                    if (atomicReference2.get() != null) {
                        a66.m("This surface is already attached to a host!");
                        break;
                    }
                }
            } else {
                p70.s("ReactSurfaceImpl.attach can only attach to ReactHostImpl.");
            }
            this.g = qt5Var;
        }
        pt5 pt5Var = this.g;
        if (pt5Var != null) {
            qt5 qt5Var2 = (qt5) pt5Var;
            if (qt5Var2.c.get() == null) {
                o77 o77Var = o77.g;
                ra4.w(new IllegalStateException("Trying to call ReactSurface.start(), but view is not created."));
                return;
            }
            ReactHostImpl reactHostImplA = qt5Var2.a();
            if (reactHostImplA == null) {
                o77 o77Var2 = o77.g;
                ra4.w(new IllegalStateException("Trying to call ReactSurface.start(), but no ReactHost is attached."));
                return;
            }
            String strG = bv0.g("startSurface(surfaceId = ", qt5Var2.a.getSurfaceId(), ")");
            reactHostImplA.n.i(strG, "Schedule");
            reactHostImplA.n.i("attachSurface(surfaceId = " + qt5Var2.a.getSurfaceId() + ")", null);
            synchronized (reactHostImplA.h) {
                reactHostImplA.h.add(qt5Var2);
            }
            Executor executor = reactHostImplA.d;
            ep5 ep5Var = new ep5(reactHostImplA, strG, qt5Var2, 1);
            o77 o77Var3 = o77.g;
            ra4.p(new to5(reactHostImplA, 1), executor).g(new uo5(reactHostImplA, strG, ep5Var, 1), executor);
        }
    }

    public final void d() {
        rg1 rg1VarB = b();
        if (rg1VarB == null) {
            return;
        }
        if (!(rg1VarB instanceof s06)) {
            rg1VarB.i();
            return;
        }
        if (!ak4.c.enableBridgelessArchitecture()) {
            UiThreadUtil.runOnUiThread(new h35(9, this));
            return;
        }
        so5 so5Var = this.f;
        if (so5Var != null) {
            ReactHostImpl reactHostImpl = (ReactHostImpl) so5Var;
            o77 o77Var = o77.g;
            ra4.p(new k60(reactHostImpl, 7, "ReactDelegate.reload()"), reactHostImpl.d);
        }
    }

    public tn5(Activity activity, sr5 sr5Var, Bundle bundle) {
        activity.getClass();
        this.a = activity;
        this.c = bundle;
        this.d = new f21(6);
        this.e = sr5Var;
    }
}
