package io.sentry.android.core;

import android.os.Bundle;
import android.os.ProfilingResult;
import android.os.SystemClock;
import io.sentry.ILogger;
import io.sentry.a3;
import io.sentry.m7;
import io.sentry.p3;
import io.sentry.p4;
import io.sentry.r3;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.u3;
import io.sentry.y4;
import io.sentry.z5;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t1 implements io.sentry.v0, io.sentry.transport.o {
    public final s1 B;
    public io.sentry.g1 D;
    public io.sentry.o E;
    public Future F;
    public io.sentry.protocol.w G;
    public io.sentry.protocol.w H;
    public final AtomicBoolean I;
    public y4 J;
    public boolean K;
    public boolean L;
    public boolean M;
    public int N;
    public final io.sentry.util.a O;
    public final ArrayDeque P;
    public final io.sentry.util.a Q;
    public final ILogger x;
    public final q y;
    public final r z;
    public x1 A = null;
    public boolean C = false;

    public t1(ILogger iLogger, io.sentry.android.core.internal.util.s sVar, q qVar, r rVar) {
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        this.G = wVar;
        this.H = wVar;
        this.I = new AtomicBoolean(false);
        this.J = new z5();
        this.K = true;
        this.L = false;
        this.M = false;
        this.N = 0;
        this.O = new io.sentry.util.a();
        this.P = new ArrayDeque(10);
        this.Q = new io.sentry.util.a();
        this.x = iLogger;
        this.B = new s1(sVar);
        this.y = qVar;
        this.z = rVar;
    }

    @Override // io.sentry.transport.o
    public final void K(io.sentry.transport.p pVar) {
        if (pVar.i(io.sentry.p.All) || pVar.i(io.sentry.p.ProfileChunkUi)) {
            io.sentry.util.a aVar = this.O;
            aVar.e();
            try {
                this.x.t(r5.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                j(false);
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
    }

    @Override // io.sentry.v0
    public final void a(boolean z) {
        io.sentry.profiling.c cVar;
        io.sentry.util.a aVar = this.O;
        aVar.e();
        try {
            this.N = 0;
            this.L = true;
            if (z) {
                this.I.set(true);
                j(false);
                io.sentry.util.a aVar2 = this.Q;
                aVar2.e();
                try {
                    io.sentry.android.core.internal.profiling.a aVar3 = (io.sentry.android.core.internal.profiling.a) this.P.peekLast();
                    if (aVar3 != null) {
                        synchronized (aVar3) {
                            cVar = aVar3.d;
                        }
                        if (cVar == io.sentry.profiling.c.UNKNOWN) {
                            aVar3.a(io.sentry.profiling.c.NOT_RECORDED);
                        }
                    }
                    aVar2.close();
                } catch (Throwable th) {
                    try {
                        aVar2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            aVar.close();
        } catch (Throwable th3) {
            try {
                aVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // io.sentry.v0
    public final io.sentry.profiling.c b(io.sentry.protocol.w wVar, y4 y4Var, y4 y4Var2) {
        io.sentry.profiling.c cVar;
        io.sentry.util.a aVar = this.Q;
        aVar.e();
        try {
            boolean z = false;
            boolean z2 = false;
            for (io.sentry.android.core.internal.profiling.a aVar2 : this.P) {
                if (aVar2.a.equals(wVar)) {
                    if (!(y4Var2.b(aVar2.b) < 0)) {
                        y4 y4Var3 = aVar2.c;
                        if (y4Var3 != null) {
                            if (y4Var.b(y4Var3) > 0) {
                                continue;
                            }
                        }
                        synchronized (aVar2) {
                            cVar = aVar2.d;
                        }
                        io.sentry.profiling.c cVar2 = io.sentry.profiling.c.RECORDED;
                        if (cVar == cVar2) {
                            aVar.close();
                            return cVar2;
                        }
                        if (cVar == io.sentry.profiling.c.UNKNOWN) {
                            z = true;
                        } else {
                            z2 = true;
                        }
                    }
                }
            }
            if (z) {
                io.sentry.profiling.c cVar3 = io.sentry.profiling.c.UNKNOWN;
                aVar.close();
                return cVar3;
            }
            if (z2) {
                io.sentry.profiling.c cVar4 = io.sentry.profiling.c.NOT_RECORDED;
                aVar.close();
                return cVar4;
            }
            io.sentry.profiling.c cVar5 = io.sentry.profiling.c.UNKNOWN;
            aVar.close();
            return cVar5;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.v0
    public final void c(u3 u3Var) {
        io.sentry.util.a aVar = this.O;
        aVar.e();
        try {
            int i = r1.a[u3Var.ordinal()];
            if (i == 1) {
                int i2 = this.N - 1;
                this.N = i2;
                int iMax = Math.max(0, i2);
                this.N = iMax;
                if (iMax > 0) {
                    aVar.close();
                    return;
                }
                this.L = true;
            } else if (i == 2) {
                this.L = true;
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

    @Override // io.sentry.v0
    public final void d(u3 u3Var, m7 m7Var) {
        io.sentry.util.a aVar = this.O;
        aVar.e();
        try {
            if (this.K) {
                this.M = m7Var.b(io.sentry.util.o.a().c());
                this.K = false;
            }
            boolean z = this.M;
            ILogger iLogger = this.x;
            if (!z) {
                iLogger.t(r5.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                aVar.close();
                return;
            }
            int i = r1.a[u3Var.ordinal()];
            if (i == 1) {
                this.N = Math.max(0, this.N) + 1;
            } else if (i == 2 && g()) {
                iLogger.t(r5.WARNING, "Unexpected call to startProfiler(MANUAL) while profiler already running. Skipping.", new Object[0]);
                aVar.close();
                return;
            }
            if (!g()) {
                iLogger.t(r5.DEBUG, "Started Profiler.", new Object[0]);
                this.L = false;
                i();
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

    @Override // io.sentry.v0
    public final void e() {
        io.sentry.util.a aVar = this.O;
        aVar.e();
        try {
            this.K = true;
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

    @Override // io.sentry.v0
    public final io.sentry.protocol.w f() {
        io.sentry.util.a aVar = this.O;
        aVar.e();
        try {
            io.sentry.protocol.w wVar = this.G;
            aVar.close();
            return wVar;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean g() {
        io.sentry.util.a aVar = this.O;
        aVar.e();
        try {
            boolean z = this.C;
            aVar.close();
            return z;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final io.sentry.g1 h() {
        io.sentry.g1 g1Var = this.D;
        if (g1Var != null && g1Var != a3.b) {
            return g1Var;
        }
        io.sentry.g1 g1VarC = r4.c();
        if (g1VarC == a3.b) {
            this.x.t(r5.ERROR, "PerfettoContinuousProfiler: scopes not available. This is unexpected.", new Object[0]);
            return g1VarC;
        }
        this.D = g1VarC;
        this.E = g1VarC.l().getCompositePerformanceCollector();
        io.sentry.transport.p pVarC = g1VarC.c();
        if (pVarC != null) {
            pVarC.A.add(this);
        }
        return this.D;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [io.sentry.android.core.v1] */
    public final void i() {
        io.sentry.g1 g1VarH = h();
        io.sentry.transport.p pVarC = g1VarH.c();
        if (pVarC != null && (pVarC.i(io.sentry.p.All) || pVarC.i(io.sentry.p.ProfileChunkUi))) {
            this.x.t(r5.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            j(false);
            return;
        }
        if (g1VarH.l().getConnectionStatusProvider().b0() == io.sentry.s0.DISCONNECTED) {
            this.x.t(r5.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
            j(false);
            return;
        }
        this.J = g1VarH.l().getDateProvider().now();
        this.A = (x1) this.z.get();
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        if (wVar.equals(this.G)) {
            this.G = new io.sentry.protocol.w();
        }
        io.sentry.android.core.internal.profiling.a aVar = new io.sentry.android.core.internal.profiling.a(this.G, this.J);
        ArrayDeque arrayDeque = this.P;
        io.sentry.util.a aVar2 = this.Q;
        aVar2.e();
        try {
            if (arrayDeque.size() == 10) {
                arrayDeque.removeFirst();
            }
            arrayDeque.addLast(aVar);
            aVar2.close();
            final x1 x1Var = this.A;
            if (x1Var.h) {
                x1Var.a.t(r5.WARNING, "PerfettoProfiler was already started.", new Object[0]);
            } else {
                x1Var.h = true;
                if (x1Var.c == null) {
                    x1Var.a.t(r5.WARNING, "ProfilingManager is not available.", new Object[0]);
                } else {
                    x1Var.i = aVar;
                    Bundle bundle = new Bundle();
                    bundle.putInt("KEY_DURATION_MS", 60000);
                    bundle.putInt("KEY_FREQUENCY_HZ", 101);
                    try {
                        x1Var.c.requestProfiling(3, bundle, "sentry-profiling", x1Var.d, new wj(2), new Consumer() { // from class: io.sentry.android.core.v1
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                x1 x1Var2 = x1Var;
                                ProfilingResult profilingResult = (ProfilingResult) obj;
                                x1Var2.a.t(r5.DEBUG, "Perfetto ProfilingResult received: errorCode=%d, filePath=%s", Integer.valueOf(profilingResult.getErrorCode()), profilingResult.getResultFilePath());
                                io.sentry.android.core.internal.profiling.a aVar3 = x1Var2.i;
                                if (aVar3 != null && profilingResult.getErrorCode() != 0) {
                                    aVar3.a(io.sentry.profiling.c.NOT_RECORDED);
                                }
                                synchronized (x1Var2.e) {
                                    try {
                                        x1Var2.f = profilingResult;
                                        Consumer consumer = x1Var2.g;
                                        if (consumer != null) {
                                            consumer.accept(x1Var2.b(profilingResult));
                                            x1Var2.g = null;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        });
                        this.C = true;
                        if (this.H.equals(wVar)) {
                            this.H = new io.sentry.protocol.w();
                        }
                        s1 s1Var = this.B;
                        io.sentry.o oVar = this.E;
                        String strA = this.H.a();
                        s1Var.c = oVar;
                        s1Var.d = strA;
                        s1Var.h = SystemClock.elapsedRealtimeNanos();
                        s1Var.e.clear();
                        s1Var.f.clear();
                        s1Var.g.clear();
                        s1Var.b = s1Var.a.c(new t(1, s1Var));
                        if (oVar != null) {
                            oVar.a(strA);
                        }
                        try {
                            this.F = this.y.y.getExecutorService().b(new p4(8, this), 60000L);
                            return;
                        } catch (RejectedExecutionException e) {
                            this.x.m(r5.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e);
                            this.L = true;
                            return;
                        }
                    } catch (Throwable th) {
                        x1Var.a.m(r5.ERROR, "Failed to request Profiling.", th);
                        x1Var.i = null;
                    }
                }
            }
            io.sentry.util.a aVar3 = this.Q;
            aVar3.e();
            try {
                this.P.remove(aVar);
                aVar3.close();
                io.sentry.protocol.w wVar2 = io.sentry.protocol.w.y;
                this.G = wVar2;
                this.H = wVar2;
                this.x.t(r5.ERROR, "Failed to start Perfetto profiling.", new Object[0]);
            } catch (Throwable th2) {
                try {
                    aVar3.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            try {
                aVar2.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a0 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.sentry.o, java.lang.String] */
    public final void j(boolean z) {
        io.sentry.g1 g1Var;
        ?? r2;
        final io.sentry.android.core.internal.profiling.a aVar;
        String str;
        x1 x1Var = this.A;
        Future future = this.F;
        if (future != null) {
            future.cancel(false);
        }
        if (x1Var == null || !this.C) {
            io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
            this.G = wVar;
            this.H = wVar;
            return;
        }
        io.sentry.g1 g1VarH = h();
        final r6 r6VarL = g1VarH.l();
        s1 s1Var = this.B;
        s1Var.getClass();
        final HashMap map = new HashMap();
        s1Var.a.d(s1Var.b);
        s1Var.b = null;
        ConcurrentLinkedDeque concurrentLinkedDeque = s1Var.g;
        ConcurrentLinkedDeque concurrentLinkedDeque2 = s1Var.f;
        ConcurrentLinkedDeque concurrentLinkedDeque3 = s1Var.e;
        if (!concurrentLinkedDeque3.isEmpty()) {
            map.put("slow_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", new ArrayList(concurrentLinkedDeque3)));
        }
        if (!concurrentLinkedDeque2.isEmpty()) {
            map.put("frozen_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", new ArrayList(concurrentLinkedDeque2)));
        }
        if (!concurrentLinkedDeque.isEmpty()) {
            map.put("screen_frame_rates", new io.sentry.profilemeasurements.a("hz", new ArrayList(concurrentLinkedDeque)));
        }
        io.sentry.o oVar = s1Var.c;
        if (oVar == null || (str = s1Var.d) == null) {
            g1Var = g1VarH;
            r2 = 0;
        } else {
            List listC = oVar.c(str);
            long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long j = s1Var.h;
            if (listC != null) {
                ArrayList arrayList = (ArrayList) listC;
                if (arrayList.isEmpty()) {
                    g1Var = g1VarH;
                } else {
                    ArrayDeque arrayDeque = new ArrayDeque(arrayList.size());
                    ArrayDeque arrayDeque2 = new ArrayDeque(arrayList.size());
                    ArrayDeque arrayDeque3 = new ArrayDeque(arrayList.size());
                    synchronized (listC) {
                        try {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                p3 p3Var = (p3) it.next();
                                long j2 = jElapsedRealtimeNanos;
                                long j3 = p3Var.g;
                                long j4 = (j2 - (nanos - j3)) - j;
                                Iterator it2 = it;
                                if (p3Var.b) {
                                    arrayDeque.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j4), Double.valueOf(p3Var.a), j3));
                                }
                                if (p3Var.d) {
                                    arrayDeque2.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j4), Long.valueOf(p3Var.c), j3));
                                }
                                if (p3Var.f) {
                                    arrayDeque3.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j4), Long.valueOf(p3Var.e), j3));
                                }
                                jElapsedRealtimeNanos = j2;
                                it = it2;
                                g1VarH = g1VarH;
                                j = j;
                            }
                            g1Var = g1VarH;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (!arrayDeque.isEmpty()) {
                        map.put("cpu_usage", new io.sentry.profilemeasurements.a("percent", arrayDeque));
                    }
                    if (!arrayDeque2.isEmpty()) {
                        map.put("memory_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque2));
                    }
                    if (!arrayDeque3.isEmpty()) {
                        map.put("memory_native_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque3));
                    }
                }
            } else {
                g1Var = g1VarH;
            }
            r2 = 0;
        }
        s1Var.c = r2;
        s1Var.d = r2;
        final io.sentry.protocol.w wVar2 = this.G;
        final io.sentry.protocol.w wVar3 = this.H;
        final y4 y4Var = this.J;
        y4 y4VarNow = r6VarL.getDateProvider().now();
        io.sentry.util.a aVar2 = this.Q;
        aVar2.e();
        try {
            io.sentry.android.core.internal.profiling.a aVar3 = (io.sentry.android.core.internal.profiling.a) this.P.peekLast();
            if (aVar3 == null || aVar3.c != null) {
                aVar2.close();
                aVar = null;
            } else {
                aVar3.c = y4VarNow;
                aVar2.close();
                aVar = aVar3;
            }
            this.C = false;
            this.A = null;
            io.sentry.protocol.w wVar4 = io.sentry.protocol.w.y;
            this.H = wVar4;
            if (!z || this.L) {
                this.G = wVar4;
            }
            final boolean z2 = z && !this.L;
            final io.sentry.g1 g1Var2 = g1Var;
            Consumer consumer = new Consumer() { // from class: io.sentry.android.core.q1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    File file = (File) obj;
                    t1 t1Var = this.a;
                    AtomicBoolean atomicBoolean = t1Var.I;
                    ILogger iLogger = t1Var.x;
                    io.sentry.android.core.internal.profiling.a aVar4 = aVar;
                    if (aVar4 != null) {
                        aVar4.a((file == null || atomicBoolean.get()) ? io.sentry.profiling.c.NOT_RECORDED : io.sentry.profiling.c.RECORDED);
                    }
                    if (file == null) {
                        iLogger.t(r5.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                    } else {
                        r3 r3Var = new r3(wVar2, wVar3, map, file, y4Var);
                        r3Var.g = "application/x-perfetto-trace";
                        io.sentry.g1 g1Var3 = g1Var2;
                        r6 r6Var = r6VarL;
                        np0 np0Var = new np0(t1Var, g1Var3, r3Var, r6Var, 10);
                        try {
                            if (Thread.currentThread().getName().startsWith("SentryExecutorServiceThreadFactory")) {
                                np0Var.run();
                            } else {
                                t1Var.y.y.getExecutorService().submit(np0Var);
                            }
                        } catch (Throwable th2) {
                            r6Var.getLogger().m(r5.DEBUG, "Failed to send profile chunk.", th2);
                        }
                    }
                    if (!z2) {
                        iLogger.t(r5.DEBUG, "Profile chunk finished.", new Object[0]);
                        return;
                    }
                    io.sentry.util.a aVar5 = t1Var.O;
                    aVar5.e();
                    try {
                        if (t1Var.C || atomicBoolean.get() || t1Var.L) {
                            iLogger.t(r5.DEBUG, "Profile chunk finished, but profiler was already restarted, closed or stopped. Skipping.", new Object[0]);
                        } else {
                            iLogger.t(r5.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                            t1Var.i();
                        }
                        aVar5.close();
                    } catch (Throwable th3) {
                        try {
                            aVar5.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                }
            };
            if (!x1Var.h) {
                x1Var.a.t(r5.WARNING, "PerfettoProfiler was never started", new Object[0]);
                consumer.accept(null);
                return;
            }
            x1Var.d.cancel();
            synchronized (x1Var.e) {
                try {
                    ProfilingResult profilingResult = x1Var.f;
                    if (profilingResult != null) {
                        consumer.accept(x1Var.b(profilingResult));
                        return;
                    }
                    x1Var.g = consumer;
                    try {
                        x1Var.b.b(new p4(9, x1Var), 5000L);
                    } catch (RejectedExecutionException e) {
                        x1Var.a.m(r5.DEBUG, "Failed to schedule profiling result timeout.", e);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                aVar2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }
}
