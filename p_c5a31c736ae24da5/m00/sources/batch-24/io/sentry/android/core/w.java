package io.sentry.android.core;

import android.content.Context;
import android.os.Build;
import io.sentry.ILogger;
import io.sentry.b7;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.v3;
import io.sentry.w3;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w implements io.sentry.r1 {
    public final boolean A;
    public final int B;
    public final io.sentry.util.f C;
    public final o0 D;
    public final io.sentry.android.core.internal.util.s G;
    public volatile w3 H;
    public long J;
    public long K;
    public Date L;
    public final Context x;
    public final ILogger y;
    public final String z;
    public boolean E = false;
    public final AtomicBoolean F = new AtomicBoolean(false);
    public volatile u I = null;
    public final io.sentry.util.a M = new io.sentry.util.a();

    public w(Context context, o0 o0Var, io.sentry.android.core.internal.util.s sVar, ILogger iLogger, String str, boolean z, int i, io.sentry.util.f fVar) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
        io.sentry.util.c.s(iLogger, "ILogger is required");
        this.y = iLogger;
        this.G = sVar;
        io.sentry.util.c.s(o0Var, "The BuildInfoProvider is required.");
        this.D = o0Var;
        this.z = str;
        this.A = z;
        this.B = i;
        this.C = fVar;
        this.L = new Date();
    }

    @Override // io.sentry.r1
    public final void a(io.sentry.q1 q1Var) {
        if (this.F.get() && this.H == null) {
            io.sentry.util.a aVar = this.M;
            aVar.e();
            try {
                if (this.F.get() && this.H == null) {
                    this.H = new w3(q1Var, Long.valueOf(this.J), Long.valueOf(this.K));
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

    @Override // io.sentry.r1
    public final v3 b(b7 b7Var, List list, r6 r6Var) {
        return c(b7Var.e, b7Var.a.a(), b7Var.b.c.x.a(), false, list, r6Var);
    }

    public final v3 c(String str, String str2, String str3, boolean z, List list, r6 r6Var) {
        this.D.getClass();
        int i = Build.VERSION.SDK_INT;
        if (this.I != null) {
            io.sentry.util.a aVar = this.M;
            aVar.e();
            try {
                w3 w3Var = this.H;
                if (w3Var == null || !w3Var.x.equals(str2)) {
                    this.y.t(r5.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
                    aVar.close();
                    return null;
                }
                this.H = null;
                aVar.close();
                this.y.t(r5.DEBUG, "Transaction %s (%s) finished.", str, str3);
                py6 py6VarA = this.I.a(false, list);
                this.F.set(false);
                if (py6VarA != null) {
                    long j = py6VarA.x - this.J;
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(w3Var);
                    long j2 = py6VarA.x;
                    long j3 = this.J;
                    long j4 = py6VarA.y;
                    long j5 = this.K;
                    if (w3Var.B == null) {
                        w3Var.B = Long.valueOf(j2 - j3);
                        w3Var.A = Long.valueOf(w3Var.A.longValue() - j3);
                        w3Var.D = Long.valueOf(j4 - j5);
                        w3Var.C = Long.valueOf(w3Var.C.longValue() - j5);
                    }
                    Long l = r6Var instanceof SentryAndroidOptions ? y0.c(this.x, (SentryAndroidOptions) r6Var).h : null;
                    String string = l != null ? Long.toString(l.longValue()) : "0";
                    String[] strArr = Build.SUPPORTED_ABIS;
                    File file = (File) py6VarA.A;
                    Date date = this.L;
                    String string2 = Long.toString(j);
                    this.D.getClass();
                    String str4 = (strArr == null || strArr.length <= 0) ? "" : strArr[0];
                    io.sentry.m0 m0Var = new io.sentry.m0(2);
                    this.D.getClass();
                    String str5 = Build.MANUFACTURER;
                    this.D.getClass();
                    String str6 = Build.MODEL;
                    this.D.getClass();
                    return new v3(file, date, arrayList, str, str2, str3, string2, i, str4, m0Var, str5, str6, Build.VERSION.RELEASE, this.D.a(), string, r6Var.getProguardUuid(), r6Var.getRelease(), r6Var.getEnvironment(), (py6VarA.z || z) ? "timeout" : "normal", (Map) py6VarA.B);
                }
            } catch (Throwable th) {
                try {
                    aVar.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        return null;
    }

    @Override // io.sentry.r1
    public final void close() {
        w wVar;
        w3 w3Var = this.H;
        if (w3Var != null) {
            wVar = this;
            wVar.c(w3Var.z, w3Var.x, w3Var.y, true, null, r4.c().l());
        } else {
            wVar = this;
        }
        wVar.F.set(false);
        if (wVar.I != null) {
            u uVar = wVar.I;
            io.sentry.util.a aVar = uVar.o;
            aVar.e();
            try {
                Future future = uVar.d;
                if (future != null) {
                    future.cancel(true);
                    uVar.d = null;
                }
                if (uVar.n) {
                    uVar.a(true, null);
                }
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
    }

    @Override // io.sentry.r1
    public final boolean isRunning() {
        return this.F.get();
    }

    @Override // io.sentry.r1
    public final void start() {
        e71 e71VarC;
        this.D.getClass();
        if (this.F.getAndSet(true)) {
            return;
        }
        if (!this.E) {
            this.E = true;
            if (this.A) {
                String str = this.z;
                if (str == null) {
                    this.y.t(r5.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
                } else {
                    int i = this.B;
                    if (i <= 0) {
                        this.y.t(r5.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i));
                    } else {
                        this.I = new u(str, 1000000 / i, this.G, this.C, this.y);
                    }
                }
            } else {
                this.y.t(r5.INFO, "Profiling is disabled in options.", new Object[0]);
            }
        }
        if (this.I != null && (e71VarC = this.I.c()) != null) {
            this.J = e71VarC.a;
            this.K = e71VarC.b;
            this.L = (Date) e71VarC.c;
            this.y.t(r5.DEBUG, "Profiler started.", new Object[0]);
            return;
        }
        if (this.I != null && this.I.n) {
            this.y.t(r5.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
            return;
        }
        io.sentry.util.a aVar = this.M;
        aVar.e();
        try {
            this.H = null;
            aVar.close();
            this.F.set(false);
        } catch (Throwable th) {
            try {
                aVar.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
