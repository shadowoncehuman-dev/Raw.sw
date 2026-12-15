package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s4 implements l2 {
    public Double A;
    public String B;
    public boolean C;
    public boolean D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public u3 J;
    public ConcurrentHashMap K;
    public boolean x;
    public Double y;
    public boolean z;

    public s4(SentryAndroidOptions sentryAndroidOptions, x3 x3Var) {
        this.z = ((Boolean) x3Var.a).booleanValue();
        this.A = (Double) x3Var.b;
        this.x = ((Boolean) x3Var.d).booleanValue();
        this.y = (Double) x3Var.e;
        this.F = sentryAndroidOptions.getInternalTracesSampler().b(io.sentry.util.o.a().c());
        this.B = sentryAndroidOptions.getProfilingTracesDirPath();
        this.C = sentryAndroidOptions.isProfilingEnabled();
        this.D = sentryAndroidOptions.isContinuousProfilingEnabled();
        this.J = sentryAndroidOptions.getProfileLifecycle();
        this.E = sentryAndroidOptions.getProfilingTracesHz();
        this.G = sentryAndroidOptions.isEnableAppStartProfiling();
        this.H = sentryAndroidOptions.isStartProfilerOnAppStart();
        this.I = sentryAndroidOptions.isEnableLegacyProfiling();
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("profile_sampled").v(iLogger, Boolean.valueOf(this.x));
        n3Var.y("profile_sample_rate").v(iLogger, this.y);
        n3Var.y("continuous_profile_sampled").v(iLogger, Boolean.valueOf(this.F));
        n3Var.y("trace_sampled").v(iLogger, Boolean.valueOf(this.z));
        n3Var.y("trace_sample_rate").v(iLogger, this.A);
        n3Var.y("profiling_traces_dir_path").v(iLogger, this.B);
        n3Var.y("is_profiling_enabled").v(iLogger, Boolean.valueOf(this.C));
        n3Var.y("is_continuous_profiling_enabled").v(iLogger, Boolean.valueOf(this.D));
        n3Var.y("profile_lifecycle").v(iLogger, this.J.name());
        n3Var.y("profiling_traces_hz").v(iLogger, Integer.valueOf(this.E));
        n3Var.y("is_enable_app_start_profiling").v(iLogger, Boolean.valueOf(this.G));
        n3Var.y("is_start_profiler_on_app_start").v(iLogger, Boolean.valueOf(this.H));
        n3Var.y("enable_legacy_profiling").v(iLogger, Boolean.valueOf(this.I));
        ConcurrentHashMap concurrentHashMap = this.K;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.K, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
