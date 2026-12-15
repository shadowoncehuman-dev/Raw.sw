package io.sentry.transport;

import io.sentry.a2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.k1;
import io.sentry.p4;
import io.sentry.r5;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p implements Closeable {
    public final io.sentry.time.c x;
    public final SentryAndroidOptions y;
    public final ConcurrentHashMap z = new ConcurrentHashMap();
    public final CopyOnWriteArrayList A = new CopyOnWriteArrayList();
    public final ArrayList B = new ArrayList();
    public final io.sentry.util.a C = new io.sentry.util.a();

    public p(io.sentry.time.c cVar, SentryAndroidOptions sentryAndroidOptions) {
        this.x = cVar;
        this.y = sentryAndroidOptions;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.B;
        io.sentry.util.a aVar = this.C;
        aVar.e();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(false);
            }
            arrayList.clear();
            aVar.close();
            this.A.clear();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void e(io.sentry.p pVar, io.sentry.time.a aVar) {
        long j = aVar.b;
        io.sentry.time.c cVar = aVar.a;
        SentryAndroidOptions sentryAndroidOptions = this.y;
        ArrayList arrayList = this.B;
        ConcurrentHashMap concurrentHashMap = this.z;
        io.sentry.time.a aVar2 = (io.sentry.time.a) concurrentHashMap.get(pVar);
        long j2 = 0;
        if (aVar2 != null) {
            io.sentry.time.c cVar2 = aVar2.a;
            if (cVar != cVar2) {
                a2.g(cVar.getClass().getName(), " and ", cVar2.getClass().getName(), "Cannot compare deadlines from different tickers: ");
                return;
            } else if (j - aVar2.b <= 0) {
                return;
            }
        }
        concurrentHashMap.put(pVar, aVar);
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((o) it.next()).K(this);
        }
        io.sentry.util.a aVar3 = this.C;
        aVar3.e();
        try {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((Future) it2.next()).isDone()) {
                    it2.remove();
                }
            }
            try {
                k1 timerExecutorService = sentryAndroidOptions.getTimerExecutorService();
                p4 p4Var = new p4(22, this);
                long jA = j - cVar.a();
                if (jA > 0) {
                    long j3 = jA / 1000000;
                    j2 = jA % 1000000 == 0 ? j3 : j3 + 1;
                }
                arrayList.add(timerExecutorService.b(p4Var, j2));
            } catch (RejectedExecutionException e) {
                sentryAndroidOptions.getLogger().m(r5.WARNING, "Failed to schedule rate limit lifted notification.", e);
            }
            aVar3.close();
        } catch (Throwable th) {
            try {
                aVar3.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean i(io.sentry.p pVar) {
        io.sentry.time.a aVar;
        io.sentry.p pVar2 = io.sentry.p.All;
        ConcurrentHashMap concurrentHashMap = this.z;
        io.sentry.time.a aVar2 = (io.sentry.time.a) concurrentHashMap.get(pVar2);
        if (aVar2 == null || aVar2.b()) {
            return (io.sentry.p.Unknown.equals(pVar) || (aVar = (io.sentry.time.a) concurrentHashMap.get(pVar)) == null || aVar.b()) ? false : true;
        }
        return true;
    }
}
