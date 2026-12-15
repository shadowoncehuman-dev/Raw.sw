package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ve6 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ Activity x;
    public final /* synthetic */ ScreenDummyLayoutHelper y;

    public ve6(Activity activity, ScreenDummyLayoutHelper screenDummyLayoutHelper) {
        this.x = activity;
        this.y = screenDummyLayoutHelper;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        if (activity == this.x) {
            ScreenDummyLayoutHelper screenDummyLayoutHelper = this.y;
            Application application = activity.getApplication();
            application.getClass();
            ue6 ue6Var = ScreenDummyLayoutHelper.G;
            synchronized (screenDummyLayoutHelper) {
                screenDummyLayoutHelper.x = null;
                screenDummyLayoutHelper.y = null;
                screenDummyLayoutHelper.z = null;
                screenDummyLayoutHelper.C = ea0.z;
                screenDummyLayoutHelper.F = false;
                ve6 ve6Var = screenDummyLayoutHelper.E;
                if (ve6Var != null) {
                    application.unregisterActivityLifecycleCallbacks(ve6Var);
                    screenDummyLayoutHelper.E = null;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
