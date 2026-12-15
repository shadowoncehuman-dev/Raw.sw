package io.sentry.android.replay.capture;

import defpackage.cv0;
import io.sentry.a2;
import io.sentry.android.replay.b0;
import io.sentry.android.replay.u;
import io.sentry.g1;
import io.sentry.p4;
import io.sentry.protocol.w;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s6;
import io.sentry.z6;
import java.io.IOException;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o extends c {
    public final r6 v;
    public final g1 w;
    public final io.sentry.transport.f x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r6 r6Var, g1 g1Var, io.sentry.transport.f fVar, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2) {
        super(r6Var, g1Var, fVar, scheduledExecutorService, scheduledExecutorService2);
        r6Var.getClass();
        fVar.getClass();
        scheduledExecutorService.getClass();
        scheduledExecutorService2.getClass();
        this.v = r6Var;
        this.w = g1Var;
        this.x = fVar;
    }

    @Override // io.sentry.android.replay.capture.c
    public final void a(boolean z, Function1 function1) {
        function1.getClass();
        r6 r6Var = this.v;
        if (r6Var.getSessionReplay().o) {
            r6Var.getLogger().t(r5.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        }
        this.g.set(z);
    }

    @Override // io.sentry.android.replay.capture.c
    public final void d(Function1 function1) {
        function1.getClass();
        q("flush", new n(this, 0));
    }

    @Override // io.sentry.android.replay.capture.c
    public final void h(b0 b0Var) {
        q("onConfigurationChanged", new n(this, 1));
        m(b0Var);
    }

    @Override // io.sentry.android.replay.capture.c
    public final void i(final u uVar) {
        final b0 b0VarG = g();
        final long jD = this.x.d();
        this.d.submit(new io.sentry.android.replay.util.i(new Runnable() { // from class: io.sentry.android.replay.capture.m
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                o oVar = this.x;
                io.sentry.android.replay.j jVar = oVar.h;
                r6 r6Var = oVar.v;
                long j = jD;
                if (jVar != null) {
                    uVar.invoke(jVar, Long.valueOf(j));
                }
                Date date = (Date) oVar.j.a(c.u[1], oVar);
                if (date == null) {
                    r6Var.getLogger().t(r5.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
                    return;
                }
                if (oVar.g.get()) {
                    r6Var.getLogger().t(r5.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
                    return;
                }
                b0 b0Var = b0VarG;
                if (b0Var == null) {
                    r6Var.getLogger().t(r5.DEBUG, "Recorder config is not set, not capturing a segment", new Object[0]);
                    return;
                }
                if (j - date.getTime() >= r6Var.getSessionReplay().k) {
                    k kVarC = c.c(oVar, r6Var.getSessionReplay().k, date, oVar.e(), oVar.f(), b0Var.b, b0Var.a, b0Var.e, b0Var.f);
                    if (kVarC instanceof i) {
                        i iVar = (i) kVarC;
                        i.a(iVar, oVar.w);
                        oVar.l(oVar.f() + 1);
                        oVar.n(iVar.a.R);
                    }
                }
                if (j - oVar.k.get() >= r6Var.getSessionReplay().l) {
                    r6Var.getReplayController().stop();
                    r6Var.getLogger().t(r5.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
                }
            }
        }, "SessionCaptureStrategy.add_frame"));
    }

    @Override // io.sentry.android.replay.capture.c
    public final void k() {
        q("pause", new n(this, 2));
    }

    @Override // io.sentry.android.replay.capture.c
    public final void o(int i, w wVar, s6 s6Var) {
        wVar.getClass();
        super.o(i, wVar, s6Var);
        g1 g1Var = this.w;
        if (g1Var != null) {
            g1Var.o(null, new z6(12, this));
        }
    }

    @Override // io.sentry.android.replay.capture.c
    public final void p() {
        io.sentry.android.replay.j jVar = this.h;
        q("stop", new cv0(this, 5, jVar != null ? jVar.p() : null));
        g1 g1Var = this.w;
        if (g1Var != null) {
            g1Var.o(null, new a2(21));
        }
        this.d.submit(new io.sentry.android.replay.util.i(new p4(17, this), "CaptureStrategy.stop"));
    }

    public final void q(String str, final Function1 function1) {
        final b0 b0VarG = g();
        if (b0VarG == null) {
            this.v.getLogger().t(r5.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        final long jD = this.x.d();
        final w wVarE = e();
        this.d.submit(new io.sentry.android.replay.util.i(new Runnable() { // from class: io.sentry.android.replay.capture.l
            @Override // java.lang.Runnable
            public final void run() {
                o oVar = this.x;
                Date date = (Date) oVar.j.a(c.u[1], oVar);
                if (date == null) {
                    return;
                }
                long time = jD - date.getTime();
                int iF = oVar.f();
                b0 b0Var = b0VarG;
                function1.invoke(c.c(oVar, time, date, wVarE, iF, b0Var.b, b0Var.a, b0Var.e, b0Var.f));
            }
        }, "SessionCaptureStrategy.".concat(str)));
    }

    @Override // io.sentry.android.replay.capture.c
    public final c b() {
        return this;
    }
}
