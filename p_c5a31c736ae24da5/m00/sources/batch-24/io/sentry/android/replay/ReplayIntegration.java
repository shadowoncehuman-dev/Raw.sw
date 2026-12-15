package io.sentry.android.replay;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.k1;
import io.sentry.l4;
import io.sentry.p4;
import io.sentry.p5;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.s0;
import io.sentry.t0;
import io.sentry.u6;
import io.sentry.v6;
import io.sentry.w1;
import io.sentry.y2;
import io.sentry.y3;
import io.sentry.z3;
import io.sentry.z6;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u0006\u0007\u0007\b¨\u0006\t"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration;", "Lio/sentry/w1;", "Ljava/io/Closeable;", "Lio/sentry/z3;", "Lio/sentry/t0;", "Lio/sentry/transport/o;", "io/sentry/android/replay/m", "io/sentry/o0", "io/sentry/android/replay/n", "sentry-android-replay_release"}, k = 1, mv = {1, BinaryTag.BYTE_ARRAY, BinaryTag.BOOLEAN}, xi = 48)
public final class ReplayIntegration implements w1, Closeable, z3, t0, io.sentry.transport.o {
    public static final /* synthetic */ int N = 0;
    public SentryAndroidOptions A;
    public l4 B;
    public i0 C;
    public io.sentry.android.replay.gestures.b D;
    public final ThreadLocal E;
    public final z47 F;
    public final z47 G;
    public final z47 H;
    public final AtomicBoolean I;
    public boolean J;
    public y3 K;
    public final io.sentry.d L;
    public final AtomicReference M;
    public final Context x;
    public final io.sentry.transport.d y;
    public s0 z;

    static {
        p5.d().b("maven:io.sentry:sentry-android-replay", "8.57.0");
    }

