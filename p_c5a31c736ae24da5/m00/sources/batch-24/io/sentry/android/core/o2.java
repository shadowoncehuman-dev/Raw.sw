package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o2 implements Application.ActivityLifecycleCallbacks {
    public final WeakReference x;
    public final /* synthetic */ p2 y;

    public o2(p2 p2Var, WeakReference weakReference) {
        this.y = p2Var;
        this.x = weakReference;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity == this.x.get()) {
            p2 p2Var = this.y;
            k2 k2Var = p2Var.B;
            if (k2Var != null) {
                k2Var.a();
                p2Var.B = null;
            }
            if (p2Var.C != null) {
                Activity activityA = p2.a(p2Var.getContext());
                if (activityA != null) {
                    activityA.getApplication().unregisterActivityLifecycleCallbacks(p2Var.C);
                }
                p2Var.C = null;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        k2 k2Var;
        if (activity != this.x.get() || (k2Var = this.y.B) == null) {
            return;
        }
        k2Var.d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        p2 p2Var;
        k2 k2Var;
        WeakReference weakReference = this.x;
        if (activity != weakReference.get() || (k2Var = (p2Var = this.y).B) == null) {
            return;
        }
        k2Var.c(activity, new m60(p2Var, 29, weakReference));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
