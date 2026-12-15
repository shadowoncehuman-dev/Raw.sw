package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class iw6 implements rt0, pv0 {
    public final rt0 x;
    public final fv0 y;

    public iw6(rt0 rt0Var, fv0 fv0Var) {
        this.x = rt0Var;
        this.y = fv0Var;
    }

    public final pv0 getCallerFrame() {
        rt0 rt0Var = this.x;
        if (rt0Var instanceof pv0) {
            return (pv0) rt0Var;
        }
        return null;
    }

    public final fv0 getContext() {
        return this.y;
    }

    public final void resumeWith(Object obj) {
        this.x.resumeWith(obj);
    }
}
