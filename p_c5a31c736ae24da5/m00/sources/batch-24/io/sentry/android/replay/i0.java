package io.sentry.android.replay;

import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.r5;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i0 implements e, Closeable {
    public final io.sentry.d A;
    public final ScheduledExecutorService B;
    public final AtomicBoolean C;
    public final ArrayList D;
    public final Point E;
    public final WeakHashMap F;
    public final io.sentry.util.a G;
    public final io.sentry.util.a H;
    public final io.sentry.util.a I;
    public volatile f0 J;
    public volatile HandlerThread K;
    public volatile Handler L;
    public final SentryAndroidOptions x;
    public final ReplayIntegration y;
    public final ReplayIntegration z;

    public i0(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration, ReplayIntegration replayIntegration2, io.sentry.d dVar, io.sentry.android.replay.util.h hVar) {
        dVar.getClass();
        hVar.getClass();
        this.x = sentryAndroidOptions;
        this.y = replayIntegration;
        this.z = replayIntegration2;
        this.A = dVar;
        this.B = hVar;
        this.C = new AtomicBoolean(false);
        this.D = new ArrayList();
        this.E = new Point();
        this.F = new WeakHashMap();
        this.G = new io.sentry.util.a();
        this.H = new io.sentry.util.a();
        this.I = new io.sentry.util.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        reset();
        io.sentry.d dVar = this.A;
        f0 f0Var = this.J;
        Handler handler = (Handler) dVar.x;
        if (f0Var != null) {
            handler.removeCallbacks(f0Var);
        }
        io.sentry.util.a aVar = this.I;
        aVar.e();
        try {
            Handler handler2 = this.L;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.K;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            j93.e(aVar, null);
            w();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(aVar, th);
                throw th2;
            }
        }
    }

    @Override // io.sentry.android.replay.e
    public final void e(View view, boolean z) {
        a0 a0Var;
        a0 a0Var2;
        a0 a0Var3;
        view.getClass();
        io.sentry.util.a aVar = this.G;
        aVar.e();
        try {
            if (!z) {
                View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.F.remove(view);
                if (onLayoutChangeListener != null) {
                    view.removeOnLayoutChangeListener(onLayoutChangeListener);
                }
                f0 f0Var = this.J;
                if (f0Var != null && (a0Var2 = f0Var.z) != null) {
                    a0Var2.c(view);
                }
                ml0.p0(this.D, new h0(view, 0));
                WeakReference weakReference = (WeakReference) gl0.K0(this.D);
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && !view.equals(view2)) {
                    f0 f0Var2 = this.J;
                    if (f0Var2 != null && (a0Var = f0Var2.z) != null) {
                        a0Var.a(view2);
                    }
                    i(view2);
                    WeakHashMap weakHashMap = this.F;
                    if (!weakHashMap.containsKey(view2)) {
                        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: io.sentry.android.replay.e0
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                int i9 = i4 - i2;
                                int i10 = i8 - i6;
                                if (i3 - i == i7 - i5 && i9 == i10) {
                                    return;
                                }
                                i0 i0Var = this.x;
                                WeakReference weakReference2 = (WeakReference) gl0.K0(i0Var.D);
                                if (t73.d(view3, weakReference2 != null ? (View) weakReference2.get() : null)) {
                                    view3.getClass();
                                    i0Var.i(view3);
                                }
                            }
                        };
                        weakHashMap.put(view2, onLayoutChangeListener2);
                        view2.addOnLayoutChangeListener(onLayoutChangeListener2);
                    }
                }
            } else {
                if (io.sentry.config.a.r(view) == null) {
                    this.x.getLogger().t(r5.WARNING, "Root view does not have a phone window, skipping.", new Object[0]);
                    j93.e(aVar, null);
                    return;
                }
                this.D.add(new WeakReference(view));
                f0 f0Var3 = this.J;
                if (f0Var3 != null && (a0Var3 = f0Var3.z) != null) {
                    a0Var3.a(view);
                }
                i(view);
                WeakHashMap weakHashMap2 = this.F;
                if (!weakHashMap2.containsKey(view)) {
                    View.OnLayoutChangeListener onLayoutChangeListener3 = new View.OnLayoutChangeListener() { // from class: io.sentry.android.replay.e0
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            int i9 = i4 - i2;
                            int i10 = i8 - i6;
                            if (i3 - i == i7 - i5 && i9 == i10) {
                                return;
                            }
                            i0 i0Var = this.x;
                            WeakReference weakReference2 = (WeakReference) gl0.K0(i0Var.D);
                            if (t73.d(view3, weakReference2 != null ? (View) weakReference2.get() : null)) {
                                view3.getClass();
                                i0Var.i(view3);
                            }
                        }
                    };
                    weakHashMap2.put(view, onLayoutChangeListener3);
                    view.addOnLayoutChangeListener(onLayoutChangeListener3);
                }
            }
            j93.e(aVar, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(aVar, th);
                throw th2;
            }
        }
    }

    public final void i(View view) {
        view.getClass();
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            g0 g0Var = new g0(this, view);
            if (view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
                return;
            }
            try {
                view.getViewTreeObserver().addOnPreDrawListener(g0Var);
                return;
            } catch (IllegalStateException unused) {
                return;
            }
        }
        int width = view.getWidth();
        Point point = this.E;
        if (width == point.x && view.getHeight() == point.y) {
            return;
        }
        point.set(view.getWidth(), view.getHeight());
        this.z.J0(view.getWidth(), view.getHeight());
    }

    public final Handler p() {
        if (this.L == null) {
            io.sentry.util.a aVar = this.I;
            aVar.e();
            try {
                if (this.L == null) {
                    this.K = new HandlerThread("SentryReplayBackgroundProcessing");
                    HandlerThread handlerThread = this.K;
                    if (handlerThread != null) {
                        handlerThread.start();
                    }
                    HandlerThread handlerThread2 = this.K;
                    handlerThread2.getClass();
                    this.L = new Handler(handlerThread2.getLooper());
                }
                j93.e(aVar, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j93.e(aVar, th);
                    throw th2;
                }
            }
        }
        Handler handler = this.L;
        handler.getClass();
        return handler;
    }

    public final void q() {
        f0 f0Var = this.J;
        if (f0Var != null) {
            a0 a0Var = f0Var.z;
            if (a0Var != null) {
                a0Var.z.set(false);
                WeakReference weakReference = a0Var.y;
                a0Var.c(weakReference != null ? (View) weakReference.get() : null);
            }
            f0Var.B.getAndSet(false);
        }
    }

    public final void reset() {
        a0 a0Var;
        this.E.set(0, 0);
        io.sentry.util.a aVar = this.G;
        aVar.e();
        try {
            Iterator it = this.D.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.F.remove(view);
                    if (onLayoutChangeListener != null) {
                        view.removeOnLayoutChangeListener(onLayoutChangeListener);
                    }
                    f0 f0Var = this.J;
                    if (f0Var != null && (a0Var = f0Var.z) != null) {
                        a0Var.c(view);
                    }
                }
            }
            this.D.clear();
            j93.e(aVar, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(aVar, th);
                throw th2;
            }
        }
    }

    public final void w() {
        f0 f0Var = this.J;
        if (f0Var != null) {
            a0 a0Var = f0Var.z;
            if (a0Var != null) {
                a0Var.z.set(false);
                WeakReference weakReference = a0Var.y;
                a0Var.c(weakReference != null ? (View) weakReference.get() : null);
                WeakReference weakReference2 = a0Var.y;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
                a0Var.B.close();
            }
            f0Var.z = null;
            f0Var.B.getAndSet(false);
        }
        io.sentry.util.a aVar = this.H;
        aVar.e();
        try {
            this.J = null;
            j93.e(aVar, null);
            this.C.set(false);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(aVar, th);
                throw th2;
            }
        }
    }
}
