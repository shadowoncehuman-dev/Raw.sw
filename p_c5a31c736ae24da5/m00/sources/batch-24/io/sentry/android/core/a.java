package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemClock;
import io.sentry.ILogger;
import io.sentry.h5;
import io.sentry.p4;
import io.sentry.r4;
import io.sentry.r5;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends Thread {
    public final io.sentry.a2 A;
    public final long B;
    public final long C;
    public final ILogger D;
    public volatile long E;
    public final AtomicBoolean F;
    public final Context G;
    public final p4 H;
    public final boolean x;
    public final m60 y;
    public final t0 z;

    public a(long j, boolean z, m60 m60Var, ILogger iLogger, Context context) {
        io.sentry.a2 a2Var = new io.sentry.a2(9);
        t0 t0Var = new t0(2);
        super("|ANR-WatchDog|");
        this.E = 0L;
        this.F = new AtomicBoolean(false);
        this.A = a2Var;
        this.C = j;
        this.B = 500L;
        this.x = z;
        this.y = m60Var;
        this.D = iLogger;
        this.z = t0Var;
        this.G = context;
        this.H = new p4(this, a2Var);
        if (j >= 1000) {
            return;
        }
        jf4.m("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", new Object[]{1000L});
        throw null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        this.H.run();
        while (!isInterrupted()) {
            ((Handler) this.z.x).post(this.H);
            try {
                Thread.sleep(this.B);
                this.A.getClass();
                if (SystemClock.uptimeMillis() - this.E > this.C) {
                    if (this.x || !(Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        ActivityManager activityManager = (ActivityManager) this.G.getSystemService("activity");
                        if (activityManager != null) {
                            try {
                                processesInErrorState = activityManager.getProcessesInErrorState();
                            } catch (Throwable th) {
                                this.D.m(r5.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th);
                                processesInErrorState = null;
                            }
                            if (processesInErrorState != null) {
                                Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (it.next().condition == 2) {
                                        }
                                    }
                                }
                            }
                        }
                        if (this.F.compareAndSet(false, true)) {
                            ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(pa3.m(new StringBuilder("Application Not Responding for at least "), this.C, " ms."), ((Handler) this.z.x).getLooper().getThread());
                            m60 m60Var = this.y;
                            Object obj = m60Var.y;
                            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) m60Var.z;
                            a aVar = AnrIntegration.B;
                            sentryAndroidOptions.getLogger().t(r5.INFO, "ANR triggered with message: %s", applicationNotResponding.getMessage());
                            boolean zEquals = Boolean.TRUE.equals(h0.B.A);
                            String strConcat = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
                            if (zEquals) {
                                strConcat = "Background ".concat(strConcat);
                            }
                            Thread thread = applicationNotResponding.x;
                            ApplicationNotResponding applicationNotResponding2 = thread == null ? new ApplicationNotResponding(strConcat) : new ApplicationNotResponding(strConcat, thread);
                            io.sentry.protocol.o oVar = new io.sentry.protocol.o();
                            oVar.x = "ANR";
                            h5 h5Var = new h5(new io.sentry.exception.a(oVar, applicationNotResponding2, thread, true));
                            h5Var.R = r5.ERROR;
                            r4.c().y(h5Var, io.sentry.util.c.f(new z(zEquals)));
                        }
                    } else {
                        this.D.t(r5.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.F.set(true);
                    }
                }
            } catch (InterruptedException e) {
                try {
                    Thread.currentThread().interrupt();
                    this.D.t(r5.WARNING, "Interrupted: %s", e.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.D.t(r5.WARNING, "Failed to interrupt due to SecurityException: %s", e.getMessage());
                    return;
                }
            }
        }
    }
}
