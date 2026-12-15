package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class x46 extends bx {
    public x46(rt0 rt0Var) {
        super(rt0Var);
        if (rt0Var == null || rt0Var.getContext() == ar1.x) {
            return;
        }
        p70.s("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    public final fv0 getContext() {
        return ar1.x;
    }
}
