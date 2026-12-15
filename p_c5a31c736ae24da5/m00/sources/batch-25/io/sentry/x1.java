package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x1 implements c1 {
    public final Runtime a = Runtime.getRuntime();

    public final void a(p3 p3Var) {
        Runtime runtime = this.a;
        p3Var.c = runtime.totalMemory() - runtime.freeMemory();
        p3Var.d = true;
    }

    public final void c() {
    }
}
