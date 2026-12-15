package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.m5;
import io.sentry.r3;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s3;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a2 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ a2(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, io.sentry.g1 g1Var, SentryAndroidOptions sentryAndroidOptions) {
        this.x = 4;
        this.y = systemEventsBreadcrumbsIntegration;
        this.A = g1Var;
        this.z = sentryAndroidOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration = (SendCachedEnvelopeIntegration) this.y;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.z;
                io.sentry.g1 g1Var = (io.sentry.g1) this.A;
                try {
                    if (sendCachedEnvelopeIntegration.F.get()) {
                        sentryAndroidOptions.getLogger().t(r5.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                        return;
                    }
                    if (!sendCachedEnvelopeIntegration.E.getAndSet(true)) {
                        io.sentry.u0 connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                        sendCachedEnvelopeIntegration.A = connectionStatusProvider;
                        connectionStatusProvider.e0(sendCachedEnvelopeIntegration);
                        sendCachedEnvelopeIntegration.D = sendCachedEnvelopeIntegration.x.a(g1Var, sentryAndroidOptions);
                    }
                    io.sentry.u0 u0Var = sendCachedEnvelopeIntegration.A;
                    if (u0Var != null && u0Var.b0() == io.sentry.s0.DISCONNECTED) {
                        sentryAndroidOptions.getLogger().t(r5.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                        return;
                    }
                    io.sentry.transport.p pVarC = g1Var.c();
                    if (pVarC != null && pVarC.i(io.sentry.p.All)) {
                        sentryAndroidOptions.getLogger().t(r5.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                        return;
                    }
                    pb1 pb1Var = sendCachedEnvelopeIntegration.D;
                    if (pb1Var == null) {
                        sentryAndroidOptions.getLogger().t(r5.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
                        return;
                    } else {
                        pb1Var.a();
                        return;
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed trying to send cached events.", th);
                    return;
                }
            case 1:
                d dVar = (d) this.y;
                Runnable runnable = (Runnable) this.z;
                String str = (String) this.A;
                try {
                    runnable.run();
                    return;
                } catch (Throwable unused) {
                    if (str != null) {
                        dVar.b.getLogger().t(r5.WARNING, "Failed to execute ".concat(str), new Object[0]);
                        return;
                    }
                    return;
                }
            case BinaryTag.INT /* 2 */:
                i iVar = (i) this.y;
                r6 r6Var = (r6) this.z;
                io.sentry.g1 g1Var2 = (io.sentry.g1) this.A;
                ArrayList<r3> arrayList = iVar.J;
                if (iVar.M.get()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                io.sentry.util.a aVar = iVar.T;
                aVar.e();
                try {
                    for (r3 r3Var : arrayList) {
                        s3 s3Var = new s3(r3Var.a, r3Var.b, r3Var.d, r3Var.c, Double.valueOf(r3Var.e), r3Var.f, r6Var);
                        s3Var.H = r3Var.g;
                        arrayList2.add(s3Var);
                    }
                    arrayList.clear();
                    aVar.close();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        g1Var2.h((s3) it.next());
                    }
                    return;
                } catch (Throwable th2) {
                    try {
                        aVar.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            case BinaryTag.LONG /* 3 */:
                EnvelopeFileObserverIntegration envelopeFileObserverIntegration = (EnvelopeFileObserverIntegration) this.y;
                SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) this.z;
                String str2 = (String) this.A;
                io.sentry.util.a aVar2 = envelopeFileObserverIntegration.A;
                aVar2.e();
                try {
                    if (!envelopeFileObserverIntegration.z) {
                        envelopeFileObserverIntegration.e(sentryAndroidOptions2, str2);
                        break;
                    }
                    aVar2.close();
                    return;
                } catch (Throwable th4) {
                    try {
                        aVar2.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
            default:
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = (SystemEventsBreadcrumbsIntegration) this.y;
                io.sentry.g1 g1Var3 = (io.sentry.g1) this.A;
                SentryAndroidOptions sentryAndroidOptions3 = (SentryAndroidOptions) this.z;
                io.sentry.util.a aVar3 = systemEventsBreadcrumbsIntegration.H;
                aVar3.e();
                try {
                    if (!systemEventsBreadcrumbsIntegration.C && !systemEventsBreadcrumbsIntegration.D && systemEventsBreadcrumbsIntegration.y == null) {
                        systemEventsBreadcrumbsIntegration.y = new u2(systemEventsBreadcrumbsIntegration, g1Var3, sentryAndroidOptions3);
                        if (systemEventsBreadcrumbsIntegration.E == null) {
                            systemEventsBreadcrumbsIntegration.E = new IntentFilter();
                            for (String str3 : systemEventsBreadcrumbsIntegration.B) {
                                systemEventsBreadcrumbsIntegration.E.addAction(str3);
                            }
                        }
                        if (systemEventsBreadcrumbsIntegration.F == null) {
                            systemEventsBreadcrumbsIntegration.F = new HandlerThread("SystemEventsReceiver", 10);
                            systemEventsBreadcrumbsIntegration.F.start();
                        }
                        try {
                            Handler handler = new Handler(systemEventsBreadcrumbsIntegration.F.getLooper());
                            Context context = systemEventsBreadcrumbsIntegration.x;
                            u2 u2Var = systemEventsBreadcrumbsIntegration.y;
                            IntentFilter intentFilter = systemEventsBreadcrumbsIntegration.E;
                            io.sentry.util.c.s(sentryAndroidOptions3.getLogger(), "The ILogger object is required.");
                            if (Build.VERSION.SDK_INT >= 33) {
                                m5.c(context, u2Var, intentFilter, handler);
                            } else {
                                context.registerReceiver(u2Var, intentFilter, null, handler);
                            }
                            if (!systemEventsBreadcrumbsIntegration.G.getAndSet(true)) {
                                sentryAndroidOptions3.getLogger().t(r5.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
                                io.sentry.util.c.a("SystemEventsBreadcrumbs");
                            }
                        } catch (Throwable th6) {
                            sentryAndroidOptions3.setEnableSystemEventBreadcrumbs(false);
                            sentryAndroidOptions3.getLogger().m(r5.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th6);
                        }
                        break;
                    }
                    aVar3.close();
                    return;
                } catch (Throwable th7) {
                    try {
                        aVar3.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
        }
    }

    public /* synthetic */ a2(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
