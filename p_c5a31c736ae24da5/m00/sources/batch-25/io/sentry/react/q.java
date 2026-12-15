package io.sentry.react;

import com.facebook.react.bridge.Promise;
import io.sentry.ILogger;
import io.sentry.r5;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class q {
    public static final hj2 a = new hj2(51, 0.75f, true, 4);
    public static String b = null;

    public static void a(Promise promise, AtomicBoolean atomicBoolean, String str, Throwable th, ILogger iLogger) {
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                if (th != null) {
                    promise.reject("SentryReactNative", str, th);
                } else {
                    promise.reject("SentryReactNative", str);
                }
            } catch (Throwable th2) {
                iLogger.m(r5.WARNING, "Failed to reject time to display measurement.", th2);
            }
        }
    }
}
