package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratchKt;
import io.sentry.ILogger;
import io.sentry.a5;
import io.sentry.c7;
import io.sentry.d7;
import io.sentry.f5;
import io.sentry.g5;
import io.sentry.h4;
import io.sentry.h5;
import io.sentry.j4;
import io.sentry.p4;
import io.sentry.q5;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.w5;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class s0 {
    public static final ep2 a = new ep2(new io.sentry.a2(12));
    public static final ep2 b = new ep2(new io.sentry.a2(13));
    public static final ep2 c = new ep2(new io.sentry.a2(14));
    public static final ep2 d = new ep2(new io.sentry.a2(15));
    public static final ep2 e = new ep2(new io.sentry.a2(16));

    public static void a(io.sentry.android.core.performance.g gVar, ArrayList arrayList) {
        long jA = 0;
        if (gVar.z == 0) {
            r4.c().l().getLogger().t(r5.WARNING, "Can not convert not-started TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        if (gVar.c()) {
            r4.c().l().getLogger().t(r5.WARNING, "Can not convert not-stopped TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("description", gVar.x);
        map.put("start_timestamp_ms", Long.valueOf(gVar.y));
        if (gVar.d()) {
            jA = gVar.a() + gVar.y;
        }
        map.put("end_timestamp_ms", Long.valueOf(jA));
        arrayList.add(map);
    }

    public static void b(byte[] bArr, boolean z) {
        io.sentry.internal.debugmeta.c cVarA;
        r6 r6VarL = r4.c().l();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                cVarA = r6VarL.getEnvelopeReader().a(byteArrayInputStream);
                byteArrayInputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | IllegalArgumentException e2) {
            r6VarL.getLogger().m(r5.ERROR, "Failed to read envelope", e2);
            cVarA = null;
        }
        if (cVarA == null) {
            return;
        }
        try {
            io.sentry.m1 serializer = r6VarL.getSerializer();
            g1 g1VarD = d(cVarA, serializer);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) cVarA.z).iterator();
            while (it.hasNext()) {
                arrayList.add((f5) it.next());
            }
            c7 c7Var = g1VarD == g1.UNHANDLED ? c7.Crashed : null;
            boolean z2 = g1VarD != g1.NONE;
            AtomicReference atomicReference = new AtomicReference();
            r4.b(null, new qb1(c7Var, z2, atomicReference, r6VarL));
            d7 d7Var = (d7) atomicReference.get();
            if (d7Var != null) {
                arrayList.add(f5.e(serializer, d7Var));
                if (z && r4.c().l().getThreadChecker().c()) {
                    try {
                        r6VarL.getExecutorService().submit(new p4(6, r6VarL));
                    } catch (Throwable th3) {
                        r6VarL.getLogger().m(r5.WARNING, "Submission of deletion of the current session file rejected.", th3);
                    }
                } else {
                    c(r6VarL);
                }
                if (z) {
                    r4.c().r();
                }
            }
            r4.c().g(new io.sentry.internal.debugmeta.c((a5) cVarA.y, arrayList), new io.sentry.l0());
        } catch (Throwable th4) {
            r6VarL.getLogger().m(r5.ERROR, "Failed to capture envelope", th4);
        }
    }

    public static void c(r6 r6Var) {
        String cacheDirPath = r6Var.getCacheDirPath();
        if (cacheDirPath == null) {
            r6Var.getLogger().t(r5.INFO, "Cache dir is not set, not deleting the current session.", new Object[0]);
            return;
        }
        Charset charset = io.sentry.cache.c.F;
        if (new File(cacheDirPath, "session.json").delete()) {
            return;
        }
        r6Var.getLogger().t(r5.WARNING, "Failed to delete the current session file.", new Object[0]);
    }

    public static g1 d(io.sentry.internal.debugmeta.c cVar, io.sentry.m1 m1Var) throws IOException {
        h5 h5Var;
        boolean z = false;
        boolean z2 = false;
        for (f5 f5Var : (Iterable) cVar.z) {
            g5 g5Var = f5Var.a;
            if (g5Var == null || g5Var.B != q5.Event) {
                h5Var = null;
            } else {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f5Var.g()), f5.d));
                try {
                    h5Var = (h5) m1Var.b(bufferedReader, h5.class);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (h5Var != null) {
                if (h5Var.f() != null) {
                    z = true;
                }
                if (h5Var.f() != null || h5Var.g()) {
                    z2 = true;
                }
            }
        }
        if (z) {
            return g1.UNHANDLED;
        }
        return z2 ? g1.ERRORED : g1.NONE;
    }

    public static io.sentry.e1 e() {
        final AtomicReference atomicReference = new AtomicReference();
        final int i = 0;
        r4.b(j4.COMBINED, new h4() { // from class: io.sentry.android.core.f1
            @Override // io.sentry.h4
            public final void l(io.sentry.e1 e1Var) {
                int i2 = i;
                AtomicReference atomicReference2 = atomicReference;
                switch (i2) {
                    case BinaryTag.BOOLEAN /* 0 */:
                        atomicReference2.set(e1Var.clone());
                        break;
                    default:
                        e1Var.C(new io.sentry.android.core.internal.gestures.d(e1Var, 4, atomicReference2));
                        break;
                }
            }
        });
        return (io.sentry.e1) atomicReference.get();
    }

    public static String f(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            iLogger.m(r5.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    public static ActivityManager.MemoryInfo g(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.t(r5.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            iLogger.m(r5.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    public static PackageInfo h(Context context, ILogger iLogger, o0 o0Var) {
        try {
            o0Var.getClass();
            return Build.VERSION.SDK_INT >= 33 ? o5.z(context.getPackageManager(), context.getPackageName(), o5.g(4096L)) : context.getPackageManager().getPackageInfo(context.getPackageName(), StringScratchKt.MAX_RETAINED_STRING_UNITS);
        } catch (Throwable th) {
            iLogger.m(r5.ERROR, "Error getting package info.", th);
            return null;
        }
    }

    public static PackageInfo i(Context context, o0 o0Var) {
        o0Var.getClass();
        return Build.VERSION.SDK_INT >= 33 ? (PackageInfo) a.c(context) : (PackageInfo) b.c(context);
    }

    public static String j(PackageInfo packageInfo, o0 o0Var) {
        o0Var.getClass();
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(l5.b(packageInfo)) : Integer.toString(packageInfo.versionCode);
    }

    public static boolean k() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return runningAppProcessInfo.importance == 100;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static HashMap l(Context context, SentryAndroidOptions sentryAndroidOptions, io.sentry.e1 e1Var) {
        HashMap map = new HashMap();
        if (e1Var != null) {
            try {
                ILogger logger = sentryAndroidOptions.getLogger();
                io.sentry.d dVar = new io.sentry.d();
                ArrayDeque arrayDeque = new ArrayDeque();
                dVar.x = arrayDeque;
                arrayDeque.addLast(map);
                ArrayDeque arrayDeque2 = (ArrayDeque) dVar.x;
                y0 y0VarC = y0.c(context, sentryAndroidOptions);
                e1Var.M().q(y0VarC.a(true, true));
                e1Var.M().t(y0VarC.g);
                io.sentry.protocol.i0 i0VarT = e1Var.T();
                if (i0VarT == null) {
                    i0VarT = new io.sentry.protocol.i0();
                    e1Var.m(i0VarT);
                }
                if (i0VarT.y == null) {
                    try {
                        i0VarT.y = e1.a(context);
                    } catch (RuntimeException e2) {
                        logger.m(r5.ERROR, "Could not retrieve installation ID", e2);
                    }
                }
                io.sentry.protocol.a aVarE = e1Var.M().e();
                if (aVarE == null) {
                    aVarE = new io.sentry.protocol.a();
                }
                aVarE.B = (String) c.c(context);
                io.sentry.android.core.performance.g gVarB = io.sentry.android.core.performance.f.c().b(sentryAndroidOptions);
                if (gVarB.d()) {
                    w5 w5VarB = gVarB.b();
                    aVarE.y = w5VarB == null ? null : new Date((long) (w5VarB.x / 1000000.0d));
                }
                o0 o0Var = new o0(sentryAndroidOptions.getLogger());
                PackageInfo packageInfoH = h(context, sentryAndroidOptions.getLogger(), o0Var);
                if (packageInfoH != null) {
                    m(packageInfoH, o0Var, y0VarC, aVarE);
                }
                e1Var.M().o(aVarE);
                arrayDeque2.add("user");
                dVar.H(logger, e1Var.T());
                arrayDeque2.add("contexts");
                dVar.H(logger, e1Var.M());
                arrayDeque2.add("tags");
                dVar.H(logger, e1Var.G());
                arrayDeque2.add("extras");
                dVar.H(logger, e1Var.getExtras());
                arrayDeque2.add("fingerprint");
                dVar.H(logger, e1Var.S());
                arrayDeque2.add("level");
                dVar.H(logger, e1Var.A());
                arrayDeque2.add("breadcrumbs");
                dVar.H(logger, e1Var.y());
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Could not serialize scope.", th);
                return new HashMap();
            }
        }
        return map;
    }

    public static void m(PackageInfo packageInfo, o0 o0Var, y0 y0Var, io.sentry.protocol.a aVar) {
        aVar.x = packageInfo.packageName;
        aVar.C = packageInfo.versionName;
        aVar.D = j(packageInfo, o0Var);
        HashMap map = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                map.put(str.substring(str.lastIndexOf(46) + 1), (iArr[i] & 2) == 2 ? "granted" : "not_granted");
            }
        }
        aVar.E = map;
        if (y0Var != null) {
            try {
                r0 r0Var = y0Var.f;
                if (r0Var != null) {
                    aVar.I = Boolean.valueOf(r0Var.a);
                    String[] strArr2 = (String[]) r0Var.b;
                    if (strArr2 != null) {
                        aVar.J = Arrays.asList(strArr2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
