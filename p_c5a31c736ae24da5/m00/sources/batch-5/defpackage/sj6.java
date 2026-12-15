package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sj6 implements Executor {
    public final ArrayDeque x = new ArrayDeque();
    public Runnable y;
    public final Executor z;

    public sj6(Executor executor) {
        this.z = executor;
    }

    public final synchronized void a() {
        Runnable runnable = (Runnable) this.x.poll();
        this.y = runnable;
        if (runnable != null) {
            this.z.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        this.x.offer(new jl2(this, runnable, 18, false));
        if (this.y == null) {
            a();
        }
    }
}
