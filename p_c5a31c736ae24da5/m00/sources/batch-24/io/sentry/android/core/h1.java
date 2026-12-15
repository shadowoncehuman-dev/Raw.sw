package io.sentry.android.core;

import io.sentry.l4;
import io.sentry.p4;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.z6;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h1 implements e0 {
    public final boolean C;
    public final boolean D;
    public final long y;
    public Future z;
    public final AtomicLong x = new AtomicLong(0L);
    public final io.sentry.util.a A = new io.sentry.util.a();
    public final l4 B = l4.a;
    public final io.sentry.transport.d E = io.sentry.transport.d.x;

    public h1(boolean z, boolean z2, long j) {
        this.y = j;
        this.C = z;
        this.D = z2;
    }

    public final void a(String str) {
        if (this.D) {
            io.sentry.g gVar = new io.sentry.g();
            gVar.B = "navigation";
            gVar.d(str, "state");
            gVar.D = "app.lifecycle";
            gVar.F = r5.INFO;
            this.B.z(gVar);
        }
    }

    public final void b() {
        io.sentry.util.a aVar = this.A;
        aVar.e();
        try {
            Future future = this.z;
            if (future != null) {
                future.cancel(false);
                this.z = null;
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

    @Override // io.sentry.android.core.e0
    public final void e() {
        b();
        this.E.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        z6 z6Var = new z6(4, this);
        l4 l4Var = this.B;
        l4Var.getClass();
        r4.b(null, z6Var);
        AtomicLong atomicLong = this.x;
        long j = atomicLong.get();
        boolean z = j == 0 || j + this.y <= jCurrentTimeMillis;
        if (z && this.C) {
            l4Var.r();
        }
        l4Var.l().getReplayController().q(z);
        atomicLong.set(jCurrentTimeMillis);
        a("foreground");
    }

    @Override // io.sentry.android.core.e0
    public final void i() {
        this.E.getClass();
        this.x.set(System.currentTimeMillis());
        l4 l4Var = this.B;
        l4Var.l().getReplayController().e();
        io.sentry.util.a aVar = this.A;
        aVar.e();
        try {
            b();
            p4 p4Var = new p4(7, this);
            try {
                this.z = l4Var.l().getTimerExecutorService().b(p4Var, this.y);
            } catch (Throwable th) {
                l4Var.l().getLogger().m(r5.WARNING, "Failed to schedule end of session. Ending it now.", th);
                p4Var.run();
            }
            aVar.close();
            a("background");
        } catch (Throwable th2) {
            try {
                aVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
