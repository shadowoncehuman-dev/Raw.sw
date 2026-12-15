package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gv2 extends hv2 {
    public final ab0 d;
    public final boolean e;

    public gv2(s26 s26Var, yv4 yv4Var, zt0 zt0Var, ab0 ab0Var, boolean z) {
        super(s26Var, yv4Var, zt0Var);
        this.d = ab0Var;
        this.e = z;
    }

    @Override // defpackage.hv2
    public final Object a(wv4 wv4Var, Object[] objArr) {
        xa0 xa0Var = (xa0) this.d.n(wv4Var);
        rt0 rt0Var = (rt0) objArr[objArr.length - 1];
        try {
            try {
                if (!this.e) {
                    return q40.c(xa0Var, rt0Var);
                }
                try {
                    xa0Var.getClass();
                    return q40.d(xa0Var, rt0Var);
                } catch (LinkageError e) {
                    throw e;
                } catch (ThreadDeath e2) {
                    throw e2;
                }
            } catch (LinkageError | ThreadDeath | VirtualMachineError e3) {
                throw e3;
            }
        } catch (Throwable th) {
            q40.F(th, rt0Var);
            return ov0.x;
        }
    }
}
