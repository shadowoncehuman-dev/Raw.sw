package io.sentry;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p0 {
    public static volatile p0 g;
    public static final io.sentry.util.a h = new io.sentry.util.a();
    public final long a;
    public volatile String b;
    public volatile long c;
    public final AtomicBoolean d;
    public final m0 e;
    public final ThreadPoolExecutor f;

    public p0() {
        m0 m0Var = new m0(0);
        this.d = new AtomicBoolean(false);
        this.a = 18000000L;
        this.e = m0Var;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new o0(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f = threadPoolExecutor;
        a();
    }

    public final void a() {
        try {
            try {
                this.f.submit(new n0(0, this)).get(1000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                this.c = System.currentTimeMillis() + 1000;
            } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
                this.c = System.currentTimeMillis() + 1000;
            }
        } catch (RejectedExecutionException unused3) {
            this.d.set(false);
            this.c = System.currentTimeMillis() + 1000;
        }
    }
}
