package defpackage;

import android.content.SharedPreferences;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.appmetrics.MetricAttributes;
import expo.modules.appmetrics.NetworkTracesConfigParam;
import expo.modules.appmetrics.jserrors.ErrorReport;
import expo.modules.appmetrics.logevents.LogEventOptions;
import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.appmetrics.networkrequests.NetworkRequestObserver;
import expo.modules.appmetrics.storage.JsMetric;
import expo.modules.appmetrics.storage.SessionMetricInput;
import expo.modules.appmetrics.storage.SessionSharedObject;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwi;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class wi extends hf4 {
    public d68 a;
    public u77 b;
    public wo7 c;
    public sk6 d;
    public SessionSharedObject e;
    public jn4 f;
    public final z47 g = new z47(new jd(1, this));
    public final ni4 h = new ni4();

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        if (r9.E0(r7, r0) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [wi] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [li4] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9, types: [li4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.wi r9, tt0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.vi
            if (r0 == 0) goto L13
            r0 = r10
            vi r0 = (defpackage.vi) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            vi r0 = new vi
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.z
            ov0 r1 = ov0.x
            int r2 = r0.B
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2f
            li4 r9 = r0.x
            tn2.C(r10)     // Catch: java.lang.Throwable -> L2d
            goto L84
        L2d:
            r10 = move-exception
            goto L8d
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r9)
            return r5
        L35:
            int r2 = r0.y
            li4 r4 = r0.x
            tn2.C(r10)
            r10 = r4
            goto L51
        L3e:
            tn2.C(r10)
            ni4 r10 = r9.h
            r0.x = r10
            r2 = 0
            r0.y = r2
            r0.B = r4
            java.lang.Object r4 = r10.e(r0)
            if (r4 != r1) goto L51
            goto L7d
        L51:
            dj r4 = dj.a     // Catch: java.lang.Throwable -> L7e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L7e
            java.util.concurrent.CopyOnWriteArrayList r6 = dj.b     // Catch: java.lang.Throwable -> L8a
            java.util.List r6 = gl0.b1(r6)     // Catch: java.lang.Throwable -> L8a
            int r7 = dj.c     // Catch: java.lang.Throwable -> L8a
            java.util.List r7 = gl0.x0(r7, r6)     // Catch: java.lang.Throwable -> L8a
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L8a
            dj.c = r6     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7e
            boolean r4 = r7.isEmpty()     // Catch: java.lang.Throwable -> L7e
            if (r4 != 0) goto L83
            expo.modules.appmetrics.storage.SessionSharedObject r9 = r9.c()     // Catch: java.lang.Throwable -> L7e
            r0.x = r10     // Catch: java.lang.Throwable -> L7e
            r0.y = r2     // Catch: java.lang.Throwable -> L7e
            r0.B = r3     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r9 = r9.E0(r7, r0)     // Catch: java.lang.Throwable -> L7e
            if (r9 != r1) goto L83
        L7d:
            return r1
        L7e:
            r9 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
            goto L8d
        L83:
            r9 = r10
        L84:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2d
            r9.i(r5)
            return r10
        L8a:
            r9 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8a
            throw r9     // Catch: java.lang.Throwable -> L7e
        L8d:
            r9.i(r5)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi.a(wi, tt0):java.lang.Object");
    }

    public final ReactApplicationContext b() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final SessionSharedObject c() {
        SessionSharedObject sessionSharedObject = this.e;
        if (sessionSharedObject != null) {
            return sessionSharedObject;
        }
        t73.J("mainSession");
        throw null;
    }

    public final sk6 d() {
        sk6 sk6Var = this.d;
        if (sk6Var != null) {
            return sk6Var;
        }
        t73.J("sessionManager");
        throw null;
    }

    public final mf4 definition() {
        h56 h56Var;
        Object objF;
        Object objF2;
        kd kdVar;
        Object objF3;
        Object objF4;
        Object objF5;
        Object objF6;
        Throwable th;
        Class cls;
        Object objF7;
        Class cls2;
        Object objF8;
        kd kdVar2;
        Throwable th2;
        Class cls3;
        Object objF9;
        Object objF10;
        kd kdVar3;
        Object objF11;
        Class cls4;
        Object objF12;
        kd kdVar4;
        Object obj;
        Object objF13;
        kd kdVar5;
        Throwable th3;
        Class cls5;
        Object objF14;
        Object objF15;
        Object objF16;
        Object objF17;
        Object objF18;
        Object objF19;
        xq7.f("[ExpoModulesCore] ".concat(wi.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExpoAppMetrics");
            kd[] kdVarArr = new kd[0];
            h56 h56Var2 = (h56) j56.a().get(Object.class);
            if (h56Var2 != null) {
                h56Var = h56Var2;
            } else {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var3 = new h56(x93VarS);
                j56.a().put(Object.class, h56Var3);
                h56Var = h56Var3;
            }
            lf4Var.j().put("markFirstRender", new u47("markFirstRender", kdVarArr, h56Var, new pi(2)));
            ih7 ih7VarH = lf4Var.h();
            Map map = od.a;
            kd kdVar6 = (kd) od.a().get(new Pair(iz5.a(MetricAttributes.class), Boolean.TRUE));
            if (kdVar6 == null) {
                try {
                    objF = new lh7(q40.H(kz4.a(MetricAttributes.class, true, ae4.a)), nd.K);
                } catch (Throwable th4) {
                    objF = tn2.f(th4);
                }
                if (a56.b(objF)) {
                    objF = null;
                }
                lh7 lh7VarG = (lh7) objF;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.b(MetricAttributes.class));
                }
                kdVar6 = new kd(lh7VarG, ih7VarH);
            }
            kd[] kdVarArr2 = {kdVar6};
            h56 h56Var4 = (h56) j56.a().get(wb3.class);
            if (h56Var4 == null) {
                x93 x93VarS2 = un2.s(wb3.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(wb3.class, null);
                }
                h56 h56Var5 = new h56(x93VarS2);
                j56.a().put(wb3.class, h56Var5);
                h56Var4 = h56Var5;
            }
            lf4Var.j().put("markInteractive", new u47("markInteractive", kdVarArr2, h56Var4, new si(this, 1)));
            ih7 ih7VarH2 = lf4Var.h();
            Map map2 = od.a;
            kd kdVar7 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar7 != null) {
                kdVar = kdVar7;
            } else {
                try {
                    objF2 = new lh7(q40.H(kz4.i), nd.L);
                } catch (Throwable th5) {
                    objF2 = tn2.f(th5);
                }
                if (a56.b(objF2)) {
                    objF2 = null;
                }
                lh7 lh7VarG2 = (lh7) objF2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar = new kd(lh7VarG2, ih7VarH2);
            }
            Map map3 = od.a;
            kd kdVar8 = (kd) od.a().get(new Pair(iz5.a(LogEventOptions.class), Boolean.TRUE));
            if (kdVar8 == null) {
                try {
                    objF3 = new lh7(q40.H(kz4.a(LogEventOptions.class, true, bx3.a)), nd.M);
                } catch (Throwable th6) {
                    objF3 = tn2.f(th6);
                }
                if (a56.b(objF3)) {
                    objF3 = null;
                }
                lh7 lh7VarG3 = (lh7) objF3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.b(LogEventOptions.class));
                }
                kdVar8 = new kd(lh7VarG3, ih7VarH2);
            }
            kd[] kdVarArr3 = {kdVar, kdVar8};
            h56 h56Var6 = (h56) j56.a().get(Unit.class);
            if (h56Var6 == null) {
                x93 x93VarS3 = un2.s(Unit.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(Unit.class, null);
                }
                h56 h56Var7 = new h56(x93VarS3);
                j56.a().put(Unit.class, h56Var7);
                h56Var6 = h56Var7;
            }
            lf4Var.j().put("logEvent", new u47("logEvent", kdVarArr3, h56Var6, new si(this, 2)));
            ih7 ih7VarH3 = lf4Var.h();
            Map map4 = od.a;
            kd kdVar9 = (kd) od.a().get(new Pair(iz5.a(Map.class), Boolean.TRUE));
            if (kdVar9 == null) {
                try {
                    objF19 = new lh7(q40.H(kz4.b(Map.class, true, Arrays.asList(kz4.i, kz4.a(Object.class, true, null)))), nd.N);
                } catch (Throwable th7) {
                    objF19 = tn2.f(th7);
                }
                if (a56.b(objF19)) {
                    objF19 = null;
                }
                lh7 lh7VarG4 = (lh7) objF19;
                if (lh7VarG4 == null) {
                    lk3 lk3Var = lk3.c;
                    lh7VarG4 = x78.G(iz5.c(Map.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.b(Object.class))));
                }
                kdVar9 = new kd(lh7VarG4, ih7VarH3);
            }
            kd[] kdVarArr4 = {kdVar9};
            h56 h56Var8 = (h56) j56.a().get(Unit.class);
            if (h56Var8 == null) {
                x93 x93VarS4 = un2.s(Unit.class);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(Unit.class, null);
                }
                h56 h56Var9 = new h56(x93VarS4);
                j56.a().put(Unit.class, h56Var9);
                h56Var8 = h56Var9;
            }
            lf4Var.j().put("setGlobalAttributes", new u47("setGlobalAttributes", kdVarArr4, h56Var8, new pi(1)));
            ih7 ih7VarH4 = lf4Var.h();
            Map map5 = od.a;
            kd kdVar10 = (kd) od.a().get(new Pair(iz5.a(NetworkTracesConfigParam.class), Boolean.FALSE));
            if (kdVar10 == null) {
                try {
                    objF4 = new lh7(q40.H(kz4.a(NetworkTracesConfigParam.class, false, rn4.a)), nd.O);
                } catch (Throwable th8) {
                    objF4 = tn2.f(th8);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG5 = (lh7) objF4;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(NetworkTracesConfigParam.class));
                }
                kdVar10 = new kd(lh7VarG5, ih7VarH4);
            }
            kd[] kdVarArr5 = {kdVar10};
            h56 h56Var10 = (h56) j56.a().get(wb3.class);
            if (h56Var10 == null) {
                x93 x93VarS5 = un2.s(wb3.class);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(wb3.class, null);
                }
                h56 h56Var11 = new h56(x93VarS5);
                j56.a().put(wb3.class, h56Var11);
                h56Var10 = h56Var11;
            }
            lf4Var.j().put("setNetworkTracesConfig", new u47("setNetworkTracesConfig", kdVarArr5, h56Var10, new si(this, 3)));
            LinkedHashMap linkedHashMapO = lf4Var.o();
            fv1 fv1Var = fv1.x;
            linkedHashMapO.put(fv1Var, new fz(fv1Var, new ti(this, 2)));
            LinkedHashMap linkedHashMapO2 = lf4Var.o();
            fv1 fv1Var2 = fv1.A;
            linkedHashMapO2.put(fv1Var2, new fz(fv1Var2, new ti(this, 1)));
            LinkedHashMap linkedHashMapO3 = lf4Var.o();
            fv1 fv1Var3 = fv1.B;
            linkedHashMapO3.put(fv1Var3, new fz(fv1Var3, new ti(this, 0)));
            LinkedHashMap linkedHashMapO4 = lf4Var.o();
            fv1 fv1Var4 = fv1.y;
            linkedHashMapO4.put(fv1Var4, new fz(fv1Var4, new ti(this, 3)));
            em emVarA = lf4Var.a("getInactiveSessions");
            emVarA.c(new f47(emVarA.b(), new kd[0], new qi(0, this, null)));
            em emVarA2 = lf4Var.a("getAllCrashReports");
            emVarA2.c(new f47(emVarA2.b(), new kd[0], new qi(1, this, null)));
            em emVarA3 = lf4Var.a("takeMemoryUsageSnapshotAsync");
            String strB = emVarA3.b();
            ih7 ih7VarA = emVarA3.a();
            Map map6 = od.a;
            kd kdVar11 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.TRUE));
            if (kdVar11 == null) {
                try {
                    objF5 = new lh7(q40.H(kz4.j), nd.H);
                } catch (Throwable th9) {
                    objF5 = tn2.f(th9);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG6 = (lh7) objF5;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.b(String.class));
                }
                kdVar11 = new kd(lh7VarG6, ih7VarA);
            }
            emVarA3.c(new f47(strB, new kd[]{kdVar11}, new ri(0, this, null)));
            em emVarA4 = lf4Var.a("clearStoredEntries");
            emVarA4.c(new f47(emVarA4.b(), new kd[0], new qi(2, this, null)));
            em emVarA5 = lf4Var.a("addCustomMetricToSession");
            String strB2 = emVarA5.b();
            ih7 ih7VarA2 = emVarA5.a();
            Map map7 = od.a;
            kd kdVar12 = (kd) od.a().get(new Pair(iz5.a(JsMetric.class), Boolean.FALSE));
            if (kdVar12 == null) {
                try {
                    objF6 = new lh7(q40.H(kz4.a(JsMetric.class, false, qc3.a)), nd.I);
                } catch (Throwable th10) {
                    objF6 = tn2.f(th10);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG7 = (lh7) objF6;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.d(JsMetric.class));
                }
                kdVar12 = new kd(lh7VarG7, ih7VarA2);
            }
            emVarA5.c(new f47(strB2, new kd[]{kdVar12}, new ri(1, this, null)));
            ih7 ih7VarH5 = lf4Var.h();
            Map map8 = od.a;
            kd kdVar13 = (kd) od.a().get(new Pair(iz5.a(ErrorReport.class), Boolean.FALSE));
            if (kdVar13 == null) {
                try {
                    cls = ErrorReport.class;
                    try {
                        objF7 = new lh7(q40.H(kz4.a(cls, false, rt1.a)), nd.J);
                    } catch (Throwable th11) {
                        th = th11;
                        objF7 = tn2.f(th);
                    }
                } catch (Throwable th12) {
                    th = th12;
                    cls = ErrorReport.class;
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG8 = (lh7) objF7;
                if (lh7VarG8 == null) {
                    lh7VarG8 = x78.G(iz5.d(cls));
                }
                kdVar13 = new kd(lh7VarG8, ih7VarH5);
            }
            kd[] kdVarArr6 = {kdVar13};
            h56 h56Var12 = (h56) j56.a().get(Object.class);
            if (h56Var12 == null) {
                x93 x93VarS6 = un2.s(Object.class);
                if (x93VarS6 == null) {
                    x93VarS6 = un2.w(Object.class, null);
                }
                h56 h56Var13 = new h56(x93VarS6);
                j56.a().put(Object.class, h56Var13);
                h56Var12 = h56Var13;
            }
            lf4Var.j().put("reportError", new u47("reportError", kdVarArr6, h56Var12, new si(this, 0)));
            kd[] kdVarArr7 = new kd[0];
            h56 h56Var14 = (h56) j56.a().get(Object.class);
            if (h56Var14 == null) {
                x93 x93VarS7 = un2.s(Object.class);
                if (x93VarS7 == null) {
                    x93VarS7 = un2.w(Object.class, null);
                }
                h56 h56Var15 = new h56(x93VarS7);
                j56.a().put(Object.class, h56Var15);
                h56Var14 = h56Var15;
            }
            lf4Var.j().put("getMainSession", new u47("getMainSession", kdVarArr7, h56Var14, new si(this, 4)));
            lf4Var.f().put("getForegroundSession", new im("getForegroundSession", new kd[0], new pi(0), 1));
            nh3 nh3VarA = iz5.a(NetworkRequestObserver.class);
            hf4 hf4VarP = lf4Var.p();
            if (hf4VarP == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext = hf4VarP.getAppContext();
            String simpleName = yh7.q(nh3VarA).getSimpleName();
            Map map9 = od.a;
            kd kdVar14 = (kd) od.a().get(new Pair(iz5.a(NetworkRequestObserver.class), Boolean.FALSE));
            if (kdVar14 != null) {
                kdVar2 = kdVar14;
                cls2 = NetworkRequestObserver.class;
            } else {
                cls2 = NetworkRequestObserver.class;
                try {
                    objF8 = new lh7(q40.H(kz4.a(cls2, false, null)), nd.F);
                } catch (Throwable th13) {
                    objF8 = tn2.f(th13);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7 lh7VarG9 = (lh7) objF8;
                if (lh7VarG9 == null) {
                    lh7VarG9 = x78.G(iz5.d(cls2));
                }
                kdVar2 = new kd(lh7VarG9, null);
            }
            ih0 ih0Var = new ih0(appContext, simpleName, nh3VarA, kdVar2, lf4Var.h());
            ih7 ih7VarH6 = ih0Var.h();
            Map map10 = od.a;
            kd kdVar15 = (kd) od.a().get(new Pair(iz5.a(NetworkRequestFilter.class), Boolean.TRUE));
            if (kdVar15 != null) {
                cls3 = NetworkRequestFilter.class;
            } else {
                try {
                    cls3 = NetworkRequestFilter.class;
                    try {
                        objF9 = new lh7(q40.H(kz4.a(cls3, true, en4.a)), nd.P);
                    } catch (Throwable th14) {
                        th2 = th14;
                        objF9 = tn2.f(th2);
                    }
                } catch (Throwable th15) {
                    th2 = th15;
                    cls3 = NetworkRequestFilter.class;
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7 lh7VarG10 = (lh7) objF9;
                if (lh7VarG10 == null) {
                    lh7VarG10 = x78.G(iz5.b(cls3));
                }
                kdVar15 = new kd(lh7VarG10, ih7VarH6);
            }
            kd[] kdVarArr8 = {kdVar15};
            h56 h56Var16 = (h56) j56.a().get(Object.class);
            if (h56Var16 == null) {
                x93 x93VarS8 = un2.s(Object.class);
                if (x93VarS8 == null) {
                    x93VarS8 = un2.w(Object.class, null);
                }
                h56 h56Var17 = new h56(x93VarS8);
                j56.a().put(Object.class, h56Var17);
                h56Var16 = h56Var17;
            }
            ih0Var.n(new u47("constructor", kdVarArr8, h56Var16, new si(this, 5)));
            ih7 ih7VarH7 = ih0Var.h();
            Map map11 = od.a;
            kd kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar16 != null) {
                kdVar3 = kdVar16;
            } else {
                try {
                    objF10 = new lh7(q40.H(kz4.a(cls2, false, null)), nd.Q);
                } catch (Throwable th16) {
                    objF10 = tn2.f(th16);
                }
                if (a56.b(objF10)) {
                    objF10 = null;
                }
                lh7 lh7VarG11 = (lh7) objF10;
                if (lh7VarG11 == null) {
                    lh7VarG11 = x78.G(iz5.d(cls2));
                }
                kdVar3 = new kd(lh7VarG11, ih7VarH7);
            }
            Map map12 = od.a;
            kd kdVar17 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.TRUE));
            if (kdVar17 == null) {
                try {
                    objF11 = new lh7(q40.H(kz4.a(cls3, true, en4.a)), nd.R);
                } catch (Throwable th17) {
                    objF11 = tn2.f(th17);
                }
                if (a56.b(objF11)) {
                    objF11 = null;
                }
                lh7 lh7VarG12 = (lh7) objF11;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.b(cls3));
                }
                kdVar17 = new kd(lh7VarG12, ih7VarH7);
            }
            kd[] kdVarArr9 = {kdVar3, kdVar17};
            h56 h56Var18 = (h56) j56.a().get(Unit.class);
            if (h56Var18 == null) {
                x93 x93VarS9 = un2.s(Unit.class);
                if (x93VarS9 == null) {
                    x93VarS9 = un2.w(Unit.class, null);
                }
                h56 h56Var19 = new h56(x93VarS9);
                j56.a().put(Unit.class, h56Var19);
                h56Var18 = h56Var19;
            }
            ih0Var.j().put("setFilter", new u47("setFilter", kdVarArr9, h56Var18, new pi(3)));
            lf4Var.n().add(ih0Var.l());
            nh3 nh3VarA2 = iz5.a(SessionSharedObject.class);
            hf4 hf4VarP2 = lf4Var.p();
            if (hf4VarP2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext2 = hf4VarP2.getAppContext();
            Map map13 = od.a;
            kd kdVar18 = (kd) od.a().get(new Pair(iz5.a(SessionSharedObject.class), Boolean.FALSE));
            if (kdVar18 != null) {
                kdVar4 = kdVar18;
                cls4 = SessionSharedObject.class;
            } else {
                cls4 = SessionSharedObject.class;
                try {
                    objF12 = new lh7(q40.H(kz4.a(cls4, false, null)), nd.G);
                } catch (Throwable th18) {
                    objF12 = tn2.f(th18);
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7 lh7VarG13 = (lh7) objF12;
                if (lh7VarG13 == null) {
                    lh7VarG13 = x78.G(iz5.d(cls4));
                }
                kdVar4 = new kd(lh7VarG13, null);
            }
            ih0 ih0Var2 = new ih0(appContext2, "Session", nh3VarA2, kdVar4, lf4Var.h());
            kd[] kdVarArr10 = new kd[0];
            h56 h56Var20 = (h56) j56.a().get(Object.class);
            if (h56Var20 == null) {
                x93 x93VarS10 = un2.s(Object.class);
                if (x93VarS10 == null) {
                    x93VarS10 = un2.w(Object.class, null);
                }
                h56 h56Var21 = new h56(x93VarS10);
                j56.a().put(Object.class, h56Var21);
                h56Var20 = h56Var21;
            }
            ih0Var2.n(new u47("constructor", kdVarArr10, h56Var20, new pi(4)));
            qd5 qd5Var = new qd5(ih0Var2.m().a(), "id");
            kd[] kdVarArr11 = {new kd(qd5Var.c())};
            h56 h56Var22 = (h56) j56.a().get(String.class);
            if (h56Var22 == null) {
                x93 x93VarS11 = un2.s(String.class);
                if (x93VarS11 == null) {
                    x93VarS11 = un2.w(String.class, null);
                }
                h56 h56Var23 = new h56(x93VarS11);
                j56.a().put(String.class, h56Var23);
                h56Var22 = h56Var23;
            }
            u47 u47Var = new u47("get", kdVarArr11, h56Var22, new pi(5));
            u47Var.f(qd5Var.c());
            u47Var.e();
            qd5Var.a(u47Var);
            ih0Var2.i().put("id", qd5Var);
            qd5 qd5Var2 = new qd5(ih0Var2.m().a(), "type");
            kd[] kdVarArr12 = {new kd(qd5Var2.c())};
            h56 h56Var24 = (h56) j56.a().get(String.class);
            if (h56Var24 == null) {
                x93 x93VarS12 = un2.s(String.class);
                if (x93VarS12 == null) {
                    x93VarS12 = un2.w(String.class, null);
                }
                h56 h56Var25 = new h56(x93VarS12);
                j56.a().put(String.class, h56Var25);
                h56Var24 = h56Var25;
            }
            u47 u47Var2 = new u47("get", kdVarArr12, h56Var24, new pi(6));
            u47Var2.f(qd5Var2.c());
            u47Var2.e();
            qd5Var2.a(u47Var2);
            ih0Var2.i().put("type", qd5Var2);
            qd5 qd5Var3 = new qd5(ih0Var2.m().a(), "startDate");
            kd[] kdVarArr13 = {new kd(qd5Var3.c())};
            h56 h56Var26 = (h56) j56.a().get(String.class);
            if (h56Var26 == null) {
                x93 x93VarS13 = un2.s(String.class);
                if (x93VarS13 == null) {
                    x93VarS13 = un2.w(String.class, null);
                }
                h56 h56Var27 = new h56(x93VarS13);
                j56.a().put(String.class, h56Var27);
                h56Var26 = h56Var27;
            }
            u47 u47Var3 = new u47("get", kdVarArr13, h56Var26, new pi(7));
            u47Var3.f(qd5Var3.c());
            u47Var3.e();
            qd5Var3.a(u47Var3);
            ih0Var2.i().put("startDate", qd5Var3);
            em emVarA6 = ih0Var2.a("isActive");
            String strB3 = emVarA6.b();
            ih7 ih7VarA3 = emVarA6.a();
            Map map14 = od.a;
            kd kdVar19 = (kd) od.a().get(new Pair(iz5.a(cls4), Boolean.FALSE));
            if (kdVar19 == null) {
                try {
                    objF18 = new lh7(q40.H(kz4.a(cls4, false, null)), nd.T);
                } catch (Throwable th19) {
                    objF18 = tn2.f(th19);
                }
                if (a56.b(objF18)) {
                    objF18 = null;
                }
                lh7 lh7VarG14 = (lh7) objF18;
                if (lh7VarG14 == null) {
                    lh7VarG14 = x78.G(iz5.d(cls4));
                }
                kdVar19 = new kd(lh7VarG14, ih7VarA3);
            }
            emVarA6.c(new f47(strB3, new kd[]{kdVar19}, new ui(1)));
            em emVarA7 = ih0Var2.a("getEndDate");
            String strB4 = emVarA7.b();
            ih7 ih7VarA4 = emVarA7.a();
            Map map15 = od.a;
            kd kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls4), Boolean.FALSE));
            if (kdVar20 == null) {
                try {
                    objF17 = new lh7(q40.H(kz4.a(cls4, false, null)), nd.U);
                } catch (Throwable th20) {
                    objF17 = tn2.f(th20);
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7 lh7VarG15 = (lh7) objF17;
                if (lh7VarG15 == null) {
                    lh7VarG15 = x78.G(iz5.d(cls4));
                }
                kdVar20 = new kd(lh7VarG15, ih7VarA4);
            }
            emVarA7.c(new f47(strB4, new kd[]{kdVar20}, new ui(2)));
            em emVarA8 = ih0Var2.a("getMetrics");
            String strB5 = emVarA8.b();
            ih7 ih7VarA5 = emVarA8.a();
            Map map16 = od.a;
            kd kdVar21 = (kd) od.a().get(new Pair(iz5.a(cls4), Boolean.FALSE));
            if (kdVar21 == null) {
                try {
                    objF16 = new lh7(q40.H(kz4.a(cls4, false, null)), nd.V);
                } catch (Throwable th21) {
                    objF16 = tn2.f(th21);
                }
                if (a56.b(objF16)) {
                    objF16 = null;
                }
                lh7 lh7VarG16 = (lh7) objF16;
                if (lh7VarG16 == null) {
                    lh7VarG16 = x78.G(iz5.d(cls4));
                }
                kdVar21 = new kd(lh7VarG16, ih7VarA5);
            }
            emVarA8.c(new f47(strB5, new kd[]{kdVar21}, new ui(3)));
            em emVarA9 = ih0Var2.a("getLogs");
            String strB6 = emVarA9.b();
            ih7 ih7VarA6 = emVarA9.a();
            Map map17 = od.a;
            kd kdVar22 = (kd) od.a().get(new Pair(iz5.a(cls4), Boolean.FALSE));
            if (kdVar22 == null) {
                try {
                    objF15 = new lh7(q40.H(kz4.a(cls4, false, null)), nd.W);
                } catch (Throwable th22) {
                    objF15 = tn2.f(th22);
                }
                if (a56.b(objF15)) {
                    objF15 = null;
                }
                lh7 lh7VarG17 = (lh7) objF15;
                if (lh7VarG17 == null) {
                    lh7VarG17 = x78.G(iz5.d(cls4));
                }
                kdVar22 = new kd(lh7VarG17, ih7VarA6);
            }
            emVarA9.c(new f47(strB6, new kd[]{kdVar22}, new ui(4)));
            em emVarA10 = ih0Var2.a("addMetric");
            String strB7 = emVarA10.b();
            ih7 ih7VarA7 = emVarA10.a();
            Map map18 = od.a;
            kd kdVar23 = (kd) od.a().get(new Pair(iz5.a(cls4), Boolean.FALSE));
            if (kdVar23 != null) {
                kdVar5 = kdVar23;
                obj = null;
            } else {
                obj = null;
                try {
                    objF13 = new lh7(q40.H(kz4.a(cls4, false, null)), nd.X);
                } catch (Throwable th23) {
                    objF13 = tn2.f(th23);
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7 lh7VarG18 = (lh7) objF13;
                if (lh7VarG18 == null) {
                    lh7VarG18 = x78.G(iz5.d(cls4));
                }
                kdVar5 = new kd(lh7VarG18, ih7VarA7);
            }
            Map map19 = od.a;
            kd kdVar24 = (kd) od.a().get(new Pair(iz5.a(SessionMetricInput.class), Boolean.FALSE));
            if (kdVar24 == null) {
                try {
                    cls5 = SessionMetricInput.class;
                    try {
                        objF14 = new lh7(q40.H(kz4.a(cls5, false, tk6.a)), nd.S);
                    } catch (Throwable th24) {
                        th3 = th24;
                        objF14 = tn2.f(th3);
                    }
                } catch (Throwable th25) {
                    th3 = th25;
                    cls5 = SessionMetricInput.class;
                }
                if (a56.b(objF14)) {
                    objF14 = obj;
                }
                lh7 lh7VarG19 = (lh7) objF14;
                if (lh7VarG19 == null) {
                    lh7VarG19 = x78.G(iz5.d(cls5));
                }
                kdVar24 = new kd(lh7VarG19, ih7VarA7);
            }
            emVarA10.c(new f47(strB7, new kd[]{kdVar5, kdVar24}, new ui(0)));
            lf4Var.n().add(ih0Var2.l());
            mf4 mf4VarM = lf4Var.m();
            xq7.w();
            return mf4VarM;
        } catch (Throwable th26) {
            xq7.w();
            throw th26;
        }
    }

    public final void e(String str) {
        str.getClass();
        SharedPreferences sharedPreferences = b().getSharedPreferences("dev.expo.app-metrics", 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("environment", str);
        editorEdit.commit();
        qj8.q(getAppContext().g, null, null, new mi(this, str, null, 1), 3);
    }
}
