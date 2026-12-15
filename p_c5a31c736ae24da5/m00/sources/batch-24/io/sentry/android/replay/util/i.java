package io.sentry.android.replay.util;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i implements Runnable {
    public final String x;
    public final /* synthetic */ Runnable y;

    public i(Runnable runnable, String str) {
        runnable.getClass();
        this.x = str;
        this.y = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.y.run();
    }
}
