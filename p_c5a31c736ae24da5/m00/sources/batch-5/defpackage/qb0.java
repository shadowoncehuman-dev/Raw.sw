package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qb0 implements et3 {
    public final WeakReference x;
    public final pb0 y = new pb0(this);

    public qb0(nb0 nb0Var) {
        this.x = new WeakReference(nb0Var);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        nb0 nb0Var = (nb0) this.x.get();
        boolean zCancel = this.y.cancel(z);
        if (zCancel && nb0Var != null) {
            nb0Var.a = null;
            nb0Var.b = null;
            nb0Var.c.j(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.y.get();
    }

    public final void h(Runnable runnable, Executor executor) {
        this.y.h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return ((h4) this.y).x instanceof a4;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.y.isDone();
    }

    public final String toString() {
        return this.y.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.y.get(j, timeUnit);
    }
}
