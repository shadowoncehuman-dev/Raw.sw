package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import io.sentry.a6;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.j4;
import io.sentry.q4;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.z6;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class d2 {
    public static final long a = SystemClock.uptimeMillis();
    public static final io.sentry.util.a b = new io.sentry.util.a();

    public static void a(SentryAndroidOptions sentryAndroidOptions, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (io.sentry.w1 w1Var : sentryAndroidOptions.getIntegrations()) {
            if (z && (w1Var instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(w1Var);
            }
            if (z2 && (w1Var instanceof SentryTimberIntegration)) {
                arrayList.add(w1Var);
            }
            if (w1Var instanceof SystemEventsBreadcrumbsIntegration) {
                arrayList3.add(w1Var);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i = 0; i < arrayList2.size() - 1; i++) {
                sentryAndroidOptions.getIntegrations().remove((io.sentry.w1) arrayList2.get(i));
            }
        }
        if (arrayList.size() > 1) {
            for (int i2 = 0; i2 < arrayList.size() - 1; i2++) {
                sentryAndroidOptions.getIntegrations().remove((io.sentry.w1) arrayList.get(i2));
            }
        }
        if (arrayList3.size() > 1) {
            for (int i3 = 0; i3 < arrayList3.size() - 1; i3++) {
                sentryAndroidOptions.getIntegrations().remove((io.sentry.w1) arrayList3.get(i3));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [io.sentry.android.core.c2] */
    public static void b(final Context context, final q4 q4Var, final t0 t0Var) {
        Trace.beginSection("SentryAndroid.init");
        try {
            try {
                try {
                    io.sentry.util.a aVar = b;
                    aVar.e();
                    try {
                        r4.d(new v(), new q4() { // from class: io.sentry.android.core.c2
                            @Override // io.sentry.q4
                            public final void a(SentryAndroidOptions sentryAndroidOptions) {
                                t0 t0Var2 = t0Var;
                                Context context2 = context;
                                q4 q4Var2 = q4Var;
                                boolean zA = io.sentry.util.h.a(sentryAndroidOptions, "timber.log.Timber");
                                boolean z = io.sentry.util.h.a(sentryAndroidOptions, "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks") && io.sentry.util.h.a(sentryAndroidOptions, "io.sentry.android.fragment.FragmentLifecycleIntegration");
                                boolean z2 = zA && io.sentry.util.h.a(sentryAndroidOptions, "io.sentry.android.timber.SentryTimberIntegration");
                                boolean zA2 = io.sentry.util.h.a(sentryAndroidOptions, "io.sentry.android.replay.ReplayIntegration");
                                boolean zA3 = io.sentry.util.h.a(sentryAndroidOptions, "io.sentry.android.distribution.DistributionIntegration");
                                o0 o0Var = new o0(t0Var2);
                                io.sentry.util.h hVar = new io.sentry.util.h();
                                d dVar = new d(hVar, sentryAndroidOptions);
                                Context applicationContext = context2.getApplicationContext();
                                if (applicationContext == null) {
                                    applicationContext = context2;
                                }
                                sentryAndroidOptions.setLogger(t0Var2);
                                sentryAndroidOptions.setFatalLogger(new v());
                                sentryAndroidOptions.setDefaultScopeType(j4.CURRENT);
                                sentryAndroidOptions.setOpenTelemetryMode(a6.OFF);
                                sentryAndroidOptions.setDateProvider(new e2());
                                sentryAndroidOptions.getLogs().b = new v();
                                sentryAndroidOptions.getMetrics().b = new v();
                                sentryAndroidOptions.setFlushTimeoutMillis(4000L);
                                sentryAndroidOptions.setFrameMetricsCollector(new io.sentry.android.core.internal.util.s(applicationContext, t0Var2, o0Var));
                                i1.a(applicationContext, o0Var, sentryAndroidOptions);
                                sentryAndroidOptions.setCacheDirPath(new File(applicationContext.getCacheDir(), "sentry").getAbsolutePath());
                                io.sentry.android.core.anr.e.a.set(true);
                                PackageInfo packageInfoI = s0.i(applicationContext, o0Var);
                                if (packageInfoI != null) {
                                    if (sentryAndroidOptions.getRelease() == null) {
                                        sentryAndroidOptions.setRelease(packageInfoI.packageName + "@" + packageInfoI.versionName + "+" + s0.j(packageInfoI, o0Var));
                                    }
                                    String str = packageInfoI.packageName;
                                    if (str != null && !str.startsWith("android.")) {
                                        sentryAndroidOptions.addInAppInclude(str);
                                    }
                                }
                                if (sentryAndroidOptions.getDistinctId() == null) {
                                    try {
                                        sentryAndroidOptions.setDistinctId(e1.a(applicationContext));
                                    } catch (RuntimeException e) {
                                        sentryAndroidOptions.getLogger().m(r5.ERROR, "Could not generate distinct Id.", e);
                                    }
                                }
                                h0 h0Var = h0.B;
                                if (h0Var.y == null) {
                                    io.sentry.util.a aVar2 = h0Var.x;
                                    aVar2.e();
                                    try {
                                        h0Var.p(sentryAndroidOptions.getLogger());
                                        aVar2.close();
                                    } catch (Throwable th) {
                                        try {
                                            aVar2.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                    }
                                }
                                sentryAndroidOptions.activate();
                                s.b(context2, sentryAndroidOptions, o0Var, hVar, dVar, z, z2, zA2, zA3);
                                boolean z3 = z;
                                try {
                                    q4Var2.a(sentryAndroidOptions);
                                } catch (Throwable th3) {
                                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th3);
                                }
                                io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
                                if (sentryAndroidOptions.isEnablePerformanceV2()) {
                                    io.sentry.android.core.performance.g gVar = fVarC.A;
                                    if (gVar.z == 0) {
                                        gVar.f(Process.getStartUptimeMillis());
                                    }
                                }
                                if (context2.getApplicationContext() instanceof Application) {
                                    fVarC.f((Application) context2.getApplicationContext());
                                }
                                io.sentry.android.core.performance.g gVar2 = fVarC.B;
                                if (gVar2.z == 0) {
                                    gVar2.f(d2.a);
                                }
                                s.a(sentryAndroidOptions, context2, o0Var, hVar, dVar, zA2);
                                d2.a(sentryAndroidOptions, z3, z2);
                            }
                        });
                        io.sentry.g1 g1VarC = r4.c();
                        if (s0.k()) {
                            if (g1VarC.l().isEnableAutoSessionTracking()) {
                                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                g1VarC.o(null, new z6(5, atomicBoolean));
                                if (!atomicBoolean.get()) {
                                    g1VarC.r();
                                }
                            }
                            g1VarC.l().getReplayController().q(true);
                        }
                        aVar.close();
                        Trace.endSection();
                    } catch (Throwable th) {
                        try {
                            aVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IllegalAccessException e) {
                    t0Var.m(r5.FATAL, "Fatal error during SentryAndroid.init(...)", e);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e);
                } catch (InstantiationException e2) {
                    t0Var.m(r5.FATAL, "Fatal error during SentryAndroid.init(...)", e2);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e2);
                }
            } catch (NoSuchMethodException e3) {
                t0Var.m(r5.FATAL, "Fatal error during SentryAndroid.init(...)", e3);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e3);
            } catch (InvocationTargetException e4) {
                t0Var.m(r5.FATAL, "Fatal error during SentryAndroid.init(...)", e4);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e4);
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
