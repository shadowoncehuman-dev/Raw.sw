package io.sentry.android.core;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class ApplicationNotResponding extends RuntimeException {
    public final Thread x;

    public ApplicationNotResponding(String str, Thread thread) {
        super(str);
        io.sentry.util.c.s(thread, "Thread must be provided.");
        this.x = thread;
        setStackTrace(thread.getStackTrace());
    }

    public ApplicationNotResponding(String str) {
        super(str);
        this.x = null;
    }
}
