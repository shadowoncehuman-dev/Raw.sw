package io.sentry.android.core;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.h5;
import io.sentry.l4;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.v4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n0 implements Runnable {
    public final Object A;
    public final Object B;
    public final Object C;
    public final /* synthetic */ int x = 0;
    public final long y;
    public final Object z;

    public n0(Context context, SentryAndroidOptions sentryAndroidOptions, io.sentry.transport.d dVar, l0 l0Var) {
        Context applicationContext = context.getApplicationContext();
        this.z = applicationContext != null ? applicationContext : context;
        this.A = l4.a;
        this.B = sentryAndroidOptions;
        this.C = l0Var;
        dVar.getClass();
        this.y = System.currentTimeMillis() - 7862400000L;
    }

    public void a(ApplicationExitInfo applicationExitInfo, boolean z) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.B;
        l0 l0Var = (l0) this.C;
        m0 m0VarE = l0Var.e(applicationExitInfo, z);
        if (m0VarE == null) {
            return;
        }
        io.sentry.l0 l0Var2 = (io.sentry.l0) m0VarE.b;
        h5 h5Var = (h5) m0VarE.a;
        if (!((l4) this.A).y(h5Var, l0Var2).equals(io.sentry.protocol.w.y)) {
            if (((io.sentry.hints.c) m0VarE.c).d()) {
                return;
            }
            sentryAndroidOptions.getLogger().t(r5.WARNING, "Timed out waiting to flush %s event to disk. Event: %s", l0Var.c(), ((v4) h5Var).x);
        } else if (Boolean.TRUE.equals(l0Var2.c("sentry:captureFailed", Boolean.class))) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing the %s event failed, leaving the exit for the next app start.", l0Var.c());
        } else {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "%s event was dropped, marking the exit as reported.", l0Var.c());
            l0Var.f(m5.d(applicationExitInfo));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ApplicationExitInfo applicationExitInfoE;
        int i = this.x;
        Object obj = this.C;
        long j = this.y;
        Object obj2 = this.z;
        Object obj3 = this.B;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) obj3;
                l0 l0Var = (l0) obj;
                ActivityManager activityManager = (ActivityManager) ((Context) obj2).getSystemService("activity");
                if (activityManager != null) {
                    List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
                    if (!historicalProcessExitReasons.isEmpty()) {
                        io.sentry.cache.d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
                        if ((envelopeDiskCache instanceof io.sentry.cache.c) && sentryAndroidOptions.isEnableAutoSessionTracking()) {
                            io.sentry.cache.c cVar = (io.sentry.cache.c) envelopeDiskCache;
                            if (!cVar.h()) {
                                sentryAndroidOptions.getLogger().t(r5.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
                                cVar.B.countDown();
                            }
                        }
                        ArrayList arrayList = new ArrayList(historicalProcessExitReasons.size());
                        Iterator it = historicalProcessExitReasons.iterator();
                        while (it.hasNext()) {
                            ApplicationExitInfo applicationExitInfoE2 = m5.e(it.next());
                            if (applicationExitInfoE2 != null) {
                                arrayList.add(applicationExitInfoE2);
                            }
                        }
                        Long lB = l0Var.b();
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                applicationExitInfoE = m5.e(it2.next());
                                if (l0Var.a(applicationExitInfoE)) {
                                    it2.remove();
                                }
                            } else {
                                applicationExitInfoE = null;
                            }
                        }
                        if (applicationExitInfoE == null) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "No %ss have been found in the historical exit reasons list.", l0Var.c());
                        } else if (m5.d(applicationExitInfoE) < j) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Latest %s happened too long ago, returning early.", l0Var.c());
                        } else if (lB != null && m5.d(applicationExitInfoE) <= lB.longValue()) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Latest %s has already been reported, returning early.", l0Var.c());
                        } else {
                            if (l0Var.d()) {
                                Collections.reverse(arrayList);
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    ApplicationExitInfo applicationExitInfoE3 = m5.e(it3.next());
                                    if (l0Var.a(applicationExitInfoE3)) {
                                        if (applicationExitInfoE3.getTimestamp() < j) {
                                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "%s happened too long ago %s.", l0Var.c(), applicationExitInfoE3);
                                        } else if (lB == null || m5.d(applicationExitInfoE3) > lB.longValue()) {
                                            a(applicationExitInfoE3, false);
                                        } else {
                                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "%s has already been reported %s.", l0Var.c(), applicationExitInfoE3);
                                        }
                                    }
                                }
                            }
                            a(applicationExitInfoE, true);
                        }
                    } else {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "No records in historical exit reasons.", new Object[0]);
                    }
                } else {
                    sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to retrieve ActivityManager.", new Object[0]);
                }
                break;
            default:
                yx5 yx5Var = (yx5) obj3;
                io.sentry.android.replay.n nVar = (io.sentry.android.replay.n) ((ReplayIntegration) obj2).M.get();
                io.sentry.protocol.w wVar = (io.sentry.protocol.w) this.A;
                nVar.getClass();
                wVar.getClass();
                if (nVar.b() && nVar.a == j && t73.d(nVar.c, wVar)) {
                    io.sentry.android.replay.capture.c cVar2 = nVar.d;
                    Object obj4 = yx5Var.x;
                    if (cVar2 == obj4) {
                        io.sentry.android.replay.capture.c cVar3 = (io.sentry.android.replay.capture.c) obj4;
                        cVar3.l(cVar3.f() + 1);
                        ((io.sentry.android.replay.capture.c) yx5Var.x).n((Date) obj);
                        io.sentry.android.replay.capture.b bVar = ((io.sentry.android.replay.capture.c) yx5Var.x).p;
                        wj3 wj3Var = io.sentry.android.replay.capture.c.u[6];
                        Boolean bool = Boolean.TRUE;
                        bVar.getClass();
                        wj3Var.getClass();
                        Object andSet = bVar.b.getAndSet(bool);
                        if (!t73.d(andSet, bool)) {
                            sv5 sv5Var = new sv5(andSet, bool, bVar.d, 3);
                            io.sentry.android.replay.capture.c cVar4 = bVar.c;
                            r6 r6Var = cVar4.a;
                            if (r6Var.getThreadChecker().c()) {
                                cVar4.e.submit(new io.sentry.android.replay.util.i(new io.sentry.p2(4, sv5Var), "CaptureStrategy.runInBackground"));
                            } else {
                                try {
                                    sv5Var.invoke();
                                } catch (Throwable th) {
                                    r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    public n0(ReplayIntegration replayIntegration, long j, io.sentry.protocol.w wVar, yx5 yx5Var, Date date) {
        this.z = replayIntegration;
        this.y = j;
        this.A = wVar;
        this.B = yx5Var;
        this.C = date;
    }
}
