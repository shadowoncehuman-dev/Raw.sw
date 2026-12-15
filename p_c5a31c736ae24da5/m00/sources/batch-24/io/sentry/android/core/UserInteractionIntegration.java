package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import io.sentry.ILogger;
import io.sentry.j7;
import io.sentry.l4;
import io.sentry.r5;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UserInteractionIntegration implements io.sentry.w1, Closeable, Application.ActivityLifecycleCallbacks {
    public final Application x;
    public l4 y;
    public final WeakHashMap B = new WeakHashMap();
    public final Object C = new Object();
    public SentryAndroidOptions z;
    public final boolean A = io.sentry.util.h.a(this.z, "androidx.lifecycle.Lifecycle");

    public UserInteractionIntegration(Application application) {
        this.x = application;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.z = sentryAndroidOptions;
        this.y = l4.a;
        boolean z = sentryAndroidOptions.isEnableUserInteractionBreadcrumbs() || this.z.isEnableUserInteractionTracing();
        ILogger logger = this.z.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z));
        if (z) {
            this.x.registerActivityLifecycleCallbacks(this);
            this.z.getLogger().t(r5Var, "UserInteractionIntegration installed.", new Object[0]);
            io.sentry.util.c.a("UserInteraction");
            if (this.A) {
                Activity activityA = t0.y.a();
                if ((activityA instanceof gr3) && ((gr3) activityA).j().d == vq3.B) {
                    e(activityA);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList<Window> arrayList;
        this.x.unregisterActivityLifecycleCallbacks(this);
        synchronized (this.C) {
            arrayList = new ArrayList(this.B.keySet());
        }
        for (Window window : arrayList) {
            if (window != null) {
                i(window);
            }
        }
        synchronized (this.C) {
            this.B.clear();
        }
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    public final void e(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.z;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().t(r5.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.y == null || this.z == null) {
            return;
        }
        synchronized (this.C) {
            try {
                WeakReference weakReference = (WeakReference) this.B.get(window);
                if (weakReference == null || weakReference.get() == null) {
                    Window.Callback callback = window.getCallback();
                    if (callback == null) {
                        callback = new io.sentry.android.core.internal.gestures.b();
                    }
                    io.sentry.android.core.internal.gestures.i iVar = new io.sentry.android.core.internal.gestures.i(callback, activity, new io.sentry.android.core.internal.gestures.h(activity, this.y, this.z), this.z);
                    window.setCallback(iVar);
                    synchronized (this.C) {
                        this.B.put(window, new WeakReference(iVar));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Window window) {
        io.sentry.android.core.internal.gestures.i iVar;
        Window.Callback callback = window.getCallback();
        if (callback instanceof io.sentry.android.core.internal.gestures.i) {
            io.sentry.android.core.internal.gestures.i iVar2 = (io.sentry.android.core.internal.gestures.i) callback;
            iVar2.D = true;
            iVar2.z.d(j7.CANCELLED);
            iVar2.A.a();
            Window.Callback callback2 = iVar2.y;
            if (callback2 instanceof io.sentry.android.core.internal.gestures.b) {
                window.setCallback(null);
            } else {
                window.setCallback(callback2);
            }
            synchronized (this.C) {
                this.B.remove(window);
            }
            return;
        }
        synchronized (this.C) {
            try {
                WeakReference weakReference = (WeakReference) this.B.remove(window);
                iVar = weakReference != null ? (io.sentry.android.core.internal.gestures.i) weakReference.get() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.D = true;
            iVar.z.d(j7.CANCELLED);
            iVar.A.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            i(window);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().t(r5.INFO, "Window was null in stopTracking", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        e(activity);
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
