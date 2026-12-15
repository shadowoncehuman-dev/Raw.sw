package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b2 {
    public static final b2 d = new b2();
    public final Runnable a;
    public final Executor b;
    public b2 c;

    public b2() {
        this.a = null;
        this.b = null;
    }

    public b2(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
