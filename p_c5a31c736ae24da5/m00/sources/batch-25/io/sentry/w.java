package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w implements h1 {
    public static final ThreadLocal a = new ThreadLocal();

    public final l1 a(g1 g1Var) {
        g1 g1Var2 = get();
        a.set(g1Var);
        return new v(g1Var2);
    }

    public final void close() {
        a.remove();
    }

    public final g1 get() {
        return (g1) a.get();
    }
}
