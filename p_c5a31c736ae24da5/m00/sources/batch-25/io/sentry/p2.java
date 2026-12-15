package io.sentry;

import defpackage.sv5;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.File;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p2 implements Runnable {
    public final /* synthetic */ int x;
    public final Object y;

    public /* synthetic */ p2(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) obj;
                String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
                if (cacheDirPath != null) {
                    io.sentry.cache.d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
                    if (envelopeDiskCache instanceof io.sentry.cache.c) {
                        Charset charset = io.sentry.cache.c.F;
                        io.sentry.cache.c cVar = (io.sentry.cache.c) envelopeDiskCache;
                        cVar.c(new File(cacheDirPath, "session.json"), new File(cacheDirPath, "previous_session.json"));
                        cVar.B.countDown();
                    }
                } else {
                    sentryAndroidOptions.getLogger().t(r5.INFO, "Cache dir is not set, not moving the previous session.", new Object[0]);
                }
                break;
            case 1:
                ((io.sentry.android.replay.capture.a) obj).invoke();
                break;
            case 2:
                ((sv5) obj).invoke();
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ((sv5) obj).invoke();
                break;
            case 4:
                ((sv5) obj).invoke();
                break;
            case 5:
                ((io.sentry.android.replay.capture.a) obj).invoke();
                break;
            case 6:
                ((io.sentry.android.replay.capture.a) obj).invoke();
                break;
            case 7:
                ((io.sentry.android.replay.capture.a) obj).invoke();
                break;
            case 8:
                io.sentry.logger.c cVar2 = (io.sentry.logger.c) obj;
                ConcurrentLinkedQueue concurrentLinkedQueue = cVar2.A;
                do {
                    cVar2.d();
                } while (concurrentLinkedQueue.size() >= 100);
                cVar2.C.set(false);
                if (!concurrentLinkedQueue.isEmpty()) {
                    cVar2.g(false);
                }
                break;
            default:
                io.sentry.logger.c cVar3 = (io.sentry.logger.c) obj;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = cVar3.A;
                do {
                    cVar3.c();
                } while (concurrentLinkedQueue2.size() >= 1000);
                cVar3.C.set(false);
                if (!concurrentLinkedQueue2.isEmpty()) {
                    cVar3.f(false);
                }
                break;
        }
    }
}
