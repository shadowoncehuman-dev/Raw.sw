package io.sentry.android.core;

import android.os.Handler;
import androidx.lifecycle.ProcessLifecycleOwner;
import io.sentry.ILogger;
import io.sentry.p4;
import io.sentry.r5;
import io.sentry.w2;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0 implements Closeable {
    public static final h0 B = new h0();
    public volatile g0 y;
    public final io.sentry.util.a x = new io.sentry.util.a();
    public final t0 z = new t0(2);
    public volatile Boolean A = null;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        w();
    }

    public final void e(e0 e0Var) {
        io.sentry.util.a aVar = this.x;
        aVar.e();
        try {
            p(w2.x);
            if (this.y != null) {
                this.y.x.add(e0Var);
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

    public final void i(ILogger iLogger) {
        g0 g0Var = this.y;
        if (g0Var != null) {
            try {
                ProcessLifecycleOwner.F.C.a(g0Var);
            } catch (Throwable th) {
                this.y = null;
                iLogger.m(r5.ERROR, "AppState failed to get Lifecycle and could not install lifecycle observer.", th);
            }
        }
    }

    public final void p(ILogger iLogger) {
        if (this.y != null) {
            return;
        }
        try {
            ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.F;
            this.y = new g0(this);
            if (io.sentry.android.core.internal.util.f.a.c()) {
                i(iLogger);
                return;
            }
            t0 t0Var = this.z;
            ((Handler) t0Var.x).post(new wp5(this, 26, iLogger));
        } catch (ClassNotFoundException unused) {
            iLogger.t(r5.WARNING, "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc.", new Object[0]);
        } catch (Throwable th) {
            iLogger.m(r5.ERROR, "AppState could not register lifecycle observer", th);
        }
    }

    public final void q(e0 e0Var) {
        io.sentry.util.a aVar = this.x;
        aVar.e();
        try {
            if (this.y != null) {
                this.y.x.remove(e0Var);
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

    public final void w() {
        if (this.y == null) {
            return;
        }
        io.sentry.util.a aVar = this.x;
        aVar.e();
        try {
            g0 g0Var = this.y;
            this.y.x.clear();
            this.y = null;
            aVar.close();
            if (io.sentry.android.core.internal.util.f.a.c()) {
                if (g0Var != null) {
                    ProcessLifecycleOwner.F.C.f(g0Var);
                }
            } else {
                t0 t0Var = this.z;
                ((Handler) t0Var.x).post(new p4(this, g0Var));
            }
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
