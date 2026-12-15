package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.i;
import io.sentry.android.core.internal.util.k;
import io.sentry.android.core.o0;
import io.sentry.android.core.s0;
import io.sentry.android.core.t0;
import io.sentry.protocol.w;
import io.sentry.w2;
import io.sentry.x3;
import io.sentry.y4;
import io.sentry.z6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements Application.ActivityLifecycleCallbacks {
    public static volatile f W;
    public volatile z6 O;
    public w P;
    public String Q;
    public String R;
    public y4 S;
    public ApplicationStartInfo T;
    public volatile Boolean y;
    public static long V = SystemClock.uptimeMillis();
    public static final io.sentry.util.a X = new io.sentry.util.a();
    public volatile e x = e.UNKNOWN;
    public volatile long z = -1L;
    public io.sentry.android.core.w F = null;
    public i G = null;
    public x3 H = null;
    public boolean I = false;
    public volatile boolean J = true;
    public final AtomicInteger K = new AtomicInteger();
    public final AtomicBoolean L = new AtomicBoolean(false);
    public final AtomicBoolean M = new AtomicBoolean(false);
    public final AtomicBoolean N = new AtomicBoolean(false);
    public final io.sentry.internal.debugmeta.c U = new io.sentry.internal.debugmeta.c(8);
    public final g A = new g();
    public final g B = new g();
    public final g C = new g();
    public final HashMap D = new HashMap();
    public final ArrayList E = new ArrayList();

    public static f c() {
        if (W == null) {
            io.sentry.util.a aVar = X;
            aVar.e();
            try {
                if (W == null) {
                    W = new f();
                }
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return W;
    }

    public final String a() {
        ApplicationStartInfo applicationStartInfo = this.T;
        if (applicationStartInfo == null || Build.VERSION.SDK_INT < 35) {
            return null;
        }
        switch (applicationStartInfo.getReason()) {
            case BinaryTag.BOOLEAN /* 0 */:
                return "alarm";
            case 1:
                return "backup";
            case BinaryTag.INT /* 2 */:
                return "boot_complete";
            case BinaryTag.LONG /* 3 */:
                return "broadcast";
            case BinaryTag.FLOAT /* 4 */:
                return "content_provider";
            case BinaryTag.DOUBLE /* 5 */:
                return "job";
            case BinaryTag.LIST /* 6 */:
                return "launcher";
            case BinaryTag.MAP /* 7 */:
                return "launcher_recents";
            case 8:
                return "other";
            case BinaryTag.BYTE_ARRAY /* 9 */:
                return "push";
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                return "service";
            case 11:
                return "start_activity";
            default:
                return null;
        }
    }

    public final g b(SentryAndroidOptions sentryAndroidOptions) {
        if (this.x != e.UNKNOWN && Boolean.TRUE.equals(this.y)) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                g gVar = this.A;
                if (gVar.d() && gVar.a() <= 60000) {
                    return gVar;
                }
            }
            g gVar2 = this.B;
            if (gVar2.d() && gVar2.a() <= 60000) {
                return gVar2;
            }
        }
        return new g();
    }

    public final void d() {
        this.J = false;
        this.D.clear();
        this.E.clear();
        io.sentry.util.a aVar = (io.sentry.util.a) this.U.y;
        aVar.e();
        aVar.close();
    }

    public final synchronized void e() {
        if (!this.L.getAndSet(true)) {
            f fVarC = c();
            g gVar = fVarC.B;
            gVar.getClass();
            gVar.A = SystemClock.uptimeMillis();
            g gVar2 = fVarC.A;
            gVar2.getClass();
            gVar2.A = SystemClock.uptimeMillis();
        }
    }

    public final void f(Application application) {
        ActivityManager activityManager;
        if (this.I) {
            return;
        }
        this.I = true;
        Boolean bool = null;
        this.y = null;
        application.registerActivityLifecycleCallbacks(W);
        if (Build.VERSION.SDK_INT >= 35 && (activityManager = (ActivityManager) application.getSystemService("activity")) != null) {
            try {
                List listE = aj.e(activityManager);
                if (!listE.isEmpty()) {
                    ApplicationStartInfo applicationStartInfoB = aj.b(listE.get(0));
                    this.T = applicationStartInfoB;
                    if (applicationStartInfoB.getStartupState() == 0) {
                        if (aj.k(applicationStartInfoB) == 1) {
                            this.x = e.COLD;
                        } else {
                            this.x = e.WARM;
                        }
                        switch (aj.a(applicationStartInfoB)) {
                            case BinaryTag.BOOLEAN /* 0 */:
                            case 1:
                            case BinaryTag.INT /* 2 */:
                            case BinaryTag.LONG /* 3 */:
                            case BinaryTag.FLOAT /* 4 */:
                            case BinaryTag.DOUBLE /* 5 */:
                            case BinaryTag.BYTE_ARRAY /* 9 */:
                            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                                bool = Boolean.FALSE;
                                break;
                            case BinaryTag.LIST /* 6 */:
                            case BinaryTag.MAP /* 7 */:
                            case 11:
                                bool = Boolean.TRUE;
                                break;
                        }
                        this.y = bool;
                    }
                }
            } catch (RuntimeException e) {
                Log.w("AppStartMetrics", e);
            }
        }
        if (this.y == null) {
            this.y = Boolean.valueOf(s0.k());
        }
        if ((this.x == e.UNKNOWN || this.O != null) && this.M.compareAndSet(false, true)) {
            Looper.getMainLooper().getQueue().addIdleHandler(new d(this));
        }
    }

    public final void g(long j) {
        g gVar = this.A;
        if (gVar.d()) {
            if (gVar.c()) {
                gVar.A = j;
            }
        } else {
            g gVar2 = this.B;
            if (gVar2.d() && gVar2.c()) {
                gVar2.A = j;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        t0.y.d(activity);
        if (this.K.incrementAndGet() == 1 && !this.L.get()) {
            long jUptimeMillis2 = SystemClock.uptimeMillis() - this.A.z;
            if (!Boolean.TRUE.equals(this.y) || jUptimeMillis2 > 60000) {
                io.sentry.util.a aVar = (io.sentry.util.a) this.U.y;
                aVar.e();
                aVar.close();
                this.x = e.WARM;
                this.J = true;
                g gVar = this.A;
                gVar.x = null;
                gVar.z = 0L;
                gVar.A = 0L;
                gVar.y = 0L;
                gVar.f(jUptimeMillis);
                V = jUptimeMillis;
                this.D.clear();
                g gVar2 = this.C;
                gVar2.x = null;
                gVar2.z = 0L;
                gVar2.A = 0L;
                gVar2.y = 0L;
            } else if (this.x == e.UNKNOWN) {
                if (bundle != null) {
                    this.x = e.WARM;
                } else if (this.z == -1 || jUptimeMillis <= this.z) {
                    this.x = e.COLD;
                } else {
                    this.x = e.WARM;
                }
            }
        }
        this.y = Boolean.TRUE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        t0 t0Var = t0.y;
        WeakReference weakReference = (WeakReference) t0Var.x;
        if (weakReference == null || weakReference.get() == activity) {
            t0Var.x = null;
        }
        int iDecrementAndGet = this.K.decrementAndGet();
        if (iDecrementAndGet < 0) {
            this.K.set(0);
            iDecrementAndGet = 0;
        }
        if (iDecrementAndGet != 0 || activity.isChangingConfigurations()) {
            return;
        }
        this.x = e.WARM;
        this.y = Boolean.TRUE;
        this.J = true;
        this.L.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        t0 t0Var = t0.y;
        WeakReference weakReference = (WeakReference) t0Var.x;
        if (weakReference == null || weakReference.get() == activity) {
            t0Var.x = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        t0.y.d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        t0.y.d(activity);
        if (this.L.get()) {
            return;
        }
        if (activity.getWindow() != null) {
            final int i = 0;
            k.a(activity, new Runnable(this) { // from class: io.sentry.android.core.performance.c
                public final /* synthetic */ f y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    f fVar = this.y;
                    switch (i2) {
                        case BinaryTag.BOOLEAN /* 0 */:
                            fVar.e();
                            break;
                        default:
                            fVar.e();
                            break;
                    }
                }
            }, new o0(w2.x));
        } else {
            final int i2 = 1;
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.performance.c
                public final /* synthetic */ f y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    f fVar = this.y;
                    switch (i3) {
                        case BinaryTag.BOOLEAN /* 0 */:
                            fVar.e();
                            break;
                        default:
                            fVar.e();
                            break;
                    }
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        t0 t0Var = t0.y;
        WeakReference weakReference = (WeakReference) t0Var.x;
        if (weakReference == null || weakReference.get() == activity) {
            t0Var.x = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
