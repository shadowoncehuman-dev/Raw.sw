package io.sentry.android.core.cache;

import android.os.SystemClock;
import io.sentry.ILogger;
import io.sentry.a2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.a0;
import io.sentry.android.core.j1;
import io.sentry.android.core.performance.f;
import io.sentry.android.core.performance.g;
import io.sentry.android.core.v2;
import io.sentry.cache.c;
import io.sentry.l0;
import io.sentry.p7;
import io.sentry.r5;
import io.sentry.r6;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends c {
    public static final List H = Arrays.asList(new a(a0.class, "ANR", "last_anr_report", new a2(18)), new a(v2.class, "Tombstone", "last_tombstone_report", new a2(19)), new a(j1.class, "MemoryLimiter", "last_memory_limiter_report", new a2(20)));
    public final io.sentry.android.core.internal.util.c G;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(SentryAndroidOptions sentryAndroidOptions) {
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        io.sentry.util.c.s(cacheDirPath, "cacheDirPath must not be null");
        super(sentryAndroidOptions, cacheDirPath, sentryAndroidOptions.getMaxCacheItems());
        this.G = io.sentry.android.core.internal.util.c.x;
    }

    public static Long j(r6 r6Var, String str, String str2) {
        String cacheDirPath = r6Var.getCacheDirPath();
        io.sentry.util.c.s(cacheDirPath, "Cache dir path should be set for getting " + str2 + "s reported");
        File file = new File(cacheDirPath, str);
        try {
            String strR = io.sentry.util.c.r(file);
            if (strR != null && !strR.equals("null")) {
                return Long.valueOf(Long.parseLong(strR.trim()));
            }
            return null;
        } catch (Throwable th) {
            if (th instanceof FileNotFoundException) {
                r6Var.getLogger().t(r5.DEBUG, dr0.j("Last ", str2, " marker does not exist. %s."), file.getAbsolutePath());
                return null;
            }
            r6Var.getLogger().m(r5.ERROR, dr0.j("Error reading last ", str2, " marker"), th);
            return null;
        }
    }

    public static void k(r6 r6Var, Long l, String str, String str2) {
        String cacheDirPath = r6Var.getCacheDirPath();
        if (cacheDirPath == null) {
            r6Var.getLogger().t(r5.DEBUG, dr0.j("Cache dir path is null, the ", str2, " marker will not be written"), new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, str));
            try {
                fileOutputStream.write(String.valueOf(l).getBytes(c.F));
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            r6Var.getLogger().m(r5.ERROR, dr0.j("Error writing the ", str2, " marker to the disk"), th3);
        }
    }

    @Override // io.sentry.cache.c, io.sentry.cache.d
    public final boolean q(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        Long lValueOf;
        boolean zQ = super.q(cVar, l0Var);
        g gVar = f.c().B;
        boolean zIsInstance = p7.class.isInstance(l0Var.b("sentry:typeCheckHint"));
        SentryAndroidOptions sentryAndroidOptions = this.x;
        if (zIsInstance && gVar.d()) {
            this.G.getClass();
            long jUptimeMillis = SystemClock.uptimeMillis() - gVar.z;
            if (jUptimeMillis <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                ILogger logger = sentryAndroidOptions.getLogger();
                r5 r5Var = r5.DEBUG;
                logger.t(r5Var, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(jUptimeMillis));
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                if (outboxPath == null) {
                    sentryAndroidOptions.getLogger().t(r5Var, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
                } else {
                    File file = new File(outboxPath);
                    if (io.sentry.util.c.e(file)) {
                        try {
                            new File(file, "startup_crash").createNewFile();
                        } catch (Throwable th) {
                            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error writing the startup crash marker file to the disk", th);
                        }
                    } else {
                        sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to create outbox dir %s", outboxPath);
                    }
                }
            }
        }
        for (a aVar : H) {
            Class cls = aVar.a;
            Object objB = l0Var.b("sentry:typeCheckHint");
            if (cls.isInstance(l0Var.b("sentry:typeCheckHint")) && objB != null) {
                switch (aVar.d.x) {
                    case 18:
                        lValueOf = Long.valueOf(((a0) objB).A);
                        break;
                    case 19:
                        lValueOf = Long.valueOf(((v2) objB).A);
                        break;
                    default:
                        lValueOf = Long.valueOf(((j1) objB).A);
                        break;
                }
                ILogger logger2 = sentryAndroidOptions.getLogger();
                r5 r5Var2 = r5.DEBUG;
                String str = aVar.b;
                logger2.t(r5Var2, "Writing last reported %s marker with timestamp %d", str, lValueOf);
                k(sentryAndroidOptions, lValueOf, aVar.c, str);
            }
        }
        return zQ;
    }
}