    public ReplayIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
        this.y = io.sentry.transport.d.x;
        this.z = s0.UNKNOWN;
        this.E = new ThreadLocal();
        this.F = new z47(a.z);
        this.G = new z47(new s(this, 1));
        this.H = new z47(new s(this, 0));
        this.I = new AtomicBoolean(false);
        this.K = y2.a;
        this.L = new io.sentry.d(8);
        w wVar = w.INITIAL;
        io.sentry.protocol.w wVar2 = io.sentry.protocol.w.y;
        wVar2.getClass();
        this.M = new AtomicReference(new n(0L, wVar, wVar2, null));
    }

    public static final void D0(ReplayIntegration replayIntegration, long j, io.sentry.protocol.w wVar, Function2 function2) {
        AtomicReference atomicReference = replayIntegration.M;
        n nVar = (n) atomicReference.get();
        io.sentry.android.replay.capture.c cVar = nVar.d;
        wVar.getClass();
        if (!nVar.b() || nVar.a != j || !t73.d(nVar.c, wVar) || cVar == null) {
            if (replayIntegration.B != null) {
                r4.b(null, new z6(11, wVar));
            }
            SentryAndroidOptions sentryAndroidOptions = replayIntegration.A;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().t(r5.INFO, "Replay was stopped or restarted before capture could run, not capturing replay", new Object[0]);
                return;
            } else {
                t73.J("options");
                throw null;
            }
        }
        yx5 yx5Var = new yx5();
        yx5Var.x = cVar;
        function2.invoke(cVar, new o(replayIntegration, j, wVar, yx5Var));
        io.sentry.android.replay.capture.c cVarB = cVar.b();
        yx5Var.x = cVarB;
        io.sentry.protocol.w wVarE = cVarB.e();
        if (wVarE == null) {
            wVarE = io.sentry.protocol.w.y;
        }
        wVarE.getClass();
        atomicReference.set(n.a(nVar, null, wVarE, (io.sentry.android.replay.capture.c) yx5Var.x, 3));
    }

    public static final void E0(ReplayIntegration replayIntegration) {
        f0 f0Var;
        View view;
        io.sentry.transport.p pVarC;
        io.sentry.transport.p pVarC2;
        n nVar = (n) replayIntegration.M.get();
        if (replayIntegration.I.get()) {
            w wVar = nVar.b;
            w wVar2 = w.RESUMED;
            if (!io.sentry.config.a.x(wVar, wVar2) || replayIntegration.J || replayIntegration.z == s0.DISCONNECTED) {
                return;
            }
            l4 l4Var = replayIntegration.B;
            if (l4Var == null || (pVarC2 = l4Var.c()) == null || !pVarC2.i(io.sentry.p.All)) {
                l4 l4Var2 = replayIntegration.B;
                if (l4Var2 == null || (pVarC = l4Var2.c()) == null || !pVarC.i(io.sentry.p.Replay)) {
                    io.sentry.android.replay.capture.c cVar = nVar.d;
                    if (cVar != null) {
                        cVar.d.submit(new io.sentry.android.replay.util.i(new io.sentry.android.core.anr.f(cVar, 7, new Date()), "CaptureStrategy.resume"));
                    }
                    i0 i0Var = replayIntegration.C;
                    if (i0Var != null && (f0Var = i0Var.J) != null) {
                        io.sentry.d dVar = f0Var.y;
                        SentryAndroidOptions sentryAndroidOptions = f0Var.x;
                        if (sentryAndroidOptions.getSessionReplay().o) {
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Resuming the capture runnable.", new Object[0]);
                        }
                        a0 a0Var = f0Var.z;
                        if (a0Var != null) {
                            WeakReference weakReference = a0Var.y;
                            if (weakReference != null && (view = (View) weakReference.get()) != null && view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
                                try {
                                    view.getViewTreeObserver().addOnDrawListener(a0Var);
                                } catch (IllegalStateException unused) {
                                }
                            }
                            a0Var.z.set(true);
                        }
                        f0Var.B.getAndSet(true);
                        ((Handler) dVar.x).removeCallbacks(f0Var);
                        if (!((Handler) dVar.x).post(f0Var)) {
                            sentryAndroidOptions.getLogger().t(r5.WARNING, "Failed to post the capture runnable, main looper is not ready.", new Object[0]);
                        }
                    }
                    replayIntegration.M.set(n.a(nVar, wVar2, null, null, 13));
                }
            }
        }
    }

    public static final void F0(ReplayIntegration replayIntegration, boolean z) {
        io.sentry.android.replay.capture.c fVar;
        z47 z47Var = replayIntegration.F;
        z47 z47Var2 = replayIntegration.H;
        z47 z47Var3 = replayIntegration.G;
        AtomicReference atomicReference = replayIntegration.M;
        if (replayIntegration.I.get()) {
            n nVar = (n) atomicReference.get();
            w wVar = nVar.b;
            w wVar2 = w.STARTED;
            if (!io.sentry.config.a.x(wVar, wVar2)) {
                SentryAndroidOptions sentryAndroidOptions = replayIntegration.A;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                    return;
                } else {
                    t73.J("options");
                    throw null;
                }
            }
            replayIntegration.J = false;
            if (z) {
                SentryAndroidOptions sentryAndroidOptions2 = replayIntegration.A;
                if (sentryAndroidOptions2 == null) {
                    t73.J("options");
                    throw null;
                }
                fVar = new io.sentry.android.replay.capture.o(sentryAndroidOptions2, replayIntegration.B, replayIntegration.y, (io.sentry.android.replay.util.h) z47Var3.getValue(), (io.sentry.android.replay.util.h) z47Var2.getValue());
            } else {
                SentryAndroidOptions sentryAndroidOptions3 = replayIntegration.A;
                if (sentryAndroidOptions3 == null) {
                    t73.J("options");
                    throw null;
                }
                fVar = new io.sentry.android.replay.capture.f(sentryAndroidOptions3, replayIntegration.B, replayIntegration.y, (io.sentry.android.replay.util.h) z47Var3.getValue(), (io.sentry.android.replay.util.h) z47Var2.getValue());
            }
            i0 i0Var = replayIntegration.C;
            if (i0Var != null) {
                i0Var.C.getAndSet(true);
            }
            fVar.o(0, new io.sentry.protocol.w(), null);
            io.sentry.protocol.w wVarE = fVar.e();
            long j = 1 + nVar.a;
            if (wVarE == null) {
                wVarE = io.sentry.protocol.w.y;
            }
            io.sentry.protocol.w wVar3 = wVarE;
            wVar3.getClass();
            atomicReference.set(new n(j, wVar2, wVar3, fVar));
            if (replayIntegration.C != null) {
                io.sentry.android.core.f0 f0Var = ((y) z47Var.getValue()).z;
                i0 i0Var2 = replayIntegration.C;
                i0Var2.getClass();
                f0Var.add(i0Var2);
            }
            ((y) z47Var.getValue()).z.add(replayIntegration.D);
        }
    }

    @Override // io.sentry.z3
    public final void B() {
        r rVar = new r(this, 5);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final void G(io.sentry.protocol.w wVar) {
        io.sentry.android.replay.capture.c cVar;
        wVar.getClass();
        n nVar = (n) this.M.get();
        if (!this.I.get() || !nVar.b() || (cVar = nVar.d) == null || wVar.equals(io.sentry.protocol.w.y)) {
            return;
        }
        synchronized (cVar.r) {
            if (cVar.s.size() < 100) {
                cVar.s.add(wVar.a());
            }
        }
    }

    public final void G0(String str) {
        File[] fileArrListFiles;
        SentryAndroidOptions sentryAndroidOptions = this.A;
        if (sentryAndroidOptions == null) {
            t73.J("options");
            throw null;
        }
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        if (cacheDirPath == null || (fileArrListFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            name.getClass();
            if (u17.h0(name, "replay_", false) && !m17.j0(name, i().a(), false) && (m17.s0(str) || !m17.j0(name, str, false))) {
                io.sentry.util.c.g(file);
            }
        }
    }

    public final void H0() {
        io.sentry.transport.p pVarC;
        AtomicReference atomicReference = this.M;
        w wVar = ((n) atomicReference.get()).b;
        w wVar2 = w.CLOSED;
        if (io.sentry.config.a.x(wVar, wVar2)) {
            SentryAndroidOptions sentryAndroidOptions = this.A;
            if (sentryAndroidOptions == null) {
                t73.J("options");
                throw null;
            }
            sentryAndroidOptions.getConnectionStatusProvider().l0(this);
            l4 l4Var = this.B;
            if (l4Var != null && (pVarC = l4Var.c()) != null) {
                pVarC.A.remove(this);
            }
            N0(true);
            i0 i0Var = this.C;
            if (i0Var != null) {
                i0Var.close();
            }
            this.C = null;
            ((y) this.F.getValue()).close();
            Object obj = atomicReference.get();
            obj.getClass();
            atomicReference.set(n.a((n) obj, wVar2, null, null, 13));
        }
    }

    public final void I0(Bitmap bitmap) {
        bitmap.getClass();
        yx5 yx5Var = new yx5();
        if (this.B != null) {
            r4.b(null, new l(0, yx5Var));
        }
        io.sentry.android.replay.capture.c cVar = ((n) this.M.get()).d;
        if (cVar != null) {
            cVar.i(new u(this, bitmap, yx5Var));
        }
        r rVar = new r(this, 3);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final void J(b bVar) {
        this.K = bVar;
    }

    public final void J0(int i, int i2) {
        i0 i0Var;
        f0 f0Var;
        a0 a0Var;
        if (this.I.get() && ((n) this.M.get()).b()) {
            SentryAndroidOptions sentryAndroidOptions = this.A;
            if (sentryAndroidOptions == null) {
                t73.J("options");
                throw null;
            }
            if (sentryAndroidOptions.getSessionReplay().m) {
                Context context = this.x;
                SentryAndroidOptions sentryAndroidOptions2 = this.A;
                if (sentryAndroidOptions2 == null) {
                    t73.J("options");
                    throw null;
                }
                v6 sessionReplay = sentryAndroidOptions2.getSessionReplay();
                sessionReplay.getClass();
                context.getClass();
                float f = i2;
                float f2 = f / context.getResources().getDisplayMetrics().density;
                u6 u6Var = sessionReplay.h;
                int iK = vl8.K(f2 * u6Var.sizeScale);
                int i3 = iK % 16;
                int iMax = i3 <= 8 ? Math.max(16, iK - i3) : iK + (16 - i3);
                float f3 = i;
                int iK2 = vl8.K((f3 / context.getResources().getDisplayMetrics().density) * u6Var.sizeScale);
                int i4 = iK2 % 16;
                int iMax2 = i4 <= 8 ? Math.max(16, iK2 - i4) : iK2 + (16 - i4);
                b0 b0Var = new b0(iMax2, iMax, iMax2 / f3, iMax / f, sessionReplay.i, u6Var.bitRate);
                n nVar = (n) this.M.get();
                if (this.I.get() && nVar.b()) {
                    io.sentry.android.replay.capture.c cVar = nVar.d;
                    if (cVar != null) {
                        cVar.h(b0Var);
                    }
                    i0 i0Var2 = this.C;
                    if (i0Var2 != null && i0Var2.C.get()) {
                        if (i0Var2.J == null) {
                            io.sentry.util.a aVar = i0Var2.H;
                            aVar.e();
                            try {
                                if (i0Var2.J == null) {
                                    i0Var2.J = new f0(i0Var2.x, i0Var2.A);
                                }
                                j93.e(aVar, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    j93.e(aVar, th);
                                    throw th2;
                                }
                            }
                        }
                        f0 f0Var2 = i0Var2.J;
                        if (f0Var2 != null) {
                            f0Var2.A = b0Var;
                        }
                        f0 f0Var3 = i0Var2.J;
                        if (f0Var3 != null) {
                            f0Var3.z = new a0(i0Var2.x, i0Var2.y, b0Var, i0Var2);
                        }
                        WeakReference weakReference = (WeakReference) gl0.K0(i0Var2.D);
                        View view = weakReference != null ? (View) weakReference.get() : null;
                        if (view != null && (f0Var = i0Var2.J) != null && (a0Var = f0Var.z) != null) {
                            a0Var.a(view);
                        }
                        io.sentry.d dVar = i0Var2.A;
                        f0 f0Var4 = i0Var2.J;
                        Handler handler = (Handler) dVar.x;
                        if (f0Var4 != null) {
                            handler.removeCallbacks(f0Var4);
                        }
                        io.sentry.d dVar2 = i0Var2.A;
                        f0 f0Var5 = i0Var2.J;
                        if (!(f0Var5 == null ? false : ((Handler) dVar2.x).postDelayed(f0Var5, 100L))) {
                            i0Var2.x.getLogger().t(r5.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
                        }
                    }
                    if (nVar.b != w.PAUSED || (i0Var = this.C) == null) {
                        return;
                    }
                    i0Var.q();
                }
            }
        }
    }

    @Override // io.sentry.transport.o
    public final void K(io.sentry.transport.p pVar) {
        p pVar2 = new p(this, pVar, 2);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(pVar2);
    }

    public final void K0() {
        AtomicReference atomicReference = this.M;
        n nVar = (n) atomicReference.get();
        if (this.I.get()) {
            w wVar = nVar.b;
            w wVar2 = w.PAUSED;
            if (io.sentry.config.a.x(wVar, wVar2)) {
                i0 i0Var = this.C;
                if (i0Var != null) {
                    i0Var.q();
                }
                io.sentry.android.replay.capture.c cVar = nVar.d;
                if (cVar != null) {
                    cVar.k();
                }
                atomicReference.set(n.a(nVar, wVar2, null, null, 13));
            }
        }
    }

    public final boolean L0(Double d) {
        ThreadLocal threadLocal = this.E;
        io.sentry.util.l lVar = (io.sentry.util.l) threadLocal.get();
        if (lVar == null) {
            lVar = new io.sentry.util.l();
            threadLocal.set(lVar);
        }
        return d != null && d.doubleValue() >= lVar.c();
    }

    public final void M0(boolean z) {
        if (this.G.b()) {
            z47 z47Var = this.G;
            if (z) {
                ((io.sentry.android.replay.util.h) z47Var.getValue()).shutdown();
            } else {
                io.sentry.android.replay.util.h hVar = (io.sentry.android.replay.util.h) z47Var.getValue();
                synchronized (hVar) {
                    if (!hVar.x.isShutdown()) {
                        hVar.x.shutdown();
                    }
                }
            }
        }
        if (this.H.b()) {
            z47 z47Var2 = this.H;
            if (z) {
                ((io.sentry.android.replay.util.h) z47Var2.getValue()).shutdown();
                return;
            }
            io.sentry.android.replay.util.h hVar2 = (io.sentry.android.replay.util.h) z47Var2.getValue();
            synchronized (hVar2) {
                if (!hVar2.x.isShutdown()) {
                    hVar2.x.shutdown();
                }
            }
        }
    }

    public final void N0(boolean z) {
        AtomicReference atomicReference = this.M;
        n nVar = (n) atomicReference.get();
        if (this.I.get() && io.sentry.config.a.x(nVar.b, w.STOPPED)) {
            i0 i0Var = this.C;
            z47 z47Var = this.F;
            if (i0Var != null) {
                io.sentry.android.core.f0 f0Var = ((y) z47Var.getValue()).z;
                i0 i0Var2 = this.C;
                i0Var2.getClass();
                f0Var.remove(i0Var2);
            }
            ((y) z47Var.getValue()).z.remove(this.D);
            i0 i0Var3 = this.C;
            if (i0Var3 != null) {
                i0Var3.reset();
            }
            i0 i0Var4 = this.C;
            if (i0Var4 != null) {
                i0Var4.w();
            }
            io.sentry.android.replay.gestures.b bVar = this.D;
            if (bVar != null) {
                ArrayList arrayList = bVar.z;
                io.sentry.util.a aVar = bVar.A;
                aVar.e();
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        View view = (View) ((WeakReference) it.next()).get();
                        if (view != null) {
                            bVar.b(view);
                        }
                    }
                    arrayList.clear();
                    j93.e(aVar, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        j93.e(aVar, th);
                        throw th2;
                    }
                }
            }
            io.sentry.android.replay.capture.c cVar = nVar.d;
            if (cVar != null) {
                cVar.p();
            }
            if (z) {
                this.J = false;
            }
            w wVar = w.STOPPED;
            io.sentry.protocol.w wVar2 = io.sentry.protocol.w.y;
            wVar2.getClass();
            atomicReference.set(n.a(nVar, wVar, wVar2, null, 1));
        }
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.A = sentryAndroidOptions;
        if (Build.VERSION.SDK_INT < 26) {
            sentryAndroidOptions.getLogger().t(r5.INFO, "Session replay is only supported on API 26 and above", new Object[0]);
            return;
        }
        l4 l4Var = l4.a;
        this.B = l4Var;
        this.C = new i0(sentryAndroidOptions, this, this, this.L, (io.sentry.android.replay.util.h) this.G.getValue());
        this.D = new io.sentry.android.replay.gestures.b(sentryAndroidOptions, this);
        this.I.set(true);
        sentryAndroidOptions.getConnectionStatusProvider().e0(this);
        io.sentry.transport.p pVarC = l4Var.c();
        if (pVarC != null) {
            pVarC.A.add(this);
        }
        io.sentry.util.c.a("Replay");
        SentryAndroidOptions sentryAndroidOptions2 = this.A;
        if (sentryAndroidOptions2 == null) {
            t73.J("options");
            throw null;
        }
        k1 executorService = sentryAndroidOptions2.getExecutorService();
        executorService.getClass();
        SentryAndroidOptions sentryAndroidOptions3 = this.A;
        if (sentryAndroidOptions3 == null) {
            t73.J("options");
            throw null;
        }
        try {
            executorService.submit(new io.sentry.android.core.anr.f(new p4(15, this), 9, sentryAndroidOptions3));
        } catch (Throwable th) {
            sentryAndroidOptions3.getLogger().m(r5.ERROR, "Failed to submit task ReplayIntegration.finalize_previous_replay to executor", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.I.get()) {
            SentryAndroidOptions sentryAndroidOptions = this.A;
            if (sentryAndroidOptions == null) {
                t73.J("options");
                throw null;
            }
            if (sentryAndroidOptions.getThreadChecker().c()) {
                H0();
                M0(false);
                return;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            io.sentry.android.core.anr.f fVar = new io.sentry.android.core.anr.f(this, 6, countDownLatch);
            io.sentry.d dVar = this.L;
            dVar.getClass();
            if (((Handler) dVar.x).post(fVar)) {
                try {
                    SentryAndroidOptions sentryAndroidOptions2 = this.A;
                    if (sentryAndroidOptions2 == null) {
                        t73.J("options");
                        throw null;
                    }
                    if (countDownLatch.await(sentryAndroidOptions2.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                        M0(true);
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // io.sentry.z3
    public final void e() {
        r rVar = new r(this, 1);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final void flush() {
        r rVar = new r(this, 0);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final io.sentry.protocol.w i() {
        return ((n) this.M.get()).c;
    }

    @Override // io.sentry.z3
    public final void m0() {
        r rVar = new r(this, 2);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final void o0() {
        r rVar = new r(this, 6);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final io.sentry.protocol.w p(Boolean bool) {
        n nVar = (n) this.M.get();
        if (this.I.get()) {
            boolean zB = nVar.b();
            io.sentry.android.replay.capture.c cVar = nVar.d;
            io.sentry.protocol.w wVar = nVar.c;
            if (zB) {
                io.sentry.protocol.w wVar2 = io.sentry.protocol.w.y;
                int i = 0;
                if (t73.d(wVar, wVar2)) {
                    SentryAndroidOptions sentryAndroidOptions = this.A;
                    if (sentryAndroidOptions == null) {
                        t73.J("options");
                        throw null;
                    }
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                    wVar2.getClass();
                    return wVar2;
                }
                if (cVar instanceof io.sentry.android.replay.capture.f) {
                    SentryAndroidOptions sentryAndroidOptions2 = this.A;
                    if (sentryAndroidOptions2 == null) {
                        t73.J("options");
                        throw null;
                    }
                    if (!L0(sentryAndroidOptions2.getSessionReplay().g)) {
                        SentryAndroidOptions sentryAndroidOptions3 = this.A;
                        if (sentryAndroidOptions3 == null) {
                            t73.J("options");
                            throw null;
                        }
                        sentryAndroidOptions3.getLogger().t(r5.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
                        wVar2.getClass();
                        return wVar2;
                    }
                }
                if (this.B != null) {
                    r4.b(null, new z6(10, nVar));
                }
                if (bool.equals(Boolean.TRUE)) {
                    if (cVar != null) {
                        cVar.a(true, h.z);
                    }
                    return wVar;
                }
                p pVar = new p(this, nVar, i);
                io.sentry.d dVar = this.L;
                dVar.getClass();
                ((Handler) dVar.x).post(pVar);
                return wVar;
            }
        }
        io.sentry.protocol.w wVar3 = io.sentry.protocol.w.y;
        wVar3.getClass();
        return wVar3;
    }

    @Override // io.sentry.z3
    public final void pause() {
        r rVar = new r(this, 4);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final void q(boolean z) {
        t tVar = new t(this, z);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(tVar);
    }

    @Override // io.sentry.z3
    public final void q0() {
        r rVar = new r(this, 7);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final void stop() {
        r rVar = new r(this, 8);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(rVar);
    }

    @Override // io.sentry.z3
    public final void u0(String str) {
        io.sentry.android.replay.capture.c cVar;
        str.getClass();
        n nVar = (n) this.M.get();
        if (!this.I.get() || !nVar.b() || (cVar = nVar.d) == null || str.length() <= 0) {
            return;
        }
        synchronized (cVar.r) {
            if (cVar.t.size() < 100) {
                cVar.t.add(str);
            }
        }
    }

    @Override // io.sentry.t0
    public final void w(s0 s0Var) {
        s0Var.getClass();
        p pVar = new p(this, s0Var, 1);
        io.sentry.d dVar = this.L;
        dVar.getClass();
        ((Handler) dVar.x).post(pVar);
    }

    @Override // io.sentry.z3
    public final y3 x0() {
        return this.K;
    }
}
