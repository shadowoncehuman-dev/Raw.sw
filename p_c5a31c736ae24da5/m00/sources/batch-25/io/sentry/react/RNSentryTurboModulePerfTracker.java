package io.sentry.react;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class RNSentryTurboModulePerfTracker {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static boolean a() {
        AtomicBoolean atomicBoolean = b;
        if (atomicBoolean.get()) {
            return !a.get();
        }
        synchronized (RNSentryTurboModulePerfTracker.class) {
            if (atomicBoolean.get()) {
                return !a.get();
            }
            try {
                System.loadLibrary("sentry-tm-perf-logger");
                atomicBoolean.set(true);
                return true;
            } catch (UnsatisfiedLinkError e) {
                a.set(true);
                b.set(true);
                Log.i(NativeRNSentrySpec.NAME, "libsentry-tm-perf-logger.so not loaded; TurboModule perf tracking unavailable: " + e.getMessage());
                return false;
            }
        }
    }

    public static synchronized void b(boolean z) {
        if (a.get()) {
            return;
        }
        if (z || b.get()) {
            if (a()) {
                try {
                    nativeSetEnabled(z);
                } catch (UnsatisfiedLinkError e) {
                    a.set(true);
                    Log.i(NativeRNSentrySpec.NAME, "TurboModule perf-logger native symbol not found; tracking disabled: " + e.getMessage());
                }
            }
        }
    }

    private static native void nativeSetEnabled(boolean z);
}
