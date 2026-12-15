package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m91 extends mw1 implements Executor {
    public static final m91 x = new m91();
    public static final hv0 y;

    static {
        dm7 dm7Var = dm7.x;
        int i = y57.a;
        if (64 >= i) {
            i = 64;
        }
        y = hv0.limitedParallelism$default(dm7Var, bj2.z(i, 12, "kotlinx.coroutines.io.parallelism"), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        y.dispatch(fv0Var, runnable);
    }

    public final void dispatchYield(fv0 fv0Var, Runnable runnable) {
        y.dispatchYield(fv0Var, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(ar1.x, runnable);
    }

    public final hv0 limitedParallelism(int i, String str) {
        return dm7.x.limitedParallelism(i, str);
    }

    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.mw1
    public final Executor o0() {
        return this;
    }
}
