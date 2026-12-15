package io.sentry.android.core;

import android.net.TrafficStats;
import android.util.Log;
import io.sentry.ILogger;
import io.sentry.r5;
import io.sentry.w4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v implements io.sentry.n1, d1, ILogger, io.sentry.logger.b, io.sentry.metrics.b {
    public static final v x = new v();
    public static final v y = new v();

    @Override // io.sentry.n1
    public void a() {
        TrafficStats.clearThreadStatsTag();
    }

    @Override // io.sentry.n1
    public void b() {
        TrafficStats.setThreadStatsTag(61441);
    }

    @Override // io.sentry.logger.b
    public io.sentry.logger.a c(SentryAndroidOptions sentryAndroidOptions, w4 w4Var) {
        n nVar = new n(sentryAndroidOptions, w4Var, 0);
        h0.B.e(nVar);
        return nVar;
    }

    @Override // io.sentry.ILogger
    public void k(r5 r5Var, Throwable th, String str, Object... objArr) {
        if (objArr.length == 0) {
            m(r5Var, str, th);
        } else {
            m(r5Var, String.format(str, objArr), th);
        }
    }

    @Override // io.sentry.ILogger
    public void m(r5 r5Var, String str, Throwable th) {
        Log.wtf("Sentry", str, th);
    }

    @Override // io.sentry.ILogger
    public void t(r5 r5Var, String str, Object... objArr) {
        if (objArr.length == 0) {
            Log.println(7, "Sentry", str);
        } else {
            Log.println(7, "Sentry", String.format(str, objArr));
        }
    }

    @Override // io.sentry.ILogger
    public boolean x(r5 r5Var) {
        return true;
    }

    @Override // io.sentry.metrics.b
    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public io.sentry.metrics.a mo253c(SentryAndroidOptions sentryAndroidOptions, w4 w4Var) {
        p pVar = new p(sentryAndroidOptions, w4Var, 1);
        h0.B.e(pVar);
        return pVar;
    }
}
