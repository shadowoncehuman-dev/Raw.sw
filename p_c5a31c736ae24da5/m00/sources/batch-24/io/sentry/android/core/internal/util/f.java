package io.sentry.android.core.internal.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements io.sentry.util.thread.a {
    public static final f a;
    public static volatile long b;

    static {
        f fVar = new f();
        new Handler(Looper.getMainLooper()).post(new e(0));
        a = fVar;
        b = Process.myTid();
    }

    @Override // io.sentry.util.thread.a
    public final String a() {
        return c() ? "main" : Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.a
    public final long b() {
        return Process.myTid();
    }

    @Override // io.sentry.util.thread.a
    public final boolean c() {
        Thread threadCurrentThread = Thread.currentThread();
        int i = Build.VERSION.SDK_INT;
        long jThreadId = i >= 36 ? threadCurrentThread.threadId() : threadCurrentThread.getId();
        Thread thread = Looper.getMainLooper().getThread();
        return (i >= 36 ? thread.threadId() : thread.getId()) == jThreadId;
    }
}
