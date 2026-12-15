package io.sentry.cache;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.r5;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ g y;

    public /* synthetic */ f(g gVar, int i) {
        this.x = i;
        this.y = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        int i2 = 1;
        boolean z = false;
        g gVar = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                ConcurrentLinkedQueue concurrentLinkedQueue = gVar.d;
                ConcurrentHashMap concurrentHashMap = gVar.c;
                AtomicBoolean atomicBoolean = gVar.e;
                try {
                    try {
                        new f(gVar, i2).run();
                        break;
                    } catch (Throwable th) {
                        gVar.a.getLogger().m(r5.ERROR, "Serialization task failed", th);
                        break;
                    }
                    atomicBoolean.set(false);
                    if (concurrentHashMap.isEmpty() && concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    gVar.q();
                    return;
                } catch (Throwable th2) {
                    atomicBoolean.set(false);
                    if (!concurrentHashMap.isEmpty() || !concurrentLinkedQueue.isEmpty()) {
                        gVar.q();
                    }
                    throw th2;
                }
            default:
                SentryAndroidOptions sentryAndroidOptions = gVar.a;
                ConcurrentHashMap concurrentHashMap2 = gVar.c;
                for (String str : concurrentHashMap2.keySet()) {
                    Object objRemove = concurrentHashMap2.remove(str);
                    if (objRemove != null) {
                        if (objRemove == g.g) {
                            gVar.i(str);
                        } else {
                            a.d(sentryAndroidOptions, objRemove, ".scope-cache", str);
                        }
                    }
                }
                io.sentry.cache.tape.g gVar2 = (io.sentry.cache.tape.g) gVar.b.a();
                while (true) {
                    Object objPoll = gVar.d.poll();
                    if (objPoll == null) {
                        if (z) {
                            try {
                                gVar2.x0();
                                return;
                            } catch (IOException e) {
                                sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to sync breadcrumbs file queue", e);
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        if (objPoll == g.h) {
                            gVar2.clear();
                        } else {
                            gVar2.i((io.sentry.g) objPoll);
                        }
                        z = true;
                    } catch (IOException e2) {
                        sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to apply breadcrumb change to file queue", e2);
                    }
                }
                break;
        }
    }
}
