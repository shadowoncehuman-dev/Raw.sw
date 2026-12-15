package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class r4 {
    public static volatile h1 a = c3.a;
    public static volatile g1 b = a3.b;
    public static final f4 c = new f4(r6.empty());
    public static volatile boolean d = false;
    public static final Charset e = Charset.forName("UTF-8");
    public static final long f = System.currentTimeMillis();
    public static final io.sentry.util.a g = new io.sentry.util.a();

    public static void a() {
        io.sentry.util.a aVar = g;
        aVar.e();
        try {
            g1 g1VarC = c();
            b = a3.b;
            a.close();
            g1VarC.a(false);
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

    public static void b(j4 j4Var, h4 h4Var) {
        c().o(j4Var, h4Var);
    }

    public static g1 c() {
        g1 g1Var = b;
        g1 g1Var2 = a.get();
        if (d) {
            return (g1Var2 == null || g1Var2.m() || !g1Var.x(g1Var2)) ? g1Var : g1Var2;
        }
        if (g1Var2 != null && !g1Var2.m()) {
            return g1Var2;
        }
        g1 g1VarW = g1Var.w("getCurrentScopes");
        a.a(g1VarW);
        return g1VarW;
    }

    public static void d(io.sentry.android.core.v vVar, io.sentry.android.core.c2 c2Var) {
        final SentryAndroidOptions sentryAndroidOptions = new SentryAndroidOptions();
        try {
            c2Var.a(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        io.sentry.util.a aVar = g;
        aVar.e();
        try {
            if (!SentryAndroidOptions.class.getName().equals("io.sentry.android.core.SentryAndroidOptions") && io.sentry.util.k.a) {
                throw new IllegalArgumentException("You are running Android. Please, use SentryAndroid.init. ".concat(SentryAndroidOptions.class.getName()));
            }
            if (h(sentryAndroidOptions)) {
                Boolean boolIsGlobalHubMode = sentryAndroidOptions.isGlobalHubMode();
                final int i = 1;
                boolean zBooleanValue = boolIsGlobalHubMode != null ? boolIsGlobalHubMode.booleanValue() : true;
                sentryAndroidOptions.getLogger().t(r5.INFO, "GlobalHubMode: '%s'", new Object[]{String.valueOf(zBooleanValue)});
                d = zBooleanValue;
                if (sentryAndroidOptions.getFatalLogger() instanceof w2) {
                    sentryAndroidOptions.setFatalLogger(new q2());
                }
                f4 f4Var = c;
                final int i2 = 0;
                if (io.sentry.util.c.v(f4Var.l, sentryAndroidOptions, g())) {
                    if (g()) {
                        sentryAndroidOptions.getLogger().t(r5.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
                    }
                    sentryAndroidOptions.activate();
                    c().a(true);
                    f4Var.l = sentryAndroidOptions;
                    Queue queue = f4Var.g;
                    f4Var.g = f4.a(sentryAndroidOptions.getMaxBreadcrumbs());
                    Iterator it = queue.iterator();
                    while (it.hasNext()) {
                        f4Var.f((g) it.next(), null);
                    }
                    b = new k4(new f4(sentryAndroidOptions), new f4(sentryAndroidOptions), f4Var, null);
                    if (sentryAndroidOptions.isDebug() && (sentryAndroidOptions.getLogger() instanceof w2)) {
                        sentryAndroidOptions.setLogger(new q2());
                    }
                    f(sentryAndroidOptions);
                    a.a(b);
                    e(sentryAndroidOptions);
                    f4Var.u = new w4(sentryAndroidOptions);
                    if (sentryAndroidOptions.getExecutorService().isClosed()) {
                        sentryAndroidOptions.setExecutorService(new j5(sentryAndroidOptions));
                    }
                    if (sentryAndroidOptions.getTimerExecutorService().isClosed()) {
                        sentryAndroidOptions.setTimerExecutorService(new j5(sentryAndroidOptions, 0));
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.o4
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i3 = i2;
                                SentryAndroidOptions sentryAndroidOptions2 = sentryAndroidOptions;
                                switch (i3) {
                                    case 0:
                                        sentryAndroidOptions2.loadLazyFields();
                                        return;
                                    case 1:
                                        String cacheDirPathWithoutDsn = sentryAndroidOptions2.getCacheDirPathWithoutDsn();
                                        if (cacheDirPathWithoutDsn != null) {
                                            File file = new File(cacheDirPathWithoutDsn);
                                            File file2 = new File(file, "app_start_profiling_config");
                                            try {
                                                io.sentry.util.c.g(file2);
                                                if (sentryAndroidOptions2.isEnableAppStartProfiling() || sentryAndroidOptions2.isStartProfilerOnAppStart()) {
                                                    if (!sentryAndroidOptions2.isStartProfilerOnAppStart() && !sentryAndroidOptions2.isTracingEnabled()) {
                                                        sentryAndroidOptions2.getLogger().t(r5.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                                                        return;
                                                    }
                                                    if (!io.sentry.util.c.e(file)) {
                                                        sentryAndroidOptions2.getLogger().t(r5.ERROR, "Failed to create cache dir %s", new Object[]{cacheDirPathWithoutDsn});
                                                        return;
                                                    }
                                                    if (file2.createNewFile()) {
                                                        s4 s4Var = new s4(sentryAndroidOptions2, sentryAndroidOptions2.isEnableAppStartProfiling() ? sentryAndroidOptions2.getInternalTracesSampler().a(new io.sentry.internal.debugmeta.c(new n7("app.launch", io.sentry.protocol.h0.CUSTOM, "profile", null), Double.valueOf(io.sentry.util.o.a().c()), 4, false)) : new x3(Boolean.FALSE, (Double) null));
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                                        try {
                                                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, r4.e));
                                                            try {
                                                                sentryAndroidOptions2.getSerializer().a(s4Var, bufferedWriter);
                                                                bufferedWriter.close();
                                                                fileOutputStream.close();
                                                                return;
                                                            } catch (Throwable th2) {
                                                                try {
                                                                    bufferedWriter.close();
                                                                    break;
                                                                } catch (Throwable th3) {
                                                                    th2.addSuppressed(th3);
                                                                }
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th4) {
                                                            try {
                                                                fileOutputStream.close();
                                                                break;
                                                            } catch (Throwable th5) {
                                                                th4.addSuppressed(th5);
                                                            }
                                                            throw th4;
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            } catch (Throwable th6) {
                                                sentryAndroidOptions2.getLogger().m(r5.ERROR, "Unable to create app start profiling config file. ", th6);
                                                return;
                                            }
                                        }
                                        return;
                                    case 2:
                                        for (a1 a1Var : sentryAndroidOptions2.getOptionsObservers()) {
                                            a1Var.g(sentryAndroidOptions2.getRelease());
                                            a1Var.f(sentryAndroidOptions2.getProguardUuid());
                                            a1Var.b(sentryAndroidOptions2.getSdkVersion());
                                            a1Var.c(sentryAndroidOptions2.getDist());
                                            a1Var.e(sentryAndroidOptions2.getEnvironment());
                                            a1Var.a(sentryAndroidOptions2.getTags());
                                            a1Var.d(sentryAndroidOptions2.getSessionReplay().g);
                                        }
                                        io.sentry.cache.g gVarFindPersistingScopeObserver = sentryAndroidOptions2.findPersistingScopeObserver();
                                        if (gVarFindPersistingScopeObserver != null) {
                                            try {
                                                io.sentry.cache.tape.g gVar = (io.sentry.cache.tape.g) gVarFindPersistingScopeObserver.b.a();
                                                gVar.clear();
                                                gVar.x0();
                                                break;
                                            } catch (IOException e2) {
                                                gVarFindPersistingScopeObserver.a.getLogger().m(r5.ERROR, "Failed to clear breadcrumbs from file queue", e2);
                                            }
                                            gVarFindPersistingScopeObserver.i("user.json");
                                            gVarFindPersistingScopeObserver.i("level.json");
                                            gVarFindPersistingScopeObserver.i("request.json");
                                            gVarFindPersistingScopeObserver.i("fingerprint.json");
                                            gVarFindPersistingScopeObserver.i("contexts.json");
                                            gVarFindPersistingScopeObserver.i("extras.json");
                                            gVarFindPersistingScopeObserver.i("tags.json");
                                            gVarFindPersistingScopeObserver.i("trace.json");
                                            gVarFindPersistingScopeObserver.i("transaction.json");
                                            return;
                                        }
                                        return;
                                    default:
                                        r4.c().b(sentryAndroidOptions2.getFlushTimeoutMillis());
                                        return;
                                }
                            }
                        });
                    } catch (RejectedExecutionException e2) {
                        sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e2);
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new p2(i2, sentryAndroidOptions));
                    } catch (Throwable th2) {
                        sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to move previous session.", th2);
                    }
                    for (w1 w1Var : sentryAndroidOptions.getIntegrations()) {
                        try {
                            w1Var.Z(sentryAndroidOptions);
                        } catch (Throwable th3) {
                            sentryAndroidOptions.getLogger().m(r5.WARNING, "Failed to register the integration " + w1Var.getClass().getName(), th3);
                        }
                    }
                    try {
                        final int i3 = 2;
                        sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.o4
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i3;
                                SentryAndroidOptions sentryAndroidOptions2 = sentryAndroidOptions;
                                switch (i4) {
                                    case 0:
                                        sentryAndroidOptions2.loadLazyFields();
                                        return;
                                    case 1:
                                        String cacheDirPathWithoutDsn = sentryAndroidOptions2.getCacheDirPathWithoutDsn();
                                        if (cacheDirPathWithoutDsn != null) {
                                            File file = new File(cacheDirPathWithoutDsn);
                                            File file2 = new File(file, "app_start_profiling_config");
                                            try {
                                                io.sentry.util.c.g(file2);
                                                if (sentryAndroidOptions2.isEnableAppStartProfiling() || sentryAndroidOptions2.isStartProfilerOnAppStart()) {
                                                    if (!sentryAndroidOptions2.isStartProfilerOnAppStart() && !sentryAndroidOptions2.isTracingEnabled()) {
                                                        sentryAndroidOptions2.getLogger().t(r5.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                                                        return;
                                                    }
                                                    if (!io.sentry.util.c.e(file)) {
                                                        sentryAndroidOptions2.getLogger().t(r5.ERROR, "Failed to create cache dir %s", new Object[]{cacheDirPathWithoutDsn});
                                                        return;
                                                    }
                                                    if (file2.createNewFile()) {
                                                        s4 s4Var = new s4(sentryAndroidOptions2, sentryAndroidOptions2.isEnableAppStartProfiling() ? sentryAndroidOptions2.getInternalTracesSampler().a(new io.sentry.internal.debugmeta.c(new n7("app.launch", io.sentry.protocol.h0.CUSTOM, "profile", null), Double.valueOf(io.sentry.util.o.a().c()), 4, false)) : new x3(Boolean.FALSE, (Double) null));
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                                        try {
                                                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, r4.e));
                                                            try {
                                                                sentryAndroidOptions2.getSerializer().a(s4Var, bufferedWriter);
                                                                bufferedWriter.close();
                                                                fileOutputStream.close();
                                                                return;
                                                            } catch (Throwable th4) {
                                                                try {
                                                                    bufferedWriter.close();
                                                                    break;
                                                                } catch (Throwable th5) {
                                                                    th4.addSuppressed(th5);
                                                                }
                                                                throw th4;
                                                            }
                                                        } catch (Throwable th6) {
                                                            try {
                                                                fileOutputStream.close();
                                                                break;
                                                            } catch (Throwable th7) {
                                                                th6.addSuppressed(th7);
                                                            }
                                                            throw th6;
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            } catch (Throwable th8) {
                                                sentryAndroidOptions2.getLogger().m(r5.ERROR, "Unable to create app start profiling config file. ", th8);
                                                return;
                                            }
                                        }
                                        return;
                                    case 2:
                                        for (a1 a1Var : sentryAndroidOptions2.getOptionsObservers()) {
                                            a1Var.g(sentryAndroidOptions2.getRelease());
                                            a1Var.f(sentryAndroidOptions2.getProguardUuid());
                                            a1Var.b(sentryAndroidOptions2.getSdkVersion());
                                            a1Var.c(sentryAndroidOptions2.getDist());
                                            a1Var.e(sentryAndroidOptions2.getEnvironment());
                                            a1Var.a(sentryAndroidOptions2.getTags());
                                            a1Var.d(sentryAndroidOptions2.getSessionReplay().g);
                                        }
                                        io.sentry.cache.g gVarFindPersistingScopeObserver = sentryAndroidOptions2.findPersistingScopeObserver();
                                        if (gVarFindPersistingScopeObserver != null) {
                                            try {
                                                io.sentry.cache.tape.g gVar = (io.sentry.cache.tape.g) gVarFindPersistingScopeObserver.b.a();
                                                gVar.clear();
                                                gVar.x0();
                                                break;
                                            } catch (IOException e3) {
                                                gVarFindPersistingScopeObserver.a.getLogger().m(r5.ERROR, "Failed to clear breadcrumbs from file queue", e3);
                                            }
                                            gVarFindPersistingScopeObserver.i("user.json");
                                            gVarFindPersistingScopeObserver.i("level.json");
                                            gVarFindPersistingScopeObserver.i("request.json");
                                            gVarFindPersistingScopeObserver.i("fingerprint.json");
                                            gVarFindPersistingScopeObserver.i("contexts.json");
                                            gVarFindPersistingScopeObserver.i("extras.json");
                                            gVarFindPersistingScopeObserver.i("tags.json");
                                            gVarFindPersistingScopeObserver.i("trace.json");
                                            gVarFindPersistingScopeObserver.i("transaction.json");
                                            return;
                                        }
                                        return;
                                    default:
                                        r4.c().b(sentryAndroidOptions2.getFlushTimeoutMillis());
                                        return;
                                }
                            }
                        });
                    } catch (Throwable th4) {
                        sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to notify options observers.", th4);
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new q3(sentryAndroidOptions));
                    } catch (Throwable th5) {
                        sentryAndroidOptions.getLogger().m(r5.DEBUG, "Failed to finalize previous session.", th5);
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.o4
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i;
                                SentryAndroidOptions sentryAndroidOptions2 = sentryAndroidOptions;
                                switch (i4) {
                                    case 0:
                                        sentryAndroidOptions2.loadLazyFields();
                                        return;
                                    case 1:
                                        String cacheDirPathWithoutDsn = sentryAndroidOptions2.getCacheDirPathWithoutDsn();
                                        if (cacheDirPathWithoutDsn != null) {
                                            File file = new File(cacheDirPathWithoutDsn);
                                            File file2 = new File(file, "app_start_profiling_config");
                                            try {
                                                io.sentry.util.c.g(file2);
                                                if (sentryAndroidOptions2.isEnableAppStartProfiling() || sentryAndroidOptions2.isStartProfilerOnAppStart()) {
                                                    if (!sentryAndroidOptions2.isStartProfilerOnAppStart() && !sentryAndroidOptions2.isTracingEnabled()) {
                                                        sentryAndroidOptions2.getLogger().t(r5.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                                                        return;
                                                    }
                                                    if (!io.sentry.util.c.e(file)) {
                                                        sentryAndroidOptions2.getLogger().t(r5.ERROR, "Failed to create cache dir %s", new Object[]{cacheDirPathWithoutDsn});
                                                        return;
                                                    }
                                                    if (file2.createNewFile()) {
                                                        s4 s4Var = new s4(sentryAndroidOptions2, sentryAndroidOptions2.isEnableAppStartProfiling() ? sentryAndroidOptions2.getInternalTracesSampler().a(new io.sentry.internal.debugmeta.c(new n7("app.launch", io.sentry.protocol.h0.CUSTOM, "profile", null), Double.valueOf(io.sentry.util.o.a().c()), 4, false)) : new x3(Boolean.FALSE, (Double) null));
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                                        try {
                                                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, r4.e));
                                                            try {
                                                                sentryAndroidOptions2.getSerializer().a(s4Var, bufferedWriter);
                                                                bufferedWriter.close();
                                                                fileOutputStream.close();
                                                                return;
                                                            } catch (Throwable th6) {
                                                                try {
                                                                    bufferedWriter.close();
                                                                    break;
                                                                } catch (Throwable th7) {
                                                                    th6.addSuppressed(th7);
                                                                }
                                                                throw th6;
                                                            }
                                                        } catch (Throwable th8) {
                                                            try {
                                                                fileOutputStream.close();
                                                                break;
                                                            } catch (Throwable th9) {
                                                                th8.addSuppressed(th9);
                                                            }
                                                            throw th8;
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            } catch (Throwable th10) {
                                                sentryAndroidOptions2.getLogger().m(r5.ERROR, "Unable to create app start profiling config file. ", th10);
                                                return;
                                            }
                                        }
                                        return;
                                    case 2:
                                        for (a1 a1Var : sentryAndroidOptions2.getOptionsObservers()) {
                                            a1Var.g(sentryAndroidOptions2.getRelease());
                                            a1Var.f(sentryAndroidOptions2.getProguardUuid());
                                            a1Var.b(sentryAndroidOptions2.getSdkVersion());
                                            a1Var.c(sentryAndroidOptions2.getDist());
                                            a1Var.e(sentryAndroidOptions2.getEnvironment());
                                            a1Var.a(sentryAndroidOptions2.getTags());
                                            a1Var.d(sentryAndroidOptions2.getSessionReplay().g);
                                        }
                                        io.sentry.cache.g gVarFindPersistingScopeObserver = sentryAndroidOptions2.findPersistingScopeObserver();
                                        if (gVarFindPersistingScopeObserver != null) {
                                            try {
                                                io.sentry.cache.tape.g gVar = (io.sentry.cache.tape.g) gVarFindPersistingScopeObserver.b.a();
                                                gVar.clear();
                                                gVar.x0();
                                                break;
                                            } catch (IOException e3) {
                                                gVarFindPersistingScopeObserver.a.getLogger().m(r5.ERROR, "Failed to clear breadcrumbs from file queue", e3);
                                            }
                                            gVarFindPersistingScopeObserver.i("user.json");
                                            gVarFindPersistingScopeObserver.i("level.json");
                                            gVarFindPersistingScopeObserver.i("request.json");
                                            gVarFindPersistingScopeObserver.i("fingerprint.json");
                                            gVarFindPersistingScopeObserver.i("contexts.json");
                                            gVarFindPersistingScopeObserver.i("extras.json");
                                            gVarFindPersistingScopeObserver.i("tags.json");
                                            gVarFindPersistingScopeObserver.i("trace.json");
                                            gVarFindPersistingScopeObserver.i("transaction.json");
                                            return;
                                        }
                                        return;
                                    default:
                                        r4.c().b(sentryAndroidOptions2.getFlushTimeoutMillis());
                                        return;
                                }
                            }
                        });
                    } catch (Throwable th6) {
                        sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th6);
                    }
                    ILogger logger = sentryAndroidOptions.getLogger();
                    r5 r5Var = r5.DEBUG;
                    logger.t(r5Var, "Using openTelemetryMode %s", new Object[]{sentryAndroidOptions.getOpenTelemetryMode()});
                    sentryAndroidOptions.getLogger().t(r5Var, "Using span factory %s", new Object[]{sentryAndroidOptions.getSpanFactory().getClass().getName()});
                    sentryAndroidOptions.getLogger().t(r5Var, "Using scopes storage %s", new Object[]{a.getClass().getName()});
                } else {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "This init call has been ignored due to priority being too low.", new Object[0]);
                }
            }
            aVar.close();
        } catch (Throwable th7) {
            try {
                aVar.close();
            } catch (Throwable th8) {
                th7.addSuppressed(th8);
            }
            throw th7;
        }
    }

    public static void e(SentryAndroidOptions sentryAndroidOptions) {
        io.sentry.cache.d cVar;
        ILogger logger = sentryAndroidOptions.getLogger();
        r5 r5Var = r5.INFO;
        logger.t(r5Var, "Initializing SDK with DSN: '%s'", new Object[]{sentryAndroidOptions.getDsn()});
        int i = 0;
        if (sentryAndroidOptions.getOutboxPath() == null) {
            logger.t(r5Var, "No outbox dir path is defined in options.", new Object[0]);
        }
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof io.sentry.transport.i)) {
            Charset charset = io.sentry.cache.c.F;
            String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
            int maxCacheItems = sentryAndroidOptions.getMaxCacheItems();
            if (cacheDirPath == null) {
                sentryAndroidOptions.getLogger().t(r5.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
                cVar = io.sentry.transport.i.x;
            } else {
                cVar = new io.sentry.cache.c(sentryAndroidOptions, cacheDirPath, maxCacheItems);
            }
            sentryAndroidOptions.setEnvelopeDiskCache(cVar);
        }
        String profilingTracesDirPath = sentryAndroidOptions.getProfilingTracesDirPath();
        if ((sentryAndroidOptions.isProfilingEnabled() || sentryAndroidOptions.isContinuousProfilingEnabled()) && profilingTracesDirPath != null) {
            File file = new File(profilingTracesDirPath);
            file.mkdirs();
            try {
                sentryAndroidOptions.getExecutorService().submit(new p4(i, file));
            } catch (RejectedExecutionException e2) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e2);
            }
        }
        io.sentry.internal.modules.a modulesLoader = sentryAndroidOptions.getModulesLoader();
        if (!sentryAndroidOptions.isSendModules()) {
            sentryAndroidOptions.setModulesLoader(io.sentry.internal.modules.e.a);
        } else if (modulesLoader instanceof io.sentry.internal.modules.e) {
            sentryAndroidOptions.setModulesLoader(new io.sentry.internal.modules.f(Arrays.asList(new io.sentry.internal.modules.c(sentryAndroidOptions.getLogger()), new io.sentry.internal.modules.f(sentryAndroidOptions.getLogger())), sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getDebugMetaLoader() instanceof io.sentry.internal.debugmeta.b) {
            sentryAndroidOptions.setDebugMetaLoader(new io.sentry.internal.debugmeta.c(sentryAndroidOptions.getLogger()));
        }
        List<Properties> listP = sentryAndroidOptions.getDebugMetaLoader().p();
        if (listP != null) {
            if (sentryAndroidOptions.getBundleIds().isEmpty()) {
                Iterator it = listP.iterator();
                while (it.hasNext()) {
                    String property = ((Properties) it.next()).getProperty("io.sentry.bundle-ids");
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Bundle IDs found: %s", new Object[]{property});
                    if (property != null) {
                        for (String str : property.split(",", -1)) {
                            sentryAndroidOptions.addBundleId(str);
                        }
                    }
                }
            }
            if (sentryAndroidOptions.getProguardUuid() == null) {
                Iterator it2 = listP.iterator();
                while (it2.hasNext()) {
                    String property2 = ((Properties) it2.next()).getProperty("io.sentry.ProguardUuids");
                    if (property2 != null) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Proguard UUID found: %s", new Object[]{property2});
                        sentryAndroidOptions.setProguardUuid(property2);
                        break;
                    }
                }
            }
            for (Properties properties : listP) {
                String property3 = properties.getProperty("io.sentry.build-tool");
                if (property3 != null) {
                    String property4 = properties.getProperty("io.sentry.build-tool-version");
                    if (property4 == null) {
                        property4 = "unknown";
                    }
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Build tool found: %s, version %s", new Object[]{property3, property4});
                    p5.d().b(property3, property4);
                    break;
                }
            }
            for (Properties properties2 : listP) {
                String property5 = properties2.getProperty("io.sentry.distribution.org-slug");
                String property6 = properties2.getProperty("io.sentry.distribution.project-slug");
                String property7 = properties2.getProperty("io.sentry.distribution.auth-token");
                String property8 = properties2.getProperty("io.sentry.distribution.build-configuration");
                String property9 = properties2.getProperty("io.sentry.distribution.install-groups-override");
                if (property5 != null || property6 != null || property7 != null || property8 != null || property9 != null) {
                    i6 distribution = sentryAndroidOptions.getDistribution();
                    if (property5 != null && !property5.isEmpty() && distribution.b.isEmpty()) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Distribution org slug found: %s", new Object[]{property5});
                        distribution.b = property5;
                    }
                    if (property6 != null && !property6.isEmpty() && distribution.c.isEmpty()) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Distribution project slug found: %s", new Object[]{property6});
                        distribution.c = property6;
                    }
                    if (property7 != null && !property7.isEmpty() && distribution.a.isEmpty()) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Distribution org auth token found", new Object[0]);
                        distribution.a = property7;
                    }
                    if (property8 != null && !property8.isEmpty() && distribution.d == null) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Distribution build configuration found: %s", new Object[]{property8});
                        distribution.d = property8;
                    }
                    if (property9 != null && !property9.isEmpty() && distribution.e == null) {
                        String[] strArrSplit = property9.split(",", -1);
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strTrim = str2.trim();
                            if (!strTrim.isEmpty()) {
                                arrayList.add(strTrim);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Distribution install groups override found: %s", new Object[]{arrayList});
                            distribution.e = arrayList;
                            break;
                        }
                        break;
                    }
                    break;
                    break;
                    break;
                }
            }
        }
        if (sentryAndroidOptions.getThreadChecker() instanceof io.sentry.util.thread.b) {
            sentryAndroidOptions.setThreadChecker(io.sentry.util.thread.c.b);
        }
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new x1());
        }
        if (sentryAndroidOptions.isEnableBackpressureHandling() && !io.sentry.util.k.a) {
            if (sentryAndroidOptions.getBackpressureMonitor() instanceof io.sentry.backpressure.c) {
                sentryAndroidOptions.setBackpressureMonitor(new io.sentry.backpressure.a(sentryAndroidOptions));
            }
            sentryAndroidOptions.getBackpressureMonitor().start();
        }
        if (!io.sentry.util.k.a && sentryAndroidOptions.isContinuousProfilingEnabled() && (sentryAndroidOptions.getContinuousProfiler() instanceof t2)) {
            try {
                if (sentryAndroidOptions.getProfilingTracesDirPath() == null) {
                    File file2 = new File(System.getProperty("java.io.tmpdir"), "sentry_profiling_traces");
                    if (file2.mkdirs() || file2.exists()) {
                        sentryAndroidOptions.setProfilingTracesDirPath(file2.getAbsolutePath());
                    } else {
                        a2.i(file2.getAbsolutePath(), "Creating a fallback directory for profiling failed in ");
                    }
                }
                ILogger logger2 = sentryAndroidOptions.getLogger();
                sentryAndroidOptions.getProfilingTracesHz();
                sentryAndroidOptions.getExecutorService();
                try {
                    Iterator it3 = ServiceLoader.load(io.sentry.profiling.a.class).iterator();
                    if ((it3.hasNext() ? it3.next() : null) != null) {
                        throw new ClassCastException();
                    }
                    logger2.t(r5.DEBUG, "No continuous profiler provider found, using NoOpContinuousProfiler", new Object[0]);
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried.", new Object[0]);
                    sentryAndroidOptions.getContinuousProfiler();
                } catch (Throwable th) {
                    logger2.m(r5.ERROR, "Failed to load continuous profiler provider, using NoOpContinuousProfiler", th);
                }
            } catch (Exception e3) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to create default profiling traces directory", e3);
            }
        } else {
            sentryAndroidOptions.getContinuousProfiler();
        }
        if (!io.sentry.util.k.a && sentryAndroidOptions.isContinuousProfilingEnabled() && (sentryAndroidOptions.getProfilerConverter() instanceof x2)) {
            ILogger logger3 = c.l.getLogger();
            try {
                Iterator it4 = ServiceLoader.load(io.sentry.profiling.b.class).iterator();
                if ((it4.hasNext() ? it4.next() : null) != null) {
                    throw new ClassCastException();
                }
                logger3.t(r5.DEBUG, "No profile converter provider found, using NoOpProfileConverter", new Object[0]);
                sentryAndroidOptions.getLogger().t(r5.WARNING, "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried.", new Object[0]);
                sentryAndroidOptions.getProfilerConverter();
            } catch (Throwable th2) {
                logger3.m(r5.ERROR, "Failed to load profile converter provider, using NoOpProfileConverter", th2);
            }
        } else {
            sentryAndroidOptions.getProfilerConverter();
        }
        sentryAndroidOptions.getLogger().t(r5.INFO, "Continuous profiler is enabled %s mode: %s", new Object[]{Boolean.valueOf(sentryAndroidOptions.isContinuousProfilingEnabled()), sentryAndroidOptions.getProfileLifecycle()});
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00af */
    public static void f(SentryAndroidOptions sentryAndroidOptions) {
        h1 wVar;
        Class clsC;
        List list;
        w2 w2Var = w2.x;
        boolean z = io.sentry.util.k.a;
        if (!z) {
            if (a6.AUTO.equals(sentryAndroidOptions.getOpenTelemetryMode())) {
                if (io.sentry.util.h.b("io.sentry.opentelemetry.agent.AgentMarker", w2Var)) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENT", new Object[0]);
                    sentryAndroidOptions.setOpenTelemetryMode(a6.AGENT);
                } else if (io.sentry.util.h.b("io.sentry.opentelemetry.agent.AgentlessMarker", w2Var)) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS", new Object[0]);
                    sentryAndroidOptions.setOpenTelemetryMode(a6.AGENTLESS);
                } else if (io.sentry.util.h.b("io.sentry.opentelemetry.agent.AgentlessSpringMarker", w2Var)) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING", new Object[0]);
                    sentryAndroidOptions.setOpenTelemetryMode(a6.AGENTLESS_SPRING);
                }
            }
        }
        a6 a6Var = a6.OFF;
        int i = 1;
        if (a6Var == sentryAndroidOptions.getOpenTelemetryMode()) {
            sentryAndroidOptions.setSpanFactory(new i3(i));
        }
        a.close();
        sentryAndroidOptions.getScopesStorageFactory();
        if (a6Var == sentryAndroidOptions.getOpenTelemetryMode()) {
            a = new w();
        } else {
            if (z || !io.sentry.util.h.b("io.sentry.opentelemetry.OtelContextScopesStorage", w2Var) || (clsC = io.sentry.util.h.c(w2Var, "io.sentry.opentelemetry.OtelContextScopesStorage", true)) == null) {
                wVar = new w();
            } else {
                try {
                    Object objNewInstance = clsC.getDeclaredConstructor(null).newInstance(null);
                    if (objNewInstance instanceof h1) {
                        wVar = (h1) objNewInstance;
                    } else {
                        wVar = new w();
                    }
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
            }
            a = wVar;
        }
        if (io.sentry.util.k.a) {
            return;
        }
        a6 openTelemetryMode = sentryAndroidOptions.getOpenTelemetryMode();
        if (a6.OFF.equals(openTelemetryMode)) {
            list = Collections.EMPTY_LIST;
        } else {
            ConcurrentHashMap concurrentHashMap = io.sentry.util.p.a;
            ArrayList arrayList = new ArrayList();
            a6 a6Var2 = a6.AGENT;
            if (a6Var2 == openTelemetryMode || a6.AGENTLESS_SPRING == openTelemetryMode) {
                arrayList.add("auto.http.spring_jakarta.webmvc");
                arrayList.add("auto.http.spring.webmvc");
                arrayList.add("auto.http.spring7.webmvc");
                arrayList.add("auto.spring_jakarta.webflux");
                arrayList.add("auto.spring.webflux");
                arrayList.add("auto.spring7.webflux");
                arrayList.add("auto.db.jdbc");
                arrayList.add("auto.http.spring_jakarta.webclient");
                arrayList.add("auto.http.spring.webclient");
                arrayList.add("auto.http.spring7.webclient");
                arrayList.add("auto.http.spring_jakarta.restclient");
                arrayList.add("auto.http.spring.restclient");
                arrayList.add("auto.http.spring7.restclient");
                arrayList.add("auto.http.spring_jakarta.resttemplate");
                arrayList.add("auto.http.spring.resttemplate");
                arrayList.add("auto.http.spring7.resttemplate");
                arrayList.add("auto.http.openfeign");
                arrayList.add("auto.http.ktor-client");
                arrayList.add("auto.queue.spring_jakarta.kafka.producer");
                arrayList.add("auto.queue.spring_jakarta.kafka.consumer");
                arrayList.add("auto.queue.kafka.producer");
                arrayList.add("auto.queue.kafka.consumer");
            }
            if (a6Var2 == openTelemetryMode) {
                arrayList.add("auto.graphql.graphql");
                arrayList.add("auto.graphql.graphql22");
            }
            list = arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sentryAndroidOptions.addIgnoredSpanOrigin((String) it.next());
        }
    }

    public static boolean g() {
        return c().isEnabled();
    }

    public static boolean h(SentryAndroidOptions sentryAndroidOptions) {
        Properties properties;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Properties propertiesB;
        Properties propertiesB2;
        if (sentryAndroidOptions.isEnableExternalConfiguration()) {
            q2 q2Var = new q2();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new io.sentry.config.e("sentry.", System.getProperties()));
            arrayList.add(new io.sentry.config.c());
            String property = System.getProperty("sentry.properties.file");
            if (property != null && (propertiesB2 = new io.sentry.android.core.m1(property, q2Var, true).b()) != null) {
                arrayList.add(new io.sentry.config.e(propertiesB2));
            }
            String str = System.getenv("SENTRY_PROPERTIES_FILE");
            if (str != null && (propertiesB = new io.sentry.android.core.m1(str, q2Var, true).b()) != null) {
                arrayList.add(new io.sentry.config.e(propertiesB));
            }
            Double dValueOf4 = null;
            try {
                InputStream resourceAsStream = io.sentry.util.c.d(io.sentry.config.a.class.getClassLoader()).getResourceAsStream("sentry.properties");
                if (resourceAsStream != null) {
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
                        try {
                            properties = new Properties();
                            properties.load(bufferedInputStream);
                            bufferedInputStream.close();
                            resourceAsStream.close();
                        } catch (Throwable th) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            resourceAsStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } else {
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    properties = null;
                }
            } catch (IOException e2) {
                q2Var.k(r5.ERROR, e2, "Failed to load Sentry configuration from classpath resource: %s", "sentry.properties");
            }
            if (properties != null) {
                arrayList.add(new io.sentry.config.e(properties));
            }
            Properties propertiesB3 = new io.sentry.android.core.m1("sentry.properties", q2Var, false).b();
            if (propertiesB3 != null) {
                arrayList.add(new io.sentry.config.e(propertiesB3));
            }
            io.sentry.config.b bVar = new io.sentry.config.b(arrayList);
            ILogger logger = sentryAndroidOptions.getLogger();
            i0 i0Var = new i0();
            i0Var.a = bVar.getProperty("dsn");
            i0Var.b = bVar.getProperty("environment");
            i0Var.c = bVar.getProperty("release");
            i0Var.d = bVar.getProperty("dist");
            i0Var.e = bVar.getProperty("servername");
            i0Var.f = bVar.a("uncaught.handler.enabled");
            i0Var.y = bVar.a("uncaught.handler.print-stacktrace");
            String property2 = bVar.getProperty("sample-rate");
            if (property2 != null) {
                try {
                    dValueOf = Double.valueOf(property2);
                } catch (NumberFormatException unused) {
                    dValueOf = null;
                }
            } else {
                dValueOf = null;
            }
            i0Var.i = dValueOf;
            String property3 = bVar.getProperty("traces-sample-rate");
            if (property3 != null) {
                try {
                    dValueOf2 = Double.valueOf(property3);
                } catch (NumberFormatException unused2) {
                    dValueOf2 = null;
                }
            } else {
                dValueOf2 = null;
            }
            i0Var.j = dValueOf2;
            String property4 = bVar.getProperty("profiles-sample-rate");
            if (property4 != null) {
                try {
                    dValueOf3 = Double.valueOf(property4);
                } catch (NumberFormatException unused3) {
                    dValueOf3 = null;
                }
            } else {
                dValueOf3 = null;
            }
            i0Var.k = dValueOf3;
            i0Var.g = bVar.a("debug");
            i0Var.h = bVar.a("enable-deduplication");
            i0Var.z = bVar.a("send-client-reports");
            i0Var.Q = bVar.a("force-init");
            String property5 = bVar.getProperty("max-request-body-size");
            if (property5 != null) {
                i0Var.l = p6.valueOf(property5.toUpperCase(Locale.ROOT));
            }
            for (Map.Entry entry : ((ConcurrentHashMap) bVar.c()).entrySet()) {
                i0Var.m.put((String) entry.getKey(), (String) entry.getValue());
            }
            String property6 = bVar.getProperty("proxy.host");
            String property7 = bVar.getProperty("proxy.user");
            String property8 = bVar.getProperty("proxy.pass");
            String property9 = bVar.getProperty("proxy.port");
            if (property9 == null) {
                property9 = "80";
            }
            if (property6 != null) {
                o6 o6Var = new o6();
                o6Var.a = property6;
                o6Var.b = property9;
                o6Var.c = property7;
                o6Var.d = property8;
                i0Var.n = o6Var;
            }
            Iterator it = bVar.d("in-app-includes").iterator();
            while (it.hasNext()) {
                i0Var.p.add((String) it.next());
            }
            Iterator it2 = bVar.d("in-app-excludes").iterator();
            while (it2.hasNext()) {
                i0Var.o.add((String) it2.next());
            }
            List<String> listD = bVar.getProperty("trace-propagation-targets") != null ? bVar.d("trace-propagation-targets") : null;
            if (listD == null && bVar.getProperty("tracing-origins") != null) {
                listD = bVar.d("tracing-origins");
            }
            if (listD != null) {
                for (String str2 : listD) {
                    if (i0Var.q == null) {
                        i0Var.q = new CopyOnWriteArrayList();
                    }
                    if (!str2.isEmpty()) {
                        i0Var.q.add(str2);
                    }
                }
            }
            Iterator it3 = bVar.d("context-tags").iterator();
            while (it3.hasNext()) {
                i0Var.r.add((String) it3.next());
            }
            i0Var.s = bVar.getProperty("proguard-uuid");
            Iterator it4 = bVar.d("bundle-ids").iterator();
            while (it4.hasNext()) {
                i0Var.A.add((String) it4.next());
            }
            i0Var.t = bVar.b("idle-timeout");
            i0Var.u = bVar.b("shutdown-timeout-millis");
            i0Var.v = bVar.b("session-flush-timeout-millis");
            String property10 = bVar.getProperty("ignored-errors");
            i0Var.x = property10 != null ? Arrays.asList(property10.split(",")) : null;
            i0Var.B = bVar.a("enabled");
            i0Var.C = bVar.a("enable-pretty-serialization-output");
            i0Var.J = bVar.a("send-modules");
            i0Var.K = bVar.a("send-default-pii");
            String property11 = bVar.getProperty("ignored-checkins");
            i0Var.H = property11 != null ? Arrays.asList(property11.split(",")) : null;
            String property12 = bVar.getProperty("ignored-transactions");
            i0Var.I = property12 != null ? Arrays.asList(property12.split(",")) : null;
            i0Var.L = bVar.a("enable-backpressure-handling");
            i0Var.M = bVar.a("enable-database-transaction-tracing");
            i0Var.N = bVar.a("enable-cache-tracing");
            i0Var.O = bVar.a("enable-queue-tracing");
            i0Var.P = bVar.a("global-hub-mode");
            i0Var.R = bVar.a("capture-open-telemetry-events");
            i0Var.E = bVar.a("logs.enabled");
            i0Var.F = bVar.a("metrics.enabled");
            for (String str3 : bVar.d("ignored-exceptions-for-type")) {
                try {
                    Class<?> cls = Class.forName(str3);
                    if (Throwable.class.isAssignableFrom(cls)) {
                        i0Var.w.add(cls);
                    } else {
                        logger.t(r5.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", new Object[]{str3, str3});
                    }
                } catch (ClassNotFoundException unused4) {
                    logger.t(r5.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", new Object[]{str3, str3});
                }
            }
            Long lB = bVar.b("cron.default-checkin-margin");
            Long lB2 = bVar.b("cron.default-max-runtime");
            String property13 = bVar.getProperty("cron.default-timezone");
            Long lB3 = bVar.b("cron.default-failure-issue-threshold");
            Long lB4 = bVar.b("cron.default-recovery-threshold");
            if (lB != null || lB2 != null || property13 != null || lB3 != null || lB4 != null) {
                h6 h6Var = new h6();
                h6Var.a = lB;
                h6Var.b = lB2;
                h6Var.c = property13;
                h6Var.d = lB3;
                h6Var.e = lB4;
                i0Var.X = h6Var;
            }
            i0Var.V = bVar.a("enable-strict-trace-continuation");
            i0Var.W = bVar.getProperty("org-id");
            i0Var.D = bVar.a("enable-spotlight");
            i0Var.G = bVar.getProperty("spotlight-connection-url");
            String property14 = bVar.getProperty("profile-session-sample-rate");
            if (property14 != null) {
                try {
                    dValueOf4 = Double.valueOf(property14);
                } catch (NumberFormatException unused5) {
                }
            }
            i0Var.S = dValueOf4;
            i0Var.T = bVar.getProperty("profiling-traces-dir-path");
            String property15 = bVar.getProperty("profile-lifecycle");
            if (property15 != null && !property15.isEmpty()) {
                i0Var.U = u3.valueOf(property15.toUpperCase());
            }
            sentryAndroidOptions.merge(i0Var);
        }
        String dsn = sentryAndroidOptions.getDsn();
        if (!sentryAndroidOptions.isEnabled() || (dsn != null && dsn.isEmpty())) {
            a();
            return false;
        }
        if (dsn != null) {
            sentryAndroidOptions.retrieveParsedDsn();
            return true;
        }
        p70.s("DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.");
        return false;
    }

    public static z3 i() {
        return c().s().l().getReplayController();
    }
}
