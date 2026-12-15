package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import io.sentry.k5;
import io.sentry.r5;
import io.sentry.w2;
import io.sentry.z6;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FeedbackShakeIntegration implements io.sentry.w1, Closeable, Application.ActivityLifecycleCallbacks, k5 {
    public volatile WeakReference B;
    public final Application x;
    public SentryAndroidOptions z;
    public volatile boolean A = false;
    public final CopyOnWriteArrayList C = new CopyOnWriteArrayList();
    public final io.sentry.a2 D = new io.sentry.a2(17);
    public final k2 y = new k2(w2.x);

    public FeedbackShakeIntegration(Application application) {
        this.x = application;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.z = sentryAndroidOptions;
        sentryAndroidOptions.getFeedbackOptions().i = this;
        if (sentryAndroidOptions.getFeedbackOptions().g) {
            synchronized (this) {
                SentryAndroidOptions sentryAndroidOptions2 = this.z;
                if (!this.A && sentryAndroidOptions2 != null) {
                    this.A = true;
                    k2 k2Var = this.y;
                    synchronized (k2Var) {
                        k2Var.g = false;
                    }
                    try {
                        sentryAndroidOptions2.getExecutorService().submit(new wp5(this, 27, sentryAndroidOptions2));
                    } catch (Throwable th) {
                        sentryAndroidOptions2.getLogger().m(r5.WARNING, "Failed to submit shake detector initialization.", th);
                    }
                    io.sentry.util.c.a("FeedbackShake");
                    this.x.registerActivityLifecycleCallbacks(this);
                    sentryAndroidOptions2.getLogger().t(r5.DEBUG, "FeedbackShakeIntegration installed.", new Object[0]);
                    Activity activityA = t0.y.a();
                    if (activityA != null) {
                        this.B = new WeakReference(activityA);
                        p(activityA);
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (this.A) {
                this.A = false;
                this.x.unregisterActivityLifecycleCallbacks(this);
                this.y.a();
                this.B = null;
            }
        }
        this.C.clear();
    }

    public final boolean e(Activity activity) {
        for (c1 c1Var : this.C) {
            if (c1Var.b.get() != null && c1Var.a.get() == activity) {
                return true;
            }
        }
        return false;
    }

    public final void i(p2 p2Var) {
        boolean z;
        CopyOnWriteArrayList copyOnWriteArrayList = this.C;
        Iterator it = copyOnWriteArrayList.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                c1 c1Var = (c1) it.next();
                Dialog dialog = (Dialog) c1Var.b.get();
                if (dialog == p2Var) {
                    if (copyOnWriteArrayList.remove(c1Var) || z) {
                        z = true;
                    }
                } else if (dialog == null) {
                    copyOnWriteArrayList.remove(c1Var);
                }
            }
        }
        if (z) {
            WeakReference weakReference = this.B;
            Activity activity = weakReference == null ? null : (Activity) weakReference.get();
            if (!this.A || activity == null) {
                return;
            }
            p(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        WeakReference weakReference = this.B;
        if (activity == (weakReference != null ? (Activity) weakReference.get() : null)) {
            this.y.d();
            this.B = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.B = new WeakReference(activity);
        p(activity);
    }

    public final void p(Activity activity) {
        if (this.z == null) {
            return;
        }
        k2 k2Var = this.y;
        k2Var.d();
        if (e(activity)) {
            return;
        }
        k2Var.c(activity, new z6(3, this));
    }

    @Override // io.sentry.k5
    public final boolean w() {
        return this.A;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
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
