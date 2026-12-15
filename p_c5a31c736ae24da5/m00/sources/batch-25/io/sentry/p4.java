package io.sentry;

import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.FrameMetricsAggregator;
import androidx.lifecycle.ProcessLifecycleOwner;
import defpackage.ll0;
import defpackage.m17;
import defpackage.qf0;
import defpackage.rq0;
import defpackage.t17;
import defpackage.t73;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SystemEventsBreadcrumbsIntegration;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.ndk.NativeScope;
import io.sentry.react.RNSentryOnDrawReporterManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class p4 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ p4(io.sentry.android.core.a aVar, a2 a2Var) {
        this.x = 1;
        this.y = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x03fc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r33v0, types: [io.sentry.s6] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v28, types: [io.sentry.android.replay.d] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        io.sentry.android.core.internal.profiling.a aVar;
        File file;
        Throwable th;
        Object objP;
        Object objValueOf;
        String str;
        ?? linkedList;
        Field field;
        Throwable th2 = null;
        ?? dVar = 0;
        int i = 1;
        switch (this.x) {
            case 0:
                File[] fileArrListFiles = ((File) this.y).listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.lastModified() < r4.f - 300000) {
                        io.sentry.util.c.g(file2);
                    }
                }
                return;
            case 1:
                io.sentry.android.core.a aVar2 = (io.sentry.android.core.a) this.y;
                aVar2.E = SystemClock.uptimeMillis();
                aVar2.F.set(false);
                return;
            case 2:
                ((FrameMetricsAggregator) ((io.sentry.android.core.d) this.y).a.a()).b();
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ((io.sentry.android.core.i) this.y).i(true);
                return;
            case 4:
                ((io.sentry.android.core.u) this.y).a(true, null);
                return;
            case 5:
                io.sentry.android.core.g0 g0Var = (io.sentry.android.core.g0) this.y;
                if (g0Var != null) {
                    ProcessLifecycleOwner.F.C.f(g0Var);
                    return;
                }
                return;
            case 6:
                io.sentry.android.core.s0.c((r6) this.y);
                return;
            case 7:
                io.sentry.android.core.h1 h1Var = (io.sentry.android.core.h1) this.y;
                l4 l4Var = h1Var.B;
                if (h1Var.C) {
                    l4Var.q();
                }
                l4Var.l().getReplayController().m0();
                l4Var.l().getContinuousProfiler().a(false);
                return;
            case 8:
                io.sentry.android.core.t1 t1Var = (io.sentry.android.core.t1) this.y;
                io.sentry.util.a aVar3 = t1Var.O;
                aVar3.e();
                try {
                    t1Var.j(true);
                    aVar3.close();
                    return;
                } catch (Throwable th3) {
                    try {
                        aVar3.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            case 9:
                io.sentry.android.core.x1 x1Var = (io.sentry.android.core.x1) this.y;
                synchronized (x1Var.e) {
                    try {
                        if (x1Var.g != null) {
                            x1Var.a.t(r5.WARNING, "Timed out waiting for Perfetto profiling result.", new Object[0]);
                            x1Var.g.accept(null);
                            x1Var.g = new io.sentry.android.core.w1(x1Var);
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                if (!z || (aVar = x1Var.i) == null) {
                    return;
                }
                aVar.a(io.sentry.profiling.c.NOT_RECORDED);
                return;
            case 10:
                hd4 hd4Var = ((io.sentry.android.core.k2) this.y).h;
                while (true) {
                    io.sentry.android.core.j2 j2Var = (io.sentry.android.core.j2) hd4Var.d;
                    if (j2Var == null) {
                        hd4Var.e = null;
                        hd4Var.a = 0;
                        hd4Var.b = 0;
                        return;
                    } else {
                        hd4Var.d = j2Var.c;
                        io.sentry.android.core.t0 t0Var = (io.sentry.android.core.t0) hd4Var.c;
                        j2Var.c = (io.sentry.android.core.j2) t0Var.x;
                        t0Var.x = j2Var;
                    }
                }
                break;
            case 11:
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = (SystemEventsBreadcrumbsIntegration) this.y;
                systemEventsBreadcrumbsIntegration.q(systemEventsBreadcrumbsIntegration.z);
                return;
            case 12:
                ((AnrProfilingIntegration) this.y).B = SystemClock.uptimeMillis();
                return;
            case 13:
                ((io.sentry.internal.modules.f) this.y).a();
                return;
            case 14:
                ((io.sentry.android.ndk.c) this.y).b.getClass();
                NativeScope.nativeClearAttachments();
                return;
            case 15:
                ReplayIntegration replayIntegration = (ReplayIntegration) this.y;
                dr1 dr1Var = dr1.x;
                SentryAndroidOptions sentryAndroidOptions = replayIntegration.A;
                if (sentryAndroidOptions == null) {
                    t73.J("options");
                    throw null;
                }
                io.sentry.cache.g gVarFindPersistingScopeObserver = sentryAndroidOptions.findPersistingScopeObserver();
                if (gVarFindPersistingScopeObserver != null) {
                    SentryAndroidOptions sentryAndroidOptions2 = replayIntegration.A;
                    if (sentryAndroidOptions2 == null) {
                        t73.J("options");
                        throw null;
                    }
                    String str2 = (String) gVarFindPersistingScopeObserver.n(sentryAndroidOptions2, "replay.json", String.class);
                    if (str2 != null) {
                        io.sentry.protocol.w wVar = new io.sentry.protocol.w(str2);
                        if (wVar.equals(io.sentry.protocol.w.y)) {
                            replayIntegration.G0("");
                            return;
                        }
                        SentryAndroidOptions sentryAndroidOptions3 = replayIntegration.A;
                        if (sentryAndroidOptions3 == null) {
                            t73.J("options");
                            throw null;
                        }
                        String cacheDirPath = sentryAndroidOptions3.getCacheDirPath();
                        if (cacheDirPath == null || cacheDirPath.length() == 0) {
                            sentryAndroidOptions3.getLogger().t(r5.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                            file = null;
                        } else {
                            String cacheDirPath2 = sentryAndroidOptions3.getCacheDirPath();
                            cacheDirPath2.getClass();
                            file = new File(cacheDirPath2, "replay_" + wVar);
                            file.mkdirs();
                        }
                        File file3 = new File(file, ".ongoing_segment");
                        if (file3.exists()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file3), qf0.a), 8192);
                            try {
                                Iterator it = new rq0(new cl(2, bufferedReader)).iterator();
                                while (it.hasNext()) {
                                    Throwable th6 = th2;
                                    List listD0 = m17.D0((String) it.next(), new String[]{"="}, 2);
                                    linkedHashMap.put((String) listD0.get(0), (String) listD0.get(1));
                                    th2 = th6;
                                }
                                th = th2;
                                bufferedReader.close();
                                String str3 = (String) linkedHashMap.get("config.height");
                                Object objY = str3 != null ? t17.Y(str3) : th;
                                String str4 = (String) linkedHashMap.get("config.width");
                                ?? Y = str4 != null ? t17.Y(str4) : th;
                                String str5 = (String) linkedHashMap.get("config.frame-rate");
                                ?? Y2 = str5 != null ? t17.Y(str5) : th;
                                String str6 = (String) linkedHashMap.get("config.bit-rate");
                                ?? Y3 = str6 != null ? t17.Y(str6) : th;
                                String str7 = (String) linkedHashMap.get("segment.id");
                                ?? Y4 = str7 != null ? t17.Y(str7) : th;
                                try {
                                    String str8 = (String) linkedHashMap.get("segment.timestamp");
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    objP = io.sentry.config.a.p(str8);
                                } catch (Throwable unused) {
                                    objP = th;
                                }
                                try {
                                    String str9 = (String) linkedHashMap.get("replay.type");
                                    if (str9 == null) {
                                        str9 = "";
                                    }
                                    objValueOf = s6.valueOf(str9);
                                } catch (Throwable unused2) {
                                    objValueOf = th;
                                }
                                if (objY == null || Y == 0 || Y2 == 0 || Y3 == 0 || Y4 == 0) {
                                    str = "options";
                                    sentryAndroidOptions3.getLogger().t(r5.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", new Object[]{wVar});
                                    io.sentry.util.c.g(file);
                                    dVar = th;
                                } else {
                                    str = "options";
                                    ?? r19 = objY;
                                    if (Y4.intValue() == -1 || objP == null || objValueOf == null) {
                                        sentryAndroidOptions3.getLogger().t(r5.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", new Object[]{wVar});
                                        io.sentry.util.c.g(file);
                                        dVar = th;
                                    } else {
                                        io.sentry.android.replay.b0 b0Var = new io.sentry.android.replay.b0(Y.intValue(), r19.intValue(), 1.0f, 1.0f, Y2.intValue(), Y3.intValue());
                                        io.sentry.android.replay.j jVar = new io.sentry.android.replay.j(sentryAndroidOptions3, wVar);
                                        ArrayList arrayList = jVar.E;
                                        File fileP = jVar.p();
                                        if (fileP != null) {
                                            fileP.listFiles(new y(1, jVar));
                                        }
                                        if (arrayList.isEmpty()) {
                                            sentryAndroidOptions3.getLogger().t(r5.DEBUG, "No frames found for replay: %s, deleting the replay", new Object[]{wVar});
                                            io.sentry.util.c.g(file);
                                            dVar = th;
                                        } else {
                                            if (arrayList.size() > 1) {
                                                ll0.l0(new io.sentry.android.replay.f(0), arrayList);
                                            }
                                            String str10 = (String) linkedHashMap.get("replay.flushed");
                                            boolean zD = str10 != null ? t73.d(m17.N0(str10), Boolean.TRUE) : false;
                                            s6 s6Var = s6.SESSION;
                                            int iIntValue = (objValueOf == s6Var || zD) ? Y4.intValue() : 0;
                                            ?? date = objValueOf == s6Var ? objP : new Date(((io.sentry.android.replay.k) gl0.B0(arrayList)).b);
                                            long time = (((io.sentry.android.replay.k) gl0.J0(arrayList)).b - date.getTime()) + ((long) (1000 / Y2.intValue()));
                                            String str11 = (String) linkedHashMap.get("replay.recording");
                                            if (str11 != null) {
                                                b4 b4Var = (b4) sentryAndroidOptions3.getSerializer().b(new StringReader(str11), b4.class);
                                                if ((b4Var != null ? b4Var.y : th) != null) {
                                                    List list = b4Var.y;
                                                    list.getClass();
                                                    linkedList = new LinkedList(list);
                                                } else {
                                                    linkedList = th;
                                                }
                                                if (linkedList == 0) {
                                                    linkedList = dr1Var;
                                                }
                                            } else {
                                                linkedList = dr1Var;
                                            }
                                            dVar = new io.sentry.android.replay.d(b0Var, jVar, date, iIntValue, time, objValueOf, (String) linkedHashMap.get("replay.screen-at-start"), gl0.W0(linkedList, new io.sentry.android.replay.f(1)));
                                        }
                                    }
                                }
                                break;
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    qj8.f(bufferedReader, th7);
                                    throw th8;
                                }
                            }
                        } else {
                            sentryAndroidOptions3.getLogger().t(r5.DEBUG, "No ongoing segment found for replay: %s", new Object[]{wVar});
                            io.sentry.util.c.g(file);
                            str = "options";
                            th = null;
                        }
                        if (dVar == 0) {
                            replayIntegration.G0("");
                            return;
                        }
                        SentryAndroidOptions sentryAndroidOptions4 = replayIntegration.A;
                        if (sentryAndroidOptions4 == null) {
                            t73.J(str);
                            throw th;
                        }
                        Object objN = gVarFindPersistingScopeObserver.n(sentryAndroidOptions4, "breadcrumbs.json", List.class);
                        ?? r23 = objN instanceof List ? (List) objN : th;
                        l4 l4Var2 = replayIntegration.B;
                        SentryAndroidOptions sentryAndroidOptions5 = replayIntegration.A;
                        if (sentryAndroidOptions5 == null) {
                            t73.J(str);
                            throw th;
                        }
                        long j = ((io.sentry.android.replay.d) dVar).e;
                        Date date2 = ((io.sentry.android.replay.d) dVar).c;
                        int i2 = ((io.sentry.android.replay.d) dVar).d;
                        io.sentry.android.replay.b0 b0Var2 = ((io.sentry.android.replay.d) dVar).a;
                        io.sentry.android.replay.capture.k kVarA = io.sentry.android.replay.capture.h.a(l4Var2, sentryAndroidOptions5, j, date2, wVar, i2, b0Var2.b, b0Var2.a, ((io.sentry.android.replay.d) dVar).f, ((io.sentry.android.replay.d) dVar).b, b0Var2.e, b0Var2.f, ((io.sentry.android.replay.d) dVar).g, r23, new LinkedList(((io.sentry.android.replay.d) dVar).h), dr1Var, dr1Var);
                        if (kVarA instanceof io.sentry.android.replay.capture.i) {
                            l0 l0VarF = io.sentry.util.c.f(new io.sentry.android.replay.m());
                            io.sentry.android.replay.capture.i iVar = (io.sentry.android.replay.capture.i) kVarA;
                            l4 l4Var3 = replayIntegration.B;
                            if (l4Var3 != null) {
                                t6 t6Var = iVar.a;
                                l0VarF.h = iVar.b;
                                l4Var3.p(t6Var, l0VarF);
                            }
                        }
                        replayIntegration.G0(str2);
                        return;
                    }
                }
                replayIntegration.G0("");
                return;
            case 16:
                io.sentry.android.replay.y yVar = (io.sentry.android.replay.y) this.y;
                if (yVar.x.get()) {
                    return;
                }
                z31 z31Var = new z31(4, yVar);
                try {
                    Object value = io.sentry.android.replay.d0.b.getValue();
                    if (value == null || (field = (Field) io.sentry.android.replay.d0.c.getValue()) == null) {
                        return;
                    }
                    Object obj = field.get(value);
                    obj.getClass();
                    field.set(value, z31Var.invoke((ArrayList) obj));
                    return;
                } catch (Throwable th9) {
                    Log.w("WindowManagerSpy", th9);
                    return;
                }
            case 17:
                io.sentry.android.replay.capture.c cVar = (io.sentry.android.replay.capture.c) this.y;
                io.sentry.android.replay.j jVar2 = cVar.h;
                if (jVar2 != null) {
                    jVar2.close();
                }
                cVar.k.set(0L);
                cVar.n(null);
                io.sentry.protocol.w wVar2 = io.sentry.protocol.w.y;
                wVar2.getClass();
                io.sentry.android.replay.capture.b bVar = cVar.m;
                wj3 wj3Var = io.sentry.android.replay.capture.c.u[3];
                bVar.getClass();
                wj3Var.getClass();
                Object andSet = bVar.b.getAndSet(wVar2);
                if (t73.d(andSet, wVar2)) {
                    return;
                }
                io.sentry.android.replay.capture.a aVar4 = new io.sentry.android.replay.capture.a(andSet, wVar2, bVar.d, 0);
                io.sentry.android.replay.capture.c cVar2 = bVar.c;
                r6 r6Var = cVar2.a;
                if (r6Var.getThreadChecker().c()) {
                    cVar2.e.submit(new io.sentry.android.replay.util.i(new p2(i, aVar4), "CaptureStrategy.runInBackground"));
                    return;
                }
                try {
                    aVar4.invoke();
                    return;
                } catch (Throwable th10) {
                    r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th10);
                    return;
                }
            case 18:
                io.sentry.logger.c cVar3 = (io.sentry.logger.c) this.y;
                cVar3.B.a(cVar3.y.getShutdownTimeoutMillis());
                return;
            case 19:
                io.sentry.logger.c cVar4 = (io.sentry.logger.c) this.y;
                cVar4.B.a(cVar4.y.getShutdownTimeoutMillis());
                return;
            case 20:
                ((io.sentry.react.h) this.y).p.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                System.nanoTime();
                Double dValueOf = Double.valueOf((jCurrentTimeMillis * 1000000) / 1.0E9d);
                if (io.sentry.react.q.b != null) {
                    io.sentry.react.q.a.put("ttid-navigation-" + io.sentry.react.q.b, dValueOf);
                    return;
                }
                return;
            case 21:
                io.sentry.react.i iVar2 = (io.sentry.react.i) this.y;
                io.sentry.android.core.t0 t0Var2 = io.sentry.react.i.E;
                iVar2.y.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                System.nanoTime();
                Double dValueOf2 = Double.valueOf((jCurrentTimeMillis2 * 1000000) / 1.0E9d);
                if (iVar2.D == null) {
                    t0Var2.t(r5.ERROR, "[TimeToDisplay] parentSpanId removed before frame was rendered.", new Object[0]);
                    return;
                }
                if (iVar2.A) {
                    io.sentry.react.q.a.put(RNSentryOnDrawReporterManager.TTID_PREFIX + iVar2.D, dValueOf2);
                    return;
                } else {
                    if (!iVar2.B) {
                        t0Var2.t(r5.DEBUG, "[TimeToDisplay] display type removed before frame was rendered.", new Object[0]);
                        return;
                    }
                    io.sentry.react.q.a.put(RNSentryOnDrawReporterManager.TTFD_PREFIX + iVar2.D, dValueOf2);
                    return;
                }
            default:
                io.sentry.transport.p pVar = (io.sentry.transport.p) this.y;
                Iterator it2 = pVar.A.iterator();
                while (it2.hasNext()) {
                    ((io.sentry.transport.o) it2.next()).K(pVar);
                }
                return;
        }
    }

    public /* synthetic */ p4(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public /* synthetic */ p4(io.sentry.android.core.h0 h0Var, io.sentry.android.core.g0 g0Var) {
        this.x = 5;
        this.y = g0Var;
    }
}
