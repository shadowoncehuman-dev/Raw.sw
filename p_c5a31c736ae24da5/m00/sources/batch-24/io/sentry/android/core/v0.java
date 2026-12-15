package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Looper;
import io.sentry.ILogger;
import io.sentry.h5;
import io.sentry.r5;
import io.sentry.t6;
import io.sentry.v4;
import io.sentry.w5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v0 implements io.sentry.g0 {
    public final Context a;
    public final o0 b;
    public final SentryAndroidOptions c;
    public final Future d;

    public v0(Context context, o0 o0Var, SentryAndroidOptions sentryAndroidOptions) {
        Future futureSubmit;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext != null ? applicationContext : context;
        this.b = o0Var;
        this.c = sentryAndroidOptions;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new u0());
        try {
            futureSubmit = executorServiceNewSingleThreadExecutor.submit(new k60(this, 15, sentryAndroidOptions));
        } catch (RejectedExecutionException e) {
            sentryAndroidOptions.getLogger().m(r5.WARNING, "Device info caching task rejected.", e);
            futureSubmit = null;
        }
        this.d = futureSubmit;
        executorServiceNewSingleThreadExecutor.shutdown();
    }

    @Override // io.sentry.g0
    public final t6 a(t6 t6Var, io.sentry.l0 l0Var) {
        boolean zF = f(t6Var, l0Var);
        if (zF) {
            d(t6Var, l0Var);
        }
        e(t6Var, false, zF);
        return t6Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 */
    @Override // io.sentry.g0
    public final h5 b(h5 h5Var, io.sentry.l0 l0Var) {
        io.sentry.protocol.c0 c0Var;
        List list;
        boolean z;
        boolean zF = f(h5Var, l0Var);
        if (zF) {
            d(h5Var, l0Var);
            if (h5Var.e() != null) {
                boolean zL = io.sentry.util.c.l(l0Var);
                for (io.sentry.protocol.e0 e0Var : h5Var.e()) {
                    io.sentry.android.core.internal.util.f.a.getClass();
                    Long l = e0Var.x;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        Thread thread = Looper.getMainLooper().getThread();
                        if ((Build.VERSION.SDK_INT >= 36 ? thread.threadId() : thread.getId()) == jLongValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (e0Var.C == null) {
                        e0Var.C = Boolean.valueOf(z);
                    }
                    if (!zL && e0Var.E == null) {
                        e0Var.E = Boolean.valueOf(z);
                    }
                }
            }
        }
        e(h5Var, true, zF);
        ArrayList arrayListD = h5Var.d();
        if (arrayListD != null && arrayListD.size() > 1) {
            io.sentry.protocol.v vVar = (io.sentry.protocol.v) bv0.d(1, arrayListD);
            if ("java.lang".equals(vVar.z) && (c0Var = vVar.B) != null && (list = c0Var.x) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if ("com.android.internal.os.RuntimeInit$MethodAndArgsCaller".equals(((io.sentry.protocol.a0) it.next()).C)) {
                        Collections.reverse(arrayListD);
                        break;
                    }
                }
            }
        }
        return h5Var;
    }

    @Override // io.sentry.g0
    public final io.sentry.protocol.f0 c(io.sentry.protocol.f0 f0Var, io.sentry.l0 l0Var) {
        boolean zF = f(f0Var, l0Var);
        if (zF) {
            d(f0Var, l0Var);
        }
        e(f0Var, false, zF);
        return f0Var;
    }

    public final void d(v4 v4Var, io.sentry.l0 l0Var) {
        Boolean bool;
        io.sentry.protocol.a aVarE = v4Var.y.e();
        if (aVarE == null) {
            aVarE = new io.sentry.protocol.a();
        }
        aVarE.B = (String) s0.c.c(this.a);
        io.sentry.android.core.performance.g gVarB = io.sentry.android.core.performance.f.c().b(this.c);
        y0 y0Var = null;
        if (gVarB.d()) {
            w5 w5VarB = gVarB.b();
            aVarE.y = w5VarB == null ? null : new Date((long) (w5VarB.x / 1000000.0d));
        }
        if (!io.sentry.util.c.l(l0Var) && aVarE.H == null && (bool = h0.B.A) != null) {
            aVarE.H = Boolean.valueOf(!bool.booleanValue());
        }
        Context context = this.a;
        SentryAndroidOptions sentryAndroidOptions = this.c;
        ILogger logger = sentryAndroidOptions.getLogger();
        o0 o0Var = this.b;
        PackageInfo packageInfoH = s0.h(context, logger, o0Var);
        if (packageInfoH != null) {
            String strJ = s0.j(packageInfoH, o0Var);
            if (v4Var.I == null) {
                v4Var.I = strJ;
            }
            Future future = this.d;
            if (future != null) {
                try {
                    y0Var = (y0) future.get();
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to retrieve device info", th);
                }
            } else {
                sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            s0.m(packageInfoH, o0Var, y0Var, aVarE);
        }
        v4Var.y.o(aVarE);
    }

    public final void e(v4 v4Var, boolean z, boolean z2) {
        io.sentry.protocol.i0 i0Var = v4Var.F;
        if (i0Var == null) {
            i0Var = new io.sentry.protocol.i0();
            v4Var.F = i0Var;
        }
        if (i0Var.y == null) {
            i0Var.y = e1.a(this.a);
        }
        String str = i0Var.A;
        SentryAndroidOptions sentryAndroidOptions = this.c;
        if (str == null && sentryAndroidOptions.isSendDefaultPii()) {
            i0Var.A = "{{auto}}";
        }
        io.sentry.protocol.e eVar = v4Var.y;
        io.sentry.protocol.h hVarF = eVar.f();
        Future future = this.d;
        if (hVarF == null) {
            if (future != null) {
                try {
                    eVar.q(((y0) future.get()).a(z, z2));
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to retrieve device info", th);
                }
            } else {
                sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            io.sentry.protocol.q qVarH = eVar.h();
            if (future != null) {
                try {
                    eVar.t(((y0) future.get()).g);
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to retrieve os system", th2);
                }
            } else {
                sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            if (qVarH != null) {
                String str2 = qVarH.x;
                eVar.l(qVarH, (str2 == null || str2.isEmpty()) ? "os_1" : "os_" + str2.trim().toLowerCase(Locale.ROOT));
            }
        }
        if (future == null) {
            sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to retrieve device info", new Object[0]);
            return;
        }
        try {
            r0 r0Var = ((y0) future.get()).e;
            if (r0Var != null) {
                HashMap map = new HashMap();
                map.put("isSideLoaded", String.valueOf(r0Var.a));
                String str3 = (String) r0Var.b;
                if (str3 != null) {
                    map.put("installerStore", str3);
                }
                for (Map.Entry entry : map.entrySet()) {
                    v4Var.b((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting side loaded info.", th3);
        }
    }

    public final boolean f(v4 v4Var, io.sentry.l0 l0Var) {
        if (io.sentry.util.c.u(l0Var)) {
            return true;
        }
        this.c.getLogger().t(r5.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", v4Var.x);
        return false;
    }
}
