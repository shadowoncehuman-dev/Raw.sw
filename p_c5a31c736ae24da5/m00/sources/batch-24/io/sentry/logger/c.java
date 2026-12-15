package io.sentry.logger;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.j5;
import io.sentry.p2;
import io.sentry.p4;
import io.sentry.r5;
import io.sentry.t5;
import io.sentry.transport.q;
import io.sentry.u5;
import io.sentry.w4;
import io.sentry.x5;
import io.sentry.y5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c implements a, io.sentry.metrics.a {
    public final ConcurrentLinkedQueue A;
    public final j5 B;
    public final AtomicBoolean C;
    public final io.sentry.d D;
    public final /* synthetic */ int x;
    public final SentryAndroidOptions y;
    public final w4 z;

    public c(SentryAndroidOptions sentryAndroidOptions, w4 w4Var, int i) {
        this.x = i;
        switch (i) {
            case 1:
                this.C = new AtomicBoolean(false);
                this.D = new io.sentry.d(11);
                this.y = sentryAndroidOptions;
                this.z = w4Var;
                this.A = new ConcurrentLinkedQueue();
                this.B = new j5(sentryAndroidOptions);
                break;
            default:
                j5 j5Var = new j5(sentryAndroidOptions);
                this.C = new AtomicBoolean(false);
                this.D = new io.sentry.d(11);
                this.y = sentryAndroidOptions;
                this.z = w4Var;
                this.A = new ConcurrentLinkedQueue();
                this.B = j5Var;
                break;
        }
    }

    @Override // io.sentry.logger.a, io.sentry.metrics.a
    public void a(boolean z) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                j5 j5Var = this.B;
                if (!z) {
                    j5Var.a(this.y.getShutdownTimeoutMillis());
                    while (!this.A.isEmpty()) {
                        d();
                    }
                } else {
                    g(true);
                    j5Var.submit(new p4(18, this));
                }
                break;
            default:
                j5 j5Var2 = this.B;
                if (!z) {
                    j5Var2.a(this.y.getShutdownTimeoutMillis());
                    while (!this.A.isEmpty()) {
                        c();
                    }
                } else {
                    f(true);
                    j5Var2.submit(new p4(19, this));
                }
                break;
        }
    }

    @Override // io.sentry.logger.a, io.sentry.metrics.a
    public final void b(long j) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                g(true);
                try {
                    ((q) this.D.x).tryAcquireSharedNanos(1, TimeUnit.MILLISECONDS.toNanos(j));
                } catch (InterruptedException e) {
                    this.y.getLogger().m(r5.ERROR, "Failed to flush log events", e);
                    Thread.currentThread().interrupt();
                    return;
                }
                break;
            default:
                f(true);
                try {
                    ((q) this.D.x).tryAcquireSharedNanos(1, TimeUnit.MILLISECONDS.toNanos(j));
                } catch (InterruptedException e2) {
                    this.y.getLogger().m(r5.ERROR, "Failed to flush metrics events", e2);
                    Thread.currentThread().interrupt();
                }
                break;
        }
    }

    public void c() {
        ArrayList arrayList = new ArrayList(1000);
        do {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.A;
            x5 x5Var = (x5) concurrentLinkedQueue.poll();
            if (x5Var != null) {
                arrayList.add(x5Var);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 1000);
        if (arrayList.isEmpty()) {
            return;
        }
        y5 y5Var = new y5(arrayList);
        w4 w4Var = this.z;
        w4Var.getClass();
        try {
            w4Var.v(w4Var.o(y5Var), null);
        } catch (IOException e) {
            w4Var.b.getLogger().k(r5.WARNING, e, "Capturing metrics failed.", new Object[0]);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            q qVar = (q) this.D.x;
            int i2 = q.x;
            qVar.releaseShared(1);
        }
    }

    public void d() {
        ArrayList arrayList = new ArrayList(100);
        do {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.A;
            t5 t5Var = (t5) concurrentLinkedQueue.poll();
            if (t5Var != null) {
                arrayList.add(t5Var);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 100);
        if (arrayList.isEmpty()) {
            return;
        }
        u5 u5Var = new u5(0, arrayList);
        w4 w4Var = this.z;
        w4Var.getClass();
        try {
            w4Var.v(w4Var.n(u5Var), null);
        } catch (IOException e) {
            w4Var.b.getLogger().k(r5.WARNING, e, "Capturing logs failed.", new Object[0]);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            q qVar = (q) this.D.x;
            int i2 = q.x;
            qVar.releaseShared(1);
        }
    }

    public void f(boolean z) {
        AtomicBoolean atomicBoolean = this.C;
        if (z) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            this.B.b(new p2(9, this), z ? 0 : 5000);
        } catch (RejectedExecutionException e) {
            atomicBoolean.set(false);
            this.y.getLogger().m(r5.WARNING, "Metrics batch processor flush task rejected", e);
        }
    }

    public void g(boolean z) {
        AtomicBoolean atomicBoolean = this.C;
        if (z) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            this.B.b(new p2(8, this), z ? 0 : 5000);
        } catch (RejectedExecutionException e) {
            atomicBoolean.set(false);
            this.y.getLogger().m(r5.WARNING, "Logs batch processor flush task rejected", e);
        }
    }
}
