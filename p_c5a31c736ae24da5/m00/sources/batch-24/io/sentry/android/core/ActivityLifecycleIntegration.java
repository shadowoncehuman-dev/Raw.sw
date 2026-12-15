package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.ILogger;
import io.sentry.f7;
import io.sentry.g4;
import io.sentry.h4;
import io.sentry.h7;
import io.sentry.i7;
import io.sentry.j3;
import io.sentry.j7;
import io.sentry.l4;
import io.sentry.n7;
import io.sentry.o7;
import io.sentry.p4;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.w5;
import io.sentry.x3;
import io.sentry.x6;
import io.sentry.y4;
import io.sentry.z5;
import io.sentry.z6;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ActivityLifecycleIntegration implements io.sentry.w1, Closeable, Application.ActivityLifecycleCallbacks {
    public SentryAndroidOptions A;
    public final boolean D;
    public io.sentry.o1 G;
    public io.sentry.q1 H;
    public final d O;
    public final Application x;
    public final o0 y;
    public l4 z;
    public boolean B = false;
    public boolean C = false;
    public boolean E = false;
    public io.sentry.k0 F = null;
    public final WeakHashMap I = new WeakHashMap();
    public final WeakHashMap J = new WeakHashMap();
    public final WeakHashMap K = new WeakHashMap();
    public y4 L = new z5(0L, 0L);
    public Future M = null;
    public final WeakHashMap N = new WeakHashMap();
    public final io.sentry.util.a P = new io.sentry.util.a();
    public final io.sentry.util.a Q = new io.sentry.util.a();

    public ActivityLifecycleIntegration(Application application, o0 o0Var, d dVar) {
        this.x = application;
        this.y = o0Var;
        this.O = dVar;
        if (Build.VERSION.SDK_INT >= 29) {
            this.D = true;
        }
    }

    public static void i(io.sentry.o1 o1Var, io.sentry.o1 o1Var2) {
        if (o1Var == null || o1Var.f()) {
            return;
        }
        String description = o1Var.getDescription();
        if (description == null || !description.endsWith(" - Deadline Exceeded")) {
            description = o1Var.getDescription() + " - Deadline Exceeded";
        }
        o1Var.o(description);
        y4 y4VarT = o1Var2 != null ? o1Var2.t() : null;
        if (y4VarT == null) {
            y4VarT = o1Var.v();
        }
        p(o1Var, y4VarT, j7.DEADLINE_EXCEEDED);
    }

    public static void p(io.sentry.o1 o1Var, y4 y4Var, j7 j7Var) {
        if (o1Var == null || o1Var.f()) {
            return;
        }
        if (j7Var == null) {
            j7Var = o1Var.a() != null ? o1Var.a() : j7.OK;
        }
        o1Var.u(j7Var, y4Var);
    }

    public final void B(Activity activity) {
        Boolean boolValueOf;
        w5 w5Var;
        y4 y4Var;
        x3 x3Var;
        Boolean bool;
        String strA;
        y4 y4Var2;
        String str;
        SentryAndroidOptions sentryAndroidOptions;
        io.sentry.exception.b e;
        x3 x3Var2;
        x3 x3Var3;
        n7 n7Var;
        io.sentry.c cVarA;
        WeakReference weakReference = new WeakReference(activity);
        if (this.z == null || this.N.containsKey(activity)) {
            return;
        }
        boolean z = this.B;
        WeakHashMap weakHashMap = this.N;
        if (!z) {
            weakHashMap.put(activity, j3.a);
            if (this.A.isEnableAutoTraceIdGeneration()) {
                this.z.o(null, new io.sentry.a2(27));
                return;
            }
            return;
        }
        for (Map.Entry entry : weakHashMap.entrySet()) {
            q((io.sentry.q1) entry.getValue(), (io.sentry.o1) this.I.get(entry.getKey()), (io.sentry.o1) this.J.get(entry.getKey()));
        }
        String simpleName = activity.getClass().getSimpleName();
        io.sentry.android.core.performance.g gVarB = io.sentry.android.core.performance.f.c().b(this.A);
        if (s0.k() && gVarB.d()) {
            w5 w5VarB = gVarB.b();
            boolValueOf = Boolean.valueOf(io.sentry.android.core.performance.f.c().x == io.sentry.android.core.performance.e.COLD);
            w5Var = w5VarB;
        } else {
            boolValueOf = null;
            w5Var = null;
        }
        o7 o7Var = new o7();
        long deadlineTimeout = this.A.getDeadlineTimeout();
        o7Var.h = deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout);
        if (this.A.isEnableActivityLifecycleTracingAutoFinish()) {
            o7Var.g = this.A.getIdleTimeout();
            ((i7) o7Var).c = true;
        }
        o7Var.f = true;
        o7Var.i = new e(this, weakReference, simpleName);
        if (this.E || w5Var == null || boolValueOf == null) {
            y4Var = this.L;
            x3Var = null;
        } else {
            x3 x3Var4 = io.sentry.android.core.performance.f.c().H;
            io.sentry.android.core.performance.f.c().H = null;
            x3Var = x3Var4;
            y4Var = w5Var;
        }
        ((i7) o7Var).a = y4Var;
        o7Var.e = x3Var != null;
        ((i7) o7Var).d = "auto.ui.activity";
        io.sentry.util.a aVar = (io.sentry.util.a) io.sentry.android.core.performance.f.c().U.y;
        aVar.e();
        aVar.close();
        boolean z2 = io.sentry.android.core.performance.f.c().P != null;
        boolean z3 = (this.E || w5Var == null || boolValueOf == null) ? false : true;
        boolean z4 = z3 && this.A.isEnableStandaloneAppStartTracing() && !z2;
        if (z4) {
            o7 o7Var2 = new o7();
            ((i7) o7Var2).b = g4.OFF;
            ((i7) o7Var2).a = w5Var;
            o7Var2.e = x3Var != null;
            ((i7) o7Var2).d = "auto.app.start";
            bool = boolValueOf;
            io.sentry.q1 q1VarI = this.z.i(new n7("App Start", io.sentry.protocol.h0.COMPONENT, "app.start", x3Var), o7Var2);
            this.H = q1VarI;
            q1VarI.j(simpleName, "app.vitals.start.screen");
            String strA2 = io.sentry.android.core.performance.f.c().a();
            if (strA2 != null) {
                this.H.j(strA2, "app.vitals.start.reason");
            }
        } else {
            bool = boolValueOf;
        }
        if (z4) {
            strA = this.H.c().a();
            io.sentry.d dVarK = this.H.k();
            if (dVarK == null) {
                str = null;
            } else {
                str = (String) dVarK.x;
            }
        } else if (!z2 || ((y4Var2 = io.sentry.android.core.performance.f.c().S) != null && y4Var.b(y4Var2) > 60000000000L)) {
            strA = null;
            str = null;
        } else {
            strA = io.sentry.android.core.performance.f.c().Q;
            str = io.sentry.android.core.performance.f.c().R;
        }
        if (strA == null || (sentryAndroidOptions = this.A) == null || !sentryAndroidOptions.isTracingEnabled()) {
            y4Var = y4Var;
            n7Var = null;
        } else {
            ILogger logger = this.A.getLogger();
            List listSingletonList = str == null ? null : Collections.singletonList(str);
            SentryAndroidOptions sentryAndroidOptions2 = this.A;
            try {
                x6 x6Var = new x6(strA);
                try {
                    if (listSingletonList != null) {
                        r41 r41Var = io.sentry.c.i;
                        cVarA = io.sentry.c.a(logger, io.sentry.util.q.b(listSingletonList), false);
                    } else {
                        cVarA = io.sentry.c.a(logger, null, false);
                    }
                    x3Var2 = x3.a(x6Var, cVarA, sentryAndroidOptions2);
                } catch (io.sentry.exception.b e2) {
                    e = e2;
                    logger.k(r5.DEBUG, e, "Failed to parse Sentry trace header: %s", e.getMessage());
                    x3Var2 = new x3();
                }
            } catch (io.sentry.exception.b e3) {
                e = e3;
                y4Var = y4Var;
            }
            Boolean bool2 = (Boolean) x3Var2.a;
            io.sentry.c cVar = (io.sentry.c) x3Var2.e;
            if (bool2 == null) {
                x3Var3 = null;
            } else {
                Double d = cVar.c;
                Double d2 = cVar.d;
                x3Var3 = new x3(bool2, d, Double.valueOf(d2 == null ? 0.0d : d2.doubleValue()));
            }
            n7Var = new n7((io.sentry.protocol.w) x3Var2.b, (h7) x3Var2.c, null, x3Var3, cVar);
            n7Var.M = simpleName;
            n7Var.N = io.sentry.protocol.h0.COMPONENT;
            ((f7) n7Var).B = "ui.load";
        }
        l4 l4Var = this.z;
        io.sentry.q1 q1VarI2 = n7Var != null ? l4Var.i(n7Var, o7Var) : l4Var.i(new n7(simpleName, io.sentry.protocol.h0.COMPONENT, "ui.load", x3Var), o7Var);
        io.sentry.q1 q1Var = q1VarI2;
        if (z2) {
            io.sentry.android.core.performance.f.c().P = null;
            io.sentry.android.core.performance.f.c().Q = null;
            io.sentry.android.core.performance.f.c().R = null;
        }
        boolean z5 = z3;
        i7 i7Var = new i7();
        i7Var.d = "auto.ui.activity";
        if (z5 && !z4 && !this.A.isEnableStandaloneAppStartTracing()) {
            this.G = q1Var.n(bool.booleanValue() ? "app.start.cold" : "app.start.warm", bool.booleanValue() ? "Cold Start" : "Warm Start", w5Var, io.sentry.v1.SENTRY, i7Var);
            e(null);
        }
        String strConcat = simpleName.concat(" initial display");
        io.sentry.v1 v1Var = io.sentry.v1.SENTRY;
        io.sentry.o1 o1VarN = q1VarI2.n("ui.load.initial_display", strConcat, y4Var, v1Var, i7Var);
        this.I.put(activity, o1VarN);
        if (this.C && this.F != null && this.A != null) {
            io.sentry.o1 o1VarN2 = q1VarI2.n("ui.load.full_display", simpleName.concat(" full display"), y4Var, v1Var, i7Var);
            try {
                this.J.put(activity, o1VarN2);
                this.M = this.A.getExecutorService().b(new wp5(this, o1VarN2, o1VarN), 25000L);
            } catch (RejectedExecutionException e4) {
                this.A.getLogger().m(r5.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e4);
            }
        }
        l4 l4Var2 = this.z;
        m60 m60Var = new m60(this, 27, q1VarI2);
        l4Var2.getClass();
        r4.b(null, m60Var);
        this.N.put(activity, q1VarI2);
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        l4 l4Var = l4.a;
        this.A = sentryAndroidOptions;
        this.z = l4Var;
        this.B = sentryAndroidOptions.isTracingEnabled() && sentryAndroidOptions.isEnableAutoActivityLifecycleTracing();
        this.F = this.A.getFullyDisplayedReporter();
        this.C = this.A.isEnableTimeToFullDisplayTracing();
        this.x.registerActivityLifecycleCallbacks(this);
        if (this.B && this.A.isEnableStandaloneAppStartTracing()) {
            io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
            fVarC.O = new z6(1, this);
            if (fVarC.I && fVarC.K.get() == 0 && !fVarC.L.get() && fVarC.M.compareAndSet(false, true)) {
                Looper.getMainLooper().getQueue().addIdleHandler(new io.sentry.android.core.performance.d(fVarC));
            }
            io.sentry.util.a aVar = (io.sentry.util.a) fVarC.U.y;
            aVar.e();
            aVar.close();
            io.sentry.util.c.a("StandaloneAppStart");
        }
        this.A.getLogger().t(r5.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        io.sentry.util.c.a("ActivityLifecycle");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.unregisterActivityLifecycleCallbacks(this);
        io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
        fVarC.O = null;
        io.sentry.util.a aVar = (io.sentry.util.a) fVarC.U.y;
        aVar.e();
        aVar.close();
        SentryAndroidOptions sentryAndroidOptions = this.A;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        d dVar = this.O;
        io.sentry.util.a aVar2 = dVar.f;
        aVar2.e();
        try {
            if (dVar.c()) {
                dVar.d(new p4(2, dVar), "FrameMetricsAggregator.stop");
                mr8 mr8Var = ((FrameMetricsAggregator) dVar.a.a()).a;
                Object obj = mr8Var.b;
                mr8Var.b = new SparseIntArray[9];
            }
            dVar.c.clear();
            aVar2.close();
        } catch (Throwable th) {
            try {
                aVar2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void e(y4 y4Var) {
        long jA;
        if (y4Var == null) {
            io.sentry.android.core.performance.g gVarB = io.sentry.android.core.performance.f.c().b(this.A);
            if (gVarB.e()) {
                if (gVarB.d()) {
                    jA = gVarB.a() + gVarB.y;
                } else {
                    jA = 0;
                }
                y4Var = new w5(jA * 1000000);
            } else {
                y4Var = null;
            }
        }
        if (!this.B || y4Var == null) {
            return;
        }
        p(this.G, y4Var, null);
        io.sentry.q1 q1Var = this.H;
        if (q1Var != null && !q1Var.f()) {
            this.H.u(j7.OK, y4Var);
        }
        io.sentry.internal.debugmeta.c cVar = io.sentry.android.core.performance.f.c().U;
        io.sentry.util.a aVar = (io.sentry.util.a) cVar.z;
        aVar.e();
        try {
            io.sentry.util.a aVar2 = (io.sentry.util.a) cVar.y;
            aVar2.e();
            aVar2.close();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        io.sentry.k0 k0Var;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.D) {
            onActivityPreCreated(activity, bundle);
        }
        io.sentry.util.a aVar = this.P;
        aVar.e();
        try {
            if (this.z != null && (sentryAndroidOptions = this.A) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                final String strO = io.sentry.config.a.o(activity);
                l4 l4Var = this.z;
                final int i = 0;
                h4 h4Var = new h4() { // from class: io.sentry.android.core.f
                    @Override // io.sentry.h4
                    public final void l(io.sentry.e1 e1Var) {
                        int i2 = i;
                        String str = strO;
                        switch (i2) {
                            case BinaryTag.BOOLEAN /* 0 */:
                                e1Var.E(str);
                                break;
                            case 1:
                                e1Var.w(str);
                                break;
                            default:
                                e1Var.t(str);
                                break;
                        }
                    }
                };
                l4Var.getClass();
                r4.b(null, h4Var);
            }
            B(activity);
            io.sentry.o1 o1Var = (io.sentry.o1) this.I.get(activity);
            io.sentry.o1 o1Var2 = (io.sentry.o1) this.J.get(activity);
            this.E = true;
            if (this.B && o1Var != null && o1Var2 != null && (k0Var = this.F) != null) {
                k0Var.a.add(new io.sentry.a2(11));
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap = this.J;
        WeakHashMap weakHashMap2 = this.I;
        WeakHashMap weakHashMap3 = this.K;
        io.sentry.util.a aVar = this.P;
        aVar.e();
        try {
            io.sentry.android.core.performance.a aVar2 = (io.sentry.android.core.performance.a) weakHashMap3.remove(activity);
            if (aVar2 != null) {
                io.sentry.o1 o1Var = aVar2.d;
                if (o1Var != null && !o1Var.f()) {
                    aVar2.d.i(j7.CANCELLED);
                }
                aVar2.d = null;
                io.sentry.o1 o1Var2 = aVar2.e;
                if (o1Var2 != null && !o1Var2.f()) {
                    aVar2.e.i(j7.CANCELLED);
                }
                aVar2.e = null;
            }
            boolean z = this.B;
            WeakHashMap weakHashMap4 = this.N;
            if (z) {
                io.sentry.o1 o1Var3 = this.G;
                j7 j7Var = j7.CANCELLED;
                if (o1Var3 != null && !o1Var3.f()) {
                    o1Var3.i(j7Var);
                }
                io.sentry.q1 q1Var = this.H;
                if (q1Var != null && !q1Var.f()) {
                    this.H.i(j7Var);
                }
                io.sentry.o1 o1Var4 = (io.sentry.o1) weakHashMap2.get(activity);
                io.sentry.o1 o1Var5 = (io.sentry.o1) weakHashMap.get(activity);
                j7 j7Var2 = j7.DEADLINE_EXCEEDED;
                if (o1Var4 != null && !o1Var4.f()) {
                    o1Var4.i(j7Var2);
                }
                i(o1Var5, o1Var4);
                Future future = this.M;
                if (future != null) {
                    future.cancel(false);
                    this.M = null;
                }
                if (this.B) {
                    q((io.sentry.q1) weakHashMap4.get(activity), null, null);
                }
                this.G = null;
                this.H = null;
                weakHashMap2.remove(activity);
                weakHashMap.remove(activity);
            }
            weakHashMap4.remove(activity);
            if (weakHashMap4.isEmpty() && !activity.isChangingConfigurations()) {
                this.E = false;
                this.L = new z5(0L, 0L);
                weakHashMap3.clear();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        io.sentry.util.a aVar = this.P;
        aVar.e();
        try {
            if (!this.D) {
                onActivityPrePaused(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        io.sentry.android.core.performance.a aVar = (io.sentry.android.core.performance.a) this.K.get(activity);
        if (aVar != null) {
            io.sentry.o1 o1Var = this.H;
            if (o1Var == null && (o1Var = this.G) == null) {
                o1Var = (io.sentry.o1) this.N.get(activity);
            }
            if (aVar.b == null || o1Var == null) {
                return;
            }
            io.sentry.o1 o1VarA = io.sentry.android.core.performance.a.a(o1Var, aVar.a.concat(".onCreate"), aVar.b);
            aVar.d = o1VarA;
            o1VarA.finish();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStarted(Activity activity) {
        io.sentry.android.core.performance.a aVar = (io.sentry.android.core.performance.a) this.K.get(activity);
        if (aVar != null) {
            io.sentry.o1 o1Var = this.H;
            if (o1Var == null && (o1Var = this.G) == null) {
                o1Var = (io.sentry.o1) this.N.get(activity);
            }
            if (aVar.c != null && o1Var != null) {
                io.sentry.o1 o1VarA = io.sentry.android.core.performance.a.a(o1Var, aVar.a.concat(".onStart"), aVar.c);
                aVar.e = o1VarA;
                o1VarA.finish();
            }
            io.sentry.o1 o1Var2 = aVar.d;
            if (o1Var2 != null && aVar.e != null) {
                y4 y4VarT = o1Var2.t();
                y4 y4VarT2 = aVar.e.t();
                if (y4VarT != null && y4VarT2 != null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    k.a.getClass();
                    z5 z5Var = new z5();
                    long jB = z5Var.b(aVar.d.v()) / 1000000;
                    long jB2 = z5Var.b(y4VarT) / 1000000;
                    long jB3 = z5Var.b(aVar.e.v()) / 1000000;
                    long jB4 = z5Var.b(y4VarT2) / 1000000;
                    io.sentry.android.core.performance.b bVar = new io.sentry.android.core.performance.b();
                    String description = aVar.d.getDescription();
                    long jD = aVar.d.v().d() / 1000000;
                    io.sentry.android.core.performance.g gVar = bVar.x;
                    gVar.x = description;
                    gVar.y = jD;
                    gVar.z = jUptimeMillis - jB;
                    gVar.A = jUptimeMillis - jB2;
                    String description2 = aVar.e.getDescription();
                    long jD2 = aVar.e.v().d() / 1000000;
                    io.sentry.android.core.performance.g gVar2 = bVar.y;
                    gVar2.x = description2;
                    gVar2.y = jD2;
                    gVar2.z = jUptimeMillis - jB3;
                    gVar2.A = jUptimeMillis - jB4;
                    io.sentry.android.core.performance.f.c().E.add(bVar);
                }
            }
        }
        e(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        y4 z5Var;
        io.sentry.android.core.performance.a aVar = new io.sentry.android.core.performance.a(activity.getClass().getName());
        this.K.put(activity, aVar);
        if (this.E) {
            return;
        }
        l4 l4Var = this.z;
        if (l4Var != null) {
            z5Var = l4Var.l().getDateProvider().now();
        } else {
            k.a.getClass();
            z5Var = new z5();
        }
        this.L = z5Var;
        aVar.b = z5Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPrePaused(Activity activity) {
        y4 z5Var;
        this.E = true;
        l4 l4Var = this.z;
        if (l4Var != null) {
            z5Var = l4Var.l().getDateProvider().now();
        } else {
            k.a.getClass();
            z5Var = new z5();
        }
        this.L = z5Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) {
        y4 z5Var;
        io.sentry.android.core.performance.a aVar = (io.sentry.android.core.performance.a) this.K.get(activity);
        if (aVar != null) {
            SentryAndroidOptions sentryAndroidOptions = this.A;
            if (sentryAndroidOptions != null) {
                z5Var = sentryAndroidOptions.getDateProvider().now();
            } else {
                k.a.getClass();
                z5Var = new z5();
            }
            aVar.c = z5Var;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        io.sentry.util.a aVar = this.P;
        aVar.e();
        try {
            if (!this.D) {
                onActivityPostStarted(activity);
            }
            if (this.B) {
                final io.sentry.o1 o1Var = (io.sentry.o1) this.I.get(activity);
                final io.sentry.o1 o1Var2 = (io.sentry.o1) this.J.get(activity);
                if (activity.getWindow() != null) {
                    final int i = 0;
                    io.sentry.android.core.internal.util.k.a(activity, new Runnable(this) { // from class: io.sentry.android.core.g
                        public final /* synthetic */ ActivityLifecycleIntegration y;

                        {
                            this.y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = i;
                            io.sentry.o1 o1Var3 = o1Var;
                            io.sentry.o1 o1Var4 = o1Var2;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.y;
                            switch (i2) {
                                case BinaryTag.BOOLEAN /* 0 */:
                                    activityLifecycleIntegration.w(o1Var4, o1Var3);
                                    break;
                                default:
                                    activityLifecycleIntegration.w(o1Var4, o1Var3);
                                    break;
                            }
                        }
                    }, this.y);
                } else {
                    final int i2 = 1;
                    new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.g
                        public final /* synthetic */ ActivityLifecycleIntegration y;

                        {
                            this.y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = i2;
                            io.sentry.o1 o1Var3 = o1Var;
                            io.sentry.o1 o1Var4 = o1Var2;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.y;
                            switch (i3) {
                                case BinaryTag.BOOLEAN /* 0 */:
                                    activityLifecycleIntegration.w(o1Var4, o1Var3);
                                    break;
                                default:
                                    activityLifecycleIntegration.w(o1Var4, o1Var3);
                                    break;
                            }
                        }
                    });
                }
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        io.sentry.util.a aVar = this.P;
        aVar.e();
        try {
            if (!this.D) {
                onActivityPostCreated(activity, null);
                onActivityPreStarted(activity);
            }
            if (this.B) {
                this.O.a(activity);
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

    public final void q(io.sentry.q1 q1Var, io.sentry.o1 o1Var, io.sentry.o1 o1Var2) {
        if (q1Var == null || q1Var.f()) {
            return;
        }
        j7 j7Var = j7.DEADLINE_EXCEEDED;
        if (o1Var != null && !o1Var.f()) {
            o1Var.i(j7Var);
        }
        i(o1Var2, o1Var);
        Future future = this.M;
        if (future != null) {
            future.cancel(false);
            this.M = null;
        }
        j7 j7VarA = q1Var.a();
        if (j7VarA == null) {
            j7VarA = j7.OK;
        }
        q1Var.i(j7VarA);
        if (this.z != null) {
            r4.b(null, new z6(this, 2, q1Var));
        }
    }

    public final void w(io.sentry.o1 o1Var, io.sentry.o1 o1Var2) {
        io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
        io.sentry.android.core.performance.g gVar = fVarC.A;
        io.sentry.android.core.performance.g gVar2 = fVarC.B;
        SentryAndroidOptions sentryAndroidOptions = this.A;
        y4 y4VarNow = sentryAndroidOptions != null ? sentryAndroidOptions.getDateProvider().now() : null;
        if (gVar.d() && gVar.c()) {
            w5 w5VarB = gVar.b();
            if (y4VarNow == null || w5VarB == null) {
                gVar.A = SystemClock.uptimeMillis();
            } else {
                gVar.A = gVar.z + (y4VarNow.b(w5VarB) / 1000000);
            }
        }
        if (gVar2.d() && gVar2.c()) {
            w5 w5VarB2 = gVar2.b();
            if (y4VarNow == null || w5VarB2 == null) {
                gVar2.A = SystemClock.uptimeMillis();
            } else {
                gVar2.A = gVar2.z + (y4VarNow.b(w5VarB2) / 1000000);
            }
        }
        e(y4VarNow);
        io.sentry.util.a aVar = this.Q;
        aVar.e();
        try {
            if (this.A != null && o1Var2 != null && y4VarNow != null) {
                o1Var2.r("time_to_initial_display", Long.valueOf(y4VarNow.b(o1Var2.v()) / 1000000), io.sentry.o2.MILLISECOND);
                p(o1Var2, y4VarNow, null);
            } else if (o1Var2 != null && !o1Var2.f()) {
                o1Var2.finish();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
