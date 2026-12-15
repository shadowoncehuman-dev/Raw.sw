package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yi4 extends hv0 implements wc1 {
    public final /* synthetic */ wc1 x;
    public final hv0 y;
    public final String z;

    /* JADX WARN: Multi-variable type inference failed */
    public yi4(hv0 hv0Var, String str) {
        wc1 wc1Var = hv0Var instanceof wc1 ? (wc1) hv0Var : null;
        this.x = wc1Var == null ? p81.a : wc1Var;
        this.y = hv0Var;
        this.z = str;
    }

    public final ck1 J(long j, pb7 pb7Var, fv0 fv0Var) {
        return this.x.J(j, pb7Var, fv0Var);
    }

    public final void K(long j, xc0 xc0Var) {
        this.x.K(j, xc0Var);
    }

    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        this.y.dispatch(fv0Var, runnable);
    }

    public final void dispatchYield(fv0 fv0Var, Runnable runnable) {
        this.y.dispatchYield(fv0Var, runnable);
    }

    public final boolean isDispatchNeeded(fv0 fv0Var) {
        return this.y.isDispatchNeeded(fv0Var);
    }

    public final String toString() {
        return this.z;
    }
}
