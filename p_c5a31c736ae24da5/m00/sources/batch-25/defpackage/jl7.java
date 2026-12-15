package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jl7 extends hv0 {
    public static final jl7 x = new jl7();

    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        f78 f78Var = (f78) fv0Var.get(f78.y);
        if (f78Var != null) {
            f78Var.x = true;
        } else {
            c82.r("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    public final boolean isDispatchNeeded(fv0 fv0Var) {
        return false;
    }

    public final hv0 limitedParallelism(int i, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
