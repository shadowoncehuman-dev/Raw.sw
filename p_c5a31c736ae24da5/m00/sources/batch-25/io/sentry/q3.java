package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q3 implements Runnable {
    public static final Charset y = Charset.forName("UTF-8");
    public final SentryAndroidOptions x;

    public q3(SentryAndroidOptions sentryAndroidOptions) {
        this.x = sentryAndroidOptions;
    }

    public final Date a(File file) {
        SentryAndroidOptions sentryAndroidOptions = this.x;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), y));
            try {
                String line = bufferedReader.readLine();
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Crash marker file has %s timestamp.", new Object[]{line});
                Date dateP = io.sentry.config.a.p(line);
                bufferedReader.close();
                return dateP;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error reading the crash marker file.", e);
            return null;
        } catch (IllegalArgumentException e2) {
            sentryAndroidOptions.getLogger().k(r5.ERROR, e2, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        SentryAndroidOptions sentryAndroidOptions = this.x;
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryAndroidOptions.getLogger().t(r5.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        io.sentry.cache.d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof io.sentry.cache.c) && !((io.sentry.cache.c) envelopeDiskCache).h()) {
            sentryAndroidOptions.getLogger().t(r5.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        Charset charset = io.sentry.cache.c.F;
        File file = new File(cacheDirPath, "previous_session.json");
        m1 serializer = sentryAndroidOptions.getSerializer();
        if (file.exists()) {
            sentryAndroidOptions.getLogger().t(r5.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), y));
                try {
                    d7 d7Var = (d7) serializer.b(bufferedReader, d7.class);
                    if (d7Var == null) {
                        sentryAndroidOptions.getLogger().t(r5.ERROR, "Stream from path %s resulted in a null envelope.", new Object[]{file.getAbsolutePath()});
                    } else {
                        File file2 = new File(sentryAndroidOptions.getCacheDirPath(), ".sentry-native/last_crash");
                        c7 c7Var = d7Var.D;
                        c7 c7Var2 = c7.Crashed;
                        if (c7Var == c7Var2) {
                            x4 x4Var = x4.d;
                            io.sentry.util.a aVar = x4Var.c;
                            aVar.e();
                            try {
                                x4Var.a = false;
                                x4Var.b = null;
                                aVar.close();
                                x4Var.a(true);
                            } catch (Throwable th) {
                                try {
                                    aVar.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } else if (file2.exists()) {
                            sentryAndroidOptions.getLogger().t(r5.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date dateA = a(file2);
                            d7Var.d(c7Var2, null, true, null);
                            d7Var.c(dateA);
                        } else if (d7Var.K == null) {
                            d7Var.b();
                        }
                        if (file2.exists() && !file2.delete()) {
                            sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to delete the crash marker file. %s.", new Object[]{file2.getAbsolutePath()});
                        }
                        r4.c().g(new io.sentry.internal.debugmeta.c((io.sentry.protocol.w) null, sentryAndroidOptions.getSdkVersion(), f5.e(serializer, d7Var)), new l0());
                    }
                    bufferedReader.close();
                } catch (Throwable th3) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error processing previous session.", th5);
            }
            if (file.delete()) {
                return;
            }
            sentryAndroidOptions.getLogger().t(r5.WARNING, "Failed to delete the previous session file.", new Object[0]);
        }
    }
}
