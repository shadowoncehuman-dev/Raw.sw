package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w4 implements j1 {
    public boolean a = true;
    public final SentryAndroidOptions b;
    public final io.sentry.transport.g c;
    public final io.sentry.logger.a d;
    public final io.sentry.metrics.a e;

    public w4(SentryAndroidOptions sentryAndroidOptions) {
        this.b = sentryAndroidOptions;
        s1 transportFactory = sentryAndroidOptions.getTransportFactory();
        if (transportFactory instanceof k3) {
            transportFactory = new q2();
            sentryAndroidOptions.setTransportFactory(transportFactory);
        }
        d0 d0VarRetrieveParsedDsn = sentryAndroidOptions.retrieveParsedDsn();
        String sentryClientName = sentryAndroidOptions.getSentryClientName();
        URI uri = d0VarRetrieveParsedDsn.c;
        String string = uri.resolve(uri.getPath() + "/envelope/").toString();
        String str = d0VarRetrieveParsedDsn.b;
        String str2 = d0VarRetrieveParsedDsn.a;
        StringBuilder sb = new StringBuilder("Sentry sentry_version=7,sentry_client=");
        sb.append(sentryClientName);
        sb.append(",sentry_key=");
        sb.append(str);
        sb.append((str2 == null || str2.length() <= 0) ? "" : ",sentry_secret=".concat(str2));
        String string2 = sb.toString();
        HashMap map = new HashMap();
        map.put("User-Agent", sentryClientName);
        map.put("X-Sentry-Auth", string2);
        this.c = transportFactory.c(sentryAndroidOptions, new io.sentry.internal.debugmeta.c(string, map));
        if (sentryAndroidOptions.getLogs().a) {
            this.d = sentryAndroidOptions.getLogs().b.c(sentryAndroidOptions, this);
        } else {
            this.d = io.sentry.logger.d.x;
        }
        if (sentryAndroidOptions.getMetrics().a) {
            this.e = sentryAndroidOptions.getMetrics().b.c(sentryAndroidOptions, this);
        } else {
            this.e = io.sentry.metrics.c.x;
        }
    }

    public static void l(v4 v4Var, e1 e1Var, boolean z) {
        if (e1Var != null) {
            if (v4Var.A == null) {
                v4Var.A = e1Var.c();
            }
            if (v4Var.F == null) {
                v4Var.F = e1Var.T();
            }
            if (v4Var.B == null) {
                v4Var.c(e1Var.G());
            } else {
                for (Map.Entry entry : e1Var.G().entrySet()) {
                    if (!v4Var.B.containsKey(entry.getKey())) {
                        v4Var.B.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            List list = v4Var.J;
            if (list == null || list.isEmpty()) {
                if (!z) {
                    v4Var.J = new ArrayList(new ArrayList(e1Var.y()));
                }
            } else if (!z) {
                Queue queueY = e1Var.y();
                List list2 = v4Var.J;
                if (list2 != null && !queueY.isEmpty()) {
                    list2.addAll(queueY);
                    Collections.sort(list2);
                }
            }
            if (v4Var.L == null) {
                Map extras = e1Var.getExtras();
                v4Var.L = extras != null ? new HashMap(extras) : null;
            } else {
                for (Map.Entry entry2 : e1Var.getExtras().entrySet()) {
                    if (!v4Var.L.containsKey(entry2.getKey())) {
                        v4Var.L.put((String) entry2.getKey(), entry2.getValue());
                    }
                }
            }
            io.sentry.protocol.e eVar = v4Var.y;
            for (Map.Entry entry3 : new io.sentry.protocol.e(e1Var.M()).x.entrySet()) {
                if (!eVar.b(entry3.getKey())) {
                    eVar.l(entry3.getValue(), (String) entry3.getKey());
                }
            }
        }
    }

    public static ArrayList q(l0 l0Var) {
        ArrayList arrayList = new ArrayList(l0Var.b);
        a aVar = l0Var.d;
        if (aVar != null) {
            arrayList.add(aVar);
        }
        a aVar2 = l0Var.e;
        if (aVar2 != null) {
            arrayList.add(aVar2);
        }
        a aVar3 = l0Var.f;
        if (aVar3 != null) {
            arrayList.add(aVar3);
        }
        a aVar4 = l0Var.g;
        if (aVar4 != null) {
            arrayList.add(aVar4);
        }
        return arrayList;
    }

    @Override // io.sentry.j1
    public final void a(boolean z) {
        SentryAndroidOptions sentryAndroidOptions = this.b;
        sentryAndroidOptions.getLogger().t(r5.INFO, "Closing SentryClient.", new Object[0]);
        try {
            b(z ? 0L : sentryAndroidOptions.getShutdownTimeoutMillis());
            this.d.a(z);
            this.e.a(z);
            this.c.a(z);
        } catch (IOException e) {
            sentryAndroidOptions.getLogger().m(r5.WARNING, "Failed to close the connection to the Sentry Server.", e);
        }
        for (g0 g0Var : sentryAndroidOptions.getEventProcessors()) {
            if (g0Var instanceof Closeable) {
                try {
                    ((Closeable) g0Var).close();
                } catch (IOException e2) {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "Failed to close the event processor {}.", new Object[]{g0Var, e2});
                }
            }
        }
        this.a = false;
    }

    @Override // io.sentry.j1
    public final void b(long j) {
        this.d.b(j);
        this.e.b(j);
        this.c.b(j);
    }

    @Override // io.sentry.j1
    public final io.sentry.transport.p c() {
        return this.c.c();
    }

    @Override // io.sentry.j1
    public final boolean d() {
        return this.c.d();
    }

    @Override // io.sentry.j1
    public final void e(d7 d7Var, l0 l0Var) {
        io.sentry.util.c.s(d7Var, "Session is required.");
        String str = d7Var.J;
        SentryAndroidOptions sentryAndroidOptions = this.b;
        if (str == null || str.isEmpty()) {
            sentryAndroidOptions.getLogger().t(r5.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            m1 serializer = sentryAndroidOptions.getSerializer();
            io.sentry.protocol.u sdkVersion = sentryAndroidOptions.getSdkVersion();
            io.sentry.util.c.s(serializer, "Serializer is required.");
            g(new io.sentry.internal.debugmeta.c((io.sentry.protocol.w) null, sdkVersion, f5.e(serializer, d7Var)), l0Var);
        } catch (IOException e) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to capture session.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:? */
    /* JADX WARN: Code duplicated, block: B:59:0x0132 */
    /* JADX WARN: Code duplicated, block: B:62:0x014d */
    /* JADX WARN: Code duplicated, block: B:64:0x0150 */
    /* JADX WARN: Code duplicated, block: B:67:0x0157 */
    /* JADX WARN: Code duplicated, block: B:70:0x015c */
    /* JADX WARN: Code duplicated, block: B:72:0x0170 */
    /* JADX WARN: Code duplicated, block: B:75:0x0177 */
    /* JADX WARN: Code duplicated, block: B:78:0x018f */
    @Override // io.sentry.j1
    public final io.sentry.protocol.w f(io.sentry.protocol.k kVar, l0 l0Var, e1 e1Var) {
        h5 h5Var;
        io.sentry.protocol.w wVar;
        io.sentry.protocol.w wVar2;
        io.sentry.internal.debugmeta.c cVarM;
        io.sentry.protocol.w wVarI;
        io.sentry.protocol.w wVarP;
        if (io.sentry.util.n.b()) {
            return io.sentry.protocol.w.y;
        }
        h5 h5Var2 = new h5();
        io.sentry.protocol.e eVar = h5Var2.y;
        eVar.l(kVar, "feedback");
        if (kVar.C == null) {
            kVar.C = e1Var.O();
        }
        SentryAndroidOptions sentryAndroidOptions = this.b;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing feedback: %s", new Object[]{h5Var2.x});
        if (w(h5Var2, l0Var)) {
            if (h5Var2.F == null) {
                h5Var2.F = e1Var.T();
            }
            if (h5Var2.B == null) {
                h5Var2.c(e1Var.G());
            } else {
                for (Map.Entry entry : e1Var.G().entrySet()) {
                    if (!h5Var2.B.containsKey(entry.getKey())) {
                        h5Var2.B.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            for (Map.Entry entry2 : new io.sentry.protocol.e(e1Var.M()).x.entrySet()) {
                if (!eVar.b(entry2.getKey())) {
                    eVar.l(entry2.getValue(), (String) entry2.getKey());
                }
            }
            o1 o1VarV = e1Var.v();
            if (eVar.j() == null) {
                if (o1VarV == null) {
                    eVar.x(n7.b(e1Var.B()));
                } else {
                    eVar.x(o1VarV.s());
                }
            }
            h5Var2 = t(h5Var2, l0Var, e1Var.U());
            if (h5Var2 == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Feedback was dropped by applyScope", new Object[0]);
                return io.sentry.protocol.w.y;
            }
        }
        h5 h5VarT = t(h5Var2, l0Var, sentryAndroidOptions.getEventProcessors());
        if (h5VarT != null) {
            e6 beforeSendFeedback = sentryAndroidOptions.getBeforeSendFeedback();
            if (beforeSendFeedback != null) {
                try {
                    io.sentry.util.m mVarA = io.sentry.util.n.a();
                    try {
                        h5VarT = ((z6) beforeSendFeedback).e(h5VarT, l0Var);
                        if (mVarA != null) {
                            mVarA.close();
                        }
                    } catch (Throwable th) {
                        if (mVarA == null) {
                            throw th;
                        }
                        try {
                            mVarA.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                        if (h5VarT == null) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                            sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.BEFORE_SEND, p.Feedback);
                        }
                        h5Var = h5VarT;
                        if (h5Var == null) {
                            return io.sentry.protocol.w.y;
                        }
                        wVar = io.sentry.protocol.w.y;
                        wVar2 = h5Var.x;
                        if (wVar2 == null) {
                            wVar2 = wVar;
                        }
                        if (kVar.B == null) {
                            wVarI = e1Var.i();
                            wVarP = sentryAndroidOptions.getReplayController().p(Boolean.FALSE);
                            if (!wVarP.equals(wVar)) {
                                wVarI = wVarP;
                            }
                            if (!wVarI.equals(wVar)) {
                                kVar.B = wVarI;
                            }
                        }
                        try {
                            cVarM = m(h5Var, q(l0Var), null, r(e1Var, l0Var, h5Var, h5Var.S), null);
                            l0Var.a();
                            if (cVarM != null) {
                                return v(cVarM, l0Var);
                            }
                            return wVar2;
                        } catch (io.sentry.exception.c | IOException e) {
                            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing feedback %s failed.", new Object[]{wVar2});
                            return io.sentry.protocol.w.y;
                        }
                    }
                } catch (Throwable th3) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "The BeforeSendFeedback callback threw an exception.", th3);
                    h5VarT = null;
                }
            }
            if (h5VarT == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.BEFORE_SEND, p.Feedback);
            }
        }
        h5Var = h5VarT;
        if (h5Var == null) {
            return io.sentry.protocol.w.y;
        }
        wVar = io.sentry.protocol.w.y;
        wVar2 = h5Var.x;
        if (wVar2 == null) {
            wVar2 = wVar;
        }
        if (kVar.B == null) {
            wVarI = e1Var.i();
            wVarP = sentryAndroidOptions.getReplayController().p(Boolean.FALSE);
            if (!wVarP.equals(wVar)) {
                wVarI = wVarP;
            }
            if (!wVarI.equals(wVar)) {
                kVar.B = wVarI;
            }
        }
        try {
            cVarM = m(h5Var, q(l0Var), null, r(e1Var, l0Var, h5Var, h5Var.S), null);
            l0Var.a();
            if (cVarM != null) {
                return v(cVarM, l0Var);
            }
            return wVar2;
        } catch (io.sentry.exception.c | IOException e2) {
            sentryAndroidOptions.getLogger().k(r5.WARNING, e2, "Capturing feedback %s failed.", new Object[]{wVar2});
            return io.sentry.protocol.w.y;
        }
    }

    @Override // io.sentry.j1
    public final io.sentry.protocol.w g(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        try {
            l0Var.a();
            return v(cVar, l0Var);
        } catch (IOException e) {
            this.b.getLogger().m(r5.ERROR, "Failed to capture envelope.", e);
            return io.sentry.protocol.w.y;
        }
    }

    @Override // io.sentry.j1
    public final io.sentry.protocol.w h(s3 s3Var) {
        Throwable e;
        io.sentry.util.c.s(s3Var, "profileChunk is required.");
        SentryAndroidOptions sentryAndroidOptions = this.b;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing profile chunk: %s", new Object[]{s3Var.z});
        io.sentry.protocol.w wVar = s3Var.z;
        io.sentry.protocol.f fVarA = io.sentry.protocol.f.a(s3Var.x, sentryAndroidOptions);
        if (fVarA != null) {
            s3Var.x = fVarA;
        }
        try {
            return v(new io.sentry.internal.debugmeta.c(new a5(wVar, sentryAndroidOptions.getSdkVersion(), null), Collections.singletonList("application/x-perfetto-trace".equals(s3Var.H) ? f5.c(s3Var, sentryAndroidOptions.getSerializer()) : f5.d(s3Var, sentryAndroidOptions.getSerializer(), sentryAndroidOptions.getProfilerConverter()))), null);
        } catch (io.sentry.exception.c e2) {
            e = e2;
            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing profile chunk %s failed.", new Object[]{wVar});
            return io.sentry.protocol.w.y;
        } catch (IOException e3) {
            e = e3;
            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing profile chunk %s failed.", new Object[]{wVar});
            return io.sentry.protocol.w.y;
        }
    }

    @Override // io.sentry.j1
    public final io.sentry.protocol.w i(t6 t6Var, e1 e1Var, l0 l0Var) {
        if (io.sentry.util.n.b()) {
            return io.sentry.protocol.w.y;
        }
        if (w(t6Var, l0Var)) {
            io.sentry.protocol.r rVar = t6Var.A;
            io.sentry.protocol.e eVar = t6Var.y;
            if (rVar == null) {
                t6Var.A = e1Var.c();
            }
            if (t6Var.F == null) {
                t6Var.F = e1Var.T();
            }
            if (t6Var.B == null) {
                t6Var.c(e1Var.G());
            } else {
                for (Map.Entry entry : e1Var.G().entrySet()) {
                    if (!t6Var.B.containsKey(entry.getKey())) {
                        t6Var.B.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            for (Map.Entry entry2 : new io.sentry.protocol.e(e1Var.M()).x.entrySet()) {
                if (!eVar.b(entry2.getKey())) {
                    eVar.l(entry2.getValue(), (String) entry2.getKey());
                }
            }
            o1 o1VarV = e1Var.v();
            if (eVar.j() == null) {
                if (o1VarV == null) {
                    eVar.x(n7.b(e1Var.B()));
                } else {
                    eVar.x(o1VarV.s());
                }
            }
        }
        SentryAndroidOptions sentryAndroidOptions = this.b;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing session replay: %s", new Object[]{t6Var.x});
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        io.sentry.protocol.w wVar2 = t6Var.x;
        if (wVar2 != null) {
            wVar = wVar2;
        }
        for (g0 g0Var : sentryAndroidOptions.getEventProcessors()) {
            try {
                t6Var = g0Var.a(t6Var, l0Var);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().k(r5.ERROR, th, "An exception occurred while processing replay event by processor: %s", new Object[]{g0Var.getClass().getName()});
            }
            if (t6Var == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Replay event was dropped by a processor: %s", new Object[]{g0Var.getClass().getName()});
                sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.EVENT_PROCESSOR, p.Replay);
                break;
            }
        }
        if (t6Var != null) {
            sentryAndroidOptions.getBeforeSendReplay();
        }
        if (t6Var == null) {
            return io.sentry.protocol.w.y;
        }
        try {
            io.sentry.internal.debugmeta.c cVarP = p(t6Var, l0Var.h, r(e1Var, l0Var, t6Var, null), io.sentry.hints.b.class.isInstance(l0Var.b("sentry:typeCheckHint")));
            l0Var.a();
            this.c.g0(cVarP, l0Var);
            return wVar;
        } catch (IOException e) {
            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing event %s failed.", new Object[]{wVar});
            return io.sentry.protocol.w.y;
        }
    }

    @Override // io.sentry.j1
    public final boolean isEnabled() {
        return this.a;
    }

    @Override // io.sentry.j1
    public final io.sentry.protocol.w j(io.sentry.protocol.f0 f0Var, l7 l7Var, e1 e1Var, l0 l0Var, v3 v3Var) {
        List listK;
        if (io.sentry.util.n.b()) {
            return io.sentry.protocol.w.y;
        }
        if (l0Var == null) {
            l0Var = new l0();
        }
        if (w(f0Var, l0Var) && (listK = e1Var.K()) != null) {
            l0Var.b.addAll(listK);
        }
        SentryAndroidOptions sentryAndroidOptions = this.b;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Capturing transaction: %s", new Object[]{f0Var.x});
        List ignoredTransactions = sentryAndroidOptions.getIgnoredTransactions();
        String str = f0Var.M;
        if (str != null && ignoredTransactions != null && !ignoredTransactions.isEmpty()) {
            Iterator it = ignoredTransactions.iterator();
            while (it.hasNext()) {
                if (((j0) it.next()).a.equalsIgnoreCase(str)) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Transaction was dropped as transaction name %s is ignored", new Object[]{f0Var.M});
                    io.sentry.clientreport.f clientReportRecorder = sentryAndroidOptions.getClientReportRecorder();
                    io.sentry.clientreport.d dVar = io.sentry.clientreport.d.EVENT_PROCESSOR;
                    clientReportRecorder.a(dVar, p.Transaction);
                    sentryAndroidOptions.getClientReportRecorder().r(dVar, p.Span, f0Var.P.size() + 1);
                    return io.sentry.protocol.w.y;
                }
            }
            Iterator it2 = ignoredTransactions.iterator();
            while (it2.hasNext()) {
                Pattern pattern = ((j0) it2.next()).b;
                if (pattern == null ? false : pattern.matcher(str).matches()) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Transaction was dropped as transaction name %s is ignored", new Object[]{f0Var.M});
                    io.sentry.clientreport.f clientReportRecorder2 = sentryAndroidOptions.getClientReportRecorder();
                    io.sentry.clientreport.d dVar2 = io.sentry.clientreport.d.EVENT_PROCESSOR;
                    clientReportRecorder2.a(dVar2, p.Transaction);
                    sentryAndroidOptions.getClientReportRecorder().r(dVar2, p.Span, f0Var.P.size() + 1);
                    return io.sentry.protocol.w.y;
                }
            }
        }
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        io.sentry.protocol.w wVarV = f0Var.x;
        if (wVarV == null) {
            wVarV = wVar;
        }
        if (w(f0Var, l0Var)) {
            l(f0Var, e1Var, io.sentry.hints.d.class.isInstance(l0Var.b("sentry:typeCheckHint")));
            f0Var = u(f0Var, l0Var, e1Var.U());
            if (f0Var == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Transaction was dropped by applyScope", new Object[0]);
            }
        }
        if (f0Var != null) {
            f0Var = u(f0Var, l0Var, sentryAndroidOptions.getEventProcessors());
        }
        io.sentry.protocol.f0 f0Var2 = f0Var;
        if (f0Var2 == null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Transaction was dropped by Event processors.", new Object[0]);
            return wVar;
        }
        ArrayList arrayList = f0Var2.P;
        int size = arrayList.size();
        sentryAndroidOptions.getBeforeSendTransaction();
        int size2 = arrayList.size();
        if (size2 < size) {
            int i = size - size2;
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "%d spans were dropped by beforeSendTransaction.", new Object[]{Integer.valueOf(i)});
            sentryAndroidOptions.getClientReportRecorder().r(io.sentry.clientreport.d.BEFORE_SEND, p.Span, i);
        }
        try {
            ArrayList arrayListQ = q(l0Var);
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayListQ.iterator();
            while (it3.hasNext()) {
                ((a) it3.next()).getClass();
            }
            io.sentry.internal.debugmeta.c cVarM = m(f0Var2, arrayList2, null, l7Var, v3Var);
            l0Var.a();
            if (cVarM != null) {
                wVarV = v(cVarM, l0Var);
            }
        } catch (io.sentry.exception.c | IOException e) {
            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing transaction %s failed.", new Object[]{wVarV});
            wVarV = io.sentry.protocol.w.y;
        }
        if (!wVarV.equals(io.sentry.protocol.w.y)) {
            f7 f7VarJ = f0Var2.y.j();
            if (f7VarJ != null) {
                sentryAndroidOptions.getReplayController().G(f7VarJ.x);
            }
            String str2 = f0Var2.M;
            if (str2 != null && !str2.isEmpty()) {
                sentryAndroidOptions.getReplayController().u0(str2);
            }
        }
        return wVarV;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01cd */
    /* JADX WARN: Code duplicated, block: B:118:0x0234 */
    /* JADX WARN: Code duplicated, block: B:119:0x0235 */
    /* JADX WARN: Code duplicated, block: B:121:0x023e */
    /* JADX WARN: Code duplicated, block: B:126:0x025e */
    /* JADX WARN: Code duplicated, block: B:128:0x0261 */
    /* JADX WARN: Code duplicated, block: B:129:0x0263 */
    /* JADX WARN: Code duplicated, block: B:130:0x026e */
    /* JADX WARN: Code duplicated, block: B:138:0x0281 */
    /* JADX WARN: Code duplicated, block: B:139:0x028d */
    /* JADX WARN: Code duplicated, block: B:142:0x02a1 */
    /* JADX WARN: Code duplicated, block: B:143:0x02a3 */
    /* JADX WARN: Code duplicated, block: B:153:0x02e0 */
    /* JADX WARN: Code duplicated, block: B:154:0x02e2 */
    /* JADX WARN: Code duplicated, block: B:155:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:156:0x02e6 */
    /* JADX WARN: Code duplicated, block: B:175:0x0320 */
    /* JADX WARN: Code duplicated, block: B:181:0x0343 */
    /* JADX WARN: Code duplicated, block: B:191:0x035f */
    /* JADX WARN: Code duplicated, block: B:192:0x0364 */
    /* JADX WARN: Code duplicated, block: B:196:0x0370 */
    /* JADX WARN: Code duplicated, block: B:199:0x037f */
    /* JADX WARN: Code duplicated, block: B:211:0x03a9 */
    /* JADX WARN: Code duplicated, block: B:212:0x03ac */
    /* JADX WARN: Code duplicated, block: B:215:0x03b3 */
    /* JADX WARN: Code duplicated, block: B:220:0x03bd */
    /* JADX WARN: Code duplicated, block: B:223:0x03c9 */
    /* JADX WARN: Code duplicated, block: B:233:0x0402 */
    /* JADX WARN: Code duplicated, block: B:234:0x0411 */
    /* JADX WARN: Code duplicated, block: B:236:0x01e8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [io.sentry.protocol.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10, types: [io.sentry.protocol.w] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [io.sentry.protocol.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r5v15, types: [io.sentry.protocol.w] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$OOoooOoOo0OO
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    @Override // io.sentry.j1
    public final io.sentry.protocol.w k(h5 h5Var, e1 e1Var, l0 l0Var) {
        h5 h5Var2;
        List list;
        d7 d7VarC;
        d7 d7VarC2;
        io.sentry.util.l lVarA;
        c7 c7Var;
        c7 c7Var2;
        boolean z;
        ?? r0;
        ?? r13;
        boolean z2;
        Throwable e;
        ?? V;
        q1 q1VarN;
        Object objB;
        String str;
        ArrayList arrayListQ;
        io.sentry.internal.debugmeta.c cVarM;
        ?? I;
        ?? P;
        ?? r3;
        q1 q1VarN2;
        c cVar;
        io.sentry.protocol.w wVar;
        io.sentry.protocol.j jVarH;
        List listK;
        h5 h5VarS = h5Var;
        if (io.sentry.util.n.b()) {
            return io.sentry.protocol.w.y;
        }
        if (w(h5VarS, l0Var) && !io.sentry.hints.d.class.isInstance(l0Var.b("sentry:typeCheckHint")) && e1Var != null && (listK = e1Var.K()) != null) {
            l0Var.b.addAll(listK);
        }
        SentryAndroidOptions sentryAndroidOptions = this.b;
        ILogger logger = sentryAndroidOptions.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "Capturing event: %s", new Object[]{h5VarS.x});
        Throwable thA = h5VarS.a();
        if (thA != null && sentryAndroidOptions.getIgnoredExceptionsForType().contains(thA.getClass())) {
            sentryAndroidOptions.getLogger().t(r5Var, "Event was dropped as the exception %s is ignored", new Object[]{thA.getClass()});
            sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.EVENT_PROCESSOR, p.Error);
            return io.sentry.protocol.w.y;
        }
        List<j0> ignoredErrors = sentryAndroidOptions.getIgnoredErrors();
        if (ignoredErrors != null && !ignoredErrors.isEmpty()) {
            HashSet<String> hashSet = new HashSet();
            io.sentry.protocol.p pVar = h5VarS.N;
            if (pVar != null) {
                String str2 = pVar.y;
                if (str2 != null) {
                    hashSet.add(str2);
                }
                String str3 = pVar.x;
                if (str3 != null) {
                    hashSet.add(str3);
                }
            }
            Throwable thA2 = h5VarS.a();
            if (thA2 != null) {
                hashSet.add(thA2.toString());
            }
            Iterator it = ignoredErrors.iterator();
            while (it.hasNext()) {
                if (hashSet.contains(((j0) it.next()).a)) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped as it matched a string/pattern in ignoredErrors", new Object[]{h5VarS.N});
                    sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.EVENT_PROCESSOR, p.Error);
                    return io.sentry.protocol.w.y;
                }
            }
            for (j0 j0Var : ignoredErrors) {
                for (String str4 : hashSet) {
                    Pattern pattern = j0Var.b;
                    if (pattern == null ? false : pattern.matcher(str4).matches()) {
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped as it matched a string/pattern in ignoredErrors", new Object[]{h5VarS.N});
                        sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.EVENT_PROCESSOR, p.Error);
                        return io.sentry.protocol.w.y;
                    }
                }
            }
        }
        if (w(h5VarS, l0Var)) {
            if (e1Var != null) {
                l(h5VarS, e1Var, io.sentry.hints.d.class.isInstance(l0Var.b("sentry:typeCheckHint")));
                String str5 = h5VarS.S;
                io.sentry.protocol.e eVar = h5VarS.y;
                if (str5 == null) {
                    h5VarS.S = e1Var.V();
                }
                if (h5VarS.T == null) {
                    h5VarS.i(e1Var.S());
                }
                if (e1Var.A() != null) {
                    h5VarS.R = e1Var.A();
                }
                o1 o1VarV = e1Var.v();
                if (eVar.j() == null) {
                    if (o1VarV == null) {
                        eVar.x(n7.b(e1Var.B()));
                    } else {
                        eVar.x(o1VarV.s());
                    }
                }
                if (eVar.g() == null && (jVarH = e1Var.h()) != null) {
                    eVar.r(jVarH);
                }
                h5VarS = s(h5VarS, l0Var, e1Var.U());
            }
            if (h5VarS == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped by applyScope", new Object[0]);
                return io.sentry.protocol.w.y;
            }
        }
        h5 h5VarS2 = s(h5VarS, l0Var, sentryAndroidOptions.getEventProcessors());
        if (h5VarS2 != null) {
            e6 beforeSend = sentryAndroidOptions.getBeforeSend();
            if (beforeSend != null) {
                try {
                    io.sentry.util.m mVarA = io.sentry.util.n.a();
                    try {
                        h5VarS2 = ((z6) beforeSend).e(h5VarS2, l0Var);
                        if (mVarA != null) {
                            mVarA.close();
                        }
                    } catch (Throwable th) {
                        if (mVarA == null) {
                            throw th;
                        }
                        try {
                            mVarA.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                        if (h5VarS2 == null) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                            sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.BEFORE_SEND, p.Error);
                        }
                        h5Var2 = h5VarS2;
                        if (h5Var2 != null) {
                            try {
                                if (sentryAndroidOptions.isEnableEventSizeLimiting()) {
                                    sentryAndroidOptions.getLogger().t(r5.INFO, "Event %s exceeds %d bytes limit. Reducing size by dropping fields.", new Object[]{h5Var2.x, 1048576L});
                                    sentryAndroidOptions.getOnOversizedEvent();
                                    list = h5Var2.J;
                                    if (list != null) {
                                        h5Var2.J = null;
                                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Removed breadcrumbs to reduce size of event %s", new Object[]{h5Var2.x});
                                    }
                                    if (io.sentry.util.c.m(h5Var2, sentryAndroidOptions)) {
                                        io.sentry.util.c.w(h5Var2, sentryAndroidOptions);
                                        if (!io.sentry.util.c.m(h5Var2, sentryAndroidOptions)) {
                                            sentryAndroidOptions.getLogger().t(r5.WARNING, "Event %s still exceeds size limit after reducing all fields. Event may be rejected by server.", new Object[]{h5Var2.x});
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                sentryAndroidOptions.getLogger().m(r5.ERROR, "An error occurred while limiting event size. Event will be sent as-is.", th3);
                            }
                        }
                        if (h5Var2 == null) {
                            return io.sentry.protocol.w.y;
                        }
                        if (e1Var != null) {
                            d7VarC = e1Var.C(new a2(6));
                        } else {
                            d7VarC = null;
                        }
                        if (d7VarC == null) {
                            if (e1Var != null) {
                                d7VarC2 = e1Var.C(new fm(this, h5Var2, l0Var, 16));
                            } else {
                                sentryAndroidOptions.getLogger().t(r5.INFO, "Scope is null on client.captureEvent", new Object[0]);
                                d7VarC2 = null;
                            }
                        } else if (e1Var != null) {
                            d7VarC2 = e1Var.C(new fm(this, h5Var2, l0Var, 16));
                        } else {
                            sentryAndroidOptions.getLogger().t(r5.INFO, "Scope is null on client.captureEvent", new Object[0]);
                            d7VarC2 = null;
                        }
                        if (sentryAndroidOptions.getSampleRate() == null) {
                            lVarA = null;
                        } else {
                            lVarA = io.sentry.util.o.a();
                        }
                        if (sentryAndroidOptions.getSampleRate() != null) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event %s was dropped due to sampling decision.", new Object[]{h5Var2.x});
                            sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.SAMPLE_RATE, p.Error);
                            h5Var2 = null;
                        }
                        if (d7VarC2 != null) {
                            z = false;
                        } else if (d7VarC == null) {
                            z = true;
                        } else {
                            c7Var = d7VarC2.D;
                            c7Var2 = c7.Crashed;
                            if (c7Var == c7Var2) {
                                z = false;
                            } else {
                                z = false;
                            }
                        }
                        if (h5Var2 != null) {
                        }
                        r0 = io.sentry.protocol.w.y;
                        if (h5Var2 != null) {
                            r13 = r0;
                        } else {
                            r13 = r0;
                        }
                        boolean zIsInstance = io.sentry.hints.b.class.isInstance(l0Var.b("sentry:typeCheckHint"));
                        if (io.sentry.hints.d.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (h5Var2 != null) {
                            sentryAndroidOptions.getSessionReplay().getClass();
                            if (e1Var != null) {
                                I = e1Var.i();
                            } else {
                                I = r0;
                            }
                            P = sentryAndroidOptions.getReplayController().p(Boolean.valueOf(h5Var2.f() != null));
                            r3 = I;
                            if (!P.equals(r0)) {
                                r3 = P;
                            }
                            if (e1Var != null) {
                                cVar.a.put("sentry-replay_id", r3.a());
                            }
                        }
                        try {
                            if (h5Var2 != null) {
                                str = h5Var2.S;
                            } else {
                                str = null;
                            }
                            l7 l7VarR = r(e1Var, l0Var, h5Var2, str);
                            if (h5Var2 != null) {
                                arrayListQ = q(l0Var);
                            } else {
                                arrayListQ = null;
                            }
                            cVarM = m(h5Var2, arrayListQ, d7VarC2, l7VarR, null);
                            l0Var.a();
                            V = r13;
                            if (cVarM != null) {
                                V = v(cVarM, l0Var);
                            }
                        } catch (io.sentry.exception.c e2) {
                            e = e2;
                            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing event %s failed.", new Object[]{r13});
                            l0Var.d(Boolean.TRUE, "sentry:captureFailed");
                            V = io.sentry.protocol.w.y;
                        } catch (IOException e3) {
                            e = e3;
                            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing event %s failed.", new Object[]{r13});
                            l0Var.d(Boolean.TRUE, "sentry:captureFailed");
                            V = io.sentry.protocol.w.y;
                        }
                        if (e1Var != null) {
                            objB = l0Var.b("sentry:typeCheckHint");
                            if (objB instanceof io.sentry.hints.c) {
                                ((io.sentry.hints.c) objB).g(q1VarN.p());
                                q1VarN.g(j7.ABORTED, false, l0Var);
                            } else {
                                q1VarN.g(j7.ABORTED, false, null);
                            }
                        }
                        return V;
                    }
                } catch (Throwable th4) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.", th4);
                    h5VarS2 = null;
                }
            }
            if (h5VarS2 == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.BEFORE_SEND, p.Error);
            }
        }
        h5Var2 = h5VarS2;
        if (h5Var2 != null) {
            try {
                if (sentryAndroidOptions.isEnableEventSizeLimiting() && !io.sentry.util.c.m(h5Var2, sentryAndroidOptions)) {
                    sentryAndroidOptions.getLogger().t(r5.INFO, "Event %s exceeds %d bytes limit. Reducing size by dropping fields.", new Object[]{h5Var2.x, 1048576L});
                    sentryAndroidOptions.getOnOversizedEvent();
                    list = h5Var2.J;
                    if (list != null && !list.isEmpty()) {
                        h5Var2.J = null;
                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "Removed breadcrumbs to reduce size of event %s", new Object[]{h5Var2.x});
                    }
                    if (io.sentry.util.c.m(h5Var2, sentryAndroidOptions)) {
                        io.sentry.util.c.w(h5Var2, sentryAndroidOptions);
                        if (!io.sentry.util.c.m(h5Var2, sentryAndroidOptions)) {
                            sentryAndroidOptions.getLogger().t(r5.WARNING, "Event %s still exceeds size limit after reducing all fields. Event may be rejected by server.", new Object[]{h5Var2.x});
                        }
                    }
                }
            } catch (Throwable th5) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "An error occurred while limiting event size. Event will be sent as-is.", th5);
            }
        }
        if (h5Var2 == null) {
            return io.sentry.protocol.w.y;
        }
        if (e1Var != null) {
            d7VarC = e1Var.C(new a2(6));
        } else {
            d7VarC = null;
        }
        if ((d7VarC == null && d7VarC.D != c7.Ok) || !io.sentry.util.c.u(l0Var)) {
            d7VarC2 = null;
        } else if (e1Var != null) {
            d7VarC2 = e1Var.C(new fm(this, h5Var2, l0Var, 16));
        } else {
            sentryAndroidOptions.getLogger().t(r5.INFO, "Scope is null on client.captureEvent", new Object[0]);
            d7VarC2 = null;
        }
        if (sentryAndroidOptions.getSampleRate() == null) {
            lVarA = null;
        } else {
            lVarA = io.sentry.util.o.a();
        }
        if (sentryAndroidOptions.getSampleRate() != null && lVarA != null && sentryAndroidOptions.getSampleRate().doubleValue() < lVarA.c()) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event %s was dropped due to sampling decision.", new Object[]{h5Var2.x});
            sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.SAMPLE_RATE, p.Error);
            h5Var2 = null;
        }
        if (d7VarC2 != null) {
            z = false;
        } else if (d7VarC == null) {
            z = true;
        } else {
            c7Var = d7VarC2.D;
            c7Var2 = c7.Crashed;
            if ((c7Var == c7Var2 || d7VarC.D == c7Var2) && (d7VarC2.z.get() <= 0 || d7VarC.z.get() > 0)) {
                z = false;
            } else {
                z = true;
            }
        }
        if (h5Var2 != null && !z) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Not sending session update for dropped event as it did not cause the session health to change.", new Object[0]);
            return io.sentry.protocol.w.y;
        }
        r0 = io.sentry.protocol.w.y;
        if (h5Var2 != null || (wVar = h5Var2.x) == null) {
            r13 = r0;
        } else {
            r13 = wVar;
        }
        boolean zIsInstance2 = io.sentry.hints.b.class.isInstance(l0Var.b("sentry:typeCheckHint"));
        if (io.sentry.hints.d.class.isInstance(l0Var.b("sentry:typeCheckHint")) || io.sentry.android.core.a1.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (h5Var2 != null && !zIsInstance2 && !z2 && (h5Var2.g() || h5Var2.f() != null)) {
            sentryAndroidOptions.getSessionReplay().getClass();
            if (e1Var != null) {
                I = e1Var.i();
            } else {
                I = r0;
            }
            P = sentryAndroidOptions.getReplayController().p(Boolean.valueOf(h5Var2.f() != null));
            r3 = I;
            if (!P.equals(r0)) {
                r3 = P;
            }
            if (e1Var != null && !r3.equals(r0) && (q1VarN2 = e1Var.n()) != null && (cVar = q1VarN2.s().J) != null && !r0.equals(r3)) {
                cVar.a.put("sentry-replay_id", r3.a());
            }
        }
        try {
            if (h5Var2 != null) {
                str = h5Var2.S;
            } else {
                str = null;
            }
            l7 l7VarR2 = r(e1Var, l0Var, h5Var2, str);
            if (h5Var2 != null) {
                arrayListQ = q(l0Var);
            } else {
                arrayListQ = null;
            }
            cVarM = m(h5Var2, arrayListQ, d7VarC2, l7VarR2, null);
            l0Var.a();
            V = r13;
            if (cVarM != null) {
                V = v(cVarM, l0Var);
            }
        } catch (io.sentry.exception.c e4) {
            e = e4;
            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing event %s failed.", new Object[]{r13});
            l0Var.d(Boolean.TRUE, "sentry:captureFailed");
            V = io.sentry.protocol.w.y;
        } catch (IOException e5) {
            e = e5;
            sentryAndroidOptions.getLogger().k(r5.WARNING, e, "Capturing event %s failed.", new Object[]{r13});
            l0Var.d(Boolean.TRUE, "sentry:captureFailed");
            V = io.sentry.protocol.w.y;
        }
        if (e1Var != null && (q1VarN = e1Var.n()) != null && io.sentry.hints.l.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
            objB = l0Var.b("sentry:typeCheckHint");
            if (objB instanceof io.sentry.hints.c) {
                ((io.sentry.hints.c) objB).g(q1VarN.p());
                q1VarN.g(j7.ABORTED, false, l0Var);
            } else {
                q1VarN.g(j7.ABORTED, false, null);
            }
        }
        return V;
    }

    public final io.sentry.internal.debugmeta.c m(v4 v4Var, ArrayList arrayList, d7 d7Var, l7 l7Var, v3 v3Var) {
        io.sentry.protocol.w wVar;
        ArrayList arrayList2 = new ArrayList();
        SentryAndroidOptions sentryAndroidOptions = this.b;
        if (v4Var != null) {
            m1 serializer = sentryAndroidOptions.getSerializer();
            Charset charset = f5.d;
            io.sentry.util.c.s(serializer, "ISerializer is required.");
            io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new k60(serializer, 12, v4Var));
            arrayList2.add(new f5(new g5(q5.resolve(v4Var), new b5(cVar, 9), "application/json", null, null), new b5(cVar, 10)));
            wVar = v4Var.x;
        } else {
            wVar = null;
        }
        if (d7Var != null) {
            arrayList2.add(f5.e(sentryAndroidOptions.getSerializer(), d7Var));
        }
        if (v3Var != null) {
            long maxTraceFileSize = sentryAndroidOptions.getMaxTraceFileSize();
            m1 serializer2 = sentryAndroidOptions.getSerializer();
            Charset charset2 = f5.d;
            File file = v3Var.x;
            io.sentry.internal.debugmeta.c cVar2 = new io.sentry.internal.debugmeta.c(new c5(file, maxTraceFileSize, v3Var, serializer2));
            arrayList2.add(new f5(new g5(q5.Profile, new b5(cVar2, 7), "application-json", file.getName(), null), new b5(cVar2, 8)));
            if (wVar == null) {
                wVar = new io.sentry.protocol.w(v3Var.T);
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                m1 serializer3 = sentryAndroidOptions.getSerializer();
                ILogger logger = sentryAndroidOptions.getLogger();
                long maxAttachmentSize = sentryAndroidOptions.getMaxAttachmentSize();
                Charset charset3 = f5.d;
                io.sentry.internal.debugmeta.c cVar3 = new io.sentry.internal.debugmeta.c(new c5(aVar, maxAttachmentSize, serializer3, logger));
                arrayList2.add(new f5(new g5(q5.Attachment, new b5(cVar3, 4), aVar.e, aVar.d, aVar.f), new b5(cVar3, 5)));
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new io.sentry.internal.debugmeta.c(new a5(wVar, sentryAndroidOptions.getSdkVersion(), l7Var), arrayList2);
    }

    public final io.sentry.internal.debugmeta.c n(u5 u5Var) {
        ArrayList arrayList = new ArrayList();
        SentryAndroidOptions sentryAndroidOptions = this.b;
        m1 serializer = sentryAndroidOptions.getSerializer();
        Charset charset = f5.d;
        io.sentry.util.c.s(serializer, "ISerializer is required.");
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new k60(serializer, 11, u5Var));
        arrayList.add(new f5(new g5(q5.Log, new b5(cVar, 2), "application/vnd.sentry.items.log+json", null, null, null, Integer.valueOf(((List) u5Var.y).size())), new b5(cVar, 3)));
        return new io.sentry.internal.debugmeta.c(new a5(null, sentryAndroidOptions.getSdkVersion(), null), arrayList);
    }

    public final io.sentry.internal.debugmeta.c o(y5 y5Var) {
        ArrayList arrayList = new ArrayList();
        SentryAndroidOptions sentryAndroidOptions = this.b;
        m1 serializer = sentryAndroidOptions.getSerializer();
        Charset charset = f5.d;
        io.sentry.util.c.s(serializer, "ISerializer is required.");
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new k60(serializer, 14, y5Var));
        arrayList.add(new f5(new g5(q5.TraceMetric, new b5(cVar, 16), "application/vnd.sentry.items.trace-metric+json", null, null, null, Integer.valueOf(y5Var.x.size())), new b5(cVar, 17)));
        return new io.sentry.internal.debugmeta.c(new a5(null, sentryAndroidOptions.getSdkVersion(), null), arrayList);
    }

    public final io.sentry.internal.debugmeta.c p(final t6 t6Var, final b4 b4Var, l7 l7Var, final boolean z) {
        ArrayList arrayList = new ArrayList();
        SentryAndroidOptions sentryAndroidOptions = this.b;
        final m1 serializer = sentryAndroidOptions.getSerializer();
        final ILogger logger = sentryAndroidOptions.getLogger();
        Charset charset = f5.d;
        final File file = t6Var.M;
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new Callable() { // from class: io.sentry.d5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                m1 m1Var = serializer;
                t6 t6Var2 = t6Var;
                File file2 = file;
                ILogger iLogger = logger;
                boolean z2 = z;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f5.d), 512);
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            m1Var.a(t6Var2, bufferedWriter);
                            linkedHashMap.put(q5.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                            byteArrayOutputStream.reset();
                            b4 b4Var2 = b4Var;
                            if (b4Var2 != null) {
                                m1Var.a(b4Var2, bufferedWriter);
                                linkedHashMap.put(q5.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                                byteArrayOutputStream.reset();
                            }
                            if (file2 != null && file2.exists()) {
                                byte[] bArrQ = io.sentry.util.c.q(10485760L, file2.getPath());
                                if (bArrQ.length > 0) {
                                    linkedHashMap.put(q5.ReplayVideo.getItemType(), bArrQ);
                                }
                            }
                            byte[] bArrI = f5.i(linkedHashMap);
                            bufferedWriter.close();
                            byteArrayOutputStream.close();
                            if (file2 != null) {
                                if (z2) {
                                    io.sentry.util.c.g(file2.getParentFile());
                                    return bArrI;
                                }
                                file2.delete();
                            }
                            return bArrI;
                        } catch (Throwable th) {
                            try {
                                bufferedWriter.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        iLogger.m(r5.ERROR, "Could not serialize replay recording", th5);
                        return null;
                    } finally {
                        if (file2 != null) {
                            if (z2) {
                                io.sentry.util.c.g(file2.getParentFile());
                            } else {
                                file2.delete();
                            }
                        }
                    }
                }
            }
        });
        arrayList.add(new f5(new g5(q5.ReplayVideo, new b5(cVar, 13), null, null, null), new b5(cVar, 15)));
        return new io.sentry.internal.debugmeta.c(new a5(t6Var.x, sentryAndroidOptions.getSessionReplay().n, l7Var), arrayList);
    }

    public final l7 r(e1 e1Var, l0 l0Var, v4 v4Var, String str) {
        boolean zIsInstance = io.sentry.hints.b.class.isInstance(l0Var.b("sentry:typeCheckHint"));
        SentryAndroidOptions sentryAndroidOptions = this.b;
        if (zIsInstance) {
            if (v4Var != null) {
                c cVar = new c(sentryAndroidOptions.getLogger());
                io.sentry.protocol.e eVar = v4Var.y;
                f7 f7VarJ = eVar.j();
                cVar.d("sentry-trace_id", f7VarJ != null ? f7VarJ.x.a() : null);
                cVar.d("sentry-public_key", sentryAndroidOptions.retrieveParsedDsn().b);
                cVar.d("sentry-release", v4Var.C);
                cVar.d("sentry-environment", v4Var.D);
                cVar.d("sentry-org_id", sentryAndroidOptions.getEffectiveOrgId());
                cVar.d("sentry-transaction", str);
                if (cVar.f) {
                    cVar.c = null;
                }
                cVar.d("sentry-sampled", null);
                if (cVar.f) {
                    cVar.d = null;
                }
                Object objD = eVar.d("replay_id");
                if (objD != null && !objD.toString().equals(io.sentry.protocol.w.y.a())) {
                    cVar.d("sentry-replay_id", objD.toString());
                    eVar.n("replay_id");
                }
                cVar.f = false;
                return cVar.f();
            }
        } else if (e1Var != null) {
            q1 q1VarN = e1Var.n();
            return q1VarN != null ? q1VarN.b() : ((c) e1Var.N(new io.sentry.android.core.internal.gestures.d(e1Var, 5, sentryAndroidOptions)).e).f();
        }
        return null;
    }

    public final h5 s(h5 h5Var, l0 l0Var, List list) {
        SentryAndroidOptions sentryAndroidOptions = this.b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            try {
                boolean z = g0Var instanceof io.sentry.android.core.k0;
                boolean zIsInstance = io.sentry.hints.b.class.isInstance(l0Var.b("sentry:typeCheckHint"));
                if (zIsInstance && z) {
                    ((io.sentry.android.core.k0) g0Var).b(h5Var, l0Var);
                } else if (!zIsInstance && !z) {
                    h5Var = g0Var.b(h5Var, l0Var);
                }
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().k(r5.ERROR, th, "An exception occurred while processing event by processor: %s", new Object[]{g0Var.getClass().getName()});
            }
            if (h5Var == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Event was dropped by a processor: %s", new Object[]{g0Var.getClass().getName()});
                sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.EVENT_PROCESSOR, p.Error);
                break;
            }
        }
        return h5Var;
    }

    public final h5 t(h5 h5Var, l0 l0Var, List list) {
        SentryAndroidOptions sentryAndroidOptions = this.b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            try {
                h5Var = g0Var.b(h5Var, l0Var);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().k(r5.ERROR, th, "An exception occurred while processing feedback event by processor: %s", new Object[]{g0Var.getClass().getName()});
            }
            if (h5Var == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Feedback event was dropped by a processor: %s", new Object[]{g0Var.getClass().getName()});
                sentryAndroidOptions.getClientReportRecorder().a(io.sentry.clientreport.d.EVENT_PROCESSOR, p.Feedback);
                break;
            }
        }
        return h5Var;
    }

    public final io.sentry.protocol.f0 u(io.sentry.protocol.f0 f0Var, l0 l0Var, List list) {
        SentryAndroidOptions sentryAndroidOptions = this.b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            int size = f0Var.P.size();
            try {
                f0Var = g0Var.c(f0Var, l0Var);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().k(r5.ERROR, th, "An exception occurred while processing transaction by processor: %s", new Object[]{g0Var.getClass().getName()});
            }
            int size2 = f0Var == null ? 0 : f0Var.P.size();
            if (f0Var == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Transaction was dropped by a processor: %s", new Object[]{g0Var.getClass().getName()});
                io.sentry.clientreport.f clientReportRecorder = sentryAndroidOptions.getClientReportRecorder();
                io.sentry.clientreport.d dVar = io.sentry.clientreport.d.EVENT_PROCESSOR;
                clientReportRecorder.a(dVar, p.Transaction);
                sentryAndroidOptions.getClientReportRecorder().r(dVar, p.Span, size + 1);
                break;
            }
            if (size2 < size) {
                int i = size - size2;
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "%d spans were dropped by a processor: %s", new Object[]{Integer.valueOf(i), g0Var.getClass().getName()});
                sentryAndroidOptions.getClientReportRecorder().r(io.sentry.clientreport.d.EVENT_PROCESSOR, p.Span, i);
            }
        }
        return f0Var;
    }

    public final io.sentry.protocol.w v(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        if (io.sentry.util.n.b()) {
            return io.sentry.protocol.w.y;
        }
        SentryAndroidOptions sentryAndroidOptions = this.b;
        sentryAndroidOptions.getBeforeEnvelopeCallback();
        p5.d().c(sentryAndroidOptions.getLogger());
        io.sentry.transport.g gVar = this.c;
        if (l0Var == null) {
            gVar.getClass();
            gVar.g0(cVar, new l0());
        } else {
            gVar.g0(cVar, l0Var);
        }
        io.sentry.protocol.w wVar = ((a5) cVar.y).x;
        return wVar != null ? wVar : io.sentry.protocol.w.y;
    }

    public final boolean w(v4 v4Var, l0 l0Var) {
        if (io.sentry.util.c.u(l0Var)) {
            return true;
        }
        this.b.getLogger().t(r5.DEBUG, "Event was cached so not applying scope: %s", new Object[]{v4Var.x});
        return false;
    }
}
