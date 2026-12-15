package io.sentry.util.thread;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements a {
    public static final long a = Thread.currentThread().getId();
    public static final c b = new c();

    public final String a() {
        return Thread.currentThread().getName();
    }

    public final long b() {
        return Thread.currentThread().getId();
    }

    public final boolean c() {
        return a == Thread.currentThread().getId();
    }
}
