package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dm7 extends hv0 {
    public static final dm7 x = new dm7();

    @Override // defpackage.hv0
    public final void dispatch(fv0 fv0Var, Runnable runnable) {
        ra1.y.x.i(runnable, true, false);
    }

    @Override // defpackage.hv0
    public final void dispatchYield(fv0 fv0Var, Runnable runnable) {
        ra1.y.x.i(runnable, true, true);
    }

    @Override // defpackage.hv0
    public final hv0 limitedParallelism(int i, String str) {
        u53.g(i);
        if (i >= g87.d) {
            return str != null ? new yi4(this, str) : this;
        }
        return super.limitedParallelism(i, str);
    }

    @Override // defpackage.hv0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
