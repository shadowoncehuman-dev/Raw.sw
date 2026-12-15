package io.sentry.internal.debugmeta;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.a2;
import io.sentry.a5;
import io.sentry.clientreport.e;
import io.sentry.clientreport.f;
import io.sentry.d;
import io.sentry.f5;
import io.sentry.g5;
import io.sentry.n3;
import io.sentry.p;
import io.sentry.protocol.f0;
import io.sentry.protocol.i;
import io.sentry.protocol.j;
import io.sentry.protocol.u;
import io.sentry.protocol.w;
import io.sentry.q5;
import io.sentry.r0;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.util.g;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements a, ILogger, n3, r0, f, io.sentry.featureflags.c {
    public final /* synthetic */ int x;
    public Object y;
    public final Object z;

    public c(int i) {
        this.x = i;
        switch (i) {
            case 12:
                this.y = null;
                this.z = new io.sentry.util.a();
                break;
            default:
                this.y = new io.sentry.util.a();
                this.z = new io.sentry.util.a();
                break;
        }
    }

    public static p A(q5 q5Var) {
        if (q5.Event.equals(q5Var)) {
            return p.Error;
        }
        if (q5.Session.equals(q5Var)) {
            return p.Session;
        }
        if (q5.Transaction.equals(q5Var)) {
            return p.Transaction;
        }
        if (q5.UserFeedback.equals(q5Var)) {
            return p.UserReport;
        }
        if (q5.Feedback.equals(q5Var)) {
            return p.Feedback;
        }
        if (q5.Profile.equals(q5Var)) {
            return p.Profile;
        }
        if (q5.ProfileChunk.equals(q5Var)) {
            return p.ProfileChunkUi;
        }
        if (q5.Attachment.equals(q5Var)) {
            return p.Attachment;
        }
        if (q5.CheckIn.equals(q5Var)) {
            return p.Monitor;
        }
        if (q5.ReplayVideo.equals(q5Var)) {
            return p.Replay;
        }
        if (q5.Log.equals(q5Var)) {
            return p.LogItem;
        }
        if (q5.Span.equals(q5Var)) {
            return p.Span;
        }
        return q5.TraceMetric.equals(q5Var) ? p.TraceMetric : p.Default;
    }

    public void B() {
        ((r6) this.z).getOnDiscard();
    }

    public byte[] C() {
        if (((byte[]) this.y) == null) {
            this.y = (byte[]) ((Callable) this.z).call();
        }
        byte[] bArr = (byte[]) this.y;
        return bArr != null ? bArr : new byte[0];
    }

    public n3 D() throws IOException {
        ((io.sentry.vendor.gson.stream.c) this.y).q();
        return this;
    }

    public void E(String str, String str2, Long l) {
        AtomicLong atomicLong = (AtomicLong) ((Map) ((g) ((d) this.y).x).a()).get(new io.sentry.clientreport.c(str, str2));
        if (atomicLong != null) {
            atomicLong.addAndGet(l.longValue());
        }
    }

    public void F(io.sentry.clientreport.b bVar) {
        if (bVar == null) {
            return;
        }
        for (e eVar : bVar.y) {
            E(eVar.x, eVar.y, eVar.z);
        }
    }

    @Override // io.sentry.clientreport.f
    public void a(io.sentry.clientreport.d dVar, p pVar) {
        r(dVar, pVar, 1L);
    }

    @Override // io.sentry.n3
    public n3 b(long j) throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        cVar.G();
        cVar.e();
        cVar.x.write(Long.toString(j));
        return this;
    }

    @Override // io.sentry.n3
    public n3 c(double d) throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        cVar.G();
        if (cVar.C || !(Double.isNaN(d) || Double.isInfinite(d))) {
            cVar.e();
            cVar.x.append((CharSequence) Double.toString(d));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
    }

    @Override // io.sentry.featureflags.c
    public void clear() {
        io.sentry.util.a aVar = (io.sentry.util.a) this.z;
        aVar.e();
        try {
            this.y = null;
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

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public Object m3clone() {
        switch (this.x) {
            case 12:
                return new c(12);
            default:
                return super.clone();
        }
    }

    @Override // io.sentry.n3
    public n3 d(String str) throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        if (str == null) {
            cVar.q();
            return this;
        }
        cVar.G();
        cVar.e();
        cVar.B(str);
        return this;
    }

    @Override // io.sentry.featureflags.c
    public void e(String str, Boolean bool) {
        if (str != null) {
            io.sentry.util.a aVar = (io.sentry.util.a) this.z;
            aVar.e();
            try {
                if (((LinkedHashMap) this.y) == null) {
                    this.y = new LinkedHashMap(10);
                }
                if (((LinkedHashMap) this.y).size() < 10 || ((LinkedHashMap) this.y).containsKey(str)) {
                    ((LinkedHashMap) this.y).put(str, bool);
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
    }

    @Override // io.sentry.n3
    public String f() {
        return ((io.sentry.vendor.gson.stream.c) this.y).A;
    }

    @Override // io.sentry.n3
    public void g(boolean z) {
        ((io.sentry.vendor.gson.stream.c) this.y).C = z;
    }

    @Override // io.sentry.featureflags.c
    public j h() {
        io.sentry.util.a aVar = (io.sentry.util.a) this.z;
        aVar.e();
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.y;
            if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                ArrayList arrayList = new ArrayList(((LinkedHashMap) this.y).size());
                for (Map.Entry entry : ((LinkedHashMap) this.y).entrySet()) {
                    arrayList.add(new i((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                j jVar = new j(arrayList);
                aVar.close();
                return jVar;
            }
            aVar.close();
            return null;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.n3
    public n3 i(boolean z) throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        cVar.G();
        cVar.e();
        cVar.x.write(z ? "true" : "false");
        return this;
    }

    @Override // io.sentry.n3
    public n3 j() throws IOException {
        ((io.sentry.vendor.gson.stream.c) this.y).i(3, 5, '}');
        return this;
    }

    public void k(r5 r5Var, Throwable th, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.y;
        if (iLogger == null || !x(r5Var)) {
            return;
        }
        iLogger.k(r5Var, th, str, objArr);
    }

    @Override // io.sentry.n3
    public n3 l() throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        cVar.G();
        cVar.e();
        int i = cVar.z;
        int[] iArr = cVar.y;
        if (i == iArr.length) {
            cVar.y = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = cVar.y;
        int i2 = cVar.z;
        cVar.z = i2 + 1;
        iArr2[i2] = 3;
        cVar.x.write(123);
        return this;
    }

    public void m(r5 r5Var, String str, Throwable th) {
        ILogger iLogger = (ILogger) this.y;
        if (iLogger == null || !x(r5Var)) {
            return;
        }
        iLogger.m(r5Var, str, th);
    }

    @Override // io.sentry.n3
    public void n(String str) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        cVar.getClass();
        if (str == null || str.length() == 0) {
            cVar.A = null;
            cVar.B = ":";
        } else {
            cVar.A = str;
            cVar.B = ": ";
        }
    }

    @Override // io.sentry.clientreport.f
    public void o(io.sentry.clientreport.d dVar, c cVar) {
        if (cVar == null) {
            return;
        }
        try {
            Iterator it = ((Iterable) cVar.z).iterator();
            while (it.hasNext()) {
                u(dVar, (f5) it.next());
            }
        } catch (Throwable th) {
            ((r6) this.z).getLogger().k(r5.ERROR, th, "Unable to record lost envelope.", new Object[0]);
        }
    }

    @Override // io.sentry.internal.debugmeta.a
    public List p() {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                ILogger iLogger = (ILogger) this.y;
                ArrayList arrayList = new ArrayList();
                try {
                    Enumeration<URL> resources = ((ClassLoader) obj).getResources("sentry-debug-meta.properties");
                    while (resources.hasMoreElements()) {
                        URL urlNextElement = resources.nextElement();
                        try {
                            InputStream inputStreamOpenStream = urlNextElement.openStream();
                            try {
                                Properties properties = new Properties();
                                properties.load(inputStreamOpenStream);
                                arrayList.add(properties);
                                iLogger.t(r5.INFO, "Debug Meta Data Properties loaded from %s", new Object[]{urlNextElement});
                                if (inputStreamOpenStream != null) {
                                    inputStreamOpenStream.close();
                                }
                            } catch (Throwable th) {
                                if (inputStreamOpenStream != null) {
                                    try {
                                        inputStreamOpenStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    break;
                                }
                                throw th;
                            }
                        } catch (RuntimeException e) {
                            iLogger.k(r5.ERROR, e, "%s file is malformed.", new Object[]{urlNextElement});
                        }
                    }
                } catch (IOException e2) {
                    iLogger.k(r5.ERROR, e2, "Failed to load %s", new Object[]{"sentry-debug-meta.properties"});
                }
                if (!arrayList.isEmpty()) {
                    return arrayList;
                }
                iLogger.t(r5.INFO, "No %s file was found.", new Object[]{"sentry-debug-meta.properties"});
                return null;
            default:
                ILogger iLogger2 = (ILogger) this.y;
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(((Context) obj).getAssets().open("sentry-debug-meta.properties"));
                    try {
                        Properties properties2 = new Properties();
                        properties2.load(bufferedInputStream);
                        List listSingletonList = Collections.singletonList(properties2);
                        bufferedInputStream.close();
                        return listSingletonList;
                    } catch (Throwable th3) {
                        try {
                            bufferedInputStream.close();
                            break;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (FileNotFoundException unused) {
                    iLogger2.t(r5.INFO, "%s file was not found.", new Object[]{"sentry-debug-meta.properties"});
                    return null;
                } catch (IOException e3) {
                    iLogger2.m(r5.ERROR, "Error getting Proguard UUIDs.", e3);
                    return null;
                } catch (RuntimeException e4) {
                    iLogger2.k(r5.ERROR, e4, "%s file is malformed.", new Object[]{"sentry-debug-meta.properties"});
                    return null;
                }
        }
    }

    @Override // io.sentry.n3
    public n3 q(Number number) throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        if (number == null) {
            cVar.q();
            return this;
        }
        cVar.G();
        String string = number.toString();
        if (!cVar.C && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            c82.k(number, "Numeric values must be finite, but was ");
            return null;
        }
        cVar.e();
        cVar.x.append((CharSequence) string);
        return this;
    }

    @Override // io.sentry.clientreport.f
    public void r(io.sentry.clientreport.d dVar, p pVar, long j) {
        try {
            E(dVar.getReason(), pVar.getCategory(), Long.valueOf(j));
            B();
        } catch (Throwable th) {
            ((r6) this.z).getLogger().k(r5.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    @Override // io.sentry.n3
    public n3 s() throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        cVar.G();
        cVar.e();
        cVar.x.append((CharSequence) "\n");
        return this;
    }

    public void t(r5 r5Var, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.y;
        if (iLogger == null || !x(r5Var)) {
            return;
        }
        iLogger.t(r5Var, str, objArr);
    }

    @Override // io.sentry.clientreport.f
    public void u(io.sentry.clientreport.d dVar, f5 f5Var) {
        r6 r6Var = (r6) this.z;
        if (f5Var == null) {
            return;
        }
        try {
            g5 g5Var = f5Var.a;
            q5 q5Var = g5Var.B;
            if (q5.ClientReport.equals(q5Var)) {
                try {
                    F(f5Var.f(r6Var.getSerializer()));
                    return;
                } catch (Exception unused) {
                    r6Var.getLogger().t(r5.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                    return;
                }
            }
            p pVarA = A(q5Var);
            if (pVarA.equals(p.Transaction)) {
                f0 f0VarH = f5Var.h(r6Var.getSerializer());
                if (f0VarH != null) {
                    ArrayList arrayList = f0VarH.P;
                    E(dVar.getReason(), p.Span.getCategory(), Long.valueOf(((long) arrayList.size()) + 1));
                    arrayList.size();
                    B();
                }
                E(dVar.getReason(), pVarA.getCategory(), 1L);
                B();
                return;
            }
            if (pVarA.equals(p.LogItem)) {
                Integer num = g5Var.y;
                E(dVar.getReason(), pVarA.getCategory(), Long.valueOf(num != null ? num.intValue() : 1L));
                E(dVar.getReason(), p.LogByte.getCategory(), Long.valueOf(f5Var.g().length));
                B();
                return;
            }
            if (!pVarA.equals(p.TraceMetric)) {
                E(dVar.getReason(), pVarA.getCategory(), 1L);
                B();
            } else {
                Integer num2 = g5Var.y;
                E(dVar.getReason(), pVarA.getCategory(), Long.valueOf(num2 != null ? num2.intValue() : 1L));
                E(dVar.getReason(), p.TraceMetricByte.getCategory(), Long.valueOf(f5Var.g().length));
                B();
            }
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Unable to record lost envelope item.", new Object[0]);
        }
    }

    @Override // io.sentry.n3
    public n3 v(ILogger iLogger, Object obj) {
        ((sw) this.z).J(this, iLogger, obj);
        return this;
    }

    @Override // io.sentry.n3
    public n3 w(Boolean bool) throws IOException {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        if (bool == null) {
            cVar.q();
            return this;
        }
        cVar.G();
        cVar.e();
        cVar.x.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public boolean x(r5 r5Var) {
        r6 r6Var = (r6) this.z;
        return r5Var != null && r6Var.isDebug() && r5Var.ordinal() >= r6Var.getDiagnosticLevel().ordinal();
    }

    @Override // io.sentry.n3
    public n3 y(String str) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.y;
        if (str == null) {
            cVar.getClass();
            of7.p("name == null");
            return null;
        }
        if (cVar.D != null) {
            a2.f();
            return null;
        }
        if (cVar.z != 0) {
            cVar.D = str;
            return this;
        }
        a66.m("JsonWriter is closed.");
        return null;
    }

    @Override // io.sentry.clientreport.f
    public c z(c cVar) {
        r6 r6Var = (r6) this.z;
        Date date = new Date();
        d dVar = (d) this.y;
        dVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) ((g) dVar.x).a()).entrySet()) {
            long andSet = ((AtomicLong) entry.getValue()).getAndSet(0L);
            Long lValueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new e(((io.sentry.clientreport.c) entry.getKey()).a, ((io.sentry.clientreport.c) entry.getKey()).b, lValueOf));
            }
        }
        io.sentry.clientreport.b bVar = arrayList.isEmpty() ? null : new io.sentry.clientreport.b(date, arrayList);
        if (bVar == null) {
            return cVar;
        }
        try {
            r6Var.getLogger().t(r5.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((Iterable) cVar.z).iterator();
            while (it.hasNext()) {
                arrayList2.add((f5) it.next());
            }
            arrayList2.add(f5.b(r6Var.getSerializer(), bVar));
            return new c((a5) cVar.y, arrayList2);
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return cVar;
        }
    }

    @Override // io.sentry.featureflags.c
    /* JADX INFO: renamed from: clone */
    public io.sentry.featureflags.c m1clone() {
        return new c(12);
    }

    public /* synthetic */ c(Object obj, Object obj2, int i, boolean z) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public c(Writer writer, int i) {
        this.x = 2;
        this.y = new io.sentry.vendor.gson.stream.c(writer);
        this.z = new sw(i, 23);
    }

    public c(String str, HashMap map) {
        this.x = 3;
        io.sentry.util.c.s(str, "url is required");
        try {
            this.y = URI.create(str).toURL();
            this.z = map;
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e);
        }
    }

    public c(r6 r6Var) {
        this.x = 11;
        this.z = r6Var;
        this.y = new d(10);
    }

    public c(ILogger iLogger) {
        this.x = 0;
        ClassLoader classLoader = c.class.getClassLoader();
        this.y = iLogger;
        this.z = io.sentry.util.c.d(classLoader);
    }

    public c(Context context, ILogger iLogger) {
        this.x = 9;
        Context applicationContext = context.getApplicationContext();
        this.z = applicationContext != null ? applicationContext : context;
        this.y = iLogger;
    }

    public c(a5 a5Var, List list) {
        this.x = 6;
        io.sentry.util.c.s(a5Var, "SentryEnvelopeHeader is required.");
        this.y = a5Var;
        io.sentry.util.c.s(list, "SentryEnvelope items are required.");
        this.z = list;
    }

    public c(w wVar, u uVar, f5 f5Var) {
        this.x = 6;
        this.y = new a5(wVar, uVar, null);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(f5Var);
        this.z = arrayList;
    }

    public /* synthetic */ c(Object obj, int i, Object obj2) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    public c(Callable callable) {
        this.x = 7;
        this.z = callable;
    }
}
