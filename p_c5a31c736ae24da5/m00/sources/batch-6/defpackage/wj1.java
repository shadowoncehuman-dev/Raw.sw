package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wj1 implements Executor {
    public final hv0 x;

    public wj1(hv0 hv0Var) {
        this.x = hv0Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        hv0 hv0Var = this.x;
        ar1 ar1Var = ar1.x;
        if (qs5.L(hv0Var, ar1Var)) {
            qs5.K(hv0Var, ar1Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.x.toString();
    }
}
