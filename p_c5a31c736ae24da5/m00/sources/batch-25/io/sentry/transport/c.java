package io.sentry.transport;

import io.sentry.ILogger;
import io.sentry.a5;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.f5;
import io.sentry.l0;
import io.sentry.o0;
import io.sentry.p7;
import io.sentry.r5;
import io.sentry.y4;
import io.sentry.z;
import io.sentry.z4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements g {
    public final p A;
    public final h B;
    public final e C;
    public volatile b D;
    public final n x;
    public final io.sentry.cache.d y;
    public final SentryAndroidOptions z;

    /* JADX WARN: Type inference failed for: r3v0, types: [io.sentry.transport.a] */
    public c(SentryAndroidOptions sentryAndroidOptions, p pVar, h hVar, io.sentry.internal.debugmeta.c cVar) {
        int maxQueueSize = sentryAndroidOptions.getMaxQueueSize();
        final io.sentry.cache.d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
        final ILogger logger = sentryAndroidOptions.getLogger();
        z4 dateProvider = sentryAndroidOptions.getDateProvider();
        n nVar = new n(maxQueueSize, new o0(4), new RejectedExecutionHandler() { // from class: io.sentry.transport.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                if (runnable instanceof b) {
                    b bVar = (b) runnable;
                    l0 l0Var = bVar.y;
                    if (!io.sentry.util.c.j(l0Var, io.sentry.hints.d.class)) {
                        envelopeDiskCache.q(bVar.x, l0Var);
                    }
                    Object objB = l0Var.b("sentry:typeCheckHint");
                    if (io.sentry.hints.k.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB != null) {
                        ((io.sentry.hints.k) objB).b(false);
                    }
                    Object objB2 = l0Var.b("sentry:typeCheckHint");
                    if (io.sentry.hints.h.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB2 != null) {
                        ((io.sentry.hints.h) objB2).c(true);
                    }
                    logger.t(r5.WARNING, "Envelope rejected", new Object[0]);
                }
            }
        }, logger, dateProvider);
        e eVar = new e(sentryAndroidOptions, cVar, pVar);
        this.D = null;
        this.x = nVar;
        io.sentry.cache.d envelopeDiskCache2 = sentryAndroidOptions.getEnvelopeDiskCache();
        io.sentry.util.c.s(envelopeDiskCache2, "envelopeCache is required");
        this.y = envelopeDiskCache2;
        this.z = sentryAndroidOptions;
        this.A = pVar;
        io.sentry.util.c.s(hVar, "transportGate is required");
        this.B = hVar;
        this.C = eVar;
    }

    @Override // io.sentry.transport.g
    public final void a(boolean z) {
        this.A.close();
        this.x.shutdown();
        this.z.getLogger().t(r5.DEBUG, "Shutting down", new Object[0]);
        if (z) {
            return;
        }
        try {
            long flushTimeoutMillis = this.z.getFlushTimeoutMillis();
            if (this.x.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.z.getLogger().t(r5.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
            this.x.shutdownNow();
            if (this.D != null) {
                this.x.getRejectedExecutionHandler().rejectedExecution(this.D, this.x);
            }
        } catch (InterruptedException unused) {
            this.z.getLogger().t(r5.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.transport.g
    public final void b(long j) {
        n nVar = this.x;
        nVar.getClass();
        try {
            ((q) nVar.B.x).tryAcquireSharedNanos(1, TimeUnit.MILLISECONDS.toNanos(j));
        } catch (InterruptedException e) {
            nVar.z.m(r5.ERROR, "Failed to wait till idle", e);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.transport.g
    public final p c() {
        return this.A;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(false);
    }

    @Override // io.sentry.transport.g
    public final boolean d() {
        boolean z;
        Iterator it = this.A.z.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (!((io.sentry.time.a) it.next()).b()) {
                z = true;
                break;
            }
        }
        n nVar = this.x;
        y4 y4Var = nVar.y;
        return (z || (y4Var != null && (nVar.A.now().b(y4Var) > 2000000000L ? 1 : (nVar.A.now().b(y4Var) == 2000000000L ? 0 : -1)) < 0)) ? false : true;
    }

    @Override // io.sentry.transport.g
    public final void g0(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        io.sentry.cache.d dVar;
        boolean z;
        io.sentry.internal.debugmeta.c cVarZ;
        List listSingletonList;
        Iterable<f5> iterable = (Iterable) cVar.z;
        boolean zJ = io.sentry.util.c.j(l0Var, io.sentry.hints.d.class);
        SentryAndroidOptions sentryAndroidOptions = this.z;
        io.sentry.cache.d dVar2 = this.y;
        if (zJ) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Captured Envelope is already cached", new Object[0]);
            dVar = i.x;
            z = true;
        } else {
            dVar = dVar2;
            z = false;
        }
        p pVar = this.A;
        SentryAndroidOptions sentryAndroidOptions2 = pVar.y;
        ArrayList arrayList = null;
        for (f5 f5Var : iterable) {
            String itemType = f5Var.a.B.getItemType();
            itemType.getClass();
            switch (itemType) {
                case "attachment":
                    listSingletonList = Collections.singletonList(io.sentry.p.Attachment);
                    break;
                case "replay_video":
                    listSingletonList = Collections.singletonList(io.sentry.p.Replay);
                    break;
                case "profile_chunk":
                    listSingletonList = Arrays.asList(io.sentry.p.ProfileChunkUi, io.sentry.p.ProfileChunk);
                    break;
                case "profile":
                    listSingletonList = Collections.singletonList(io.sentry.p.Profile);
                    break;
                case "feedback":
                    listSingletonList = Collections.singletonList(io.sentry.p.Feedback);
                    break;
                case "log":
                    listSingletonList = Arrays.asList(io.sentry.p.LogItem, io.sentry.p.LogByte);
                    break;
                case "span":
                    listSingletonList = Collections.singletonList(io.sentry.p.Span);
                    break;
                case "event":
                    listSingletonList = Collections.singletonList(io.sentry.p.Error);
                    break;
                case "trace_metric":
                    listSingletonList = Arrays.asList(io.sentry.p.TraceMetric, io.sentry.p.TraceMetricByte);
                    break;
                case "check_in":
                    listSingletonList = Collections.singletonList(io.sentry.p.Monitor);
                    break;
                case "session":
                    listSingletonList = Collections.singletonList(io.sentry.p.Session);
                    break;
                case "transaction":
                    listSingletonList = Collections.singletonList(io.sentry.p.Transaction);
                    break;
                default:
                    listSingletonList = Collections.singletonList(io.sentry.p.Unknown);
                    break;
            }
            Iterator it = listSingletonList.iterator();
            while (it.hasNext()) {
                if (pVar.i((io.sentry.p) it.next())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(f5Var);
                    sentryAndroidOptions2.getClientReportRecorder().u(io.sentry.clientreport.d.RATELIMIT_BACKOFF, f5Var);
                    break;
                }
            }
        }
        if (arrayList != null) {
            sentryAndroidOptions2.getLogger().t(r5.WARNING, "%d envelope items will be dropped due rate limiting.", new Object[]{Integer.valueOf(arrayList.size())});
            ArrayList arrayList2 = new ArrayList();
            for (f5 f5Var2 : iterable) {
                if (!arrayList.contains(f5Var2)) {
                    arrayList2.add(f5Var2);
                }
            }
            if (arrayList2.isEmpty()) {
                sentryAndroidOptions2.getLogger().t(r5.WARNING, "Envelope discarded due all items rate limited.", new Object[0]);
                Object objB = l0Var.b("sentry:typeCheckHint");
                if (io.sentry.hints.k.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB != null) {
                    ((io.sentry.hints.k) objB).b(false);
                }
                Object objB2 = l0Var.b("sentry:typeCheckHint");
                if (io.sentry.hints.h.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB2 != null) {
                    ((io.sentry.hints.h) objB2).c(false);
                }
                Object objB3 = l0Var.b("sentry:typeCheckHint");
                if (io.sentry.hints.c.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB3 != null) {
                    ((io.sentry.hints.c) objB3).x.countDown();
                    sentryAndroidOptions2.getLogger().t(r5.DEBUG, "Disk flush envelope fired due to rate limit", new Object[0]);
                }
                cVarZ = null;
            } else {
                cVarZ = new io.sentry.internal.debugmeta.c((a5) cVar.y, arrayList2);
            }
        } else {
            cVarZ = cVar;
        }
        if (cVarZ == null) {
            if (z) {
                dVar2.u0(cVar);
                return;
            }
            return;
        }
        if (p7.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
            cVarZ = sentryAndroidOptions.getClientReportRecorder().z(cVarZ);
        }
        Future futureSubmit = this.x.submit(new b(this, cVarZ, l0Var, dVar));
        if (futureSubmit != null && futureSubmit.isCancelled()) {
            sentryAndroidOptions.getClientReportRecorder().o(io.sentry.clientreport.d.QUEUE_OVERFLOW, cVarZ);
            return;
        }
        Object objB4 = l0Var.b("sentry:typeCheckHint");
        if (!z.class.isInstance(l0Var.b("sentry:typeCheckHint")) || objB4 == null) {
            return;
        }
        z zVar = (z) objB4;
        zVar.D.add(zVar.C);
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Envelope enqueued", new Object[0]);
    }
}
