package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.a3;
import io.sentry.m7;
import io.sentry.p4;
import io.sentry.r3;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.u3;
import io.sentry.y4;
import io.sentry.z5;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i implements io.sentry.v0, io.sentry.transport.o {
    public final io.sentry.util.f A;
    public final o0 B;
    public final io.sentry.android.core.internal.util.s D;
    public io.sentry.g1 G;
    public Future H;
    public io.sentry.o I;
    public io.sentry.protocol.w K;
    public io.sentry.protocol.w L;
    public final AtomicBoolean M;
    public y4 N;
    public volatile boolean O;
    public boolean P;
    public boolean Q;
    public int R;
    public final io.sentry.util.a S;
    public final io.sentry.util.a T;
    public final ILogger x;
    public final String y;
    public final int z;
    public boolean C = false;
    public u E = null;
    public boolean F = false;
    public final ArrayList J = new ArrayList();

    public i(o0 o0Var, io.sentry.android.core.internal.util.s sVar, ILogger iLogger, String str, int i, io.sentry.util.f fVar) {
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        this.K = wVar;
        this.L = wVar;
        this.M = new AtomicBoolean(false);
        this.N = new z5();
        this.O = true;
        this.P = false;
        this.Q = false;
        this.R = 0;
        this.S = new io.sentry.util.a();
        this.T = new io.sentry.util.a();
        this.x = iLogger;
        this.D = sVar;
        this.B = o0Var;
        this.y = str;
        this.z = i;
        this.A = fVar;
    }

    @Override // io.sentry.transport.o
    public final void K(io.sentry.transport.p pVar) {
        if (pVar.i(io.sentry.p.All) || pVar.i(io.sentry.p.ProfileChunkUi)) {
            this.x.t(r5.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            i(false);
        }
    }

    @Override // io.sentry.v0
    public final void a(boolean z) {
        io.sentry.util.a aVar = this.S;
        aVar.e();
        try {
            this.R = 0;
            this.P = true;
            if (z) {
                i(false);
                this.M.set(true);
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
    public final io.sentry.profiling.c b(io.sentry.protocol.w wVar, y4 y4Var, y4 y4Var2) {
        return io.sentry.profiling.c.UNKNOWN;
    }

    @Override // io.sentry.v0
    public final void c(u3 u3Var) {
        io.sentry.util.a aVar = this.S;
        aVar.e();
        try {
            int i = h.a[u3Var.ordinal()];
            if (i == 1) {
                int i2 = this.R - 1;
                this.R = i2;
                if (i2 > 0) {
                    aVar.close();
                    return;
                } else {
                    if (i2 < 0) {
                        this.R = 0;
                    }
                    this.P = true;
                }
            } else if (i == 2) {
                this.P = true;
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
        io.sentry.util.a aVar = this.S;
        aVar.e();
        try {
            if (this.O) {
                this.Q = m7Var.b(io.sentry.util.o.a().c());
                this.O = false;
            }
            if (!this.Q) {
                this.x.t(r5.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                aVar.close();
                return;
            }
            int i = h.a[u3Var.ordinal()];
            if (i == 1) {
                if (this.R < 0) {
                    this.R = 0;
                }
                this.R++;
            } else if (i == 2 && this.F) {
                this.x.t(r5.DEBUG, "Profiler is already running.", new Object[0]);
                aVar.close();
                return;
            }
            if (!this.F) {
                this.x.t(r5.DEBUG, "Started Profiler.", new Object[0]);
                h();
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
        this.O = true;
    }

    @Override // io.sentry.v0
    public final io.sentry.protocol.w f() {
        return this.K;
    }

    public final void g() {
        io.sentry.g1 g1Var = this.G;
        if ((g1Var == null || g1Var == a3.b) && r4.c() != a3.b) {
            this.G = r4.c();
            this.I = r4.c().l().getCompositePerformanceCollector();
            io.sentry.transport.p pVarC = this.G.c();
            if (pVarC != null) {
                pVarC.A.add(this);
            }
        }
    }

    public final void h() {
        g();
        this.B.getClass();
        if (!this.C) {
            this.C = true;
            ILogger iLogger = this.x;
            String str = this.y;
            if (str == null) {
                iLogger.t(r5.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            } else {
                int i = this.z;
                if (i <= 0) {
                    iLogger.t(r5.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i));
                } else {
                    this.E = new u(str, 1000000 / i, this.D, null, iLogger);
                }
            }
        }
        if (this.E == null) {
            return;
        }
        io.sentry.g1 g1Var = this.G;
        ILogger iLogger2 = this.x;
        if (g1Var != null) {
            io.sentry.transport.p pVarC = g1Var.c();
            if (pVarC != null && (pVarC.i(io.sentry.p.All) || pVarC.i(io.sentry.p.ProfileChunkUi))) {
                iLogger2.t(r5.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                i(false);
                return;
            } else {
                if (this.G.l().getConnectionStatusProvider().b0() == io.sentry.s0.DISCONNECTED) {
                    iLogger2.t(r5.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
                    i(false);
                    return;
                }
                this.N = this.G.l().getDateProvider().now();
            }
        } else {
            this.N = new z5();
        }
        if (this.E.c() == null) {
            return;
        }
        this.F = true;
        io.sentry.protocol.w wVar = this.K;
        io.sentry.protocol.w wVar2 = io.sentry.protocol.w.y;
        if (wVar.equals(wVar2)) {
            this.K = new io.sentry.protocol.w();
        }
        if (this.L.equals(wVar2)) {
            this.L = new io.sentry.protocol.w();
        }
        io.sentry.o oVar = this.I;
        if (oVar != null) {
            oVar.a(this.L.a());
        }
        try {
            this.H = ((io.sentry.k1) this.A.c()).b(new p4(3, this), 60000L);
        } catch (RejectedExecutionException e) {
            iLogger2.m(r5.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e);
            this.P = true;
        }
    }

    public final void i(boolean z) {
        g();
        io.sentry.util.a aVar = this.S;
        aVar.e();
        try {
            Future future = this.H;
            if (future != null) {
                future.cancel(true);
            }
            if (this.E != null && this.F) {
                this.B.getClass();
                io.sentry.o oVar = this.I;
                py6 py6VarA = this.E.a(false, oVar != null ? oVar.c(this.L.a()) : null);
                ILogger iLogger = this.x;
                if (py6VarA == null) {
                    iLogger.t(r5.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                } else {
                    io.sentry.util.a aVar2 = this.T;
                    aVar2.e();
                    try {
                        this.J.add(new r3(this.K, this.L, (Map) py6VarA.B, (File) py6VarA.A, this.N));
                        aVar2.close();
                    } catch (Throwable th) {
                        try {
                            aVar2.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                this.F = false;
                this.L = io.sentry.protocol.w.y;
                io.sentry.g1 g1Var = this.G;
                if (g1Var != null) {
                    r6 r6VarL = g1Var.l();
                    try {
                        r6VarL.getExecutorService().submit(new a2(this, r6VarL, g1Var, 2));
                    } catch (Throwable th3) {
                        r6VarL.getLogger().m(r5.DEBUG, "Failed to send profile chunks.", th3);
                    }
                }
                if (!z || this.P) {
                    this.K = io.sentry.protocol.w.y;
                    iLogger.t(r5.DEBUG, "Profile chunk finished.", new Object[0]);
                } else {
                    iLogger.t(r5.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                    h();
                }
                aVar.close();
                return;
            }
            io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
            this.K = wVar;
            this.L = wVar;
            aVar.close();
        } catch (Throwable th4) {
            try {
                aVar.close();
                throw th4;
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
                throw th4;
            }
        }
    }
}
