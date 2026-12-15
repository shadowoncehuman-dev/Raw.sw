package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import io.sentry.ILogger;
import io.sentry.android.core.g2;
import io.sentry.android.core.o0;
import io.sentry.r5;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s implements Application.ActivityLifecycleCallbacks {
    public volatile Handler A;
    public final io.sentry.util.a B;
    public WeakReference C;
    public final ConcurrentHashMap D;
    public final boolean E;
    public final c F;
    public final o G;
    public volatile Choreographer H;
    public volatile Field I;
    public long J;
    public long K;
    public final ConcurrentSkipListSet L;
    public final o0 x;
    public final CopyOnWriteArraySet y;
    public final ILogger z;

    /* JADX WARN: Type inference failed for: r4v4, types: [io.sentry.android.core.internal.util.o] */
    public s(Context context, ILogger iLogger, final o0 o0Var) {
        c cVar = new c();
        this.y = new CopyOnWriteArraySet();
        this.B = new io.sentry.util.a();
        this.D = new ConcurrentHashMap();
        this.E = false;
        this.J = 0L;
        this.K = 0L;
        this.L = new ConcurrentSkipListSet();
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        io.sentry.util.c.s(iLogger, "Logger is required");
        this.z = iLogger;
        io.sentry.util.c.s(o0Var, "BuildInfoProvider is required");
        this.x = o0Var;
        this.F = cVar;
        if (context instanceof Application) {
            this.E = true;
            ((Application) context).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new io.sentry.android.core.anr.f(this, 1, iLogger));
            this.G = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.o
                /* JADX WARN: Code duplicated, block: B:31:0x00de */
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                    long j;
                    s sVar = this.a;
                    ConcurrentSkipListSet concurrentSkipListSet = sVar.L;
                    long jNanoTime = System.nanoTime();
                    o0Var.getClass();
                    int i2 = Build.VERSION.SDK_INT;
                    float refreshRate = i2 >= 30 ? ar5.h(window.getContext()).getRefreshRate() : window.getWindowManager().getDefaultDisplay().getRefreshRate();
                    long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
                    long jMax = Math.max(0L, metric - ((long) (1.0E9f / refreshRate)));
                    sVar.x.getClass();
                    long metric2 = i2 >= 26 ? frameMetrics.getMetric(10) : sVar.b();
                    if (metric2 < 0) {
                        metric2 = jNanoTime - metric;
                    }
                    long jMax2 = Math.max(metric2, sVar.K);
                    if (jMax2 == sVar.J) {
                        return;
                    }
                    sVar.J = jMax2;
                    long j2 = jMax2 + metric;
                    sVar.K = j2;
                    boolean z = metric > ((long) (1.0E9f / (refreshRate - 1.0f)));
                    boolean z2 = z && metric > 700000000;
                    if (jMax > 0) {
                        concurrentSkipListSet.headSet(new q(j2 - 300000000000L)).clear();
                        if (concurrentSkipListSet.size() < 3600) {
                            j = jMax2;
                            concurrentSkipListSet.add(new q(j, sVar.K, jMax));
                        } else {
                            j = jMax2;
                        }
                    } else {
                        j = jMax2;
                    }
                    Iterator it = sVar.D.values().iterator();
                    while (it.hasNext()) {
                        long j3 = metric;
                        ((r) it.next()).b(j, sVar.K, j3, jMax, z, z2, refreshRate);
                        metric = j3;
                    }
                }
            };
        }
    }

    public final g2 a(long j, long j2) {
        if (!this.E) {
            return new g2(-1.0d);
        }
        if (j2 <= j) {
            return new g2(-1.0d);
        }
        ConcurrentSkipListSet concurrentSkipListSet = this.L;
        long j3 = 0;
        if (!concurrentSkipListSet.isEmpty()) {
            for (q qVar : concurrentSkipListSet.tailSet(new q(j))) {
                if (qVar.x >= j2) {
                    break;
                }
                long j4 = qVar.y;
                long jMax = Math.max(j4 - qVar.z, j);
                long jMin = Math.min(j4, j2);
                if (jMin > jMax) {
                    j3 = (jMin - jMax) + j3;
                }
            }
        }
        return new g2(j3 / 1.0E9d);
    }

    public final long b() {
        if (this.H == null || this.I == null) {
            return -1L;
        }
        try {
            Long l = (Long) this.I.get(this.H);
            if (l != null) {
                return l.longValue();
            }
            return -1L;
        } catch (IllegalAccessException unused) {
            return -1L;
        }
    }

    public final String c(r rVar) {
        if (!this.E) {
            return null;
        }
        if (this.A == null) {
            io.sentry.util.a aVar = this.B;
            aVar.e();
            try {
                if (this.A == null) {
                    HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
                    handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.p
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public final void uncaughtException(Thread thread, Throwable th) {
                            this.x.z.m(r5.ERROR, "Error during frames measurements.", th);
                        }
                    });
                    handlerThread.start();
                    this.A = new Handler(handlerThread.getLooper());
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
        String strN = io.sentry.config.a.n();
        this.D.put(strN, rVar);
        e();
        return strN;
    }

    public final void d(String str) {
        if (this.E) {
            ConcurrentHashMap concurrentHashMap = this.D;
            if (str != null) {
                concurrentHashMap.remove(str);
            }
            WeakReference weakReference = this.C;
            Window window = weakReference != null ? (Window) weakReference.get() : null;
            if (window == null || !concurrentHashMap.isEmpty()) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new n(this, window, 1));
        }
    }

    public final void e() {
        WeakReference weakReference = this.C;
        Window window = weakReference != null ? (Window) weakReference.get() : null;
        if (window == null || !this.E || this.D.isEmpty() || this.A == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new n(this, window, 0));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Window window = activity.getWindow();
        WeakReference weakReference = this.C;
        if (weakReference == null || weakReference.get() != window) {
            this.C = new WeakReference(window);
            e();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        new Handler(Looper.getMainLooper()).post(new n(this, activity.getWindow(), 1));
        WeakReference weakReference = this.C;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.C = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
