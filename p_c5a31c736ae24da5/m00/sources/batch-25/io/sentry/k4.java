package io.sentry;

import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k4 implements g1 {
    public final e1 a;
    public final e1 b;
    public final e1 c;
    public final k4 d;
    public final o e;
    public final n f;
    public final d g;

    public k4(e1 e1Var, e1 e1Var2, e1 e1Var3, k4 k4Var) {
        this.f = new n(e1Var3, e1Var2, e1Var);
        this.a = e1Var;
        this.b = e1Var2;
        this.c = e1Var3;
        this.d = k4Var;
        r6 r6VarL = l();
        io.sentry.util.c.s(r6VarL, "SentryOptions is required.");
        if (r6VarL.getDsn() == null || r6VarL.getDsn().isEmpty()) {
            p70.s("Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available.");
            throw null;
        }
        this.e = r6VarL.getCompositePerformanceCollector();
        this.g = new d(this);
    }

    public final void a(boolean z) {
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (w1 w1Var : l().getIntegrations()) {
                if (w1Var instanceof Closeable) {
                    try {
                        ((Closeable) w1Var).close();
                    } catch (Throwable th) {
                        l().getLogger().t(r5.WARNING, "Failed to close the integration {}.", new Object[]{w1Var, th});
                    }
                }
            }
            for (g0 g0Var : l().getEventProcessors()) {
                if (g0Var instanceof Closeable) {
                    try {
                        ((Closeable) g0Var).close();
                    } catch (Throwable th2) {
                        l().getLogger().t(r5.WARNING, "Failed to close the event processor {}.", new Object[]{g0Var, th2});
                    }
                }
            }
            boolean zIsEnabled = isEnabled();
            n nVar = this.f;
            if (zIsEnabled) {
                try {
                    nVar.b(null).clear();
                } catch (Throwable th3) {
                    l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th3);
                }
            } else {
                l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            j4 j4Var = j4.ISOLATION;
            if (isEnabled()) {
                try {
                    nVar.b(j4Var).clear();
                } catch (Throwable th4) {
                    l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th4);
                }
            } else {
                l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            l().getBackpressureMonitor().close();
            l().getTransactionProfiler().close();
            l().getContinuousProfiler().a(true);
            l().getCompositePerformanceCollector().close();
            l().getConnectionStatusProvider().close();
            if (!z) {
                l().getTimerExecutorService().a(l().getShutdownTimeoutMillis());
            }
            k1 executorService = l().getExecutorService();
            if (z) {
                try {
                    executorService.submit(new wp5(this, 22, executorService));
                } catch (RejectedExecutionException e) {
                    l().getLogger().m(r5.WARNING, "Failed to submit executor service shutdown task during restart. Shutting down synchronously.", e);
                    executorService.a(l().getShutdownTimeoutMillis());
                }
            } else {
                executorService.a(l().getShutdownTimeoutMillis());
            }
            j4 j4Var2 = j4.CURRENT;
            if (isEnabled()) {
                try {
                    nVar.b(j4Var2).F().a(z);
                } catch (Throwable th5) {
                    l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th5);
                }
            } else {
                l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            j4 j4Var3 = j4.ISOLATION;
            if (isEnabled()) {
                try {
                    nVar.b(j4Var3).F().a(z);
                } catch (Throwable th6) {
                    l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th6);
                }
            } else {
                l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            j4 j4Var4 = j4.GLOBAL;
            if (!isEnabled()) {
                l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                return;
            }
            try {
                nVar.b(j4Var4).F().a(z);
            } catch (Throwable th7) {
                l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th7);
            }
        } catch (Throwable th8) {
            l().getLogger().m(r5.ERROR, "Error while closing the Scopes.", th8);
        }
    }

    public final void b(long j) {
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f.F().b(j);
        } catch (Throwable th) {
            l().getLogger().m(r5.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    public final io.sentry.transport.p c() {
        return this.f.F().c();
    }

    /* JADX INFO: renamed from: clone, reason: from bridge method before code generation */
    public final z0 m4clone() {
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Disabled Scopes cloned.", new Object[0]);
        }
        return new q0((k4) w("scopes clone"));
    }

    public final boolean d() {
        return this.f.F().d();
    }

    public final void e(String str, Boolean bool) {
        this.f.e(str, bool);
    }

    public final void f(g gVar, l0 l0Var) {
        if (isEnabled()) {
            this.f.f(gVar, l0Var);
        } else {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        }
    }

    public final io.sentry.protocol.w g(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return wVar;
        }
        try {
            io.sentry.protocol.w wVarG = this.f.F().g(cVar, l0Var);
            return wVarG != null ? wVarG : wVar;
        } catch (Throwable th) {
            l().getLogger().m(r5.ERROR, "Error while capturing envelope.", th);
            return wVar;
        }
    }

    public final io.sentry.protocol.w h(s3 s3Var) {
        io.sentry.util.c.s(s3Var, "profilingContinuousData is required");
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return wVar;
        }
        try {
            return this.f.F().h(s3Var);
        } catch (Throwable th) {
            l().getLogger().m(r5.ERROR, "Error while capturing profile chunk with id: " + s3Var.z, th);
            return wVar;
        }
    }

    public final q1 i(n7 n7Var, o7 o7Var) {
        Double dValueOf;
        n7Var.F = o7Var.d;
        boolean zIsEnabled = isEnabled();
        boolean z = false;
        q1 q1VarA = j3.a;
        if (!zIsEnabled) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        } else if (io.sentry.util.p.a(n7Var.F, l().getIgnoredSpanOrigins())) {
            l().getLogger().t(r5.DEBUG, "Returning no-op for span origin %s as the SDK has been configured to ignore it", new Object[]{n7Var.F});
        } else if (!l().getInstrumenter().equals(n7Var.I)) {
            l().getLogger().t(r5.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", new Object[]{n7Var.I, l().getInstrumenter()});
        } else if (l().isTracingEnabled()) {
            c cVar = n7Var.J;
            if (cVar == null || (dValueOf = cVar.d) == null) {
                Double d = ((c) this.f.B().e).d;
                dValueOf = Double.valueOf(d == null ? 0.0d : d.doubleValue());
            }
            x3 x3VarA = l().getInternalTracesSampler().a(new io.sentry.internal.debugmeta.c(n7Var, dValueOf, 4, z));
            Boolean bool = (Boolean) x3VarA.a;
            n7Var.a(x3VarA);
            p1 spanFactory = l().getSpanFactory();
            if (bool.booleanValue() && l().isContinuousProfilingEnabled()) {
                u3 profileLifecycle = l().getProfileLifecycle();
                u3 u3Var = u3.TRACE;
                if (profileLifecycle == u3Var && n7Var.L.equals(io.sentry.protocol.w.y)) {
                    l().getContinuousProfiler().d(u3Var, l().getInternalTracesSampler());
                }
            }
            q1VarA = spanFactory.a(n7Var, this, o7Var, this.e);
            if (bool.booleanValue() && ((Boolean) x3VarA.d).booleanValue()) {
                r1 transactionProfiler = l().getTransactionProfiler();
                if (!transactionProfiler.isRunning()) {
                    transactionProfiler.start();
                    transactionProfiler.a(q1VarA);
                } else if (o7Var.e) {
                    transactionProfiler.a(q1VarA);
                }
            }
        } else {
            l().getLogger().t(r5.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        }
        if (g4.ON == o7Var.b) {
            q1VarA.l();
        }
        return q1VarA;
    }

    public final boolean isEnabled() {
        return this.f.F().isEnabled();
    }

    public final g1 j() {
        return this.d;
    }

    public final Boolean k() {
        x4 x4Var = x4.d;
        String cacheDirPath = l().getCacheDirPath();
        boolean zIsEnableAutoSessionTracking = l().isEnableAutoSessionTracking();
        io.sentry.util.a aVar = x4Var.c;
        aVar.e();
        try {
            if (x4Var.a) {
                Boolean bool = x4Var.b;
                aVar.close();
                return bool;
            }
            if (cacheDirPath == null) {
                aVar.close();
                return null;
            }
            boolean z = true;
            x4Var.a = true;
            File file = new File(cacheDirPath, "last_crash");
            File file2 = new File(cacheDirPath, ".sentry-native/last_crash");
            try {
                try {
                    if (file.exists()) {
                        file.delete();
                    } else if (!file2.exists()) {
                        z = false;
                    } else if (!zIsEnableAutoSessionTracking) {
                        file2.delete();
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            x4Var.b = Boolean.valueOf(z);
            aVar.close();
            return x4Var.b;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final r6 l() {
        return this.f.a.l();
    }

    public final q1 n() {
        if (isEnabled()) {
            return this.f.n();
        }
        l().getLogger().t(r5.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    public final void o(j4 j4Var, h4 h4Var) {
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            h4Var.l(this.f.b(j4Var));
        } catch (Throwable th) {
            l().getLogger().m(r5.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    public final io.sentry.protocol.w p(t6 t6Var, l0 l0Var) {
        e1 e1Var = this.f;
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return wVar;
        }
        try {
            return e1Var.F().i(t6Var, e1Var, l0Var);
        } catch (Throwable th) {
            l().getLogger().m(r5.ERROR, "Error while capturing replay", th);
            return wVar;
        }
    }

    public final void q() {
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        n nVar = this.f;
        d7 d7VarQ = nVar.q();
        if (d7VarQ != null) {
            nVar.F().e(d7VarQ, io.sentry.util.c.f(new io.sentry.hints.j()));
        }
    }

    public final void r() {
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        n nVar = this.f;
        io.sentry.internal.debugmeta.c cVarR = nVar.r();
        if (cVarR == null) {
            l().getLogger().t(r5.WARNING, "Session could not be started.", new Object[0]);
            return;
        }
        d7 d7Var = (d7) cVarR.y;
        if (d7Var != null) {
            nVar.F().e(d7Var, io.sentry.util.c.f(new io.sentry.hints.j()));
        }
        nVar.F().e((d7) cVarR.z, io.sentry.util.c.f(new io.sentry.hints.j()));
    }

    public final e1 s() {
        return this.a;
    }

    public final y0 t() {
        return this.g;
    }

    public final io.sentry.protocol.w u(io.sentry.exception.a aVar, l0 l0Var) {
        io.sentry.protocol.w wVarK = io.sentry.protocol.w.y;
        boolean zIsEnabled = isEnabled();
        e1 e1Var = this.f;
        if (zIsEnabled) {
            try {
                h5 h5Var = new h5(aVar);
                e1Var.L(h5Var);
                wVarK = e1Var.F().k(h5Var, e1Var, l0Var);
            } catch (Throwable th) {
                l().getLogger().m(r5.ERROR, "Error while capturing exception: " + aVar.getMessage(), th);
            }
        } else {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'captureException' call is a no-op.", new Object[0]);
        }
        e1Var.Q(wVarK);
        return wVarK;
    }

    public final io.sentry.protocol.w v(io.sentry.protocol.f0 f0Var, l7 l7Var, l0 l0Var, v3 v3Var) {
        Throwable th;
        io.sentry.protocol.f0 f0Var2;
        e1 e1Var = this.f;
        ArrayList arrayList = f0Var.P;
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return wVar;
        }
        if (f0Var.O == null) {
            l().getLogger().t(r5.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", new Object[]{f0Var.x});
            return wVar;
        }
        Boolean bool = Boolean.TRUE;
        f7 f7VarJ = f0Var.y.j();
        x3 x3Var = f7VarJ == null ? null : f7VarJ.A;
        if (!bool.equals(Boolean.valueOf(x3Var != null ? ((Boolean) x3Var.a).booleanValue() : false))) {
            l().getLogger().t(r5.DEBUG, "Transaction %s was dropped due to sampling decision.", new Object[]{f0Var.x});
            if (l().getBackpressureMonitor().a() > 0) {
                io.sentry.clientreport.f clientReportRecorder = l().getClientReportRecorder();
                io.sentry.clientreport.d dVar = io.sentry.clientreport.d.BACKPRESSURE;
                clientReportRecorder.a(dVar, p.Transaction);
                l().getClientReportRecorder().r(dVar, p.Span, arrayList.size() + 1);
                return wVar;
            }
            io.sentry.clientreport.f clientReportRecorder2 = l().getClientReportRecorder();
            io.sentry.clientreport.d dVar2 = io.sentry.clientreport.d.SAMPLE_RATE;
            clientReportRecorder2.a(dVar2, p.Transaction);
            l().getClientReportRecorder().r(dVar2, p.Span, arrayList.size() + 1);
            return wVar;
        }
        try {
            f0Var2 = f0Var;
            try {
                return e1Var.F().j(f0Var2, l7Var, e1Var, l0Var, v3Var);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                l().getLogger().m(r5.ERROR, "Error while capturing transaction with id: " + f0Var2.x, th3);
                return wVar;
            }
        } catch (Throwable th4) {
            th = th4;
            f0Var2 = f0Var;
        }
    }

    public final g1 w(String str) {
        return new k4(this.a.m6clone(), this.b.m6clone(), this.c, this);
    }

    public final boolean x(g1 g1Var) {
        if (g1Var == null) {
            return false;
        }
        if (this == g1Var) {
            return true;
        }
        if (g1Var.j() != null) {
            return x(g1Var.j());
        }
        return false;
    }

    public final io.sentry.protocol.w y(h5 h5Var, l0 l0Var) {
        e1 e1Var = this.f;
        io.sentry.protocol.w wVarK = io.sentry.protocol.w.y;
        if (!isEnabled()) {
            l().getLogger().t(r5.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            l0Var.d(Boolean.TRUE, "sentry:captureFailed");
            return wVarK;
        }
        try {
            e1Var.L(h5Var);
            wVarK = e1Var.F().k(h5Var, e1Var, l0Var);
            e1Var.Q(wVarK);
            return wVarK;
        } catch (Throwable th) {
            l().getLogger().m(r5.ERROR, "Error while capturing event with id: " + h5Var.x, th);
            l0Var.d(Boolean.TRUE, "sentry:captureFailed");
            return wVarK;
        }
    }
}
