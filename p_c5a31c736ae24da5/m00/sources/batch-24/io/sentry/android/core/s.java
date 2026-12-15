package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import io.sentry.ILogger;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.distribution.DistributionIntegration;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.c6;
import io.sentry.compose.gestures.ComposeGestureTargetLocator;
import io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter;
import io.sentry.g3;
import io.sentry.l3;
import io.sentry.n4;
import io.sentry.r5;
import io.sentry.y2;
import io.sentry.z3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class s {
    public static void a(SentryAndroidOptions sentryAndroidOptions, Context context, o0 o0Var, io.sentry.util.h hVar, d dVar, boolean z) {
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof io.sentry.transport.i)) {
            sentryAndroidOptions.setEnvelopeDiskCache(new io.sentry.android.core.cache.b(sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getConnectionStatusProvider() instanceof io.sentry.s2) {
            sentryAndroidOptions.setConnectionStatusProvider(new io.sentry.android.core.internal.util.b(context, sentryAndroidOptions, o0Var, sentryAndroidOptions.getMonotonicTicker()));
        }
        if (sentryAndroidOptions.getCacheDirPath() != null) {
            sentryAndroidOptions.addScopeObserver(new io.sentry.cache.g(sentryAndroidOptions));
            sentryAndroidOptions.addOptionsObserver(new io.sentry.cache.e(sentryAndroidOptions));
            PackageInfo packageInfoI = s0.i(context, o0Var);
            if (packageInfoI != null) {
                long j = packageInfoI.lastUpdateTime;
                if (j > 0) {
                    sentryAndroidOptions.addOptionsObserver(new z1(sentryAndroidOptions, j));
                }
            }
        }
        sentryAndroidOptions.addEventProcessor(new io.sentry.q(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new v0(context, o0Var, sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new y1(sentryAndroidOptions, dVar));
        sentryAndroidOptions.addEventProcessor(new ScreenshotEventProcessor(sentryAndroidOptions, o0Var, z));
        sentryAndroidOptions.addEventProcessor(new ViewHierarchyEventProcessor(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new k0(context, o0Var, sentryAndroidOptions));
        if (sentryAndroidOptions.getTransportGate() instanceof io.sentry.transport.k) {
            sentryAndroidOptions.setTransportGate(new y(sentryAndroidOptions, 0));
        }
        io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
        sentryAndroidOptions.setAppStartExtender(fVarC.U);
        if (sentryAndroidOptions.getModulesLoader() instanceof io.sentry.internal.modules.e) {
            sentryAndroidOptions.setModulesLoader(new io.sentry.internal.modules.f(context, sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getDebugMetaLoader() instanceof io.sentry.internal.debugmeta.b) {
            sentryAndroidOptions.setDebugMetaLoader(new io.sentry.internal.debugmeta.c(context, sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getVersionDetector() instanceof l3) {
            sentryAndroidOptions.setVersionDetector(new io.sentry.x(sentryAndroidOptions, 0));
        }
        io.sentry.util.g gVar = new io.sentry.util.g(new q(hVar, sentryAndroidOptions));
        boolean zA = io.sentry.util.h.a(sentryAndroidOptions, "androidx.compose.ui.node.Owner");
        if (sentryAndroidOptions.getGestureTargetLocators().isEmpty()) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new io.sentry.android.core.internal.gestures.a(gVar));
            if (zA && io.sentry.util.h.a(sentryAndroidOptions, "io.sentry.compose.gestures.ComposeGestureTargetLocator")) {
                arrayList.add(new ComposeGestureTargetLocator(sentryAndroidOptions.getLogger()));
            }
            sentryAndroidOptions.setGestureTargetLocators(arrayList);
        }
        if (sentryAndroidOptions.getViewHierarchyExporters().isEmpty() && zA && io.sentry.util.h.a(sentryAndroidOptions, "io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter")) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new ComposeViewHierarchyExporter(sentryAndroidOptions.getLogger()));
            sentryAndroidOptions.setViewHierarchyExporters(arrayList2);
        }
        if (sentryAndroidOptions.getThreadChecker() instanceof io.sentry.util.thread.b) {
            sentryAndroidOptions.setThreadChecker(io.sentry.android.core.internal.util.f.a);
        }
        if (sentryAndroidOptions.getSocketTagger() instanceof g3) {
            sentryAndroidOptions.setSocketTagger(v.x);
        }
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new o());
            ILogger logger = sentryAndroidOptions.getLogger();
            j jVar = new j();
            jVar.a = 0L;
            jVar.b = 0L;
            jVar.c = 1L;
            jVar.d = false;
            io.sentry.util.c.s(logger, "Logger is required.");
            sentryAndroidOptions.addPerformanceCollector(jVar);
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                io.sentry.android.core.internal.util.s frameMetricsCollector = sentryAndroidOptions.getFrameMetricsCollector();
                io.sentry.util.c.s(frameMetricsCollector, "options.getFrameMetricsCollector is required");
                sentryAndroidOptions.addPerformanceCollector(new s2(sentryAndroidOptions, frameMetricsCollector));
            }
        }
        if (sentryAndroidOptions.getCompositePerformanceCollector() instanceof io.sentry.r2) {
            sentryAndroidOptions.setCompositePerformanceCollector(new io.sentry.u(sentryAndroidOptions));
        }
        if (z && (sentryAndroidOptions.getReplayController().x0() instanceof y2)) {
            z3 replayController = sentryAndroidOptions.getReplayController();
            io.sentry.android.replay.b bVar = new io.sentry.android.replay.b();
            c6 beforeBreadcrumb = sentryAndroidOptions.getBeforeBreadcrumb();
            io.sentry.d dVar2 = new io.sentry.d();
            dVar2.x = beforeBreadcrumb;
            sentryAndroidOptions.setBeforeBreadcrumb(dVar2);
            replayController.J(bVar);
        }
        io.sentry.util.a aVar = io.sentry.android.core.performance.f.X;
        aVar.e();
        try {
            io.sentry.r1 r1Var = fVarC.F;
            i iVar = fVarC.G;
            fVarC.F = null;
            fVarC.G = null;
            aVar.close();
            io.sentry.o compositePerformanceCollector = sentryAndroidOptions.getCompositePerformanceCollector();
            io.sentry.r1 r1Var2 = io.sentry.q2.B;
            if (sentryAndroidOptions.isProfilingEnabled() || sentryAndroidOptions.getProfilesSampleRate() != null) {
                sentryAndroidOptions.setContinuousProfiler(io.sentry.t2.x);
                if (!sentryAndroidOptions.isEnableLegacyProfiling()) {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "Transaction-based profiling (profilesSampleRate/profilesSampler) is disabled because enableLegacyProfiling is false. Transaction-based profiling always uses the legacy profiler and is not supported by Perfetto. No profiling data will be collected. Use profileSessionSampleRate for continuous profiling instead.", new Object[0]);
                    sentryAndroidOptions.setTransactionProfiler(r1Var2);
                    if (r1Var != null) {
                        r1Var.close();
                    }
                    if (iVar != null) {
                        iVar.a(true);
                        return;
                    }
                    return;
                }
                if (iVar != null) {
                    iVar.a(true);
                }
                if (r1Var != null) {
                    sentryAndroidOptions.setTransactionProfiler(r1Var);
                    return;
                }
                io.sentry.android.core.internal.util.s frameMetricsCollector2 = sentryAndroidOptions.getFrameMetricsCollector();
                io.sentry.util.c.s(frameMetricsCollector2, "options.getFrameMetricsCollector is required");
                sentryAndroidOptions.setTransactionProfiler(new w(context, o0Var, frameMetricsCollector2, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), new q(sentryAndroidOptions, 4)));
                return;
            }
            sentryAndroidOptions.setTransactionProfiler(r1Var2);
            if (r1Var != null) {
                r1Var.close();
            }
            if (iVar != null) {
                sentryAndroidOptions.setContinuousProfiler(iVar);
                io.sentry.protocol.w wVar = iVar.L;
                if (!iVar.F || wVar.equals(io.sentry.protocol.w.y)) {
                    return;
                }
                compositePerformanceCollector.a(wVar.a());
                return;
            }
            io.sentry.android.core.internal.util.s frameMetricsCollector3 = sentryAndroidOptions.getFrameMetricsCollector();
            io.sentry.util.c.s(frameMetricsCollector3, "options.getFrameMetricsCollector is required");
            if (Build.VERSION.SDK_INT < 35) {
                if (sentryAndroidOptions.isEnableLegacyProfiling()) {
                    sentryAndroidOptions.setContinuousProfiler(new i(o0Var, frameMetricsCollector3, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.getProfilingTracesHz(), new q(sentryAndroidOptions, 1)));
                    return;
                } else {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "enableLegacyProfiling is disabled and device is below API 35. No profiling data will be collected.", new Object[0]);
                    return;
                }
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            sentryAndroidOptions.setContinuousProfiler(new t1(sentryAndroidOptions.getLogger(), frameMetricsCollector3, new q(sentryAndroidOptions, 0), new r(context, sentryAndroidOptions)));
            io.sentry.util.c.a("PerfettoContinuousProfiling");
        } catch (Throwable th) {
            try {
                aVar.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static void b(Context context, SentryAndroidOptions sentryAndroidOptions, o0 o0Var, io.sentry.util.h hVar, d dVar, boolean z, boolean z2, boolean z3, boolean z4) {
        io.sentry.util.g gVar = new io.sentry.util.g(new q(sentryAndroidOptions, 2));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new n4(new q(sentryAndroidOptions, 3), 0), gVar));
        sentryAndroidOptions.addIntegration(new NdkIntegration(io.sentry.util.h.c(sentryAndroidOptions.getLogger(), "io.sentry.android.ndk.SentryNdk", true)));
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            sentryAndroidOptions.addIntegration(new TombstoneIntegration(context));
        }
        if (i >= 37) {
            sentryAndroidOptions.addIntegration(new MemoryLimiterIntegration(context, o0Var));
        }
        sentryAndroidOptions.addIntegration(new EnvelopeFileObserverIntegration.OutboxEnvelopeFileObserverIntegration());
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new n4(new q(sentryAndroidOptions, 3), 1), gVar));
        sentryAndroidOptions.addIntegration(new AppLifecycleIntegration());
        sentryAndroidOptions.addIntegration(i >= 30 ? new AnrV2Integration(context) : new AnrIntegration(context));
        sentryAndroidOptions.addIntegration(new AnrProfilingIntegration());
        if (context instanceof Application) {
            Application application = (Application) context;
            sentryAndroidOptions.addIntegration(new ActivityLifecycleIntegration(application, o0Var, dVar));
            sentryAndroidOptions.addIntegration(new ActivityBreadcrumbsIntegration(application));
            sentryAndroidOptions.addIntegration(new UserInteractionIntegration(application));
            sentryAndroidOptions.addIntegration(new FeedbackShakeIntegration(application));
            if (z) {
                sentryAndroidOptions.addIntegration(new FragmentLifecycleIntegration(application, true, true));
            }
        } else {
            sentryAndroidOptions.getLogger().t(r5.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", new Object[0]);
        }
        if (z2) {
            sentryAndroidOptions.addIntegration(new SentryTimberIntegration());
        }
        sentryAndroidOptions.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new NetworkBreadcrumbsIntegration(context, o0Var));
        if (z3) {
            ReplayIntegration replayIntegration = new ReplayIntegration(context);
            sentryAndroidOptions.addIntegration(replayIntegration);
            sentryAndroidOptions.setReplayController(replayIntegration);
        }
        if (z4) {
            DistributionIntegration distributionIntegration = new DistributionIntegration(context);
            sentryAndroidOptions.setDistributionController(distributionIntegration);
            sentryAndroidOptions.addIntegration(distributionIntegration);
        }
        sentryAndroidOptions.getFeedbackOptions().getClass();
    }
}
