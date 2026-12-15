package io.sentry.transport;

import io.sentry.a5;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.l0;
import io.sentry.r5;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements Runnable {
    public final r A = new r(-1);
    public final /* synthetic */ c B;
    public final io.sentry.internal.debugmeta.c x;
    public final l0 y;
    public final io.sentry.cache.d z;

    public b(c cVar, io.sentry.internal.debugmeta.c cVar2, l0 l0Var, io.sentry.cache.d dVar) {
        this.B = cVar;
        io.sentry.util.c.s(cVar2, "Envelope is required.");
        this.x = cVar2;
        this.y = l0Var;
        io.sentry.util.c.s(dVar, "EnvelopeCache is required.");
        this.z = dVar;
    }

    public static /* synthetic */ void a(b bVar, io.sentry.config.a aVar, io.sentry.hints.k kVar) {
        bVar.B.z.getLogger().t(r5.DEBUG, "Marking envelope submission result: %s", new Object[]{Boolean.valueOf(aVar.y())});
        kVar.b(aVar.y());
    }

    public final io.sentry.config.a b() {
        IOException e;
        io.sentry.internal.debugmeta.c cVar = this.x;
        ((a5) cVar.y).A = null;
        io.sentry.cache.d dVar = this.z;
        l0 l0Var = this.y;
        boolean zQ = dVar.q(cVar, l0Var);
        Object objB = l0Var.b("sentry:typeCheckHint");
        boolean zIsInstance = io.sentry.hints.c.class.isInstance(l0Var.b("sentry:typeCheckHint"));
        c cVar2 = this.B;
        if (zIsInstance && objB != null) {
            io.sentry.hints.c cVar3 = (io.sentry.hints.c) objB;
            SentryAndroidOptions sentryAndroidOptions = cVar2.z;
            if (cVar3.f(((a5) cVar.y).x)) {
                cVar3.x.countDown();
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Disk flush envelope fired", new Object[0]);
            } else {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = cVar2.z;
        if (!cVar2.B.isConnected()) {
            Object objB2 = l0Var.b("sentry:typeCheckHint");
            boolean zIsInstance2 = io.sentry.hints.h.class.isInstance(l0Var.b("sentry:typeCheckHint"));
            r rVar = this.A;
            if (zIsInstance2 && objB2 != null) {
                ((io.sentry.hints.h) objB2).c(true);
                return rVar;
            }
            if (!zQ) {
                io.sentry.util.c.o(io.sentry.hints.h.class, objB2, sentryAndroidOptions2.getLogger());
                sentryAndroidOptions2.getClientReportRecorder().o(io.sentry.clientreport.d.NETWORK_ERROR, cVar);
            }
            return rVar;
        }
        io.sentry.internal.debugmeta.c cVarZ = sentryAndroidOptions2.getClientReportRecorder().z(cVar);
        try {
            try {
                ((a5) cVarZ.y).A = new Date((long) (sentryAndroidOptions2.getDateProvider().now().d() / 1000000.0d));
                io.sentry.config.a aVarD = cVar2.C.d(cVarZ);
                if (aVarD.y()) {
                    dVar.u0(cVar);
                    return aVarD;
                }
                String str = "The transport failed to send the envelope with response code " + aVarD.t();
                sentryAndroidOptions2.getLogger().t(r5.ERROR, str, new Object[0]);
                if (aVarD.t() >= 400) {
                    dVar.u0(cVar);
                    if (aVarD.t() != 429) {
                        sentryAndroidOptions2.getClientReportRecorder().o(io.sentry.clientreport.d.SEND_ERROR, cVarZ);
                    }
                }
                throw new IllegalStateException(str);
            } catch (IOException e2) {
                e = e2;
                Object objB3 = l0Var.b("sentry:typeCheckHint");
                if (io.sentry.hints.h.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB3 != null) {
                    ((io.sentry.hints.h) objB3).c(true);
                } else if (!zQ) {
                    io.sentry.util.c.o(io.sentry.hints.h.class, objB3, sentryAndroidOptions2.getLogger());
                    sentryAndroidOptions2.getClientReportRecorder().o(io.sentry.clientreport.d.NETWORK_ERROR, cVarZ);
                }
                c82.m("Sending the event failed.", e);
                return null;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.B.D = this;
        io.sentry.config.a aVarB = this.A;
        try {
            aVarB = b();
            this.B.z.getLogger().t(r5.DEBUG, "Envelope flushed", new Object[0]);
            l0 l0Var = this.y;
            Object objB = l0Var.b("sentry:typeCheckHint");
            if (io.sentry.hints.k.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB != null) {
                a(this, aVarB, (io.sentry.hints.k) objB);
            }
            this.B.D = null;
        } catch (Throwable th) {
            try {
                this.B.z.getLogger().k(r5.ERROR, th, "Envelope submission failed", new Object[0]);
                throw th;
            } catch (Throwable th2) {
                l0 l0Var2 = this.y;
                Object objB2 = l0Var2.b("sentry:typeCheckHint");
                if (io.sentry.hints.k.class.isInstance(l0Var2.b("sentry:typeCheckHint")) && objB2 != null) {
                    a(this, aVarB, (io.sentry.hints.k) objB2);
                }
                this.B.D = null;
                throw th2;
            }
        }
    }
}
