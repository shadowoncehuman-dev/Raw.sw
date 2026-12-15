package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import defpackage.cv0;
import defpackage.gv7;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.b0;
import io.sentry.android.replay.u;
import io.sentry.g1;
import io.sentry.l4;
import io.sentry.p4;
import io.sentry.protocol.w;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s6;
import io.sentry.transport.p;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f extends c {
    public final r6 v;
    public final g1 w;
    public final io.sentry.transport.f x;
    public final ArrayList y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SentryAndroidOptions sentryAndroidOptions, l4 l4Var, io.sentry.transport.d dVar, io.sentry.android.replay.util.h hVar, io.sentry.android.replay.util.h hVar2) {
        super(sentryAndroidOptions, l4Var, dVar, hVar, hVar2);
        sentryAndroidOptions.getClass();
        dVar.getClass();
        hVar.getClass();
        hVar2.getClass();
        this.v = sentryAndroidOptions;
        this.w = l4Var;
        this.x = dVar;
        this.y = new ArrayList();
    }

    @Override // io.sentry.android.replay.capture.c
    public final void a(boolean z, Function1 function1) {
        p pVarC;
        function1.getClass();
        r6 r6Var = this.v;
        if (z) {
            this.g.set(true);
            r6Var.getLogger().t(r5.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
            return;
        }
        g1 g1Var = this.w;
        if (g1Var == null || (pVarC = g1Var.c()) == null || !(pVarC.i(io.sentry.p.All) || pVarC.i(io.sentry.p.Replay))) {
            q("capture_replay", new cv0(this, 3, function1));
        } else {
            r6Var.getLogger().t(r5.INFO, "Replay is rate-limited, not capturing for event", new Object[0]);
            r6Var.getClientReportRecorder().a(io.sentry.clientreport.d.RATELIMIT_BACKOFF, io.sentry.p.Replay);
        }
    }

    @Override // io.sentry.android.replay.capture.c
    public final c b() {
        p pVarC;
        if (this.g.get()) {
            this.v.getLogger().t(r5.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        g1 g1Var = this.w;
        boolean z = (g1Var == null || (pVarC = g1Var.c()) == null || (!pVarC.i(io.sentry.p.All) && !pVarC.i(io.sentry.p.Replay))) ? false : true;
        r6 r6Var = this.v;
        if (z) {
            r6Var.getLogger().t(r5.DEBUG, "Not converting to session mode, because replay is rate-limited", new Object[0]);
            return this;
        }
        o oVar = new o(r6Var, this.w, this.x, this.d, this.e);
        oVar.m(g());
        oVar.o(f(), e(), s6.BUFFER);
        return oVar;
    }

    @Override // io.sentry.android.replay.capture.c
    public final void d(Function1 function1) {
        function1.getClass();
        a(false, function1);
    }

    @Override // io.sentry.android.replay.capture.c
    public final void h(b0 b0Var) {
        q("configuration_changed", new e(this, 0));
        m(b0Var);
    }

    @Override // io.sentry.android.replay.capture.c
    public final void i(u uVar) {
        this.d.submit(new io.sentry.android.replay.util.i(new gv7(this, uVar, this.x.d(), 2), "BufferCaptureStrategy.add_frame"));
    }

    @Override // io.sentry.android.replay.capture.c
    public final void j(MotionEvent motionEvent) {
        super.j(motionEvent);
        long jD = this.x.d() - this.v.getSessionReplay().j;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.q;
        concurrentLinkedDeque.getClass();
        Iterator it = concurrentLinkedDeque.iterator();
        it.getClass();
        while (it.hasNext()) {
            if (((io.sentry.rrweb.b) it.next()).y < jD) {
                it.remove();
            }
        }
    }

    @Override // io.sentry.android.replay.capture.c
    public final void k() {
        q("pause", new e(this, 1));
    }

    @Override // io.sentry.android.replay.capture.c
    public final void p() {
        io.sentry.android.replay.j jVar = this.h;
        io.sentry.android.replay.util.i iVar = new io.sentry.android.replay.util.i(new io.sentry.android.core.anr.f(jVar != null ? jVar.p() : null, 8, this), "BufferCaptureStrategy.stop");
        ScheduledExecutorService scheduledExecutorService = this.d;
        scheduledExecutorService.submit(iVar);
        scheduledExecutorService.submit(new io.sentry.android.replay.util.i(new p4(17, this), "CaptureStrategy.stop"));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c */
    public final void q(String str, final Function1 function1) {
        final Date date;
        final b0 b0VarG = g();
        r6 r6Var = this.v;
        if (b0VarG == null) {
            r6Var.getLogger().t(r5.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        long j = r6Var.getSessionReplay().j;
        long jD = this.x.d();
        io.sentry.android.replay.j jVar = this.h;
        if (jVar != null) {
            io.sentry.util.a aVar = jVar.B;
            aVar.e();
            try {
                io.sentry.android.replay.k kVar = (io.sentry.android.replay.k) gl0.D0(jVar.E);
                Long lValueOf = kVar != null ? Long.valueOf(kVar.b) : null;
                j93.e(aVar, null);
                if (lValueOf != null) {
                    date = new Date(lValueOf.longValue());
                } else {
                    date = new Date(jD - j);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j93.e(aVar, th);
                    throw th2;
                }
            }
        } else {
            date = new Date(jD - j);
        }
        final long time = jD - date.getTime();
        final w wVarE = e();
        this.d.submit(new io.sentry.android.replay.util.i(new Runnable() { // from class: io.sentry.android.replay.capture.d
            @Override // java.lang.Runnable
            public final void run() {
                f fVar = this.x;
                int iF = fVar.f();
                b0 b0Var = b0VarG;
                function1.invoke(c.c(fVar, time, date, wVarE, iF, b0Var.b, b0Var.a, b0Var.e, b0Var.f));
            }
        }, "BufferCaptureStrategy.".concat(str)));
    }
}
