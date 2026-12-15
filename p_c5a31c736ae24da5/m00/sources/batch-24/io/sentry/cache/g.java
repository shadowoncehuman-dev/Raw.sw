package io.sentry.cache;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.f4;
import io.sentry.f7;
import io.sentry.h7;
import io.sentry.i4;
import io.sentry.protocol.i0;
import io.sentry.protocol.w;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.x3;
import io.sentry.z6;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends i4 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final Object g = new Object();
    public static final Object h = new Object();
    public final SentryAndroidOptions a;
    public final io.sentry.util.g b = new io.sentry.util.g(new z6(14, this));
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final ConcurrentLinkedQueue d = new ConcurrentLinkedQueue();
    public final AtomicBoolean e = new AtomicBoolean(false);

    public g(SentryAndroidOptions sentryAndroidOptions) {
        this.a = sentryAndroidOptions;
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void a(Collection collection) {
        if (collection.isEmpty() && this.a.isEnableScopePersistence()) {
            this.d.offer(h);
            q();
        }
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void c(ConcurrentHashMap concurrentHashMap) {
        l(concurrentHashMap, "tags.json");
    }

    @Override // io.sentry.f1
    public final void d(f7 f7Var, f4 f4Var) {
        if (f7Var == null) {
            x3 x3Var = f4Var.s;
            f7 f7Var2 = new f7((w) x3Var.b, (h7) x3Var.c, "default", null);
            f7Var2.F = "auto";
            f7Var = f7Var2;
        }
        l(f7Var, "trace.json");
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void e(io.sentry.protocol.e eVar) {
        l(eVar, "contexts.json");
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void f(ConcurrentHashMap concurrentHashMap) {
        l(concurrentHashMap, "extras.json");
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void g(String str) {
        l(str, "transaction.json");
    }

    public final void i(String str) {
        a.a(this.a, ".scope-cache", str);
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void k(w wVar) {
        l(wVar, "replay.json");
    }

    public final void l(Object obj, String str) {
        if (this.a.isEnableScopePersistence()) {
            if (obj == null) {
                obj = g;
            }
            this.c.put(str, obj);
            q();
        }
    }

    @Override // io.sentry.f1
    public final void m(i0 i0Var) {
        l(i0Var, "user.json");
    }

    public final Object n(r6 r6Var, String str, Class cls) {
        if (!str.equals("breadcrumbs.json")) {
            return a.c(r6Var, ".scope-cache", str, cls);
        }
        try {
            return cls.cast(((io.sentry.cache.tape.g) this.b.a()).G());
        } catch (IOException unused) {
            r6Var.getLogger().t(r5.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
            return null;
        }
    }

    @Override // io.sentry.f1
    public final void o(io.sentry.g gVar) {
        if (this.a.isEnableScopePersistence()) {
            this.d.offer(gVar);
            q();
        }
    }

    public final void q() {
        SentryAndroidOptions sentryAndroidOptions = this.a;
        AtomicBoolean atomicBoolean = this.e;
        int i = 0;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                if (sentryAndroidOptions.getExecutorService().submit(new f(this, i)).isCancelled()) {
                    atomicBoolean.set(false);
                }
            } catch (Throwable th) {
                atomicBoolean.set(false);
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Scope persistence flush could not be submitted", th);
            }
        }
    }
}
