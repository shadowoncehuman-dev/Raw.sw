package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import io.sentry.ILogger;
import io.sentry.l5;
import io.sentry.m4;
import io.sentry.p5;
import io.sentry.r5;
import io.sentry.u3;
import io.sentry.v6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i1 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        map.put("io.sentry.auto-init", Boolean.FALSE);
        a = map;
    }

    public static void a(Context context, o0 o0Var, SentryAndroidOptions sentryAndroidOptions) {
        List listE;
        List listE2;
        List listE3;
        List listE4;
        try {
            sentryAndroidOptions.getLogger();
            Cloneable cloneable = a;
            if (cloneable == null) {
                ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? (ApplicationInfo) s0.d.c(context) : (ApplicationInfo) s0.e.c(context);
                cloneable = applicationInfo != null ? applicationInfo.metaData : null;
            }
            ILogger logger = sentryAndroidOptions.getLogger();
            if (cloneable != null) {
                sentryAndroidOptions.setDebug(c(cloneable, logger, "io.sentry.debug", sentryAndroidOptions.isDebug()));
                if (sentryAndroidOptions.isDebug()) {
                    String strName = sentryAndroidOptions.getDiagnosticLevel().name();
                    Locale locale = Locale.ROOT;
                    String strG = g(cloneable, logger, "io.sentry.debug.level", strName.toLowerCase(locale));
                    if (strG != null) {
                        sentryAndroidOptions.setDiagnosticLevel(r5.valueOf(strG.toUpperCase(locale)));
                    }
                }
                sentryAndroidOptions.setAnrEnabled(c(cloneable, logger, "io.sentry.anr.enable", sentryAndroidOptions.isAnrEnabled()));
                sentryAndroidOptions.setTombstoneEnabled(c(cloneable, logger, "io.sentry.tombstone.enable", sentryAndroidOptions.isTombstoneEnabled()));
                sentryAndroidOptions.setAttachRawTombstone(c(cloneable, logger, "io.sentry.tombstone.attach-raw", sentryAndroidOptions.isAttachRawTombstone()));
                sentryAndroidOptions.setReportHistoricalTombstones(c(cloneable, logger, "io.sentry.tombstone.report-historical", sentryAndroidOptions.isReportHistoricalTombstones()));
                sentryAndroidOptions.setMemoryLimiterEnabled(c(cloneable, logger, "io.sentry.memory-limiter.enable", sentryAndroidOptions.isMemoryLimiterEnabled()));
                sentryAndroidOptions.setReportHistoricalMemoryLimiterExits(c(cloneable, logger, "io.sentry.memory-limiter.report-historical", sentryAndroidOptions.isReportHistoricalMemoryLimiterExits()));
                sentryAndroidOptions.setEnableAutoSessionTracking(c(cloneable, logger, "io.sentry.auto-session-tracking.enable", sentryAndroidOptions.isEnableAutoSessionTracking()));
                if (sentryAndroidOptions.getSampleRate() == null) {
                    double d = d(cloneable, logger, "io.sentry.sample-rate");
                    if (d != -1.0d) {
                        sentryAndroidOptions.setSampleRate(Double.valueOf(d));
                    }
                }
                sentryAndroidOptions.setAnrReportInDebug(c(cloneable, logger, "io.sentry.anr.report-debug", sentryAndroidOptions.isAnrReportInDebug()));
                sentryAndroidOptions.setAnrTimeoutIntervalMillis(f(cloneable, logger, "io.sentry.anr.timeout-interval-millis", sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                sentryAndroidOptions.setAttachAnrThreadDump(c(cloneable, logger, "io.sentry.anr.attach-thread-dumps", sentryAndroidOptions.isAttachAnrThreadDump()));
                sentryAndroidOptions.setReportHistoricalAnrs(c(cloneable, logger, "io.sentry.anr.report-historical", sentryAndroidOptions.isReportHistoricalAnrs()));
                sentryAndroidOptions.setEnableNdkAppHangTracking(c(cloneable, logger, "io.sentry.ndk.app-hang.enable", sentryAndroidOptions.isEnableNdkAppHangTracking()));
                sentryAndroidOptions.setNdkAppHangTimeoutIntervalMillis(f(cloneable, logger, "io.sentry.ndk.app-hang.timeout-interval-millis", sentryAndroidOptions.getNdkAppHangTimeoutIntervalMillis()));
                String strG2 = g(cloneable, logger, "io.sentry.dsn", sentryAndroidOptions.getDsn());
                boolean zC = c(cloneable, logger, "io.sentry.enabled", sentryAndroidOptions.isEnabled());
                if (!zC || (strG2 != null && strG2.isEmpty())) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Sentry enabled flag set to false or DSN is empty: disabling sentry-android", new Object[0]);
                } else if (strG2 == null) {
                    sentryAndroidOptions.getLogger().t(r5.FATAL, "DSN is required. Use empty string to disable SDK.", new Object[0]);
                }
                sentryAndroidOptions.setEnabled(zC);
                sentryAndroidOptions.setDsn(strG2);
                sentryAndroidOptions.setEnableNdk(c(cloneable, logger, "io.sentry.ndk.enable", sentryAndroidOptions.isEnableNdk()));
                sentryAndroidOptions.setEnableScopeSync(c(cloneable, logger, "io.sentry.ndk.scope-sync.enable", sentryAndroidOptions.isEnableScopeSync()));
                String strG3 = g(cloneable, logger, "io.sentry.ndk.sdk-name", sentryAndroidOptions.getNativeSdkName());
                if (strG3 != null) {
                    sentryAndroidOptions.setNativeSdkName(strG3);
                }
                sentryAndroidOptions.setRelease(g(cloneable, logger, "io.sentry.release", sentryAndroidOptions.getRelease()));
                sentryAndroidOptions.setDist(g(cloneable, logger, "io.sentry.dist", sentryAndroidOptions.getDist()));
                sentryAndroidOptions.setEnvironment(g(cloneable, logger, "io.sentry.environment", sentryAndroidOptions.getEnvironment()));
                sentryAndroidOptions.setSessionTrackingIntervalMillis(f(cloneable, logger, "io.sentry.session-tracking.timeout-interval-millis", sentryAndroidOptions.getSessionTrackingIntervalMillis()));
                sentryAndroidOptions.setMaxBreadcrumbs((int) f(cloneable, logger, "io.sentry.max-breadcrumbs", sentryAndroidOptions.getMaxBreadcrumbs()));
                sentryAndroidOptions.setEnableActivityLifecycleBreadcrumbs(c(cloneable, logger, "io.sentry.breadcrumbs.activity-lifecycle", sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableAppLifecycleBreadcrumbs(c(cloneable, logger, "io.sentry.breadcrumbs.app-lifecycle", sentryAndroidOptions.isEnableAppLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableSystemEventBreadcrumbs(c(cloneable, logger, "io.sentry.breadcrumbs.system-events", sentryAndroidOptions.isEnableSystemEventBreadcrumbs()));
                sentryAndroidOptions.setEnableAppComponentBreadcrumbs(c(cloneable, logger, "io.sentry.breadcrumbs.app-components", sentryAndroidOptions.isEnableAppComponentBreadcrumbs()));
                sentryAndroidOptions.setEnableUserInteractionBreadcrumbs(c(cloneable, logger, "io.sentry.breadcrumbs.user-interaction", sentryAndroidOptions.isEnableUserInteractionBreadcrumbs()));
                sentryAndroidOptions.setEnableNetworkEventBreadcrumbs(c(cloneable, logger, "io.sentry.breadcrumbs.network-events", sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
                sentryAndroidOptions.setEnableUncaughtExceptionHandler(c(cloneable, logger, "io.sentry.uncaught-exception-handler.enable", sentryAndroidOptions.isEnableUncaughtExceptionHandler()));
                sentryAndroidOptions.setAttachThreads(c(cloneable, logger, "io.sentry.attach-threads", sentryAndroidOptions.isAttachThreads()));
                sentryAndroidOptions.setAttachScreenshot(c(cloneable, logger, "io.sentry.attach-screenshot", sentryAndroidOptions.isAttachScreenshot()));
                sentryAndroidOptions.setAttachViewHierarchy(c(cloneable, logger, "io.sentry.attach-view-hierarchy", sentryAndroidOptions.isAttachViewHierarchy()));
                sentryAndroidOptions.setSendClientReports(c(cloneable, logger, "io.sentry.send-client-reports", sentryAndroidOptions.isSendClientReports()));
                if (c(cloneable, logger, "io.sentry.auto-init", true)) {
                    sentryAndroidOptions.setInitPriority(io.sentry.u1.LOW);
                }
                sentryAndroidOptions.setForceInit(c(cloneable, logger, "io.sentry.force-init", sentryAndroidOptions.isForceInit()));
                sentryAndroidOptions.setCollectAdditionalContext(c(cloneable, logger, "io.sentry.additional-context", sentryAndroidOptions.isCollectAdditionalContext()));
                sentryAndroidOptions.setCollectExternalStorageContext(c(cloneable, logger, "io.sentry.external-storage-context", sentryAndroidOptions.isCollectExternalStorageContext()));
                if (sentryAndroidOptions.getTracesSampleRate() == null) {
                    double d2 = d(cloneable, logger, "io.sentry.traces.sample-rate");
                    if (d2 != -1.0d) {
                        sentryAndroidOptions.setTracesSampleRate(Double.valueOf(d2));
                    }
                }
                sentryAndroidOptions.setTraceSampling(c(cloneable, logger, "io.sentry.traces.trace-sampling", sentryAndroidOptions.isTraceSampling()));
                sentryAndroidOptions.setEnableAutoActivityLifecycleTracing(c(cloneable, logger, "io.sentry.traces.activity.enable", sentryAndroidOptions.isEnableAutoActivityLifecycleTracing()));
                sentryAndroidOptions.setEnableActivityLifecycleTracingAutoFinish(c(cloneable, logger, "io.sentry.traces.activity.auto-finish.enable", sentryAndroidOptions.isEnableActivityLifecycleTracingAutoFinish()));
                if (sentryAndroidOptions.getProfilesSampleRate() == null) {
                    double d3 = d(cloneable, logger, "io.sentry.traces.profiling.sample-rate");
                    if (d3 != -1.0d) {
                        sentryAndroidOptions.setProfilesSampleRate(Double.valueOf(d3));
                    }
                }
                if (sentryAndroidOptions.getProfileSessionSampleRate() == null) {
                    double d4 = d(cloneable, logger, "io.sentry.traces.profiling.session-sample-rate");
                    if (d4 != -1.0d) {
                        sentryAndroidOptions.setProfileSessionSampleRate(Double.valueOf(d4));
                    }
                }
                String strName2 = sentryAndroidOptions.getProfileLifecycle().name();
                Locale locale2 = Locale.ROOT;
                String strG4 = g(cloneable, logger, "io.sentry.traces.profiling.lifecycle", strName2.toLowerCase(locale2));
                if (strG4 != null) {
                    sentryAndroidOptions.setProfileLifecycle(u3.valueOf(strG4.toUpperCase(locale2)));
                }
                sentryAndroidOptions.setStartProfilerOnAppStart(c(cloneable, logger, "io.sentry.traces.profiling.start-on-app-start", sentryAndroidOptions.isStartProfilerOnAppStart()));
                sentryAndroidOptions.setEnableUserInteractionTracing(c(cloneable, logger, "io.sentry.traces.user-interaction.enable", sentryAndroidOptions.isEnableUserInteractionTracing()));
                sentryAndroidOptions.setEnableTimeToFullDisplayTracing(c(cloneable, logger, "io.sentry.traces.time-to-full-display.enable", sentryAndroidOptions.isEnableTimeToFullDisplayTracing()));
                long jF = f(cloneable, logger, "io.sentry.traces.idle-timeout", -1L);
                if (jF != -1) {
                    sentryAndroidOptions.setIdleTimeout(Long.valueOf(jF));
                }
                List<String> listE5 = e(cloneable, logger, "io.sentry.traces.trace-propagation-targets");
                if (b(cloneable) && listE5 == null) {
                    sentryAndroidOptions.setTracePropagationTargets(Collections.EMPTY_LIST);
                } else if (listE5 != null) {
                    sentryAndroidOptions.setTracePropagationTargets(listE5);
                }
                sentryAndroidOptions.setEnableFramesTracking(c(cloneable, logger, "io.sentry.traces.frames-tracking", true));
                sentryAndroidOptions.setProguardUuid(g(cloneable, logger, "io.sentry.proguard-uuid", sentryAndroidOptions.getProguardUuid()));
                io.sentry.protocol.u sdkVersion = sentryAndroidOptions.getSdkVersion();
                if (sdkVersion == null) {
                    sdkVersion = new io.sentry.protocol.u("", "");
                }
                String strH = h(cloneable, logger, "io.sentry.sdk.name", sdkVersion.a());
                io.sentry.util.c.s(strH, "name is required.");
                sdkVersion.x = strH;
                String strH2 = h(cloneable, logger, "io.sentry.sdk.version", sdkVersion.b());
                io.sentry.util.c.s(strH2, "version is required.");
                sdkVersion.y = strH2;
                sentryAndroidOptions.setSdkVersion(sdkVersion);
                sentryAndroidOptions.setSendDefaultPii(c(cloneable, logger, "io.sentry.send-default-pii", sentryAndroidOptions.isSendDefaultPii()));
                List listE6 = e(cloneable, logger, "io.sentry.gradle-plugin-integrations");
                if (listE6 != null) {
                    Iterator it = listE6.iterator();
                    while (it.hasNext()) {
                        p5.d().a((String) it.next());
                    }
                }
                sentryAndroidOptions.setEnableRootCheck(c(cloneable, logger, "io.sentry.enable-root-check", sentryAndroidOptions.isEnableRootCheck()));
                sentryAndroidOptions.setSendModules(c(cloneable, logger, "io.sentry.send-modules", sentryAndroidOptions.isSendModules()));
                sentryAndroidOptions.setEnablePerformanceV2(c(cloneable, logger, "io.sentry.performance-v2.enable", sentryAndroidOptions.isEnablePerformanceV2()));
                sentryAndroidOptions.setEnableStandaloneAppStartTracing(c(cloneable, logger, "io.sentry.standalone-app-start-tracing.enable", sentryAndroidOptions.isEnableStandaloneAppStartTracing()));
                sentryAndroidOptions.setEnableAppStartProfiling(c(cloneable, logger, "io.sentry.profiling.enable-app-start", sentryAndroidOptions.isEnableAppStartProfiling()));
                sentryAndroidOptions.setEnableLegacyProfiling(c(cloneable, logger, "io.sentry.profiling.enable-legacy-profiling", sentryAndroidOptions.isEnableLegacyProfiling()));
                sentryAndroidOptions.setEnableScopePersistence(c(cloneable, logger, "io.sentry.enable-scope-persistence", sentryAndroidOptions.isEnableScopePersistence()));
                sentryAndroidOptions.setEnableAutoTraceIdGeneration(c(cloneable, logger, "io.sentry.traces.enable-auto-id-generation", sentryAndroidOptions.isEnableAutoTraceIdGeneration()));
                sentryAndroidOptions.setDeadlineTimeout(f(cloneable, logger, "io.sentry.traces.deadline-timeout", sentryAndroidOptions.getDeadlineTimeout()));
                if (sentryAndroidOptions.getSessionReplay().v() == null) {
                    double d5 = d(cloneable, logger, "io.sentry.session-replay.session-sample-rate");
                    if (d5 != -1.0d) {
                        sentryAndroidOptions.getSessionReplay().C(Double.valueOf(d5));
                    }
                }
                if (sentryAndroidOptions.getSessionReplay().u() == null) {
                    double d6 = d(cloneable, logger, "io.sentry.session-replay.on-error-sample-rate");
                    if (d6 != -1.0d) {
                        sentryAndroidOptions.getSessionReplay().B(Double.valueOf(d6));
                    }
                }
                sentryAndroidOptions.getSessionReplay().o(c(cloneable, logger, "io.sentry.session-replay.mask-all-text", true));
                sentryAndroidOptions.getSessionReplay().n(c(cloneable, logger, "io.sentry.session-replay.mask-all-images", true));
                sentryAndroidOptions.getSessionReplay().z(c(cloneable, logger, "io.sentry.session-replay.debug", false));
                String strG5 = g(cloneable, logger, "io.sentry.session-replay.screenshot-strategy", null);
                if (strG5 != null) {
                    if ("canvas".equals(strG5.toLowerCase(Locale.ROOT))) {
                        sentryAndroidOptions.getSessionReplay().p = m4.CANVAS;
                    } else {
                        sentryAndroidOptions.getSessionReplay().p = m4.PIXEL_COPY;
                    }
                }
                sentryAndroidOptions.getSessionReplay().y(c(cloneable, logger, "io.sentry.session-replay.capture-surface-views", sentryAndroidOptions.getSessionReplay().w()));
                if (sentryAndroidOptions.getSessionReplay().q().isEmpty() && (listE4 = e(cloneable, logger, "io.sentry.session-replay.network-detail-allow-urls")) != null && !listE4.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = listE4.iterator();
                    while (it2.hasNext()) {
                        String strTrim = ((String) it2.next()).trim();
                        if (!strTrim.isEmpty()) {
                            arrayList.add(strTrim);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        v6 sessionReplay = sentryAndroidOptions.getSessionReplay();
                        sessionReplay.getClass();
                        sessionReplay.r = Collections.unmodifiableList(new ArrayList(arrayList));
                    }
                }
                if (sentryAndroidOptions.getSessionReplay().r().isEmpty() && (listE3 = e(cloneable, logger, "io.sentry.session-replay.network-detail-deny-urls")) != null && !listE3.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = listE3.iterator();
                    while (it3.hasNext()) {
                        String strTrim2 = ((String) it3.next()).trim();
                        if (!strTrim2.isEmpty()) {
                            arrayList2.add(strTrim2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        v6 sessionReplay2 = sentryAndroidOptions.getSessionReplay();
                        sessionReplay2.getClass();
                        sessionReplay2.s = Collections.unmodifiableList(new ArrayList(arrayList2));
                    }
                }
                sentryAndroidOptions.getSessionReplay().A(c(cloneable, logger, "io.sentry.session-replay.network-capture-bodies", sentryAndroidOptions.getSessionReplay().x()));
                if (sentryAndroidOptions.getSessionReplay().s().size() == v6.w.size() && (listE2 = e(cloneable, logger, "io.sentry.session-replay.network-request-headers")) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it4 = listE2.iterator();
                    while (it4.hasNext()) {
                        String strTrim3 = ((String) it4.next()).trim();
                        if (!strTrim3.isEmpty()) {
                            arrayList3.add(strTrim3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        v6 sessionReplay3 = sentryAndroidOptions.getSessionReplay();
                        sessionReplay3.getClass();
                        List list = v6.w;
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        linkedHashSet.addAll(list);
                        linkedHashSet.addAll(arrayList3);
                        sessionReplay3.u = Collections.unmodifiableList(new ArrayList(linkedHashSet));
                    }
                }
                if (sentryAndroidOptions.getSessionReplay().t().size() == v6.w.size() && (listE = e(cloneable, logger, "io.sentry.session-replay.network-response-headers")) != null && !listE.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it5 = listE.iterator();
                    while (it5.hasNext()) {
                        String strTrim4 = ((String) it5.next()).trim();
                        if (!strTrim4.isEmpty()) {
                            arrayList4.add(strTrim4);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        v6 sessionReplay4 = sentryAndroidOptions.getSessionReplay();
                        sessionReplay4.getClass();
                        List list2 = v6.w;
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        linkedHashSet2.addAll(list2);
                        linkedHashSet2.addAll(arrayList4);
                        sessionReplay4.v = Collections.unmodifiableList(new ArrayList(linkedHashSet2));
                    }
                }
                sentryAndroidOptions.setIgnoredErrors(e(cloneable, logger, "io.sentry.ignored-errors"));
                List listE7 = e(cloneable, logger, "io.sentry.in-app-includes");
                if (listE7 != null && !listE7.isEmpty()) {
                    Iterator it6 = listE7.iterator();
                    while (it6.hasNext()) {
                        sentryAndroidOptions.addInAppInclude((String) it6.next());
                    }
                }
                List listE8 = e(cloneable, logger, "io.sentry.in-app-excludes");
                if (listE8 != null && !listE8.isEmpty()) {
                    Iterator it7 = listE8.iterator();
                    while (it7.hasNext()) {
                        sentryAndroidOptions.addInAppExclude((String) it7.next());
                    }
                }
                sentryAndroidOptions.getLogs().b(c(cloneable, logger, "io.sentry.logs.enabled", sentryAndroidOptions.getLogs().a()));
                sentryAndroidOptions.getMetrics().b(c(cloneable, logger, "io.sentry.metrics.enabled", sentryAndroidOptions.getMetrics().a()));
                l5 feedbackOptions = sentryAndroidOptions.getFeedbackOptions();
                feedbackOptions.k(c(cloneable, logger, "io.sentry.feedback.is-name-required", feedbackOptions.c()));
                feedbackOptions.n(c(cloneable, logger, "io.sentry.feedback.show-name", feedbackOptions.f()));
                feedbackOptions.i(c(cloneable, logger, "io.sentry.feedback.is-email-required", feedbackOptions.a()));
                feedbackOptions.m(c(cloneable, logger, "io.sentry.feedback.show-email", feedbackOptions.e()));
                feedbackOptions.o(c(cloneable, logger, "io.sentry.feedback.use-sentry-user", feedbackOptions.g()));
                feedbackOptions.l(c(cloneable, logger, "io.sentry.feedback.show-branding", feedbackOptions.d()));
                feedbackOptions.p(c(cloneable, logger, "io.sentry.feedback.use-shake-gesture", feedbackOptions.h()));
                feedbackOptions.j(c(cloneable, logger, "io.sentry.feedback.enable-attach-screenshot", feedbackOptions.b()));
                sentryAndroidOptions.setStrictTraceContinuation(c(cloneable, logger, "io.sentry.strict-trace-continuation.enabled", sentryAndroidOptions.isStrictTraceContinuation()));
                String strG6 = g(cloneable, logger, "io.sentry.org-id", null);
                if (strG6 != null) {
                    sentryAndroidOptions.setOrgId(strG6);
                }
                sentryAndroidOptions.setEnableSpotlight(c(cloneable, logger, "io.sentry.spotlight.enable", sentryAndroidOptions.isEnableSpotlight()));
                String strG7 = g(cloneable, logger, "io.sentry.spotlight.url", null);
                if (strG7 != null) {
                    sentryAndroidOptions.setSpotlightConnectionUrl(strG7);
                }
                sentryAndroidOptions.getScreenshot().o(c(cloneable, logger, "io.sentry.screenshot.mask-all-text", false));
                sentryAndroidOptions.getScreenshot().n(c(cloneable, logger, "io.sentry.screenshot.mask-all-images", false));
                if (sentryAndroidOptions.getAnrProfilingSampleRate() == null) {
                    double d7 = d(cloneable, logger, "io.sentry.anr.profiling.sample-rate");
                    if (d7 != -1.0d) {
                        sentryAndroidOptions.setAnrProfilingSampleRate(Double.valueOf(d7));
                    }
                }
                sentryAndroidOptions.setEnableAnrFingerprinting(c(cloneable, logger, "io.sentry.anr.enable-fingerprinting", sentryAndroidOptions.isEnableAnrFingerprinting()));
            }
            sentryAndroidOptions.getLogger().t(r5.INFO, "Retrieving configuration from AndroidManifest.xml", new Object[0]);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to read configuration from android manifest metadata.", th);
        }
    }

    public static boolean b(Cloneable cloneable) {
        return cloneable instanceof Bundle ? ((Bundle) cloneable).containsKey("io.sentry.traces.trace-propagation-targets") : ((Map) cloneable).containsKey("io.sentry.traces.trace-propagation-targets");
    }

    public static boolean c(Cloneable cloneable, ILogger iLogger, String str, boolean z) {
        boolean z2;
        if (cloneable instanceof Bundle) {
            z2 = ((Bundle) cloneable).getBoolean(str, z);
        } else {
            Object obj = ((Map) cloneable).get(str);
            if (obj instanceof Boolean) {
                z = ((Boolean) obj).booleanValue();
            }
            z2 = z;
        }
        r5 r5Var = r5.DEBUG;
        if (iLogger.x(r5Var)) {
            iLogger.t(r5Var, str + " read: " + z2, new Object[0]);
        }
        return z2;
    }

    public static double d(Cloneable cloneable, ILogger iLogger, String str) {
        double dDoubleValue;
        double dDoubleValue2 = -1.0d;
        if (cloneable instanceof Bundle) {
            Bundle bundle = (Bundle) cloneable;
            dDoubleValue = Float.valueOf(bundle.getFloat(str, -1.0f)).doubleValue();
            if (dDoubleValue == -1.0d) {
                dDoubleValue = Integer.valueOf(bundle.getInt(str, -1)).doubleValue();
            }
        } else {
            Object obj = ((Map) cloneable).get(str);
            if (obj instanceof Float) {
                dDoubleValue2 = ((Float) obj).doubleValue();
            } else if (obj instanceof Integer) {
                dDoubleValue2 = ((Integer) obj).doubleValue();
            }
            dDoubleValue = dDoubleValue2;
        }
        r5 r5Var = r5.DEBUG;
        if (iLogger.x(r5Var)) {
            iLogger.t(r5Var, str + " read: " + dDoubleValue, new Object[0]);
        }
        return dDoubleValue;
    }

    public static List e(Cloneable cloneable, ILogger iLogger, String str) {
        String string;
        if (cloneable instanceof Bundle) {
            string = ((Bundle) cloneable).getString(str);
        } else {
            Object obj = ((Map) cloneable).get(str);
            string = obj instanceof String ? (String) obj : null;
        }
        r5 r5Var = r5.DEBUG;
        if (iLogger.x(r5Var)) {
            iLogger.t(r5Var, bv0.i(str, " read: ", string), new Object[0]);
        }
        if (string != null) {
            return Arrays.asList(string.split(",", -1));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0026, please report this as an issue */
    public static long f(Cloneable cloneable, ILogger iLogger, String str, long j) {
        int iIntValue;
        r5 r5Var;
        if (!(cloneable instanceof Bundle)) {
            Object obj = ((Map) cloneable).get(str);
            if (obj instanceof Integer) {
                iIntValue = ((Integer) obj).intValue();
            }
            r5Var = r5.DEBUG;
            if (iLogger.x(r5Var)) {
                iLogger.t(r5Var, str + " read: " + j, new Object[0]);
            }
            return j;
        }
        iIntValue = ((Bundle) cloneable).getInt(str, (int) j);
        j = iIntValue;
        r5Var = r5.DEBUG;
        if (iLogger.x(r5Var)) {
            iLogger.t(r5Var, str + " read: " + j, new Object[0]);
        }
        return j;
    }

    public static String g(Cloneable cloneable, ILogger iLogger, String str, String str2) {
        String string;
        if (cloneable instanceof Bundle) {
            string = ((Bundle) cloneable).getString(str, str2);
        } else {
            Object obj = ((Map) cloneable).get(str);
            if (obj instanceof String) {
                str2 = (String) obj;
            }
            string = str2;
        }
        r5 r5Var = r5.DEBUG;
        if (iLogger.x(r5Var)) {
            iLogger.t(r5Var, bv0.i(str, " read: ", string), new Object[0]);
        }
        return string;
    }

    public static String h(Cloneable cloneable, ILogger iLogger, String str, String str2) {
        String string;
        if (cloneable instanceof Bundle) {
            string = ((Bundle) cloneable).getString(str, str2);
        } else {
            Object obj = ((Map) cloneable).get(str);
            if (obj instanceof String) {
                str2 = (String) obj;
            }
            string = str2;
        }
        r5 r5Var = r5.DEBUG;
        if (iLogger.x(r5Var)) {
            iLogger.t(r5Var, bv0.i(str, " read: ", string), new Object[0]);
        }
        return string;
    }
}
