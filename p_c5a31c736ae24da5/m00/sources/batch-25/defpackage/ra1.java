package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ra1 extends mw1 {
    public static final ra1 y;
    public mv0 x;

    static {
        int i = g87.c;
        int i2 = g87.d;
        long j = g87.e;
        String str = g87.a;
        ra1 ra1Var = new ra1();
        ra1Var.x = new mv0(j, str, i, i2);
        y = ra1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        mv0.p(this.x, runnable, 6);
    }

    public final void dispatchYield(fv0 fv0Var, Runnable runnable) {
        mv0.p(this.x, runnable, 2);
    }

    public final hv0 limitedParallelism(int i, String str) {
        u53.g(i);
        if (i >= g87.c) {
            return str != null ? new yi4(this, str) : this;
        }
        return super.limitedParallelism(i, str);
    }

    @Override // defpackage.mw1
    public final Executor o0() {
        return this.x;
    }

    public final String toString() {
        return "Dispatchers.Default";
    }
}
