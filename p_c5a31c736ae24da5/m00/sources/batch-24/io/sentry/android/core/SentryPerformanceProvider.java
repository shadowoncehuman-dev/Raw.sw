package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.ILogger;
import io.sentry.j5;
import io.sentry.m7;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s4;
import io.sentry.x3;
import io.sentry.z6;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SentryPerformanceProvider extends z0 {
    public static final long B = SystemClock.uptimeMillis();
    public static final /* synthetic */ int C = 0;
    public final o0 A;
    public Application y;
    public final ILogger z;

    public SentryPerformanceProvider() {
        t0 t0Var = new t0(1);
        this.z = t0Var;
        this.A = new o0(t0Var);
    }

    public final void a(Context context, s4 s4Var, io.sentry.android.core.performance.f fVar) {
        boolean z = s4Var.F;
        ILogger iLogger = this.z;
        if (!z) {
            iLogger.t(r5.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        i iVar = new i(this.A, new io.sentry.android.core.internal.util.s(context.getApplicationContext(), iLogger, this.A), this.z, s4Var.B, s4Var.E, new z6(7, new j5()));
        fVar.F = null;
        fVar.G = iVar;
        iLogger.t(r5.DEBUG, "App start continuous profiling started.", new Object[0]);
        r6 r6VarEmpty = r6.empty();
        r6VarEmpty.setProfileSessionSampleRate(Double.valueOf(s4Var.F ? 1.0d : 0.0d));
        iVar.d(s4Var.J, new m7(r6VarEmpty));
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            a66.m("An applicationId is required to fulfill the manifest placeholder.");
        } else {
            super.attachInfo(context, providerInfo);
        }
    }

    public final void b(Context context, s4 s4Var, io.sentry.android.core.performance.f fVar) {
        boolean z = s4Var.z;
        x3 x3Var = new x3(Boolean.valueOf(z), s4Var.A, null, Boolean.valueOf(s4Var.x), s4Var.y);
        fVar.H = x3Var;
        boolean zBooleanValue = ((Boolean) x3Var.d).booleanValue();
        ILogger iLogger = this.z;
        if (!zBooleanValue || !z) {
            iLogger.t(r5.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        j5 j5Var = new j5();
        o0 o0Var = this.A;
        w wVar = new w(context, o0Var, new io.sentry.android.core.internal.util.s(context, iLogger, o0Var), this.z, s4Var.B, s4Var.C, s4Var.E, new z6(7, j5Var));
        fVar.G = null;
        fVar.F = wVar;
        iLogger.t(r5.DEBUG, "App start profiling started.", new Object[0]);
        wVar.start();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedReader, java.io.Reader] */
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        ?? CanRead;
        s4 s4VarC;
        io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
        Context context = getContext();
        fVarC.B.f(B);
        this.A.getClass();
        fVarC.A.f(Process.getStartUptimeMillis());
        if (context instanceof Application) {
            this.y = (Application) context;
        }
        Application application = this.y;
        if (application != null) {
            fVarC.f(application);
        }
        Context context2 = getContext();
        ILogger iLogger = this.z;
        if (context2 == null) {
            iLogger.t(r5.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return true;
        }
        File file = new File(new File(context2.getCacheDir(), "sentry"), "app_start_profiling_config");
        if (!file.exists() || (CanRead = file.canRead()) == 0) {
            return true;
        }
        try {
            try {
                CanRead = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    io.sentry.k2 k2Var = new io.sentry.k2(CanRead);
                    try {
                        s4VarC = io.sentry.f.c(k2Var, iLogger);
                        k2Var.close();
                        if (s4VarC == null) {
                            iLogger.t(r5.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            iLogger.t(r5.DEBUG, "Device is API 35+. Skipping legacy app-start profiling — Perfetto ProfilingManager will be initialized after Sentry.init().", new Object[0]);
                        } else if (!s4VarC.I) {
                            iLogger.t(r5.WARNING, "enableLegacyProfiling is disabled and device is below API 35. App start profiling will not start.", new Object[0]);
                        } else if (s4VarC.D && s4VarC.H) {
                            a(context2, s4VarC, fVarC);
                        } else if (!s4VarC.C) {
                            iLogger.t(r5.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                        } else if (s4VarC.G) {
                            b(context2, s4VarC, fVarC);
                        }
                        CanRead.close();
                        return true;
                    } catch (Throwable th) {
                        try {
                            k2Var.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    iLogger.m(r5.ERROR, "Error when deserializing", e);
                    s4VarC = null;
                }
            } catch (Throwable th3) {
                try {
                    CanRead.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (FileNotFoundException e2) {
            iLogger.m(r5.ERROR, "App start profiling config file not found. ", e2);
            return true;
        } catch (Throwable th5) {
            iLogger.m(r5.ERROR, "Error reading app start profiling config file. ", th5);
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        io.sentry.util.a aVar = io.sentry.android.core.performance.f.X;
        aVar.e();
        try {
            w wVar = io.sentry.android.core.performance.f.c().F;
            if (wVar != null) {
                wVar.close();
            }
            i iVar = io.sentry.android.core.performance.f.c().G;
            if (iVar != null) {
                iVar.a(true);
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

    public SentryPerformanceProvider(ILogger iLogger, o0 o0Var) {
        this.z = iLogger;
        this.A = o0Var;
    }
}
